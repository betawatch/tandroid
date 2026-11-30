// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qg4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public fg4 J;
    public gg4 K;
    public lg4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public ni5 S;
    public boolean T;
    public e74 U;
    public int V;
    public int W;
    public int X;
    public fu a;
    public ng4 b;
    public fpa c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final ke7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public qg4(ke7 ke7Var, ArrayList arrayList) {
        super(null);
        ke7 ke7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = ke7Var;
        if (ke7Var == null) {
            ke7 ke7Var3 = new ke7();
            this.r = ke7Var3;
            ke7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().J0.get(this.r.a);
                ke7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    ke7Var2.a++;
                }
            }
            ke7Var2.b = "";
            ke7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(hl.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = bw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = a77.A5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        wl.r(this.currentAccount, z);
        ke7 ke7Var4 = this.r;
        this.E = ke7Var4.g;
        this.F = ke7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static CharSequence D0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!ef7.e1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = b00.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -hl.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - hl.M(8.0f));
                    spannableString.setSpan(new yf4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = b00.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = b00.e(context, R.drawable.msg_other_new_filled_text);
                    int w0 = xrb.w0(null, xrb.Ki, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(w0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.Ji, false), mode));
                    jn2 jn2Var = new jn2(e2, e3);
                    jn2Var.setBounds(0, 0, jn2Var.getIntrinsicWidth(), jn2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(jn2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean i0(TLRPC.Chat chat) {
        if (gd2.y(3, chat)) {
            return true;
        }
        return gd2.t0(chat) && !chat.join_request;
    }

    public static boolean m0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            hm[] hmVarArr = (hm[]) spanned.getSpans(0, spanned.length(), hm.class);
            if (hmVarArr != null && hmVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void u0(ke7 ke7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (ke7Var.g != i || z4) {
            ke7Var.e = -1;
            if (z5) {
                ke7Var.d = -1;
            }
        }
        ke7Var.g = i;
        ke7Var.b = str;
        ke7Var.c = arrayList;
        ke7Var.m = i2;
        ke7Var.i = arrayList3;
        ke7Var.h = arrayList2;
        ke7Var.n = z;
        byte b = 5;
        if (z2) {
            ef7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.o4;
            ArrayList arrayList4 = messagesController.G0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = lq7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((ke7) messagesController.G0.get(i4)).f);
                }
                ke7Var.f = i3 - 1;
                boolean d = ((ke7) messagesController.G0.get(0)).d();
                ArrayList arrayList5 = messagesController.G0;
                if (d) {
                    arrayList5.add(1, ke7Var);
                } else {
                    arrayList5.add(0, ke7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((ke7) messagesController.G0.get(i6)).f);
                }
                ke7Var.f = i5 + 1;
                messagesController.G0.add(ke7Var);
            }
            messagesController.J0.put(ke7Var.a, ke7Var);
            int i7 = ke7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.K4();
            }
            if (hashSet.contains(0)) {
                messagesController.h5(null);
            }
            if (messagesController.G0.size() == 1 && qia.m(messagesController.currentAccount) != 5) {
                qia.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", qia.n1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().F3(ke7Var);
        }
        uh7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.c(new bu6(messagesStorage, ke7Var, z3, b));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = se4.g(((ke7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void w0(TLRPC.TL_error tL_error, e eVar, e31 e31Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new s66(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            irb.y(null, 2131750605, e31Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            irb.y(null, 2131750604, e31Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new s66(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new s66(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new s66(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            irb.y(null, 2131747932, e31Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new s66(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            irb.y(null, 2131743526, e31Var, null);
        } else {
            new s66(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void y0(final ke7 ke7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        id idVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            id idVar2 = new id(3, null, eVar.getParentActivity());
            idVar2.j0 = false;
            idVar2.show();
            idVar = idVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = ke7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = ef7.s5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = ke7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.TL_dialogFilter tL_dialogFilter2 = tL_messages_updateDialogFilter.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_dialogFilter2.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        tL_dialogFilter2.title_noanimate = z;
        int i6 = tL_dialogFilter2.flags;
        if (i2 < 0) {
            tL_dialogFilter2.flags = i6 & (-134217729);
            tL_dialogFilter2.color = 0;
        } else {
            tL_dialogFilter2.flags = i6 | TLObject.FLAG_27;
            tL_dialogFilter2.color = i2;
        }
        ef7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!ig3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new of4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.TL_dialogFilter tL_dialogFilter3 = tL_messages_updateDialogFilter.filter;
            if (i8 == 0) {
                arrayList4 = tL_dialogFilter3.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = tL_dialogFilter3.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = tL_dialogFilter3.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                id idVar3 = idVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !ig3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User X1 = messagesController.X1(l);
                        if (X1 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = X1.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
                        if (M0 != null) {
                            if (gd2.T(M0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = M0.access_hash;
                                arrayList4.add(tL_inputPeerChannel);
                            } else {
                                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerChat.chat_id = j;
                                arrayList4.add(tL_inputPeerChat);
                            }
                        }
                    }
                }
                i4++;
                idVar = idVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final id idVar4 = idVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() { // from class: pf4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final id idVar5 = idVar4;
                final ke7 ke7Var2 = ke7Var;
                final int i10 = i;
                final String str2 = str;
                final ArrayList arrayList8 = arrayList;
                final boolean z8 = z;
                final int i11 = i2;
                final ArrayList arrayList9 = arrayList2;
                final ArrayList arrayList10 = arrayList3;
                final boolean z9 = z2;
                final boolean z10 = z3;
                final boolean z11 = z4;
                final boolean z12 = z5;
                final e eVar2 = eVar;
                final Runnable runnable2 = runnable;
                hl.d3(new Runnable() { // from class: tf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            id idVar6 = idVar5;
                            if (idVar6 != null) {
                                try {
                                    idVar6.dismiss();
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                            }
                            qg4.u0(ke7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        u0(ke7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public final void A0(hg4 hg4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        id idVar = alertDialog$Builder.a;
        if (z) {
            idVar.S = xd6.M0(2131750664, null);
            if (obj instanceof String) {
                idVar.U = xd6.a0(null, null, 2131750665, charSequence);
            } else if (obj instanceof TLRPC.User) {
                idVar.U = xd6.a0(null, null, 2131750663, charSequence);
            } else {
                idVar.U = xd6.a0(null, null, 2131750666, charSequence);
            }
        } else {
            idVar.S = xd6.M0(2131750669, null);
            if (obj instanceof String) {
                idVar.U = xd6.a0(null, null, 2131750670, charSequence);
            } else if (obj instanceof TLRPC.User) {
                idVar.U = xd6.a0(null, null, 2131750668, charSequence);
            } else {
                idVar.U = xd6.a0(null, null, 2131750671, charSequence);
            }
        }
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131744504, null), new bh((Object) this, (Object) hg4Var, z, (byte) 8));
        showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, null);
        }
    }

    public final void B0() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.P;
        arrayList3.clear();
        ArrayList arrayList4 = this.Q;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M0 = xd6.M0(2131750690, null);
        String M02 = m0(this.x) ? xd6.M0(this.y ? 2131750692 : 2131750691, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: wf4
            public final /* synthetic */ qg4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                qg4 qg4Var = this.b;
                switch (b2) {
                    case 0:
                        qg4Var.p0();
                        break;
                    case 1:
                        qg4Var.z0(true);
                        break;
                    case 2:
                        qg4Var.e = true;
                        qg4Var.B0();
                        break;
                    case 3:
                        qg4Var.z0(false);
                        break;
                    case 4:
                        qg4Var.f = true;
                        qg4Var.B0();
                        break;
                    default:
                        ke7 ke7Var = qg4Var.r;
                        if (ke7Var != null && ke7Var.c()) {
                            so4.c1(qg4Var, ke7Var.a, new qf4(qg4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qg4Var.getParentActivity());
                            String M03 = xd6.M0(2131750747, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M03;
                            idVar.U = xd6.M0(2131750746, null);
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder.j(xd6.M0(2131751555, null), new nf4(qg4Var, (byte) 2));
                            qg4Var.showDialog(idVar);
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        hg4 hg4Var = new hg4(11, false);
        hg4Var.d = M0;
        hg4Var.e = M02;
        hg4Var.c = onClickListener;
        arrayList4.add(hg4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new hg4(2, false));
        arrayList4.add(hg4.d(null));
        String M03 = xd6.M0(2131750730, null);
        hg4 hg4Var2 = new hg4(0, false);
        hg4Var2.d = M03;
        arrayList4.add(hg4Var2);
        hg4 b3 = hg4.b(R.drawable.msg2_chats_add, xd6.M0(2131750770, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: wf4
            public final /* synthetic */ qg4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                qg4 qg4Var = this.b;
                switch (b22) {
                    case 0:
                        qg4Var.p0();
                        break;
                    case 1:
                        qg4Var.z0(true);
                        break;
                    case 2:
                        qg4Var.e = true;
                        qg4Var.B0();
                        break;
                    case 3:
                        qg4Var.z0(false);
                        break;
                    case 4:
                        qg4Var.f = true;
                        qg4Var.B0();
                        break;
                    default:
                        ke7 ke7Var = qg4Var.r;
                        if (ke7Var != null && ke7Var.c()) {
                            so4.c1(qg4Var, ke7Var.a, new qf4(qg4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qg4Var.getParentActivity());
                            String M032 = xd6.M0(2131750747, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M032;
                            idVar.U = xd6.M0(2131750746, null);
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder.j(xd6.M0(2131751555, null), new nf4(qg4Var, (byte) 2));
                            qg4Var.showDialog(idVar);
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.E;
        int i3 = ef7.s5;
        if ((i2 & 1) != 0) {
            arrayList4.add(hg4.c(1, xd6.M0(2131750748, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(hg4.c(2, xd6.M0(2131750675, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.E & 4) != 0) {
            arrayList4.add(hg4.c(4, xd6.M0(2131750731, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(hg4.c(8, xd6.M0(2131750757, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(hg4.c(16, xd6.M0(2131750758, null), "bots", true));
        }
        int i4 = 5;
        if (this.G.isEmpty()) {
            i = 5;
        } else {
            int size = (this.e || this.G.size() < 8) ? this.G.size() : Math.min(5, this.G.size());
            int i5 = 0;
            while (true) {
                arrayList2 = this.G;
                if (i5 >= size) {
                    break;
                }
                int i6 = i4;
                long longValue = ((Long) arrayList2.get(i5)).longValue();
                hg4 hg4Var3 = new hg4(1, false);
                hg4Var3.g = true;
                hg4Var3.h = longValue;
                arrayList4.add(hg4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                hg4 b6 = hg4.b(R.drawable.arrow_more, xd6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: wf4
                    public final /* synthetic */ qg4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        qg4 qg4Var = this.b;
                        switch (b22) {
                            case 0:
                                qg4Var.p0();
                                break;
                            case 1:
                                qg4Var.z0(true);
                                break;
                            case 2:
                                qg4Var.e = true;
                                qg4Var.B0();
                                break;
                            case 3:
                                qg4Var.z0(false);
                                break;
                            case 4:
                                qg4Var.f = true;
                                qg4Var.B0();
                                break;
                            default:
                                ke7 ke7Var = qg4Var.r;
                                if (ke7Var != null && ke7Var.c()) {
                                    so4.c1(qg4Var, ke7Var.a, new qf4(qg4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qg4Var.getParentActivity());
                                    String M032 = xd6.M0(2131750747, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M032;
                                    idVar.U = xd6.M0(2131750746, null);
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(xd6.M0(2131751555, null), new nf4(qg4Var, (byte) 2));
                                    qg4Var.showDialog(idVar);
                                    TextView textView = (TextView) idVar.c(-1);
                                    if (textView != null) {
                                        vsb.X(textView, xrb.q7, null);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                arrayList4.add(b6);
            }
        }
        arrayList4.add(hg4.d(xd6.M0(2131750729, null)));
        ke7 ke7Var = this.r;
        if (!ke7Var.c()) {
            String M04 = xd6.M0(2131750735, null);
            hg4 hg4Var4 = new hg4(0, false);
            hg4Var4.d = M04;
            arrayList4.add(hg4Var4);
            hg4 b7 = hg4.b(R.drawable.msg2_chats_add, xd6.M0(2131750672, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: wf4
                public final /* synthetic */ qg4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    qg4 qg4Var = this.b;
                    switch (b22) {
                        case 0:
                            qg4Var.p0();
                            break;
                        case 1:
                            qg4Var.z0(true);
                            break;
                        case 2:
                            qg4Var.e = true;
                            qg4Var.B0();
                            break;
                        case 3:
                            qg4Var.z0(false);
                            break;
                        case 4:
                            qg4Var.f = true;
                            qg4Var.B0();
                            break;
                        default:
                            ke7 ke7Var2 = qg4Var.r;
                            if (ke7Var2 != null && ke7Var2.c()) {
                                so4.c1(qg4Var, ke7Var2.a, new qf4(qg4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qg4Var.getParentActivity());
                                String M032 = xd6.M0(2131750747, null);
                                id idVar = alertDialog$Builder.a;
                                idVar.S = M032;
                                idVar.U = xd6.M0(2131750746, null);
                                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                alertDialog$Builder.j(xd6.M0(2131751555, null), new nf4(qg4Var, (byte) 2));
                                qg4Var.showDialog(idVar);
                                TextView textView = (TextView) idVar.c(-1);
                                if (textView != null) {
                                    vsb.X(textView, xrb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.E;
            int i8 = ef7.s5;
            if ((i7 & 32) != 0) {
                arrayList4.add(hg4.c(32, xd6.M0(2131750693, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(hg4.c(64, xd6.M0(2131750674, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(hg4.c(128, xd6.M0(2131750761, null), "archived", false));
            }
            if (!this.H.isEmpty()) {
                int size2 = (this.f || this.H.size() < 8) ? this.H.size() : Math.min(i, this.H.size());
                int i9 = 0;
                while (true) {
                    arrayList = this.H;
                    if (i9 >= size2) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i9)).longValue();
                    hg4 hg4Var5 = new hg4(1, false);
                    hg4Var5.g = false;
                    hg4Var5.h = longValue2;
                    arrayList4.add(hg4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    hg4 b9 = hg4.b(R.drawable.arrow_more, xd6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: wf4
                        public final /* synthetic */ qg4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            qg4 qg4Var = this.b;
                            switch (b22) {
                                case 0:
                                    qg4Var.p0();
                                    break;
                                case 1:
                                    qg4Var.z0(true);
                                    break;
                                case 2:
                                    qg4Var.e = true;
                                    qg4Var.B0();
                                    break;
                                case 3:
                                    qg4Var.z0(false);
                                    break;
                                case 4:
                                    qg4Var.f = true;
                                    qg4Var.B0();
                                    break;
                                default:
                                    ke7 ke7Var2 = qg4Var.r;
                                    if (ke7Var2 != null && ke7Var2.c()) {
                                        so4.c1(qg4Var, ke7Var2.a, new qf4(qg4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qg4Var.getParentActivity());
                                        String M032 = xd6.M0(2131750747, null);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.S = M032;
                                        idVar.U = xd6.M0(2131750746, null);
                                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                        alertDialog$Builder.j(xd6.M0(2131751555, null), new nf4(qg4Var, (byte) 2));
                                        qg4Var.showDialog(idVar);
                                        TextView textView = (TextView) idVar.c(-1);
                                        if (textView != null) {
                                            vsb.X(textView, xrb.q7, null);
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                    };
                    arrayList4.add(b9);
                }
            }
            arrayList4.add(hg4.d(xd6.M0(2131750734, null)));
        }
        if (getMessagesController().m4 || !getUserConfig().p()) {
            arrayList4.add(new hg4(9, false));
            arrayList4.add(new hg4(10, false));
            arrayList4.add(hg4.d(xd6.M0(2131750573, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = xd6.M0(2131750660, null);
            hg4 hg4Var6 = new hg4(0, false);
            hg4Var6.d = M05;
            hg4Var6.f = true;
            arrayList4.add(hg4Var6);
            arrayList4.add(hg4.b(R.drawable.msg2_link2, xd6.M0(2131750659, null), false));
            arrayList4.add(hg4.d(xd6.M0(2131750700, null)));
        } else {
            String M06 = xd6.M0(2131750702, null);
            hg4 hg4Var7 = new hg4(0, false);
            hg4Var7.d = M06;
            hg4Var7.f = true;
            arrayList4.add(hg4Var7);
            arrayList4.add(new hg4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                hg4 hg4Var8 = new hg4(7, false);
                hg4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(hg4Var8);
            }
            arrayList4.add(hg4.d(ke7Var.c() ? xd6.M0(2131750700, null) : xd6.M0(2131750701, null)));
        }
        if (!this.s) {
            hg4 b10 = hg4.b(0, xd6.M0(2131750747, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: wf4
                public final /* synthetic */ qg4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    qg4 qg4Var = this.b;
                    switch (b22) {
                        case 0:
                            qg4Var.p0();
                            break;
                        case 1:
                            qg4Var.z0(true);
                            break;
                        case 2:
                            qg4Var.e = true;
                            qg4Var.B0();
                            break;
                        case 3:
                            qg4Var.z0(false);
                            break;
                        case 4:
                            qg4Var.f = true;
                            qg4Var.B0();
                            break;
                        default:
                            ke7 ke7Var2 = qg4Var.r;
                            if (ke7Var2 != null && ke7Var2.c()) {
                                so4.c1(qg4Var, ke7Var2.a, new qf4(qg4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qg4Var.getParentActivity());
                                String M032 = xd6.M0(2131750747, null);
                                id idVar = alertDialog$Builder.a;
                                idVar.S = M032;
                                idVar.U = xd6.M0(2131750746, null);
                                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                alertDialog$Builder.j(xd6.M0(2131751555, null), new nf4(qg4Var, (byte) 2));
                                qg4Var.showDialog(idVar);
                                TextView textView = (TextView) idVar.c(-1);
                                if (textView != null) {
                                    vsb.X(textView, xrb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(hg4.d(null));
        }
        ng4 ng4Var = this.b;
        if (ng4Var != null) {
            ng4Var.E(arrayList3, arrayList4);
        }
    }

    public final void C0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int w0 = xrb.w0(null, xrb.y6, false);
                int w02 = xrb.w0(null, xrb.Zl, false);
                if (w0 == this.W && w02 == this.X) {
                    return;
                }
                this.W = w0;
                this.X = w02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        fu fuVar = this.a;
                        hiddenChildCount = i == 1 ? fuVar.getHiddenChildCount() : i == 2 ? fuVar.getCachedChildCount() : fuVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            fu fuVar2 = this.a;
                            X = i == 1 ? fuVar2.X(i2) : i == 2 ? fuVar2.Q(i2) : fuVar2.P(i2);
                        }
                        if (X instanceof tec) {
                            tec tecVar = (tec) X;
                            tecVar.b0 = true;
                            tecVar.R = w0;
                            tecVar.S = w02;
                            if (i != 0) {
                                ((tec) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.li));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return j0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.s;
        cpa cpaVar = this.simpleActionBar;
        ke7 ke7Var = this.r;
        byte b2 = 0;
        if (z) {
            cpaVar.setTitle(xd6.M0(2131750685, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = cpaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(a77.A5(bw3.m(ke7Var.b, titleFontMetricsInt, false, null, 0), ke7Var.c, titleFontMetricsInt, false));
            cpa cpaVar2 = this.simpleActionBar;
            if (cpaVar2 != null) {
                if (cpaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        byte b3 = 17;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, b3));
        this.c = this.simpleActionBar.t(xd6.M0(this.s ? 2131751710 : 2131745666, null));
        y81 y81Var = new y81((byte) 2, context, this);
        this.fragmentView = y81Var;
        fu fuVar = new fu(b3, context, this);
        this.a = fuVar;
        fuVar.u1();
        this.a.setLayoutManager(new e76(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        y81Var.addView(this.a, rwe.c(-1.0f, -1));
        fu fuVar2 = this.a;
        ng4 ng4Var = new ng4(this, context);
        this.b = ng4Var;
        fuVar2.setAdapter(ng4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new nf4(this, b));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.a.setItemAnimator(lc3Var);
        this.a.setOnScrollListener(new dp2(this, (byte) 10));
        k0(false);
        if (!this.O && ke7Var != null && ke7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = ke7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new sf4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 4);
        arrayList.add(new xsb(this.a, 16, new Class[]{oh5.class, pob.class, tec.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.q6));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"ImageView"}, (Drawable[]) null, (wsb) null, xrb.N6));
        arrayList.add(new xsb(this.a, 0, new Class[]{tec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        if (!this.c.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z2 = this.s;
            id idVar = alertDialog$Builder.a;
            if (z2) {
                idVar.S = xd6.M0(2131750740, null);
                idVar.U = xd6.M0(2131750742, null);
                alertDialog$Builder.j(xd6.M0(2131750741, null), new nf4(this, b));
            } else {
                idVar.S = xd6.M0(2131750739, null);
                idVar.U = xd6.M0(2131750743, null);
                alertDialog$Builder.j(xd6.M0(2131754201, null), new nf4(this, (byte) 3));
            }
            alertDialog$Builder.g(xd6.M0(2131747299, null), new nf4(this, (byte) 4));
            showDialog(idVar);
        }
        return false;
    }

    public final void k0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.E & ef7.t5) == 0 && this.G.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                ke7 ke7Var = this.r;
                if (ke7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (ke7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (ke7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(ke7Var.h);
                    Collections.sort(this.G);
                    if (!ke7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(ke7Var.i);
                    Collections.sort(this.H);
                    if (!ke7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (ke7Var.n == (!this.y) && TextUtils.equals(ke7Var.b, this.x) && ke7Var.g == this.E) {
                    z2 = this.h;
                }
                z3 = z2;
            }
        }
        this.c.a(z3, z);
    }

    public final void l0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = ef7.t5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = xd6.M0(2131750687, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = xd6.M0(2131750688, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = xd6.M0(2131750748, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = xd6.M0(2131750675, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = xd6.M0(2131750731, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = xd6.M0(2131750758, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = xd6.M0(2131750757, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                fg4 fg4Var = this.J;
                if (fg4Var != null) {
                    fg4Var.e(hm.cloneSpans(str, -1, fg4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                ub9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    public final void n0() {
        ef7 messagesController = getMessagesController();
        ke7 ke7Var = this.r;
        messagesController.y5(ke7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < ke7Var.h.size(); i++) {
            long longValue = ((Long) ke7Var.h.get(i)).longValue();
            if (longValue < 0 && i0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().l4.l1 : getMessagesController().l4.k1).f()) {
            showDialog(new s66(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            mf4 mf4Var = new mf4(ke7Var, null);
            mf4Var.y = new qf4(this, (byte) 3);
            mf4Var.x = new qf4(this, (byte) 4);
            presentFragment(mf4Var);
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ke7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new sf4(this, (byte) 1));
    }

    public final void o0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        ke7 ke7Var = this.r;
        Spannable A5 = a77.A5(bw3.m(ke7Var.b, titleFontMetricsInt, false, null, 0), ke7Var.c, titleFontMetricsInt, false);
        cpa cpaVar = this.simpleActionBar;
        cpaVar.getClass();
        cpaVar.K(A5, true, 220L, v43.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        zt3 zt3Var;
        lg4 lg4Var = this.L;
        if (lg4Var == null || (zt3Var = lg4Var.b) == null || !zt3Var.e) {
            return j0(z);
        }
        if (!z) {
            return false;
        }
        zt3Var.k(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        B0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.N != 0) {
            getConnectionsManager().cancelRequest(this.N, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        lg4 lg4Var;
        View view = this.fragmentView;
        if (view == null || (lg4Var = this.L) == null || !lg4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        B0();
        e74 e74Var = this.U;
        if (e74Var != null) {
            e74Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        zt3 zt3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            C0();
            try {
                lg4 lg4Var = this.L;
                if (lg4Var != null && (zt3Var = lg4Var.b) != null && zt3Var.getEditText() != null && (themedColor = getThemedColor(xrb.Fi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    public final void p0() {
        this.y = !this.y;
        gg4 gg4Var = this.K;
        if (gg4Var != null) {
            si siVar = gg4Var.r;
            String str = null;
            if (m0(this.x)) {
                str = xd6.M0(this.y ? 2131750692 : 2131750691, null);
            }
            siVar.setText(str);
        }
        wl.r(this.currentAccount, this.y);
        k0(true);
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            if (cpaVar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
            }
        }
    }

    public final void q0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.M;
                if (i >= arrayList.size()) {
                    i = -1;
                    break;
                } else if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    ke7 ke7Var = this.r;
                    int i2 = ke7Var.g;
                    int i3 = ef7.s5;
                    ke7Var.g = i2 & (-513);
                }
                B0();
            }
        }
    }

    public final void r0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.M;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            arrayList.add(tL_exportedChatlistInvite);
        } else {
            arrayList.set(i, tL_exportedChatlistInvite);
        }
        B0();
    }

    public final void s0(int i, boolean z) {
        ke7 ke7Var;
        if (this.T || (ke7Var = this.r) == null || !ke7Var.c() || !ke7Var.e()) {
            return;
        }
        this.T = true;
        this.U = new e74((Object) this, z, i, (byte) 1);
        if (getLayoutContainer() != null) {
            this.U.run();
            this.U = null;
        }
    }

    public final void t0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        int size;
        int i;
        if (arrayList != null) {
            i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!arrayList2.contains(arrayList.get(i2))) {
                    i++;
                }
            }
            size = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (!arrayList.contains(arrayList2.get(i3))) {
                    size++;
                }
            }
        } else {
            size = arrayList2.size();
            i = 0;
        }
        if (!z) {
            if (size > 0) {
                s0(size, false);
            }
        } else if (size > 0 && size > i) {
            s0(size, true);
        } else if (i > 0) {
            s0(i, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ni5 ni5Var = this.S;
        if (ni5Var != null) {
            ni5Var.f(true);
            this.S = null;
        }
        x0(new rf4(this, (byte) 0), true);
    }

    public final void x0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        y0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new hy3(this, runnable, (byte) 27));
    }

    public final void z0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, z ? this.G : this.H, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new u41((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }
}
