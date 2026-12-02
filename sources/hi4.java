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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hi4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public vh4 J;
    public wh4 K;
    public ci4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public fk5 S;
    public boolean T;
    public u84 U;
    public int V;
    public int W;
    public int X;
    public ru a;
    public ei4 b;
    public era c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final fg7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public hi4(fg7 fg7Var, ArrayList arrayList) {
        super(null);
        fg7 fg7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = fg7Var;
        if (fg7Var == null) {
            fg7 fg7Var3 = new fg7();
            this.r = fg7Var3;
            fg7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().J0.get(this.r.a);
                fg7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    fg7Var2.a++;
                }
            }
            fg7Var2.b = "";
            fg7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(ol.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = sx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = t87.B5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        dm.r(this.currentAccount, z);
        fg7 fg7Var4 = this.r;
        this.E = fg7Var4.g;
        this.F = fg7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static CharSequence E0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!zg7.e1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = z00.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -ol.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - ol.M(8.0f));
                    spannableString.setSpan(new nh4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = z00.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = z00.e(context, R.drawable.msg_other_new_filled_text);
                    int w0 = xtb.w0(null, xtb.Ki, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(w0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(xtb.w0(null, xtb.Ji, false), mode));
                    po2 po2Var = new po2(e2, e3);
                    po2Var.setBounds(0, 0, po2Var.getIntrinsicWidth(), po2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(po2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean j0(TLRPC.Chat chat) {
        if (ne2.y(3, chat)) {
            return true;
        }
        return ne2.t0(chat) && !chat.join_request;
    }

    public static boolean n0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            om[] omVarArr = (om[]) spanned.getSpans(0, spanned.length(), om.class);
            if (omVarArr != null && omVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void v0(fg7 fg7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (fg7Var.g != i || z4) {
            fg7Var.e = -1;
            if (z5) {
                fg7Var.d = -1;
            }
        }
        fg7Var.g = i;
        fg7Var.b = str;
        fg7Var.c = arrayList;
        fg7Var.m = i2;
        fg7Var.i = arrayList3;
        fg7Var.h = arrayList2;
        fg7Var.n = z;
        byte b = 5;
        if (z2) {
            zg7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.o4;
            ArrayList arrayList4 = messagesController.G0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = es7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((fg7) messagesController.G0.get(i4)).f);
                }
                fg7Var.f = i3 - 1;
                boolean d = ((fg7) messagesController.G0.get(0)).d();
                ArrayList arrayList5 = messagesController.G0;
                if (d) {
                    arrayList5.add(1, fg7Var);
                } else {
                    arrayList5.add(0, fg7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((fg7) messagesController.G0.get(i6)).f);
                }
                fg7Var.f = i5 + 1;
                messagesController.G0.add(fg7Var);
            }
            messagesController.J0.put(fg7Var.a, fg7Var);
            int i7 = fg7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.J4();
            }
            if (hashSet.contains(0)) {
                messagesController.g5(null);
            }
            if (messagesController.G0.size() == 1 && mka.m(messagesController.currentAccount) != 5) {
                mka.m1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", mka.m1).apply();
            }
            messagesController.p3();
        } else {
            eVar.getMessagesController().E3(fg7Var);
        }
        pj7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.c(new sv6(messagesStorage, fg7Var, z3, b));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = jg4.g(((fg7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void x0(TLRPC.TL_error tL_error, e eVar, b41 b41Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new j86(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            utb.x(null, 2131750605, b41Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            utb.x(null, 2131750604, b41Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new j86(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new j86(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new j86(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            utb.x(null, 2131747927, b41Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new j86(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            utb.x(null, 2131743520, b41Var, null);
        } else {
            new j86(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void z0(final fg7 fg7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        pd pdVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            pd pdVar2 = new pd(3, null, eVar.getParentActivity());
            pdVar2.j0 = false;
            pdVar2.show();
            pdVar = pdVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = fg7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = zg7.s5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = fg7Var.a;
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
        zg7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!uh3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new fh4(longSparseIntArray, (byte) 0));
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
                pd pdVar3 = pdVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !uh3.B(longValue)) {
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
                            if (ne2.T(M0)) {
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
                pdVar = pdVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final pd pdVar4 = pdVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() { // from class: gh4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final pd pdVar5 = pdVar4;
                final fg7 fg7Var2 = fg7Var;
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
                ol.d3(new Runnable() { // from class: kh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            pd pdVar6 = pdVar5;
                            if (pdVar6 != null) {
                                try {
                                    pdVar6.dismiss();
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                            }
                            hi4.v0(fg7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        v0(fg7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public final void A0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, z ? this.G : this.H, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new r51((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void B0(xh4 xh4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        pd pdVar = alertDialog$Builder.a;
        if (z) {
            pdVar.S = pf6.M0(2131750664, null);
            if (obj instanceof String) {
                pdVar.U = pf6.a0(null, null, 2131750665, charSequence);
            } else if (obj instanceof TLRPC.User) {
                pdVar.U = pf6.a0(null, null, 2131750663, charSequence);
            } else {
                pdVar.U = pf6.a0(null, null, 2131750666, charSequence);
            }
        } else {
            pdVar.S = pf6.M0(2131750669, null);
            if (obj instanceof String) {
                pdVar.U = pf6.a0(null, null, 2131750670, charSequence);
            } else if (obj instanceof TLRPC.User) {
                pdVar.U = pf6.a0(null, null, 2131750668, charSequence);
            } else {
                pdVar.U = pf6.a0(null, null, 2131750671, charSequence);
            }
        }
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.j(pf6.M0(2131744498, null), new ih((Object) this, (Object) xh4Var, z, (byte) 8));
        showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            vub.X(textView, xtb.q7, null);
        }
    }

    public final void C0() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.P;
        arrayList3.clear();
        ArrayList arrayList4 = this.Q;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M0 = pf6.M0(2131750690, null);
        String M02 = n0(this.x) ? pf6.M0(this.y ? 2131750692 : 2131750691, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: lh4
            public final /* synthetic */ hi4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                hi4 hi4Var = this.b;
                switch (b2) {
                    case 0:
                        hi4Var.q0();
                        break;
                    case 1:
                        hi4Var.A0(true);
                        break;
                    case 2:
                        hi4Var.e = true;
                        hi4Var.C0();
                        break;
                    case 3:
                        hi4Var.A0(false);
                        break;
                    case 4:
                        hi4Var.f = true;
                        hi4Var.C0();
                        break;
                    default:
                        fg7 fg7Var = hi4Var.r;
                        if (fg7Var != null && fg7Var.c()) {
                            iq4.W0(hi4Var, fg7Var.a, new hh4(hi4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hi4Var.getParentActivity());
                            String M03 = pf6.M0(2131750747, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M03;
                            pdVar.U = pf6.M0(2131750746, null);
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder.j(pf6.M0(2131751555, null), new eh4(hi4Var, (byte) 2));
                            hi4Var.showDialog(pdVar);
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        xh4 xh4Var = new xh4(11, false);
        xh4Var.d = M0;
        xh4Var.e = M02;
        xh4Var.c = onClickListener;
        arrayList4.add(xh4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new xh4(2, false));
        arrayList4.add(xh4.d(null));
        String M03 = pf6.M0(2131750730, null);
        xh4 xh4Var2 = new xh4(0, false);
        xh4Var2.d = M03;
        arrayList4.add(xh4Var2);
        xh4 b3 = xh4.b(R.drawable.msg2_chats_add, pf6.M0(2131750770, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: lh4
            public final /* synthetic */ hi4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                hi4 hi4Var = this.b;
                switch (b22) {
                    case 0:
                        hi4Var.q0();
                        break;
                    case 1:
                        hi4Var.A0(true);
                        break;
                    case 2:
                        hi4Var.e = true;
                        hi4Var.C0();
                        break;
                    case 3:
                        hi4Var.A0(false);
                        break;
                    case 4:
                        hi4Var.f = true;
                        hi4Var.C0();
                        break;
                    default:
                        fg7 fg7Var = hi4Var.r;
                        if (fg7Var != null && fg7Var.c()) {
                            iq4.W0(hi4Var, fg7Var.a, new hh4(hi4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hi4Var.getParentActivity());
                            String M032 = pf6.M0(2131750747, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M032;
                            pdVar.U = pf6.M0(2131750746, null);
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder.j(pf6.M0(2131751555, null), new eh4(hi4Var, (byte) 2));
                            hi4Var.showDialog(pdVar);
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.E;
        int i3 = zg7.s5;
        if ((i2 & 1) != 0) {
            arrayList4.add(xh4.c(1, pf6.M0(2131750748, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(xh4.c(2, pf6.M0(2131750675, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.E & 4) != 0) {
            arrayList4.add(xh4.c(4, pf6.M0(2131750731, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(xh4.c(8, pf6.M0(2131750757, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(xh4.c(16, pf6.M0(2131750758, null), "bots", true));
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
                xh4 xh4Var3 = new xh4(1, false);
                xh4Var3.g = true;
                xh4Var3.h = longValue;
                arrayList4.add(xh4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                xh4 b6 = xh4.b(R.drawable.arrow_more, pf6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: lh4
                    public final /* synthetic */ hi4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        hi4 hi4Var = this.b;
                        switch (b22) {
                            case 0:
                                hi4Var.q0();
                                break;
                            case 1:
                                hi4Var.A0(true);
                                break;
                            case 2:
                                hi4Var.e = true;
                                hi4Var.C0();
                                break;
                            case 3:
                                hi4Var.A0(false);
                                break;
                            case 4:
                                hi4Var.f = true;
                                hi4Var.C0();
                                break;
                            default:
                                fg7 fg7Var = hi4Var.r;
                                if (fg7Var != null && fg7Var.c()) {
                                    iq4.W0(hi4Var, fg7Var.a, new hh4(hi4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hi4Var.getParentActivity());
                                    String M032 = pf6.M0(2131750747, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M032;
                                    pdVar.U = pf6.M0(2131750746, null);
                                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(pf6.M0(2131751555, null), new eh4(hi4Var, (byte) 2));
                                    hi4Var.showDialog(pdVar);
                                    TextView textView = (TextView) pdVar.c(-1);
                                    if (textView != null) {
                                        vub.X(textView, xtb.q7, null);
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
        arrayList4.add(xh4.d(pf6.M0(2131750729, null)));
        fg7 fg7Var = this.r;
        if (!fg7Var.c()) {
            String M04 = pf6.M0(2131750735, null);
            xh4 xh4Var4 = new xh4(0, false);
            xh4Var4.d = M04;
            arrayList4.add(xh4Var4);
            xh4 b7 = xh4.b(R.drawable.msg2_chats_add, pf6.M0(2131750672, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: lh4
                public final /* synthetic */ hi4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    hi4 hi4Var = this.b;
                    switch (b22) {
                        case 0:
                            hi4Var.q0();
                            break;
                        case 1:
                            hi4Var.A0(true);
                            break;
                        case 2:
                            hi4Var.e = true;
                            hi4Var.C0();
                            break;
                        case 3:
                            hi4Var.A0(false);
                            break;
                        case 4:
                            hi4Var.f = true;
                            hi4Var.C0();
                            break;
                        default:
                            fg7 fg7Var2 = hi4Var.r;
                            if (fg7Var2 != null && fg7Var2.c()) {
                                iq4.W0(hi4Var, fg7Var2.a, new hh4(hi4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hi4Var.getParentActivity());
                                String M032 = pf6.M0(2131750747, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M032;
                                pdVar.U = pf6.M0(2131750746, null);
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(pf6.M0(2131751555, null), new eh4(hi4Var, (byte) 2));
                                hi4Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.E;
            int i8 = zg7.s5;
            if ((i7 & 32) != 0) {
                arrayList4.add(xh4.c(32, pf6.M0(2131750693, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(xh4.c(64, pf6.M0(2131750674, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(xh4.c(128, pf6.M0(2131750761, null), "archived", false));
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
                    xh4 xh4Var5 = new xh4(1, false);
                    xh4Var5.g = false;
                    xh4Var5.h = longValue2;
                    arrayList4.add(xh4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    xh4 b9 = xh4.b(R.drawable.arrow_more, pf6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: lh4
                        public final /* synthetic */ hi4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            hi4 hi4Var = this.b;
                            switch (b22) {
                                case 0:
                                    hi4Var.q0();
                                    break;
                                case 1:
                                    hi4Var.A0(true);
                                    break;
                                case 2:
                                    hi4Var.e = true;
                                    hi4Var.C0();
                                    break;
                                case 3:
                                    hi4Var.A0(false);
                                    break;
                                case 4:
                                    hi4Var.f = true;
                                    hi4Var.C0();
                                    break;
                                default:
                                    fg7 fg7Var2 = hi4Var.r;
                                    if (fg7Var2 != null && fg7Var2.c()) {
                                        iq4.W0(hi4Var, fg7Var2.a, new hh4(hi4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hi4Var.getParentActivity());
                                        String M032 = pf6.M0(2131750747, null);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.S = M032;
                                        pdVar.U = pf6.M0(2131750746, null);
                                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                        alertDialog$Builder.j(pf6.M0(2131751555, null), new eh4(hi4Var, (byte) 2));
                                        hi4Var.showDialog(pdVar);
                                        TextView textView = (TextView) pdVar.c(-1);
                                        if (textView != null) {
                                            vub.X(textView, xtb.q7, null);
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
            arrayList4.add(xh4.d(pf6.M0(2131750734, null)));
        }
        if (getMessagesController().m4 || !getUserConfig().p()) {
            arrayList4.add(new xh4(9, false));
            arrayList4.add(new xh4(10, false));
            arrayList4.add(xh4.d(pf6.M0(2131750573, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = pf6.M0(2131750660, null);
            xh4 xh4Var6 = new xh4(0, false);
            xh4Var6.d = M05;
            xh4Var6.f = true;
            arrayList4.add(xh4Var6);
            arrayList4.add(xh4.b(R.drawable.msg2_link2, pf6.M0(2131750659, null), false));
            arrayList4.add(xh4.d(pf6.M0(2131750700, null)));
        } else {
            String M06 = pf6.M0(2131750702, null);
            xh4 xh4Var7 = new xh4(0, false);
            xh4Var7.d = M06;
            xh4Var7.f = true;
            arrayList4.add(xh4Var7);
            arrayList4.add(new xh4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                xh4 xh4Var8 = new xh4(7, false);
                xh4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(xh4Var8);
            }
            arrayList4.add(xh4.d(fg7Var.c() ? pf6.M0(2131750700, null) : pf6.M0(2131750701, null)));
        }
        if (!this.s) {
            xh4 b10 = xh4.b(0, pf6.M0(2131750747, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: lh4
                public final /* synthetic */ hi4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    hi4 hi4Var = this.b;
                    switch (b22) {
                        case 0:
                            hi4Var.q0();
                            break;
                        case 1:
                            hi4Var.A0(true);
                            break;
                        case 2:
                            hi4Var.e = true;
                            hi4Var.C0();
                            break;
                        case 3:
                            hi4Var.A0(false);
                            break;
                        case 4:
                            hi4Var.f = true;
                            hi4Var.C0();
                            break;
                        default:
                            fg7 fg7Var2 = hi4Var.r;
                            if (fg7Var2 != null && fg7Var2.c()) {
                                iq4.W0(hi4Var, fg7Var2.a, new hh4(hi4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hi4Var.getParentActivity());
                                String M032 = pf6.M0(2131750747, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M032;
                                pdVar.U = pf6.M0(2131750746, null);
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(pf6.M0(2131751555, null), new eh4(hi4Var, (byte) 2));
                                hi4Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(xh4.d(null));
        }
        ei4 ei4Var = this.b;
        if (ei4Var != null) {
            ei4Var.E(arrayList3, arrayList4);
        }
    }

    public final void D0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int w0 = xtb.w0(null, xtb.y6, false);
                int w02 = xtb.w0(null, xtb.Zl, false);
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
                        ru ruVar = this.a;
                        hiddenChildCount = i == 1 ? ruVar.getHiddenChildCount() : i == 2 ? ruVar.getCachedChildCount() : ruVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            ru ruVar2 = this.a;
                            X = i == 1 ? ruVar2.X(i2) : i == 2 ? ruVar2.Q(i2) : ruVar2.P(i2);
                        }
                        if (X instanceof vgc) {
                            vgc vgcVar = (vgc) X;
                            vgcVar.b0 = true;
                            vgcVar.R = w0;
                            vgcVar.S = w02;
                            if (i != 0) {
                                ((vgc) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.li));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return k0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.s;
        bra braVar = this.simpleActionBar;
        fg7 fg7Var = this.r;
        byte b2 = 0;
        if (z) {
            braVar.setTitle(pf6.M0(2131750685, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = braVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(t87.B5(sx3.m(fg7Var.b, titleFontMetricsInt, false, null, 0), fg7Var.c, titleFontMetricsInt, false));
            bra braVar2 = this.simpleActionBar;
            if (braVar2 != null) {
                if (braVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 16));
        this.c = this.simpleActionBar.B(1, pf6.M0(this.s ? 2131751710 : 2131745661, null), null, null);
        w91 w91Var = new w91((byte) 2, context, this);
        this.fragmentView = w91Var;
        ru ruVar = new ru((byte) 17, context, (Object) this);
        this.a = ruVar;
        ruVar.y1();
        this.a.setLayoutManager(new v86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        w91Var.addView(this.a, tye.c(-1.0f, -1));
        ru ruVar2 = this.a;
        ei4 ei4Var = new ei4(this, context);
        this.b = ei4Var;
        ruVar2.setAdapter(ei4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new eh4(this, b));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.a.setItemAnimator(yd3Var);
        this.a.setOnScrollListener(new gq2(this, (byte) 11));
        l0(false);
        if (!this.O && fg7Var != null && fg7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = fg7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new jh4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 4);
        arrayList.add(new xub(this.a, 16, new Class[]{gj5.class, qqb.class, vgc.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        arrayList.add(new xub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.p7));
        arrayList.add(new xub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.q6));
        arrayList.add(new xub(this.a, 262144, new Class[]{qqb.class}, new String[]{"ImageView"}, (Drawable[]) null, (wub) null, xtb.N6));
        arrayList.add(new xub(this.a, 0, new Class[]{vgc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, xtb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        if (!this.c.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z2 = this.s;
            pd pdVar = alertDialog$Builder.a;
            if (z2) {
                pdVar.S = pf6.M0(2131750740, null);
                pdVar.U = pf6.M0(2131750742, null);
                alertDialog$Builder.j(pf6.M0(2131750741, null), new eh4(this, b));
            } else {
                pdVar.S = pf6.M0(2131750739, null);
                pdVar.U = pf6.M0(2131750743, null);
                alertDialog$Builder.j(pf6.M0(2131754201, null), new eh4(this, (byte) 3));
            }
            alertDialog$Builder.g(pf6.M0(2131747294, null), new eh4(this, (byte) 4));
            showDialog(pdVar);
        }
        return false;
    }

    public final void l0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.E & zg7.t5) == 0 && this.G.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                fg7 fg7Var = this.r;
                if (fg7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (fg7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (fg7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(fg7Var.h);
                    Collections.sort(this.G);
                    if (!fg7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(fg7Var.i);
                    Collections.sort(this.H);
                    if (!fg7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (fg7Var.n == (!this.y) && TextUtils.equals(fg7Var.b, this.x) && fg7Var.g == this.E) {
                    z2 = this.h;
                }
                z3 = z2;
            }
        }
        this.c.a(z3, z);
    }

    public final void m0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = zg7.t5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = pf6.M0(2131750687, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = pf6.M0(2131750688, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = pf6.M0(2131750748, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = pf6.M0(2131750675, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = pf6.M0(2131750731, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = pf6.M0(2131750758, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = pf6.M0(2131750757, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                vh4 vh4Var = this.J;
                if (vh4Var != null) {
                    vh4Var.e(om.cloneSpans(str, -1, vh4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                pd9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    public final void o0() {
        zg7 messagesController = getMessagesController();
        fg7 fg7Var = this.r;
        messagesController.x5(fg7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < fg7Var.h.size(); i++) {
            long longValue = ((Long) fg7Var.h.get(i)).longValue();
            if (longValue < 0 && j0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().l4.l1 : getMessagesController().l4.k1).f()) {
            showDialog(new j86(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            dh4 dh4Var = new dh4(fg7Var, null);
            dh4Var.y = new hh4(this, (byte) 3);
            dh4Var.x = new hh4(this, (byte) 4);
            presentFragment(dh4Var);
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = fg7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new jh4(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nv3 nv3Var;
        ci4 ci4Var = this.L;
        if (ci4Var == null || (nv3Var = ci4Var.b) == null || !nv3Var.e) {
            return k0(z);
        }
        if (!z) {
            return false;
        }
        nv3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        C0();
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
        ci4 ci4Var;
        View view = this.fragmentView;
        if (view == null || (ci4Var = this.L) == null || !ci4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        C0();
        u84 u84Var = this.U;
        if (u84Var != null) {
            u84Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        nv3 nv3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            D0();
            try {
                ci4 ci4Var = this.L;
                if (ci4Var != null && (nv3Var = ci4Var.b) != null && nv3Var.getEditText() != null && (themedColor = getThemedColor(xtb.Fi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    public final void p0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        fg7 fg7Var = this.r;
        Spannable B5 = t87.B5(sx3.m(fg7Var.b, titleFontMetricsInt, false, null, 0), fg7Var.c, titleFontMetricsInt, false);
        bra braVar = this.simpleActionBar;
        braVar.getClass();
        j63 j63Var = j63.h;
        if (braVar.O()) {
            braVar.c.e(B5, true, 220L, j63Var);
        } else {
            braVar.setTitle(B5);
        }
    }

    public final void q0() {
        this.y = !this.y;
        wh4 wh4Var = this.K;
        if (wh4Var != null) {
            zi ziVar = wh4Var.r;
            String str = null;
            if (n0(this.x)) {
                str = pf6.M0(this.y ? 2131750692 : 2131750691, null);
            }
            ziVar.setText(str);
        }
        dm.r(this.currentAccount, this.y);
        l0(true);
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            if (braVar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
            }
        }
    }

    public final void r0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
                    fg7 fg7Var = this.r;
                    int i2 = fg7Var.g;
                    int i3 = zg7.s5;
                    fg7Var.g = i2 & (-513);
                }
                C0();
            }
        }
    }

    public final void s0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        C0();
    }

    public final void t0(int i, boolean z) {
        fg7 fg7Var;
        if (this.T || (fg7Var = this.r) == null || !fg7Var.c() || !fg7Var.e()) {
            return;
        }
        this.T = true;
        this.U = new u84((Object) this, z, i, (byte) 1);
        if (getLayoutContainer() != null) {
            this.U.run();
            this.U = null;
        }
    }

    public final void u0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                t0(size, false);
            }
        } else if (size > 0 && size > i) {
            t0(size, true);
        } else if (i > 0) {
            t0(i, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        fk5 fk5Var = this.S;
        if (fk5Var != null) {
            fk5Var.f(true);
            this.S = null;
        }
        y0(new ih4(this, (byte) 0), true);
    }

    public final void y0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        z0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new c24(this, runnable, (byte) 26));
    }
}
