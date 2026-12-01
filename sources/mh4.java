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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mh4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public ah4 J;
    public bh4 K;
    public hh4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public lj5 S;
    public boolean T;
    public a84 U;
    public int V;
    public int W;
    public int X;
    public eu a;
    public jh4 b;
    public nqa c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final lf7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public mh4(lf7 lf7Var, ArrayList arrayList) {
        super(null);
        lf7 lf7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = lf7Var;
        if (lf7Var == null) {
            lf7 lf7Var3 = new lf7();
            this.r = lf7Var3;
            lf7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().J0.get(this.r.a);
                lf7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    lf7Var2.a++;
                }
            }
            lf7Var2.b = "";
            lf7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(gl.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = zw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = a87.A5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        vl.r(this.currentAccount, z);
        lf7 lf7Var4 = this.r;
        this.E = lf7Var4.g;
        this.F = lf7Var4.m;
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
            if (!fg7.e1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = m00.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -gl.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - gl.M(8.0f));
                    spannableString.setSpan(new sg4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = m00.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = m00.e(context, R.drawable.msg_other_new_filled_text);
                    int w0 = ctb.w0(null, ctb.Ki, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(w0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(ctb.w0(null, ctb.Ji, false), mode));
                    co2 co2Var = new co2(e2, e3);
                    co2Var.setBounds(0, 0, co2Var.getIntrinsicWidth(), co2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(co2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean i0(TLRPC.Chat chat) {
        if (ae2.y(3, chat)) {
            return true;
        }
        return ae2.t0(chat) && !chat.join_request;
    }

    public static boolean m0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            gm[] gmVarArr = (gm[]) spanned.getSpans(0, spanned.length(), gm.class);
            if (gmVarArr != null && gmVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void u0(lf7 lf7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (lf7Var.g != i || z4) {
            lf7Var.e = -1;
            if (z5) {
                lf7Var.d = -1;
            }
        }
        lf7Var.g = i;
        lf7Var.b = str;
        lf7Var.c = arrayList;
        lf7Var.m = i2;
        lf7Var.i = arrayList3;
        lf7Var.h = arrayList2;
        lf7Var.n = z;
        byte b = 5;
        if (z2) {
            fg7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.o4;
            ArrayList arrayList4 = messagesController.G0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = nr7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((lf7) messagesController.G0.get(i4)).f);
                }
                lf7Var.f = i3 - 1;
                boolean d = ((lf7) messagesController.G0.get(0)).d();
                ArrayList arrayList5 = messagesController.G0;
                if (d) {
                    arrayList5.add(1, lf7Var);
                } else {
                    arrayList5.add(0, lf7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((lf7) messagesController.G0.get(i6)).f);
                }
                lf7Var.f = i5 + 1;
                messagesController.G0.add(lf7Var);
            }
            messagesController.J0.put(lf7Var.a, lf7Var);
            int i7 = lf7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.K4();
            }
            if (hashSet.contains(0)) {
                messagesController.h5(null);
            }
            if (messagesController.G0.size() == 1 && vja.m(messagesController.currentAccount) != 5) {
                vja.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", vja.n1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().F3(lf7Var);
        }
        vi7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.c(new zu6(messagesStorage, lf7Var, z3, b));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = of4.g(((lf7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void w0(TLRPC.TL_error tL_error, e eVar, p31 p31Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new p76(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            nsb.y(null, 2131750605, p31Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            nsb.y(null, 2131750604, p31Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new p76(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new p76(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new p76(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            nsb.y(null, 2131747932, p31Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new p76(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            nsb.y(null, 2131743526, p31Var, null);
        } else {
            new p76(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void y0(final lf7 lf7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        hd hdVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            hd hdVar2 = new hd(3, null, eVar.getParentActivity());
            hdVar2.j0 = false;
            hdVar2.show();
            hdVar = hdVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = lf7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = fg7.s5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = lf7Var.a;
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
        fg7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!bh3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new kg4(longSparseIntArray, (byte) 0));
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
                hd hdVar3 = hdVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !bh3.B(longValue)) {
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
                            if (ae2.T(M0)) {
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
                hdVar = hdVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final hd hdVar4 = hdVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() { // from class: lg4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final hd hdVar5 = hdVar4;
                final lf7 lf7Var2 = lf7Var;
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
                gl.d3(new Runnable() { // from class: pg4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            hd hdVar6 = hdVar5;
                            if (hdVar6 != null) {
                                try {
                                    hdVar6.dismiss();
                                } catch (Exception e) {
                                    ae4.g(e, true);
                                }
                            }
                            mh4.u0(lf7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        u0(lf7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public final void A0(ch4 ch4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = ve6.M0(2131750664, null);
            if (obj instanceof String) {
                hdVar.U = ve6.a0(null, null, 2131750665, charSequence);
            } else if (obj instanceof TLRPC.User) {
                hdVar.U = ve6.a0(null, null, 2131750663, charSequence);
            } else {
                hdVar.U = ve6.a0(null, null, 2131750666, charSequence);
            }
        } else {
            hdVar.S = ve6.M0(2131750669, null);
            if (obj instanceof String) {
                hdVar.U = ve6.a0(null, null, 2131750670, charSequence);
            } else if (obj instanceof TLRPC.User) {
                hdVar.U = ve6.a0(null, null, 2131750668, charSequence);
            } else {
                hdVar.U = ve6.a0(null, null, 2131750671, charSequence);
            }
        }
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.j(ve6.M0(2131744504, null), new ah((Object) this, (Object) ch4Var, z, (byte) 8));
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, null);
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
        String M0 = ve6.M0(2131750690, null);
        String M02 = m0(this.x) ? ve6.M0(this.y ? 2131750692 : 2131750691, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: qg4
            public final /* synthetic */ mh4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                mh4 mh4Var = this.b;
                switch (b2) {
                    case 0:
                        mh4Var.p0();
                        break;
                    case 1:
                        mh4Var.z0(true);
                        break;
                    case 2:
                        mh4Var.e = true;
                        mh4Var.B0();
                        break;
                    case 3:
                        mh4Var.z0(false);
                        break;
                    case 4:
                        mh4Var.f = true;
                        mh4Var.B0();
                        break;
                    default:
                        lf7 lf7Var = mh4Var.r;
                        if (lf7Var != null && lf7Var.c()) {
                            pp4.W0(mh4Var, lf7Var.a, new mg4(mh4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                            String M03 = ve6.M0(2131750747, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M03;
                            hdVar.U = ve6.M0(2131750746, null);
                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                            alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                            mh4Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                aub.X(textView, ctb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        ch4 ch4Var = new ch4(11, false);
        ch4Var.d = M0;
        ch4Var.e = M02;
        ch4Var.c = onClickListener;
        arrayList4.add(ch4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new ch4(2, false));
        arrayList4.add(ch4.d(null));
        String M03 = ve6.M0(2131750730, null);
        ch4 ch4Var2 = new ch4(0, false);
        ch4Var2.d = M03;
        arrayList4.add(ch4Var2);
        ch4 b3 = ch4.b(R.drawable.msg2_chats_add, ve6.M0(2131750770, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: qg4
            public final /* synthetic */ mh4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                mh4 mh4Var = this.b;
                switch (b22) {
                    case 0:
                        mh4Var.p0();
                        break;
                    case 1:
                        mh4Var.z0(true);
                        break;
                    case 2:
                        mh4Var.e = true;
                        mh4Var.B0();
                        break;
                    case 3:
                        mh4Var.z0(false);
                        break;
                    case 4:
                        mh4Var.f = true;
                        mh4Var.B0();
                        break;
                    default:
                        lf7 lf7Var = mh4Var.r;
                        if (lf7Var != null && lf7Var.c()) {
                            pp4.W0(mh4Var, lf7Var.a, new mg4(mh4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                            String M032 = ve6.M0(2131750747, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M032;
                            hdVar.U = ve6.M0(2131750746, null);
                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                            alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                            mh4Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                aub.X(textView, ctb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.E;
        int i3 = fg7.s5;
        if ((i2 & 1) != 0) {
            arrayList4.add(ch4.c(1, ve6.M0(2131750748, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(ch4.c(2, ve6.M0(2131750675, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.E & 4) != 0) {
            arrayList4.add(ch4.c(4, ve6.M0(2131750731, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(ch4.c(8, ve6.M0(2131750757, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(ch4.c(16, ve6.M0(2131750758, null), "bots", true));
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
                ch4 ch4Var3 = new ch4(1, false);
                ch4Var3.g = true;
                ch4Var3.h = longValue;
                arrayList4.add(ch4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                ch4 b6 = ch4.b(R.drawable.arrow_more, ve6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: qg4
                    public final /* synthetic */ mh4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        mh4 mh4Var = this.b;
                        switch (b22) {
                            case 0:
                                mh4Var.p0();
                                break;
                            case 1:
                                mh4Var.z0(true);
                                break;
                            case 2:
                                mh4Var.e = true;
                                mh4Var.B0();
                                break;
                            case 3:
                                mh4Var.z0(false);
                                break;
                            case 4:
                                mh4Var.f = true;
                                mh4Var.B0();
                                break;
                            default:
                                lf7 lf7Var = mh4Var.r;
                                if (lf7Var != null && lf7Var.c()) {
                                    pp4.W0(mh4Var, lf7Var.a, new mg4(mh4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                                    String M032 = ve6.M0(2131750747, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M032;
                                    hdVar.U = ve6.M0(2131750746, null);
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                                    mh4Var.showDialog(hdVar);
                                    TextView textView = (TextView) hdVar.c(-1);
                                    if (textView != null) {
                                        aub.X(textView, ctb.q7, null);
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
        arrayList4.add(ch4.d(ve6.M0(2131750729, null)));
        lf7 lf7Var = this.r;
        if (!lf7Var.c()) {
            String M04 = ve6.M0(2131750735, null);
            ch4 ch4Var4 = new ch4(0, false);
            ch4Var4.d = M04;
            arrayList4.add(ch4Var4);
            ch4 b7 = ch4.b(R.drawable.msg2_chats_add, ve6.M0(2131750672, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: qg4
                public final /* synthetic */ mh4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    mh4 mh4Var = this.b;
                    switch (b22) {
                        case 0:
                            mh4Var.p0();
                            break;
                        case 1:
                            mh4Var.z0(true);
                            break;
                        case 2:
                            mh4Var.e = true;
                            mh4Var.B0();
                            break;
                        case 3:
                            mh4Var.z0(false);
                            break;
                        case 4:
                            mh4Var.f = true;
                            mh4Var.B0();
                            break;
                        default:
                            lf7 lf7Var2 = mh4Var.r;
                            if (lf7Var2 != null && lf7Var2.c()) {
                                pp4.W0(mh4Var, lf7Var2.a, new mg4(mh4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                                String M032 = ve6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M032;
                                hdVar.U = ve6.M0(2131750746, null);
                                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                                mh4Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    aub.X(textView, ctb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.E;
            int i8 = fg7.s5;
            if ((i7 & 32) != 0) {
                arrayList4.add(ch4.c(32, ve6.M0(2131750693, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(ch4.c(64, ve6.M0(2131750674, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(ch4.c(128, ve6.M0(2131750761, null), "archived", false));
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
                    ch4 ch4Var5 = new ch4(1, false);
                    ch4Var5.g = false;
                    ch4Var5.h = longValue2;
                    arrayList4.add(ch4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    ch4 b9 = ch4.b(R.drawable.arrow_more, ve6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: qg4
                        public final /* synthetic */ mh4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            mh4 mh4Var = this.b;
                            switch (b22) {
                                case 0:
                                    mh4Var.p0();
                                    break;
                                case 1:
                                    mh4Var.z0(true);
                                    break;
                                case 2:
                                    mh4Var.e = true;
                                    mh4Var.B0();
                                    break;
                                case 3:
                                    mh4Var.z0(false);
                                    break;
                                case 4:
                                    mh4Var.f = true;
                                    mh4Var.B0();
                                    break;
                                default:
                                    lf7 lf7Var2 = mh4Var.r;
                                    if (lf7Var2 != null && lf7Var2.c()) {
                                        pp4.W0(mh4Var, lf7Var2.a, new mg4(mh4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                                        String M032 = ve6.M0(2131750747, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M032;
                                        hdVar.U = ve6.M0(2131750746, null);
                                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                        alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                                        mh4Var.showDialog(hdVar);
                                        TextView textView = (TextView) hdVar.c(-1);
                                        if (textView != null) {
                                            aub.X(textView, ctb.q7, null);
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
            arrayList4.add(ch4.d(ve6.M0(2131750734, null)));
        }
        if (getMessagesController().m4 || !getUserConfig().p()) {
            arrayList4.add(new ch4(9, false));
            arrayList4.add(new ch4(10, false));
            arrayList4.add(ch4.d(ve6.M0(2131750573, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = ve6.M0(2131750660, null);
            ch4 ch4Var6 = new ch4(0, false);
            ch4Var6.d = M05;
            ch4Var6.f = true;
            arrayList4.add(ch4Var6);
            arrayList4.add(ch4.b(R.drawable.msg2_link2, ve6.M0(2131750659, null), false));
            arrayList4.add(ch4.d(ve6.M0(2131750700, null)));
        } else {
            String M06 = ve6.M0(2131750702, null);
            ch4 ch4Var7 = new ch4(0, false);
            ch4Var7.d = M06;
            ch4Var7.f = true;
            arrayList4.add(ch4Var7);
            arrayList4.add(new ch4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                ch4 ch4Var8 = new ch4(7, false);
                ch4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(ch4Var8);
            }
            arrayList4.add(ch4.d(lf7Var.c() ? ve6.M0(2131750700, null) : ve6.M0(2131750701, null)));
        }
        if (!this.s) {
            ch4 b10 = ch4.b(0, ve6.M0(2131750747, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: qg4
                public final /* synthetic */ mh4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    mh4 mh4Var = this.b;
                    switch (b22) {
                        case 0:
                            mh4Var.p0();
                            break;
                        case 1:
                            mh4Var.z0(true);
                            break;
                        case 2:
                            mh4Var.e = true;
                            mh4Var.B0();
                            break;
                        case 3:
                            mh4Var.z0(false);
                            break;
                        case 4:
                            mh4Var.f = true;
                            mh4Var.B0();
                            break;
                        default:
                            lf7 lf7Var2 = mh4Var.r;
                            if (lf7Var2 != null && lf7Var2.c()) {
                                pp4.W0(mh4Var, lf7Var2.a, new mg4(mh4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                                String M032 = ve6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M032;
                                hdVar.U = ve6.M0(2131750746, null);
                                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                                mh4Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    aub.X(textView, ctb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(ch4.d(null));
        }
        jh4 jh4Var = this.b;
        if (jh4Var != null) {
            jh4Var.E(arrayList3, arrayList4);
        }
    }

    public final void C0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int w0 = ctb.w0(null, ctb.y6, false);
                int w02 = ctb.w0(null, ctb.Zl, false);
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
                        eu euVar = this.a;
                        hiddenChildCount = i == 1 ? euVar.getHiddenChildCount() : i == 2 ? euVar.getCachedChildCount() : euVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            eu euVar2 = this.a;
                            X = i == 1 ? euVar2.X(i2) : i == 2 ? euVar2.Q(i2) : euVar2.P(i2);
                        }
                        if (X instanceof yfc) {
                            yfc yfcVar = (yfc) X;
                            yfcVar.b0 = true;
                            yfcVar.R = w0;
                            yfcVar.S = w02;
                            if (i != 0) {
                                ((yfc) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.li));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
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
        kqa kqaVar = this.simpleActionBar;
        lf7 lf7Var = this.r;
        byte b2 = 0;
        if (z) {
            kqaVar.setTitle(ve6.M0(2131750685, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = kqaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(a87.A5(zw3.m(lf7Var.b, titleFontMetricsInt, false, null, 0), lf7Var.c, titleFontMetricsInt, false));
            kqa kqaVar2 = this.simpleActionBar;
            if (kqaVar2 != null) {
                if (kqaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 16));
        this.c = this.simpleActionBar.C(1, ve6.M0(this.s ? 2131751710 : 2131745666, null), null, null);
        k91 k91Var = new k91((byte) 2, context, this);
        this.fragmentView = k91Var;
        eu euVar = new eu((byte) 17, context, (Object) this);
        this.a = euVar;
        euVar.x1();
        this.a.setLayoutManager(new b86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        k91Var.addView(this.a, uxe.c(-1.0f, -1));
        eu euVar2 = this.a;
        jh4 jh4Var = new jh4(this, context);
        this.b = jh4Var;
        euVar2.setAdapter(jh4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new jg4(this, b));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.a.setItemAnimator(fd3Var);
        this.a.setOnScrollListener(new tp2(this, (byte) 11));
        k0(false);
        if (!this.O && lf7Var != null && lf7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = lf7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new og4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 4);
        arrayList.add(new cub(this.a, 16, new Class[]{mi5.class, vpb.class, yfc.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.p7));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.q6));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"ImageView"}, (Drawable[]) null, (bub) null, ctb.N6));
        arrayList.add(new cub(this.a, 0, new Class[]{yfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, ctb.n6));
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
            hd hdVar = alertDialog$Builder.a;
            if (z2) {
                hdVar.S = ve6.M0(2131750740, null);
                hdVar.U = ve6.M0(2131750742, null);
                alertDialog$Builder.j(ve6.M0(2131750741, null), new jg4(this, b));
            } else {
                hdVar.S = ve6.M0(2131750739, null);
                hdVar.U = ve6.M0(2131750743, null);
                alertDialog$Builder.j(ve6.M0(2131754201, null), new jg4(this, (byte) 3));
            }
            alertDialog$Builder.g(ve6.M0(2131747299, null), new jg4(this, (byte) 4));
            showDialog(hdVar);
        }
        return false;
    }

    public final void k0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.E & fg7.t5) == 0 && this.G.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                lf7 lf7Var = this.r;
                if (lf7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (lf7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (lf7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(lf7Var.h);
                    Collections.sort(this.G);
                    if (!lf7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(lf7Var.i);
                    Collections.sort(this.H);
                    if (!lf7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (lf7Var.n == (!this.y) && TextUtils.equals(lf7Var.b, this.x) && lf7Var.g == this.E) {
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
                int i2 = fg7.t5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = ve6.M0(2131750687, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = ve6.M0(2131750688, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = ve6.M0(2131750748, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = ve6.M0(2131750675, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = ve6.M0(2131750731, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = ve6.M0(2131750758, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = ve6.M0(2131750757, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                ah4 ah4Var = this.J;
                if (ah4Var != null) {
                    ah4Var.e(gm.cloneSpans(str, -1, ah4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                yc9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    public final void n0() {
        fg7 messagesController = getMessagesController();
        lf7 lf7Var = this.r;
        messagesController.y5(lf7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < lf7Var.h.size(); i++) {
            long longValue = ((Long) lf7Var.h.get(i)).longValue();
            if (longValue < 0 && i0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().l4.l1 : getMessagesController().l4.k1).f()) {
            showDialog(new p76(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            ig4 ig4Var = new ig4(lf7Var, null);
            ig4Var.y = new mg4(this, (byte) 3);
            ig4Var.x = new mg4(this, (byte) 4);
            presentFragment(ig4Var);
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = lf7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new og4(this, (byte) 1));
    }

    public final void o0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        lf7 lf7Var = this.r;
        Spannable A5 = a87.A5(zw3.m(lf7Var.b, titleFontMetricsInt, false, null, 0), lf7Var.c, titleFontMetricsInt, false);
        kqa kqaVar = this.simpleActionBar;
        kqaVar.getClass();
        q53 q53Var = q53.h;
        if (kqaVar.O()) {
            kqaVar.c.e(A5, true, 220L, q53Var);
        } else {
            kqaVar.setTitle(A5);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        uu3 uu3Var;
        hh4 hh4Var = this.L;
        if (hh4Var == null || (uu3Var = hh4Var.b) == null || !uu3Var.e) {
            return j0(z);
        }
        if (!z) {
            return false;
        }
        uu3Var.m(true);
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
        hh4 hh4Var;
        View view = this.fragmentView;
        if (view == null || (hh4Var = this.L) == null || !hh4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        B0();
        a84 a84Var = this.U;
        if (a84Var != null) {
            a84Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        uu3 uu3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            C0();
            try {
                hh4 hh4Var = this.L;
                if (hh4Var != null && (uu3Var = hh4Var.b) != null && uu3Var.getEditText() != null && (themedColor = getThemedColor(ctb.Fi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    public final void p0() {
        this.y = !this.y;
        bh4 bh4Var = this.K;
        if (bh4Var != null) {
            ri riVar = bh4Var.r;
            String str = null;
            if (m0(this.x)) {
                str = ve6.M0(this.y ? 2131750692 : 2131750691, null);
            }
            riVar.setText(str);
        }
        vl.r(this.currentAccount, this.y);
        k0(true);
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            if (kqaVar.getTitleTextView() != null) {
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
                    lf7 lf7Var = this.r;
                    int i2 = lf7Var.g;
                    int i3 = fg7.s5;
                    lf7Var.g = i2 & (-513);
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
        lf7 lf7Var;
        if (this.T || (lf7Var = this.r) == null || !lf7Var.c() || !lf7Var.e()) {
            return;
        }
        this.T = true;
        this.U = new a84((Object) this, z, i, (byte) 1);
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
        lj5 lj5Var = this.S;
        if (lj5Var != null) {
            lj5Var.f(true);
            this.S = null;
        }
        x0(new ng4(this, (byte) 0), true);
    }

    public final void x0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        y0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new i14(this, runnable, (byte) 26));
    }

    public final void z0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, z ? this.G : this.H, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new f51((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }
}
