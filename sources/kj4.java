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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kj4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public zi4 J;
    public aj4 K;
    public fj4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public sm5 S;
    public boolean T;
    public p94 U;
    public int V;
    public int W;
    public int X;
    public cv a;
    public hj4 b;
    public bva c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final ni7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public kj4(ni7 ni7Var, ArrayList arrayList) {
        super(null);
        ni7 ni7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = ni7Var;
        if (ni7Var == null) {
            ni7 ni7Var3 = new ni7();
            this.r = ni7Var3;
            ni7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().L0.get(this.r.a);
                ni7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    ni7Var2.a++;
                }
            }
            ni7Var2.b = "";
            ni7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(bm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = oy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = xa7.E5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        qm.r(this.currentAccount, z);
        ni7 ni7Var4 = this.r;
        this.E = ni7Var4.g;
        this.F = ni7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static void A0(final ni7 ni7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        de deVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            de deVar2 = new de(3, null, eVar.getParentActivity());
            deVar2.j0 = false;
            deVar2.show();
            deVar = deVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = ni7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = ij7.w5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = ni7Var.a;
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
        ij7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!ri3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new ji4(longSparseIntArray, (byte) 0));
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
                de deVar3 = deVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !ri3.B(longValue)) {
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
                            if (bf2.T(M0)) {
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
                deVar = deVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final de deVar4 = deVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() { // from class: ki4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final de deVar5 = deVar4;
                final ni7 ni7Var2 = ni7Var;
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
                bm.f3(new Runnable() { // from class: oi4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            de deVar6 = deVar5;
                            if (deVar6 != null) {
                                try {
                                    deVar6.dismiss();
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                            }
                            kj4.w0(ni7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        w0(ni7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence F0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!ij7.e1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = o40.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -bm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - bm.M(8.0f));
                    spannableString.setSpan(new si4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = o40.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = o40.e(context, R.drawable.msg_other_new_filled_text);
                    int v0 = vxb.v0(null, vxb.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.Bi, false), mode));
                    lp2 lp2Var = new lp2(e2, e3);
                    lp2Var.setBounds(0, 0, lp2Var.getIntrinsicWidth(), lp2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(lp2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean k0(TLRPC.Chat chat) {
        if (bf2.y(3, chat)) {
            return true;
        }
        return bf2.t0(chat) && !chat.join_request;
    }

    public static boolean o0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            bn[] bnVarArr = (bn[]) spanned.getSpans(0, spanned.length(), bn.class);
            if (bnVarArr != null && bnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void w0(ni7 ni7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (ni7Var.g != i || z4) {
            ni7Var.e = -1;
            if (z5) {
                ni7Var.d = -1;
            }
        }
        ni7Var.g = i;
        ni7Var.b = str;
        ni7Var.c = arrayList;
        ni7Var.m = i2;
        ni7Var.i = arrayList3;
        ni7Var.h = arrayList2;
        ni7Var.n = z;
        byte b = 5;
        if (z2) {
            ij7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.q4;
            ArrayList arrayList4 = messagesController.I0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = ov7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((ni7) messagesController.I0.get(i4)).f);
                }
                ni7Var.f = i3 - 1;
                boolean d = ((ni7) messagesController.I0.get(0)).d();
                ArrayList arrayList5 = messagesController.I0;
                if (d) {
                    arrayList5.add(1, ni7Var);
                } else {
                    arrayList5.add(0, ni7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((ni7) messagesController.I0.get(i6)).f);
                }
                ni7Var.f = i5 + 1;
                messagesController.I0.add(ni7Var);
            }
            messagesController.L0.put(ni7Var.a, ni7Var);
            int i7 = ni7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.L4();
            }
            if (hashSet.contains(0)) {
                messagesController.i5(null);
            }
            if (messagesController.I0.size() == 1 && doa.m(messagesController.currentAccount) != 5) {
                doa.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", doa.n1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().G3(ni7Var);
        }
        wl7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new ey6(messagesStorage, ni7Var, z3, b));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = go4.g(((ni7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void y0(TLRPC.TL_error tL_error, e eVar, m41 m41Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new za6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            c4c.x(null, 2131750607, m41Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            c4c.x(null, 2131750606, m41Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new za6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new za6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new za6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            c4c.x(null, 2131747855, m41Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new za6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            c4c.x(null, 2131743437, m41Var, null);
        } else {
            new za6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public final void B0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, z ? this.G : this.H, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new c61((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void C0(bj4 bj4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = fi6.M0(2131750666, null);
            if (obj instanceof String) {
                deVar.U = fi6.a0(null, null, 2131750667, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = fi6.a0(null, null, 2131750665, charSequence);
            } else {
                deVar.U = fi6.a0(null, null, 2131750668, charSequence);
            }
        } else {
            deVar.S = fi6.M0(2131750671, null);
            if (obj instanceof String) {
                deVar.U = fi6.a0(null, null, 2131750672, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = fi6.a0(null, null, 2131750670, charSequence);
            } else {
                deVar.U = fi6.a0(null, null, 2131750673, charSequence);
            }
        }
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.j(fi6.M0(2131744415, null), new vh((Object) this, (Object) bj4Var, z, (byte) 8));
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, null);
        }
    }

    public final void D0() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.P;
        arrayList3.clear();
        ArrayList arrayList4 = this.Q;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M0 = fi6.M0(2131750692, null);
        String M02 = o0(this.x) ? fi6.M0(this.y ? 2131750694 : 2131750693, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: qi4
            public final /* synthetic */ kj4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                kj4 kj4Var = this.b;
                switch (b2) {
                    case 0:
                        kj4Var.r0();
                        break;
                    case 1:
                        kj4Var.B0(true);
                        break;
                    case 2:
                        kj4Var.e = true;
                        kj4Var.D0();
                        break;
                    case 3:
                        kj4Var.B0(false);
                        break;
                    case 4:
                        kj4Var.f = true;
                        kj4Var.D0();
                        break;
                    default:
                        ni7 ni7Var = kj4Var.r;
                        if (ni7Var != null && ni7Var.c()) {
                            kr4.W0(kj4Var, ni7Var.a, new li4(kj4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                            String M03 = fi6.M0(2131750749, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M03;
                            deVar.U = fi6.M0(2131750748, null);
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            alertDialog$Builder.j(fi6.M0(2131751557, null), new ii4(kj4Var, (byte) 2));
                            kj4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        bj4 bj4Var = new bj4(11, false);
        bj4Var.d = M0;
        bj4Var.e = M02;
        bj4Var.c = onClickListener;
        arrayList4.add(bj4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new bj4(2, false));
        arrayList4.add(bj4.d(null));
        String M03 = fi6.M0(2131750732, null);
        bj4 bj4Var2 = new bj4(0, false);
        bj4Var2.d = M03;
        arrayList4.add(bj4Var2);
        bj4 b3 = bj4.b(R.drawable.msg2_chats_add, fi6.M0(2131750772, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: qi4
            public final /* synthetic */ kj4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                kj4 kj4Var = this.b;
                switch (b22) {
                    case 0:
                        kj4Var.r0();
                        break;
                    case 1:
                        kj4Var.B0(true);
                        break;
                    case 2:
                        kj4Var.e = true;
                        kj4Var.D0();
                        break;
                    case 3:
                        kj4Var.B0(false);
                        break;
                    case 4:
                        kj4Var.f = true;
                        kj4Var.D0();
                        break;
                    default:
                        ni7 ni7Var = kj4Var.r;
                        if (ni7Var != null && ni7Var.c()) {
                            kr4.W0(kj4Var, ni7Var.a, new li4(kj4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                            String M032 = fi6.M0(2131750749, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M032;
                            deVar.U = fi6.M0(2131750748, null);
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            alertDialog$Builder.j(fi6.M0(2131751557, null), new ii4(kj4Var, (byte) 2));
                            kj4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.E;
        int i3 = ij7.w5;
        if ((i2 & 1) != 0) {
            arrayList4.add(bj4.c(1, fi6.M0(2131750750, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(bj4.c(2, fi6.M0(2131750677, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.E & 4) != 0) {
            arrayList4.add(bj4.c(4, fi6.M0(2131750733, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(bj4.c(8, fi6.M0(2131750759, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(bj4.c(16, fi6.M0(2131750760, null), "bots", true));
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
                bj4 bj4Var3 = new bj4(1, false);
                bj4Var3.g = true;
                bj4Var3.h = longValue;
                arrayList4.add(bj4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                bj4 b6 = bj4.b(R.drawable.arrow_more, fi6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: qi4
                    public final /* synthetic */ kj4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        kj4 kj4Var = this.b;
                        switch (b22) {
                            case 0:
                                kj4Var.r0();
                                break;
                            case 1:
                                kj4Var.B0(true);
                                break;
                            case 2:
                                kj4Var.e = true;
                                kj4Var.D0();
                                break;
                            case 3:
                                kj4Var.B0(false);
                                break;
                            case 4:
                                kj4Var.f = true;
                                kj4Var.D0();
                                break;
                            default:
                                ni7 ni7Var = kj4Var.r;
                                if (ni7Var != null && ni7Var.c()) {
                                    kr4.W0(kj4Var, ni7Var.a, new li4(kj4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                                    String M032 = fi6.M0(2131750749, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M032;
                                    deVar.U = fi6.M0(2131750748, null);
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(fi6.M0(2131751557, null), new ii4(kj4Var, (byte) 2));
                                    kj4Var.showDialog(deVar);
                                    TextView textView = (TextView) deVar.d(-1);
                                    if (textView != null) {
                                        xyb.X(textView, vxb.k7, null);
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
        arrayList4.add(bj4.d(fi6.M0(2131750731, null)));
        ni7 ni7Var = this.r;
        if (!ni7Var.c()) {
            String M04 = fi6.M0(2131750737, null);
            bj4 bj4Var4 = new bj4(0, false);
            bj4Var4.d = M04;
            arrayList4.add(bj4Var4);
            bj4 b7 = bj4.b(R.drawable.msg2_chats_add, fi6.M0(2131750674, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: qi4
                public final /* synthetic */ kj4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    kj4 kj4Var = this.b;
                    switch (b22) {
                        case 0:
                            kj4Var.r0();
                            break;
                        case 1:
                            kj4Var.B0(true);
                            break;
                        case 2:
                            kj4Var.e = true;
                            kj4Var.D0();
                            break;
                        case 3:
                            kj4Var.B0(false);
                            break;
                        case 4:
                            kj4Var.f = true;
                            kj4Var.D0();
                            break;
                        default:
                            ni7 ni7Var2 = kj4Var.r;
                            if (ni7Var2 != null && ni7Var2.c()) {
                                kr4.W0(kj4Var, ni7Var2.a, new li4(kj4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                                String M032 = fi6.M0(2131750749, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M032;
                                deVar.U = fi6.M0(2131750748, null);
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(fi6.M0(2131751557, null), new ii4(kj4Var, (byte) 2));
                                kj4Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    xyb.X(textView, vxb.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.E;
            int i8 = ij7.w5;
            if ((i7 & 32) != 0) {
                arrayList4.add(bj4.c(32, fi6.M0(2131750695, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(bj4.c(64, fi6.M0(2131750676, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(bj4.c(128, fi6.M0(2131750763, null), "archived", false));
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
                    bj4 bj4Var5 = new bj4(1, false);
                    bj4Var5.g = false;
                    bj4Var5.h = longValue2;
                    arrayList4.add(bj4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    bj4 b9 = bj4.b(R.drawable.arrow_more, fi6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: qi4
                        public final /* synthetic */ kj4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            kj4 kj4Var = this.b;
                            switch (b22) {
                                case 0:
                                    kj4Var.r0();
                                    break;
                                case 1:
                                    kj4Var.B0(true);
                                    break;
                                case 2:
                                    kj4Var.e = true;
                                    kj4Var.D0();
                                    break;
                                case 3:
                                    kj4Var.B0(false);
                                    break;
                                case 4:
                                    kj4Var.f = true;
                                    kj4Var.D0();
                                    break;
                                default:
                                    ni7 ni7Var2 = kj4Var.r;
                                    if (ni7Var2 != null && ni7Var2.c()) {
                                        kr4.W0(kj4Var, ni7Var2.a, new li4(kj4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                                        String M032 = fi6.M0(2131750749, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M032;
                                        deVar.U = fi6.M0(2131750748, null);
                                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                        alertDialog$Builder.j(fi6.M0(2131751557, null), new ii4(kj4Var, (byte) 2));
                                        kj4Var.showDialog(deVar);
                                        TextView textView = (TextView) deVar.d(-1);
                                        if (textView != null) {
                                            xyb.X(textView, vxb.k7, null);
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
            arrayList4.add(bj4.d(fi6.M0(2131750736, null)));
        }
        if (getMessagesController().o4 || !getUserConfig().p()) {
            arrayList4.add(new bj4(9, false));
            arrayList4.add(new bj4(10, false));
            arrayList4.add(bj4.d(fi6.M0(2131750575, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = fi6.M0(2131750662, null);
            bj4 bj4Var6 = new bj4(0, false);
            bj4Var6.d = M05;
            bj4Var6.f = true;
            arrayList4.add(bj4Var6);
            arrayList4.add(bj4.b(R.drawable.msg2_link2, fi6.M0(2131750661, null), false));
            arrayList4.add(bj4.d(fi6.M0(2131750702, null)));
        } else {
            String M06 = fi6.M0(2131750704, null);
            bj4 bj4Var7 = new bj4(0, false);
            bj4Var7.d = M06;
            bj4Var7.f = true;
            arrayList4.add(bj4Var7);
            arrayList4.add(new bj4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                bj4 bj4Var8 = new bj4(7, false);
                bj4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(bj4Var8);
            }
            arrayList4.add(bj4.d(ni7Var.c() ? fi6.M0(2131750702, null) : fi6.M0(2131750703, null)));
        }
        if (!this.s) {
            bj4 b10 = bj4.b(0, fi6.M0(2131750749, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: qi4
                public final /* synthetic */ kj4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    kj4 kj4Var = this.b;
                    switch (b22) {
                        case 0:
                            kj4Var.r0();
                            break;
                        case 1:
                            kj4Var.B0(true);
                            break;
                        case 2:
                            kj4Var.e = true;
                            kj4Var.D0();
                            break;
                        case 3:
                            kj4Var.B0(false);
                            break;
                        case 4:
                            kj4Var.f = true;
                            kj4Var.D0();
                            break;
                        default:
                            ni7 ni7Var2 = kj4Var.r;
                            if (ni7Var2 != null && ni7Var2.c()) {
                                kr4.W0(kj4Var, ni7Var2.a, new li4(kj4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                                String M032 = fi6.M0(2131750749, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M032;
                                deVar.U = fi6.M0(2131750748, null);
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(fi6.M0(2131751557, null), new ii4(kj4Var, (byte) 2));
                                kj4Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    xyb.X(textView, vxb.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(bj4.d(null));
        }
        hj4 hj4Var = this.b;
        if (hj4Var != null) {
            hj4Var.E(arrayList3, arrayList4);
        }
    }

    public final void E0() {
        int hiddenChildCount;
        View Y;
        try {
            if (this.a != null) {
                int v0 = vxb.v0(null, vxb.s6, false);
                int v02 = vxb.v0(null, vxb.Rl, false);
                if (v0 == this.W && v02 == this.X) {
                    return;
                }
                this.W = v0;
                this.X = v02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        cv cvVar = this.a;
                        hiddenChildCount = i == 1 ? cvVar.getHiddenChildCount() : i == 2 ? cvVar.getCachedChildCount() : cvVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Y = this.a.getChildAt(i2);
                        } else {
                            cv cvVar2 = this.a;
                            Y = i == 1 ? cvVar2.Y(i2) : i == 2 ? cvVar2.R(i2) : cvVar2.Q(i2);
                        }
                        if (Y instanceof tkc) {
                            tkc tkcVar = (tkc) Y;
                            tkcVar.b0 = true;
                            tkcVar.R = v0;
                            tkcVar.S = v02;
                            if (i != 0) {
                                ((tkc) Y).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.di));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return l0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.s;
        yua yuaVar = this.simpleActionBar;
        ni7 ni7Var = this.r;
        byte b2 = 0;
        if (z) {
            yuaVar.setTitle(fi6.M0(2131750687, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = yuaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(xa7.E5(oy3.m(ni7Var.b, titleFontMetricsInt, false, null, 0), ni7Var.c, titleFontMetricsInt, false));
            yua yuaVar2 = this.simpleActionBar;
            if (yuaVar2 != null) {
                if (yuaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 17));
        this.c = this.simpleActionBar.C(1, fi6.M0(this.s ? 2131751712 : 2131745586, null), null, null);
        ka1 ka1Var = new ka1((byte) 2, context, this);
        this.fragmentView = ka1Var;
        cv cvVar = new cv((byte) 18, context, (Object) this);
        this.a = cvVar;
        cvVar.y1();
        this.a.setLayoutManager(new lb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ka1Var.addView(this.a, x2f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        hj4 hj4Var = new hj4(this, context);
        this.b = hj4Var;
        cvVar2.setAdapter(hj4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new ii4(this, b));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.a.setItemAnimator(ve3Var);
        this.a.setOnScrollListener(new br2(this, (byte) 11));
        m0(false);
        if (!this.O && ni7Var != null && ni7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = ni7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new ni4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 4);
        arrayList.add(new zyb(this.a, 16, new Class[]{tl5.class, pub.class, tkc.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.j7));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.k6));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"ImageView"}, (Drawable[]) null, (yyb) null, vxb.H6));
        arrayList.add(new zyb(this.a, 0, new Class[]{tkc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, vxb.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean l0(boolean z) {
        if (!this.c.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z2 = this.s;
            de deVar = alertDialog$Builder.a;
            if (z2) {
                deVar.S = fi6.M0(2131750742, null);
                deVar.U = fi6.M0(2131750744, null);
                alertDialog$Builder.j(fi6.M0(2131750743, null), new ii4(this, b));
            } else {
                deVar.S = fi6.M0(2131750741, null);
                deVar.U = fi6.M0(2131750745, null);
                alertDialog$Builder.j(fi6.M0(2131754201, null), new ii4(this, (byte) 3));
            }
            alertDialog$Builder.g(fi6.M0(2131747222, null), new ii4(this, (byte) 4));
            showDialog(deVar);
        }
        return false;
    }

    public final void m0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.E & ij7.x5) == 0 && this.G.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                ni7 ni7Var = this.r;
                if (ni7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (ni7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (ni7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(ni7Var.h);
                    Collections.sort(this.G);
                    if (!ni7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(ni7Var.i);
                    Collections.sort(this.H);
                    if (!ni7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (ni7Var.n == (!this.y) && TextUtils.equals(ni7Var.b, this.x) && ni7Var.g == this.E) {
                    z2 = this.h;
                }
                z3 = z2;
            }
        }
        this.c.a(z3, z);
    }

    public final void n0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = ij7.x5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = fi6.M0(2131750689, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = fi6.M0(2131750690, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = fi6.M0(2131750750, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = fi6.M0(2131750677, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = fi6.M0(2131750733, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = fi6.M0(2131750760, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = fi6.M0(2131750759, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                zi4 zi4Var = this.J;
                if (zi4Var != null) {
                    zi4Var.e(bn.cloneSpans(str, -1, zi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                bh9 M = this.a.M(this.d);
                if (M != null) {
                    this.b.y(M);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        jw3 jw3Var;
        fj4 fj4Var = this.L;
        if (fj4Var == null || (jw3Var = fj4Var.b) == null || !jw3Var.e) {
            return l0(z);
        }
        if (!z) {
            return false;
        }
        jw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        D0();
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
        fj4 fj4Var;
        View view = this.fragmentView;
        if (view == null || (fj4Var = this.L) == null || !fj4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        D0();
        p94 p94Var = this.U;
        if (p94Var != null) {
            p94Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        jw3 jw3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            E0();
            try {
                fj4 fj4Var = this.L;
                if (fj4Var != null && (jw3Var = fj4Var.b) != null && jw3Var.getEditText() != null && (themedColor = getThemedColor(vxb.xi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    public final void p0() {
        ij7 messagesController = getMessagesController();
        ni7 ni7Var = this.r;
        messagesController.z5(ni7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < ni7Var.h.size(); i++) {
            long longValue = ((Long) ni7Var.h.get(i)).longValue();
            if (longValue < 0 && k0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().n4.l1 : getMessagesController().n4.k1).f()) {
            showDialog(new za6(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            hi4 hi4Var = new hi4(ni7Var, null);
            hi4Var.y = new li4(this, (byte) 3);
            hi4Var.x = new li4(this, (byte) 4);
            presentFragment(hi4Var);
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ni7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new ni4(this, (byte) 1));
    }

    public final void q0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        ni7 ni7Var = this.r;
        Spannable E5 = xa7.E5(oy3.m(ni7Var.b, titleFontMetricsInt, false, null, 0), ni7Var.c, titleFontMetricsInt, false);
        yua yuaVar = this.simpleActionBar;
        yuaVar.getClass();
        f73 f73Var = f73.h;
        if (yuaVar.N()) {
            yuaVar.c.f(E5, true, 220L, f73Var);
        } else {
            yuaVar.setTitle(E5);
        }
    }

    public final void r0() {
        this.y = !this.y;
        aj4 aj4Var = this.K;
        if (aj4Var != null) {
            mj mjVar = aj4Var.r;
            String str = null;
            if (o0(this.x)) {
                str = fi6.M0(this.y ? 2131750694 : 2131750693, null);
            }
            mjVar.setText(str);
        }
        qm.r(this.currentAccount, this.y);
        m0(true);
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null) {
            if (yuaVar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
            }
        }
    }

    public final void s0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
                    ni7 ni7Var = this.r;
                    int i2 = ni7Var.g;
                    int i3 = ij7.w5;
                    ni7Var.g = i2 & (-513);
                }
                D0();
            }
        }
    }

    public final void t0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        D0();
    }

    public final void u0(int i, boolean z) {
        ni7 ni7Var;
        if (this.T || (ni7Var = this.r) == null || !ni7Var.c() || !ni7Var.e()) {
            return;
        }
        this.T = true;
        this.U = new p94((Object) this, z, i, (byte) 1);
        if (getLayoutContainer() != null) {
            this.U.run();
            this.U = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                u0(size, false);
            }
        } else if (size > 0 && size > i) {
            u0(size, true);
        } else if (i > 0) {
            u0(i, false);
        }
    }

    public final void x0() {
        sm5 sm5Var = this.S;
        if (sm5Var != null) {
            sm5Var.f(true);
            this.S = null;
        }
        z0(new mi4(this, (byte) 0), true);
    }

    public final void z0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        A0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new x24(this, runnable, (byte) 27));
    }
}
