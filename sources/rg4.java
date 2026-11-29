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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rg4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public gg4 J;
    public hg4 K;
    public mg4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public ei5 S;
    public boolean T;
    public w74 U;
    public int V;
    public int W;
    public int X;
    public fv a;
    public og4 b;
    public hoa c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final ee7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public rg4(ee7 ee7Var, ArrayList arrayList) {
        super(null);
        ee7 ee7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = ee7Var;
        if (ee7Var == null) {
            ee7 ee7Var3 = new ee7();
            this.r = ee7Var3;
            ee7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().J0.get(this.r.a);
                ee7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    ee7Var2.a++;
                }
            }
            ee7Var2.b = "";
            ee7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(hm.L(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = uw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = s67.A5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        wm.r(this.currentAccount, z);
        ee7 ee7Var4 = this.r;
        this.E = ee7Var4.g;
        this.F = ee7Var4.m;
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
            if (!ye7.f1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = b10.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -hm.L(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - hm.L(8.0f));
                    spannableString.setSpan(new zf4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = b10.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = b10.e(context, R.drawable.msg_other_new_filled_text);
                    int w0 = brb.w0(null, brb.Ki, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(w0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.Ji, false), mode));
                    go2 go2Var = new go2(e2, e3);
                    go2Var.setBounds(0, 0, go2Var.getIntrinsicWidth(), go2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(go2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean j0(TLRPC.Chat chat) {
        if (de2.y(3, chat)) {
            return true;
        }
        return de2.t0(chat) && !chat.join_request;
    }

    public static boolean n0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            hn[] hnVarArr = (hn[]) spanned.getSpans(0, spanned.length(), hn.class);
            if (hnVarArr != null && hnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void v0(ee7 ee7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (ee7Var.g != i || z4) {
            ee7Var.e = -1;
            if (z5) {
                ee7Var.d = -1;
            }
        }
        ee7Var.g = i;
        ee7Var.b = str;
        ee7Var.c = arrayList;
        ee7Var.m = i2;
        ee7Var.i = arrayList3;
        ee7Var.h = arrayList2;
        ee7Var.n = z;
        byte b = 5;
        if (z2) {
            ye7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.p4;
            ArrayList arrayList4 = messagesController.G0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = op7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((ee7) messagesController.G0.get(i4)).f);
                }
                ee7Var.f = i3 - 1;
                boolean d = ((ee7) messagesController.G0.get(0)).d();
                ArrayList arrayList5 = messagesController.G0;
                if (d) {
                    arrayList5.add(1, ee7Var);
                } else {
                    arrayList5.add(0, ee7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((ee7) messagesController.G0.get(i6)).f);
                }
                ee7Var.f = i5 + 1;
                messagesController.G0.add(ee7Var);
            }
            messagesController.J0.put(ee7Var.a, ee7Var);
            int i7 = ee7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.L4();
            }
            if (hashSet.contains(0)) {
                messagesController.i5(null);
            }
            if (messagesController.G0.size() == 1 && rha.m(messagesController.currentAccount) != 5) {
                rha.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", rha.n1).apply();
            }
            messagesController.r3();
        } else {
            eVar.getMessagesController().G3(ee7Var);
        }
        nh7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.c(new tt6(messagesStorage, ee7Var, z3, b));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList U0 = eVar.getMessagesController().U0();
            int size3 = U0.size();
            for (int i8 = 0; i8 < size3; i8 = te4.g(((ee7) U0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void x0(TLRPC.TL_error tL_error, e eVar, d41 d41Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new j66(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            yqb.x(null, 2131750581, d41Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            yqb.x(null, 2131750580, d41Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new j66(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new j66(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new j66(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            yqb.x(null, 2131747908, d41Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new j66(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            yqb.x(null, 2131743502, d41Var, null);
        } else {
            new j66(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void z0(final ee7 ee7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        ie ieVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            ie ieVar2 = new ie(3, null, eVar.getParentActivity());
            ieVar2.j0 = false;
            ieVar2.show();
            ieVar = ieVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = ee7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = ye7.t5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = ee7Var.a;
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
        ye7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!fh3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new pf4(longSparseIntArray, (byte) 0));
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
                ie ieVar3 = ieVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !fh3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User Y1 = messagesController.Y1(l);
                        if (Y1 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = Y1.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
                        if (N0 != null) {
                            if (de2.T(N0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = N0.access_hash;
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
                ieVar = ieVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final ie ieVar4 = ieVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() { // from class: qf4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final ie ieVar5 = ieVar4;
                final ee7 ee7Var2 = ee7Var;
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
                hm.c3(new Runnable() { // from class: uf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            ie ieVar6 = ieVar5;
                            if (ieVar6 != null) {
                                try {
                                    ieVar6.dismiss();
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                            }
                            rg4.v0(ee7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        v0(ee7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public final void A0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, z ? this.G : this.H, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new t51((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void B0(ig4 ig4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ie ieVar = alertDialog$Builder.a;
        if (z) {
            ieVar.S = nd6.M0(2131750640, null);
            if (obj instanceof String) {
                ieVar.U = nd6.a0(null, null, 2131750641, charSequence);
            } else if (obj instanceof TLRPC.User) {
                ieVar.U = nd6.a0(null, null, 2131750639, charSequence);
            } else {
                ieVar.U = nd6.a0(null, null, 2131750642, charSequence);
            }
        } else {
            ieVar.S = nd6.M0(2131750645, null);
            if (obj instanceof String) {
                ieVar.U = nd6.a0(null, null, 2131750646, charSequence);
            } else if (obj instanceof TLRPC.User) {
                ieVar.U = nd6.a0(null, null, 2131750644, charSequence);
            } else {
                ieVar.U = nd6.a0(null, null, 2131750647, charSequence);
            }
        }
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131744480, null), new bi((Object) this, (Object) ig4Var, z, (byte) 8));
        showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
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
        String M0 = nd6.M0(2131750666, null);
        String M02 = n0(this.x) ? nd6.M0(this.y ? 2131750668 : 2131750667, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: xf4
            public final /* synthetic */ rg4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                rg4 rg4Var = this.b;
                switch (b2) {
                    case 0:
                        rg4Var.q0();
                        break;
                    case 1:
                        rg4Var.A0(true);
                        break;
                    case 2:
                        rg4Var.e = true;
                        rg4Var.C0();
                        break;
                    case 3:
                        rg4Var.A0(false);
                        break;
                    case 4:
                        rg4Var.f = true;
                        rg4Var.C0();
                        break;
                    default:
                        ee7 ee7Var = rg4Var.r;
                        if (ee7Var != null && ee7Var.c()) {
                            so4.c1(rg4Var, ee7Var.a, new rf4(rg4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg4Var.getParentActivity());
                            String M03 = nd6.M0(2131750723, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M03;
                            ieVar.U = nd6.M0(2131750722, null);
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.j(nd6.M0(2131751531, null), new of4(rg4Var, (byte) 2));
                            rg4Var.showDialog(ieVar);
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        ig4 ig4Var = new ig4(11, false);
        ig4Var.d = M0;
        ig4Var.e = M02;
        ig4Var.c = onClickListener;
        arrayList4.add(ig4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new ig4(2, false));
        arrayList4.add(ig4.d(null));
        String M03 = nd6.M0(2131750706, null);
        ig4 ig4Var2 = new ig4(0, false);
        ig4Var2.d = M03;
        arrayList4.add(ig4Var2);
        ig4 b3 = ig4.b(R.drawable.msg2_chats_add, nd6.M0(2131750746, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: xf4
            public final /* synthetic */ rg4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                rg4 rg4Var = this.b;
                switch (b22) {
                    case 0:
                        rg4Var.q0();
                        break;
                    case 1:
                        rg4Var.A0(true);
                        break;
                    case 2:
                        rg4Var.e = true;
                        rg4Var.C0();
                        break;
                    case 3:
                        rg4Var.A0(false);
                        break;
                    case 4:
                        rg4Var.f = true;
                        rg4Var.C0();
                        break;
                    default:
                        ee7 ee7Var = rg4Var.r;
                        if (ee7Var != null && ee7Var.c()) {
                            so4.c1(rg4Var, ee7Var.a, new rf4(rg4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg4Var.getParentActivity());
                            String M032 = nd6.M0(2131750723, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M032;
                            ieVar.U = nd6.M0(2131750722, null);
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.j(nd6.M0(2131751531, null), new of4(rg4Var, (byte) 2));
                            rg4Var.showDialog(ieVar);
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.E;
        int i3 = ye7.t5;
        if ((i2 & 1) != 0) {
            arrayList4.add(ig4.c(1, nd6.M0(2131750724, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(ig4.c(2, nd6.M0(2131750651, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.E & 4) != 0) {
            arrayList4.add(ig4.c(4, nd6.M0(2131750707, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(ig4.c(8, nd6.M0(2131750733, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(ig4.c(16, nd6.M0(2131750734, null), "bots", true));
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
                ig4 ig4Var3 = new ig4(1, false);
                ig4Var3.g = true;
                ig4Var3.h = longValue;
                arrayList4.add(ig4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                ig4 b6 = ig4.b(R.drawable.arrow_more, nd6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: xf4
                    public final /* synthetic */ rg4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        rg4 rg4Var = this.b;
                        switch (b22) {
                            case 0:
                                rg4Var.q0();
                                break;
                            case 1:
                                rg4Var.A0(true);
                                break;
                            case 2:
                                rg4Var.e = true;
                                rg4Var.C0();
                                break;
                            case 3:
                                rg4Var.A0(false);
                                break;
                            case 4:
                                rg4Var.f = true;
                                rg4Var.C0();
                                break;
                            default:
                                ee7 ee7Var = rg4Var.r;
                                if (ee7Var != null && ee7Var.c()) {
                                    so4.c1(rg4Var, ee7Var.a, new rf4(rg4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg4Var.getParentActivity());
                                    String M032 = nd6.M0(2131750723, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M032;
                                    ieVar.U = nd6.M0(2131750722, null);
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    alertDialog$Builder.j(nd6.M0(2131751531, null), new of4(rg4Var, (byte) 2));
                                    rg4Var.showDialog(ieVar);
                                    TextView textView = (TextView) ieVar.c(-1);
                                    if (textView != null) {
                                        asb.X(textView, brb.q7, null);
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
        arrayList4.add(ig4.d(nd6.M0(2131750705, null)));
        ee7 ee7Var = this.r;
        if (!ee7Var.c()) {
            String M04 = nd6.M0(2131750711, null);
            ig4 ig4Var4 = new ig4(0, false);
            ig4Var4.d = M04;
            arrayList4.add(ig4Var4);
            ig4 b7 = ig4.b(R.drawable.msg2_chats_add, nd6.M0(2131750648, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: xf4
                public final /* synthetic */ rg4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    rg4 rg4Var = this.b;
                    switch (b22) {
                        case 0:
                            rg4Var.q0();
                            break;
                        case 1:
                            rg4Var.A0(true);
                            break;
                        case 2:
                            rg4Var.e = true;
                            rg4Var.C0();
                            break;
                        case 3:
                            rg4Var.A0(false);
                            break;
                        case 4:
                            rg4Var.f = true;
                            rg4Var.C0();
                            break;
                        default:
                            ee7 ee7Var2 = rg4Var.r;
                            if (ee7Var2 != null && ee7Var2.c()) {
                                so4.c1(rg4Var, ee7Var2.a, new rf4(rg4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg4Var.getParentActivity());
                                String M032 = nd6.M0(2131750723, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M032;
                                ieVar.U = nd6.M0(2131750722, null);
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder.j(nd6.M0(2131751531, null), new of4(rg4Var, (byte) 2));
                                rg4Var.showDialog(ieVar);
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.E;
            int i8 = ye7.t5;
            if ((i7 & 32) != 0) {
                arrayList4.add(ig4.c(32, nd6.M0(2131750669, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(ig4.c(64, nd6.M0(2131750650, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(ig4.c(128, nd6.M0(2131750737, null), "archived", false));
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
                    ig4 ig4Var5 = new ig4(1, false);
                    ig4Var5.g = false;
                    ig4Var5.h = longValue2;
                    arrayList4.add(ig4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    ig4 b9 = ig4.b(R.drawable.arrow_more, nd6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: xf4
                        public final /* synthetic */ rg4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            rg4 rg4Var = this.b;
                            switch (b22) {
                                case 0:
                                    rg4Var.q0();
                                    break;
                                case 1:
                                    rg4Var.A0(true);
                                    break;
                                case 2:
                                    rg4Var.e = true;
                                    rg4Var.C0();
                                    break;
                                case 3:
                                    rg4Var.A0(false);
                                    break;
                                case 4:
                                    rg4Var.f = true;
                                    rg4Var.C0();
                                    break;
                                default:
                                    ee7 ee7Var2 = rg4Var.r;
                                    if (ee7Var2 != null && ee7Var2.c()) {
                                        so4.c1(rg4Var, ee7Var2.a, new rf4(rg4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg4Var.getParentActivity());
                                        String M032 = nd6.M0(2131750723, null);
                                        ie ieVar = alertDialog$Builder.a;
                                        ieVar.S = M032;
                                        ieVar.U = nd6.M0(2131750722, null);
                                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                        alertDialog$Builder.j(nd6.M0(2131751531, null), new of4(rg4Var, (byte) 2));
                                        rg4Var.showDialog(ieVar);
                                        TextView textView = (TextView) ieVar.c(-1);
                                        if (textView != null) {
                                            asb.X(textView, brb.q7, null);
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
            arrayList4.add(ig4.d(nd6.M0(2131750710, null)));
        }
        if (getMessagesController().n4 || !getUserConfig().p()) {
            arrayList4.add(new ig4(9, false));
            arrayList4.add(new ig4(10, false));
            arrayList4.add(ig4.d(nd6.M0(2131750549, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = nd6.M0(2131750636, null);
            ig4 ig4Var6 = new ig4(0, false);
            ig4Var6.d = M05;
            ig4Var6.f = true;
            arrayList4.add(ig4Var6);
            arrayList4.add(ig4.b(R.drawable.msg2_link2, nd6.M0(2131750635, null), false));
            arrayList4.add(ig4.d(nd6.M0(2131750676, null)));
        } else {
            String M06 = nd6.M0(2131750678, null);
            ig4 ig4Var7 = new ig4(0, false);
            ig4Var7.d = M06;
            ig4Var7.f = true;
            arrayList4.add(ig4Var7);
            arrayList4.add(new ig4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                ig4 ig4Var8 = new ig4(7, false);
                ig4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(ig4Var8);
            }
            arrayList4.add(ig4.d(ee7Var.c() ? nd6.M0(2131750676, null) : nd6.M0(2131750677, null)));
        }
        if (!this.s) {
            ig4 b10 = ig4.b(0, nd6.M0(2131750723, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: xf4
                public final /* synthetic */ rg4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    rg4 rg4Var = this.b;
                    switch (b22) {
                        case 0:
                            rg4Var.q0();
                            break;
                        case 1:
                            rg4Var.A0(true);
                            break;
                        case 2:
                            rg4Var.e = true;
                            rg4Var.C0();
                            break;
                        case 3:
                            rg4Var.A0(false);
                            break;
                        case 4:
                            rg4Var.f = true;
                            rg4Var.C0();
                            break;
                        default:
                            ee7 ee7Var2 = rg4Var.r;
                            if (ee7Var2 != null && ee7Var2.c()) {
                                so4.c1(rg4Var, ee7Var2.a, new rf4(rg4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg4Var.getParentActivity());
                                String M032 = nd6.M0(2131750723, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M032;
                                ieVar.U = nd6.M0(2131750722, null);
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder.j(nd6.M0(2131751531, null), new of4(rg4Var, (byte) 2));
                                rg4Var.showDialog(ieVar);
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(ig4.d(null));
        }
        og4 og4Var = this.b;
        if (og4Var != null) {
            og4Var.E(arrayList3, arrayList4);
        }
    }

    public final void D0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int w0 = brb.w0(null, brb.y6, false);
                int w02 = brb.w0(null, brb.Zl, false);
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
                        fv fvVar = this.a;
                        hiddenChildCount = i == 1 ? fvVar.getHiddenChildCount() : i == 2 ? fvVar.getCachedChildCount() : fvVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            fv fvVar2 = this.a;
                            X = i == 1 ? fvVar2.X(i2) : i == 2 ? fvVar2.Q(i2) : fvVar2.P(i2);
                        }
                        if (X instanceof xdc) {
                            xdc xdcVar = (xdc) X;
                            xdcVar.b0 = true;
                            xdcVar.R = w0;
                            xdcVar.S = w02;
                            if (i != 0) {
                                ((xdc) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.li));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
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
        eoa eoaVar = this.simpleActionBar;
        ee7 ee7Var = this.r;
        byte b2 = 0;
        if (z) {
            eoaVar.setTitle(nd6.M0(2131750661, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = eoaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(s67.A5(uw3.m(ee7Var.b, titleFontMetricsInt, false, null, 0), ee7Var.c, titleFontMetricsInt, false));
            eoa eoaVar2 = this.simpleActionBar;
            if (eoaVar2 != null) {
                if (eoaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        byte b3 = 17;
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, b3));
        this.c = this.simpleActionBar.u(nd6.M0(this.s ? 2131751686 : 2131745642, null));
        y91 y91Var = new y91((byte) 2, context, this);
        this.fragmentView = y91Var;
        fv fvVar = new fv(b3, context, this);
        this.a = fvVar;
        fvVar.t1();
        this.a.setLayoutManager(new v66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        y91Var.addView(this.a, dve.c(-1.0f, -1));
        fv fvVar2 = this.a;
        og4 og4Var = new og4(this, context);
        this.b = og4Var;
        fvVar2.setAdapter(og4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 28));
        this.a.setOnItemLongClickListener(new of4(this, b));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.a.setItemAnimator(hd3Var);
        this.a.setOnScrollListener(new wp2(this, (byte) 11));
        l0(false);
        if (!this.O && ee7Var != null && ee7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = ee7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new tf4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ib2 ib2Var = new ib2(this, (byte) 4);
        arrayList.add(new csb(this.a, 16, new Class[]{fh5.class, tnb.class, xdc.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.a, 262144, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.p7));
        arrayList.add(new csb(this.a, 262144, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.q6));
        arrayList.add(new csb(this.a, 262144, new Class[]{tnb.class}, new String[]{"ImageView"}, (Drawable[]) null, (bsb) null, brb.N6));
        arrayList.add(new csb(this.a, 0, new Class[]{xdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ib2Var, brb.n6));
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
            ie ieVar = alertDialog$Builder.a;
            if (z2) {
                ieVar.S = nd6.M0(2131750716, null);
                ieVar.U = nd6.M0(2131750718, null);
                alertDialog$Builder.j(nd6.M0(2131750717, null), new of4(this, b));
            } else {
                ieVar.S = nd6.M0(2131750715, null);
                ieVar.U = nd6.M0(2131750719, null);
                alertDialog$Builder.j(nd6.M0(2131754177, null), new of4(this, (byte) 3));
            }
            alertDialog$Builder.g(nd6.M0(2131747275, null), new of4(this, (byte) 4));
            showDialog(ieVar);
        }
        return false;
    }

    public final void l0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.E & ye7.u5) == 0 && this.G.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                ee7 ee7Var = this.r;
                if (ee7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (ee7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (ee7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(ee7Var.h);
                    Collections.sort(this.G);
                    if (!ee7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(ee7Var.i);
                    Collections.sort(this.H);
                    if (!ee7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (ee7Var.n == (!this.y) && TextUtils.equals(ee7Var.b, this.x) && ee7Var.g == this.E) {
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
                int i2 = ye7.u5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = nd6.M0(2131750663, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = nd6.M0(2131750664, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = nd6.M0(2131750724, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = nd6.M0(2131750651, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = nd6.M0(2131750707, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = nd6.M0(2131750734, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = nd6.M0(2131750733, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                gg4 gg4Var = this.J;
                if (gg4Var != null) {
                    gg4Var.e(hn.cloneSpans(str, -1, gg4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                xa9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    public final void o0() {
        ye7 messagesController = getMessagesController();
        ee7 ee7Var = this.r;
        messagesController.z5(ee7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < ee7Var.h.size(); i++) {
            long longValue = ((Long) ee7Var.h.get(i)).longValue();
            if (longValue < 0 && j0(getMessagesController().N0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().k1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().m4.k1 : getMessagesController().m4.j1).f()) {
            showDialog(new j66(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            nf4 nf4Var = new nf4(ee7Var, null);
            nf4Var.y = new rf4(this, (byte) 3);
            nf4Var.x = new rf4(this, (byte) 4);
            presentFragment(nf4Var);
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ee7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new tf4(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        uu3 uu3Var;
        mg4 mg4Var = this.L;
        if (mg4Var == null || (uu3Var = mg4Var.b) == null || !uu3Var.e) {
            return k0(z);
        }
        if (!z) {
            return false;
        }
        uu3Var.k(true);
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
        mg4 mg4Var;
        View view = this.fragmentView;
        if (view == null || (mg4Var = this.L) == null || !mg4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        C0();
        w74 w74Var = this.U;
        if (w74Var != null) {
            w74Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        uu3 uu3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            D0();
            try {
                mg4 mg4Var = this.L;
                if (mg4Var != null && (uu3Var = mg4Var.b) != null && uu3Var.getEditText() != null && (themedColor = getThemedColor(brb.Fi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    public final void p0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        ee7 ee7Var = this.r;
        Spannable A5 = s67.A5(uw3.m(ee7Var.b, titleFontMetricsInt, false, null, 0), ee7Var.c, titleFontMetricsInt, false);
        eoa eoaVar = this.simpleActionBar;
        eoaVar.getClass();
        eoaVar.L(A5, true, 220L, r53.h);
    }

    public final void q0() {
        this.y = !this.y;
        hg4 hg4Var = this.K;
        if (hg4Var != null) {
            sj sjVar = hg4Var.r;
            String str = null;
            if (n0(this.x)) {
                str = nd6.M0(this.y ? 2131750668 : 2131750667, null);
            }
            sjVar.setText(str);
        }
        wm.r(this.currentAccount, this.y);
        l0(true);
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            if (eoaVar.getTitleTextView() != null) {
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
                    ee7 ee7Var = this.r;
                    int i2 = ee7Var.g;
                    int i3 = ye7.t5;
                    ee7Var.g = i2 & (-513);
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
        ee7 ee7Var;
        if (this.T || (ee7Var = this.r) == null || !ee7Var.c() || !ee7Var.e()) {
            return;
        }
        this.T = true;
        this.U = new w74((Object) this, z, i, (byte) 1);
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
        ei5 ei5Var = this.S;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.S = null;
        }
        y0(new sf4(this, (byte) 0), true);
    }

    public final void y0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        z0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new lx3(this, runnable, (byte) 28));
    }
}
