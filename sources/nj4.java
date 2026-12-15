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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nj4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public cj4 J;
    public dj4 K;
    public ij4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public xm5 S;
    public boolean T;
    public s94 U;
    public int V;
    public int W;
    public int X;
    public cv a;
    public kj4 b;
    public hva c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final ti7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public nj4(ti7 ti7Var, ArrayList arrayList) {
        super(null);
        ti7 ti7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = ti7Var;
        if (ti7Var == null) {
            ti7 ti7Var3 = new ti7();
            this.r = ti7Var3;
            ti7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().L0.get(this.r.a);
                ti7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    ti7Var2.a++;
                }
            }
            ti7Var2.b = "";
            ti7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(bm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = ry3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = db7.E5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        qm.r(this.currentAccount, z);
        ti7 ti7Var4 = this.r;
        this.E = ti7Var4.g;
        this.F = ti7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static void A0(final ti7 ti7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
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
        tL_messages_updateDialogFilter.id = ti7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = oj7.w5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = ti7Var.a;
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
        oj7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!si3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new mi4(longSparseIntArray, (byte) 0));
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
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !si3.B(longValue)) {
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
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() { // from class: ni4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final de deVar5 = deVar4;
                final ti7 ti7Var2 = ti7Var;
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
                bm.f3(new Runnable() { // from class: ri4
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
                                    cg4.g(e, true);
                                }
                            }
                            nj4.w0(ti7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        w0(ti7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence F0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!oj7.e1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = o40.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -bm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - bm.M(8.0f));
                    spannableString.setSpan(new vi4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = o40.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = o40.e(context, R.drawable.msg_other_new_filled_text);
                    int v0 = gyb.v0(null, gyb.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(gyb.v0(null, gyb.Bi, false), mode));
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

    public static void w0(ti7 ti7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (ti7Var.g != i || z4) {
            ti7Var.e = -1;
            if (z5) {
                ti7Var.d = -1;
            }
        }
        ti7Var.g = i;
        ti7Var.b = str;
        ti7Var.c = arrayList;
        ti7Var.m = i2;
        ti7Var.i = arrayList3;
        ti7Var.h = arrayList2;
        ti7Var.n = z;
        byte b = 5;
        if (z2) {
            oj7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.q4;
            ArrayList arrayList4 = messagesController.I0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = uv7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((ti7) messagesController.I0.get(i4)).f);
                }
                ti7Var.f = i3 - 1;
                boolean d = ((ti7) messagesController.I0.get(0)).d();
                ArrayList arrayList5 = messagesController.I0;
                if (d) {
                    arrayList5.add(1, ti7Var);
                } else {
                    arrayList5.add(0, ti7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((ti7) messagesController.I0.get(i6)).f);
                }
                ti7Var.f = i5 + 1;
                messagesController.I0.add(ti7Var);
            }
            messagesController.L0.put(ti7Var.a, ti7Var);
            int i7 = ti7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.L4();
            }
            if (hashSet.contains(0)) {
                messagesController.i5(null);
            }
            if (messagesController.I0.size() == 1 && joa.m(messagesController.currentAccount) != 5) {
                joa.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", joa.n1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().G3(ti7Var);
        }
        cm7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new ky6(messagesStorage, ti7Var, z3, b));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = jo4.g(((ti7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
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
            new eb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            n4c.x(null, 2131750607, m41Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            n4c.x(null, 2131750606, m41Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new eb6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new eb6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new eb6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            n4c.x(null, 2131747855, m41Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new eb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            n4c.x(null, 2131743437, m41Var, null);
        } else {
            new eb6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public final void B0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, z ? this.G : this.H, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new c61((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void C0(ej4 ej4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = ki6.M0(2131750666, null);
            if (obj instanceof String) {
                deVar.U = ki6.a0(null, null, 2131750667, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = ki6.a0(null, null, 2131750665, charSequence);
            } else {
                deVar.U = ki6.a0(null, null, 2131750668, charSequence);
            }
        } else {
            deVar.S = ki6.M0(2131750671, null);
            if (obj instanceof String) {
                deVar.U = ki6.a0(null, null, 2131750672, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = ki6.a0(null, null, 2131750670, charSequence);
            } else {
                deVar.U = ki6.a0(null, null, 2131750673, charSequence);
            }
        }
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        alertDialog$Builder.j(ki6.M0(2131744415, null), new vh((Object) this, (Object) ej4Var, z, (byte) 8));
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            izb.X(textView, gyb.k7, null);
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
        String M0 = ki6.M0(2131750692, null);
        String M02 = o0(this.x) ? ki6.M0(this.y ? 2131750694 : 2131750693, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: ti4
            public final /* synthetic */ nj4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                nj4 nj4Var = this.b;
                switch (b2) {
                    case 0:
                        nj4Var.r0();
                        break;
                    case 1:
                        nj4Var.B0(true);
                        break;
                    case 2:
                        nj4Var.e = true;
                        nj4Var.D0();
                        break;
                    case 3:
                        nj4Var.B0(false);
                        break;
                    case 4:
                        nj4Var.f = true;
                        nj4Var.D0();
                        break;
                    default:
                        ti7 ti7Var = nj4Var.r;
                        if (ti7Var != null && ti7Var.c()) {
                            nr4.W0(nj4Var, ti7Var.a, new oi4(nj4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nj4Var.getParentActivity());
                            String M03 = ki6.M0(2131750749, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M03;
                            deVar.U = ki6.M0(2131750748, null);
                            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                            alertDialog$Builder.j(ki6.M0(2131751557, null), new li4(nj4Var, (byte) 2));
                            nj4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                izb.X(textView, gyb.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        ej4 ej4Var = new ej4(11, false);
        ej4Var.d = M0;
        ej4Var.e = M02;
        ej4Var.c = onClickListener;
        arrayList4.add(ej4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new ej4(2, false));
        arrayList4.add(ej4.d(null));
        String M03 = ki6.M0(2131750732, null);
        ej4 ej4Var2 = new ej4(0, false);
        ej4Var2.d = M03;
        arrayList4.add(ej4Var2);
        ej4 b3 = ej4.b(R.drawable.msg2_chats_add, ki6.M0(2131750772, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: ti4
            public final /* synthetic */ nj4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                nj4 nj4Var = this.b;
                switch (b22) {
                    case 0:
                        nj4Var.r0();
                        break;
                    case 1:
                        nj4Var.B0(true);
                        break;
                    case 2:
                        nj4Var.e = true;
                        nj4Var.D0();
                        break;
                    case 3:
                        nj4Var.B0(false);
                        break;
                    case 4:
                        nj4Var.f = true;
                        nj4Var.D0();
                        break;
                    default:
                        ti7 ti7Var = nj4Var.r;
                        if (ti7Var != null && ti7Var.c()) {
                            nr4.W0(nj4Var, ti7Var.a, new oi4(nj4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nj4Var.getParentActivity());
                            String M032 = ki6.M0(2131750749, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M032;
                            deVar.U = ki6.M0(2131750748, null);
                            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                            alertDialog$Builder.j(ki6.M0(2131751557, null), new li4(nj4Var, (byte) 2));
                            nj4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                izb.X(textView, gyb.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.E;
        int i3 = oj7.w5;
        if ((i2 & 1) != 0) {
            arrayList4.add(ej4.c(1, ki6.M0(2131750750, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(ej4.c(2, ki6.M0(2131750677, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.E & 4) != 0) {
            arrayList4.add(ej4.c(4, ki6.M0(2131750733, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(ej4.c(8, ki6.M0(2131750759, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(ej4.c(16, ki6.M0(2131750760, null), "bots", true));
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
                ej4 ej4Var3 = new ej4(1, false);
                ej4Var3.g = true;
                ej4Var3.h = longValue;
                arrayList4.add(ej4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                ej4 b6 = ej4.b(R.drawable.arrow_more, ki6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: ti4
                    public final /* synthetic */ nj4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        nj4 nj4Var = this.b;
                        switch (b22) {
                            case 0:
                                nj4Var.r0();
                                break;
                            case 1:
                                nj4Var.B0(true);
                                break;
                            case 2:
                                nj4Var.e = true;
                                nj4Var.D0();
                                break;
                            case 3:
                                nj4Var.B0(false);
                                break;
                            case 4:
                                nj4Var.f = true;
                                nj4Var.D0();
                                break;
                            default:
                                ti7 ti7Var = nj4Var.r;
                                if (ti7Var != null && ti7Var.c()) {
                                    nr4.W0(nj4Var, ti7Var.a, new oi4(nj4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nj4Var.getParentActivity());
                                    String M032 = ki6.M0(2131750749, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M032;
                                    deVar.U = ki6.M0(2131750748, null);
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(ki6.M0(2131751557, null), new li4(nj4Var, (byte) 2));
                                    nj4Var.showDialog(deVar);
                                    TextView textView = (TextView) deVar.d(-1);
                                    if (textView != null) {
                                        izb.X(textView, gyb.k7, null);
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
        arrayList4.add(ej4.d(ki6.M0(2131750731, null)));
        ti7 ti7Var = this.r;
        if (!ti7Var.c()) {
            String M04 = ki6.M0(2131750737, null);
            ej4 ej4Var4 = new ej4(0, false);
            ej4Var4.d = M04;
            arrayList4.add(ej4Var4);
            ej4 b7 = ej4.b(R.drawable.msg2_chats_add, ki6.M0(2131750674, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: ti4
                public final /* synthetic */ nj4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    nj4 nj4Var = this.b;
                    switch (b22) {
                        case 0:
                            nj4Var.r0();
                            break;
                        case 1:
                            nj4Var.B0(true);
                            break;
                        case 2:
                            nj4Var.e = true;
                            nj4Var.D0();
                            break;
                        case 3:
                            nj4Var.B0(false);
                            break;
                        case 4:
                            nj4Var.f = true;
                            nj4Var.D0();
                            break;
                        default:
                            ti7 ti7Var2 = nj4Var.r;
                            if (ti7Var2 != null && ti7Var2.c()) {
                                nr4.W0(nj4Var, ti7Var2.a, new oi4(nj4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nj4Var.getParentActivity());
                                String M032 = ki6.M0(2131750749, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M032;
                                deVar.U = ki6.M0(2131750748, null);
                                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                alertDialog$Builder.j(ki6.M0(2131751557, null), new li4(nj4Var, (byte) 2));
                                nj4Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    izb.X(textView, gyb.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.E;
            int i8 = oj7.w5;
            if ((i7 & 32) != 0) {
                arrayList4.add(ej4.c(32, ki6.M0(2131750695, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(ej4.c(64, ki6.M0(2131750676, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(ej4.c(128, ki6.M0(2131750763, null), "archived", false));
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
                    ej4 ej4Var5 = new ej4(1, false);
                    ej4Var5.g = false;
                    ej4Var5.h = longValue2;
                    arrayList4.add(ej4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    ej4 b9 = ej4.b(R.drawable.arrow_more, ki6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: ti4
                        public final /* synthetic */ nj4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            nj4 nj4Var = this.b;
                            switch (b22) {
                                case 0:
                                    nj4Var.r0();
                                    break;
                                case 1:
                                    nj4Var.B0(true);
                                    break;
                                case 2:
                                    nj4Var.e = true;
                                    nj4Var.D0();
                                    break;
                                case 3:
                                    nj4Var.B0(false);
                                    break;
                                case 4:
                                    nj4Var.f = true;
                                    nj4Var.D0();
                                    break;
                                default:
                                    ti7 ti7Var2 = nj4Var.r;
                                    if (ti7Var2 != null && ti7Var2.c()) {
                                        nr4.W0(nj4Var, ti7Var2.a, new oi4(nj4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nj4Var.getParentActivity());
                                        String M032 = ki6.M0(2131750749, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M032;
                                        deVar.U = ki6.M0(2131750748, null);
                                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                        alertDialog$Builder.j(ki6.M0(2131751557, null), new li4(nj4Var, (byte) 2));
                                        nj4Var.showDialog(deVar);
                                        TextView textView = (TextView) deVar.d(-1);
                                        if (textView != null) {
                                            izb.X(textView, gyb.k7, null);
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
            arrayList4.add(ej4.d(ki6.M0(2131750736, null)));
        }
        if (getMessagesController().o4 || !getUserConfig().p()) {
            arrayList4.add(new ej4(9, false));
            arrayList4.add(new ej4(10, false));
            arrayList4.add(ej4.d(ki6.M0(2131750575, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = ki6.M0(2131750662, null);
            ej4 ej4Var6 = new ej4(0, false);
            ej4Var6.d = M05;
            ej4Var6.f = true;
            arrayList4.add(ej4Var6);
            arrayList4.add(ej4.b(R.drawable.msg2_link2, ki6.M0(2131750661, null), false));
            arrayList4.add(ej4.d(ki6.M0(2131750702, null)));
        } else {
            String M06 = ki6.M0(2131750704, null);
            ej4 ej4Var7 = new ej4(0, false);
            ej4Var7.d = M06;
            ej4Var7.f = true;
            arrayList4.add(ej4Var7);
            arrayList4.add(new ej4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                ej4 ej4Var8 = new ej4(7, false);
                ej4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(ej4Var8);
            }
            arrayList4.add(ej4.d(ti7Var.c() ? ki6.M0(2131750702, null) : ki6.M0(2131750703, null)));
        }
        if (!this.s) {
            ej4 b10 = ej4.b(0, ki6.M0(2131750749, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: ti4
                public final /* synthetic */ nj4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    nj4 nj4Var = this.b;
                    switch (b22) {
                        case 0:
                            nj4Var.r0();
                            break;
                        case 1:
                            nj4Var.B0(true);
                            break;
                        case 2:
                            nj4Var.e = true;
                            nj4Var.D0();
                            break;
                        case 3:
                            nj4Var.B0(false);
                            break;
                        case 4:
                            nj4Var.f = true;
                            nj4Var.D0();
                            break;
                        default:
                            ti7 ti7Var2 = nj4Var.r;
                            if (ti7Var2 != null && ti7Var2.c()) {
                                nr4.W0(nj4Var, ti7Var2.a, new oi4(nj4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nj4Var.getParentActivity());
                                String M032 = ki6.M0(2131750749, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M032;
                                deVar.U = ki6.M0(2131750748, null);
                                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                alertDialog$Builder.j(ki6.M0(2131751557, null), new li4(nj4Var, (byte) 2));
                                nj4Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    izb.X(textView, gyb.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(ej4.d(null));
        }
        kj4 kj4Var = this.b;
        if (kj4Var != null) {
            kj4Var.E(arrayList3, arrayList4);
        }
    }

    public final void E0() {
        int hiddenChildCount;
        View Y;
        try {
            if (this.a != null) {
                int v0 = gyb.v0(null, gyb.s6, false);
                int v02 = gyb.v0(null, gyb.Rl, false);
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
                        if (Y instanceof elc) {
                            elc elcVar = (elc) Y;
                            elcVar.b0 = true;
                            elcVar.R = v0;
                            elcVar.S = v02;
                            if (i != 0) {
                                ((elc) Y).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.di));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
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
        eva evaVar = this.simpleActionBar;
        ti7 ti7Var = this.r;
        byte b2 = 0;
        if (z) {
            evaVar.setTitle(ki6.M0(2131750687, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = evaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(db7.E5(ry3.m(ti7Var.b, titleFontMetricsInt, false, null, 0), ti7Var.c, titleFontMetricsInt, false));
            eva evaVar2 = this.simpleActionBar;
            if (evaVar2 != null) {
                if (evaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 17));
        this.c = this.simpleActionBar.C(1, ki6.M0(this.s ? 2131751712 : 2131745586, null), null, null);
        ka1 ka1Var = new ka1((byte) 2, context, this);
        this.fragmentView = ka1Var;
        cv cvVar = new cv((byte) 18, context, (Object) this);
        this.a = cvVar;
        cvVar.y1();
        this.a.setLayoutManager(new qb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ka1Var.addView(this.a, l3f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        kj4 kj4Var = new kj4(this, context);
        this.b = kj4Var;
        cvVar2.setAdapter(kj4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new li4(this, b));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.a.setItemAnimator(ve3Var);
        this.a.setOnScrollListener(new br2(this, (byte) 11));
        m0(false);
        if (!this.O && ti7Var != null && ti7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = ti7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new qi4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 4);
        arrayList.add(new kzb(this.a, 16, new Class[]{yl5.class, avb.class, elc.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.a, 262144, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.j7));
        arrayList.add(new kzb(this.a, 262144, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.k6));
        arrayList.add(new kzb(this.a, 262144, new Class[]{avb.class}, new String[]{"ImageView"}, (Drawable[]) null, (jzb) null, gyb.H6));
        arrayList.add(new kzb(this.a, 0, new Class[]{elc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, gyb.h6));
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
                deVar.S = ki6.M0(2131750742, null);
                deVar.U = ki6.M0(2131750744, null);
                alertDialog$Builder.j(ki6.M0(2131750743, null), new li4(this, b));
            } else {
                deVar.S = ki6.M0(2131750741, null);
                deVar.U = ki6.M0(2131750745, null);
                alertDialog$Builder.j(ki6.M0(2131754201, null), new li4(this, (byte) 3));
            }
            alertDialog$Builder.g(ki6.M0(2131747222, null), new li4(this, (byte) 4));
            showDialog(deVar);
        }
        return false;
    }

    public final void m0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.E & oj7.x5) == 0 && this.G.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                ti7 ti7Var = this.r;
                if (ti7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (ti7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (ti7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(ti7Var.h);
                    Collections.sort(this.G);
                    if (!ti7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(ti7Var.i);
                    Collections.sort(this.H);
                    if (!ti7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (ti7Var.n == (!this.y) && TextUtils.equals(ti7Var.b, this.x) && ti7Var.g == this.E) {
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
                int i2 = oj7.x5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = ki6.M0(2131750689, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = ki6.M0(2131750690, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = ki6.M0(2131750750, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = ki6.M0(2131750677, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = ki6.M0(2131750733, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = ki6.M0(2131750760, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = ki6.M0(2131750759, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                cj4 cj4Var = this.J;
                if (cj4Var != null) {
                    cj4Var.e(bn.cloneSpans(str, -1, cj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                hh9 M = this.a.M(this.d);
                if (M != null) {
                    this.b.y(M);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        mw3 mw3Var;
        ij4 ij4Var = this.L;
        if (ij4Var == null || (mw3Var = ij4Var.b) == null || !mw3Var.e) {
            return l0(z);
        }
        if (!z) {
            return false;
        }
        mw3Var.m(true);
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
        ij4 ij4Var;
        View view = this.fragmentView;
        if (view == null || (ij4Var = this.L) == null || !ij4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        D0();
        s94 s94Var = this.U;
        if (s94Var != null) {
            s94Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        mw3 mw3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            E0();
            try {
                ij4 ij4Var = this.L;
                if (ij4Var != null && (mw3Var = ij4Var.b) != null && mw3Var.getEditText() != null && (themedColor = getThemedColor(gyb.xi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    public final void p0() {
        oj7 messagesController = getMessagesController();
        ti7 ti7Var = this.r;
        messagesController.z5(ti7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < ti7Var.h.size(); i++) {
            long longValue = ((Long) ti7Var.h.get(i)).longValue();
            if (longValue < 0 && k0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().n4.l1 : getMessagesController().n4.k1).f()) {
            showDialog(new eb6(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            ki4 ki4Var = new ki4(ti7Var, null);
            ki4Var.y = new oi4(this, (byte) 3);
            ki4Var.x = new oi4(this, (byte) 4);
            presentFragment(ki4Var);
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ti7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new qi4(this, (byte) 1));
    }

    public final void q0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        ti7 ti7Var = this.r;
        Spannable E5 = db7.E5(ry3.m(ti7Var.b, titleFontMetricsInt, false, null, 0), ti7Var.c, titleFontMetricsInt, false);
        eva evaVar = this.simpleActionBar;
        evaVar.getClass();
        f73 f73Var = f73.h;
        if (evaVar.N()) {
            evaVar.c.f(E5, true, 220L, f73Var);
        } else {
            evaVar.setTitle(E5);
        }
    }

    public final void r0() {
        this.y = !this.y;
        dj4 dj4Var = this.K;
        if (dj4Var != null) {
            mj mjVar = dj4Var.r;
            String str = null;
            if (o0(this.x)) {
                str = ki6.M0(this.y ? 2131750694 : 2131750693, null);
            }
            mjVar.setText(str);
        }
        qm.r(this.currentAccount, this.y);
        m0(true);
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            if (evaVar.getTitleTextView() != null) {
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
                    ti7 ti7Var = this.r;
                    int i2 = ti7Var.g;
                    int i3 = oj7.w5;
                    ti7Var.g = i2 & (-513);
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
        ti7 ti7Var;
        if (this.T || (ti7Var = this.r) == null || !ti7Var.c() || !ti7Var.e()) {
            return;
        }
        this.T = true;
        this.U = new s94((Object) this, z, i, (byte) 1);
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
        xm5 xm5Var = this.S;
        if (xm5Var != null) {
            xm5Var.f(true);
            this.S = null;
        }
        z0(new pi4(this, (byte) 0), true);
    }

    public final void z0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        A0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new a34(this, runnable, (byte) 27));
    }
}
