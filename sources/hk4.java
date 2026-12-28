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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hk4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public xj4 M;
    public yj4 N;
    public ck4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public ym5 V;
    public boolean W;
    public fa4 X;
    public int Y;
    public int Z;
    public ov a;
    public int a0;
    public ek4 b;
    public pta c;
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

    public hk4(ni7 ni7Var, ArrayList arrayList) {
        super(null);
        ni7 ni7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = ni7Var;
        if (ni7Var == null) {
            ni7 ni7Var3 = new ni7();
            this.r = ni7Var3;
            ni7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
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
        textPaint.setTextSize(nm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = nz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = xa7.P5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        cn.r(this.currentAccount, z);
        ni7 ni7Var4 = this.r;
        this.H = ni7Var4.g;
        this.I = ni7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void D0(ni7 ni7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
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
            gj7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.u4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = yv7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((ni7) messagesController.L0.get(i4)).f);
                }
                ni7Var.f = i3 - 1;
                boolean d = ((ni7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, ni7Var);
                } else {
                    arrayList5.add(0, ni7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((ni7) messagesController.L0.get(i6)).f);
                }
                ni7Var.f = i5 + 1;
                messagesController.L0.add(ni7Var);
            }
            messagesController.O0.put(ni7Var.a, ni7Var);
            int i7 = ni7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.R4();
            }
            if (hashSet.contains(0)) {
                messagesController.o5(null);
            }
            if (messagesController.L0.size() == 1 && fna.m(messagesController.currentAccount) != 5) {
                fna.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", fna.n1).apply();
            }
            messagesController.v3();
        } else {
            eVar.getMessagesController().M3(ni7Var);
        }
        xl7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new dy6(messagesStorage, ni7Var, z3, b));
        if (z3) {
            g4e g4eVar = new g4e();
            ArrayList V0 = eVar.getMessagesController().V0();
            int size3 = V0.size();
            for (int i8 = 0; i8 < size3; i8 = ss6.g(((ni7) V0.get(i8)).a, i8, 1, g4eVar.order)) {
            }
            eVar.getConnectionsManager().sendRequest(g4eVar, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void F0(TLRPC.TL_error tL_error, e eVar, u41 u41Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new gb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            emb.w(null, 2131750571, u41Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            emb.w(null, 2131750570, u41Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new gb6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new gb6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new gb6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            emb.w(null, 2131747778, u41Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new gb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            emb.w(null, 2131743328, u41Var, null);
        } else {
            new gb6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void H0(final ni7 ni7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<p5c> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        ze zeVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            ze zeVar2 = new ze(3, null, eVar.getParentActivity());
            zeVar2.m0 = false;
            zeVar2.show();
            zeVar = zeVar2;
        }
        f4e f4eVar = new f4e();
        f4eVar.id = ni7Var.a;
        byb bybVar = new byb();
        f4eVar.filter = bybVar;
        int i5 = gj7.A5;
        bybVar.contacts = (i & 1) != 0;
        bybVar.non_contacts = (i & 2) != 0;
        bybVar.groups = (i & 4) != 0;
        bybVar.broadcasts = (i & 8) != 0;
        bybVar.bots = (i & 16) != 0;
        bybVar.exclude_muted = (i & 32) != 0;
        bybVar.exclude_read = (i & 64) != 0;
        bybVar.exclude_archived = (i & 128) != 0;
        bybVar.id = ni7Var.a;
        bybVar.title = new TLRPC.TL_textWithEntities();
        zxb zxbVar = f4eVar.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = zxbVar.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        zxbVar.title_noanimate = z;
        int i6 = zxbVar.flags;
        if (i2 < 0) {
            zxbVar.flags = i6 & (-134217729);
            zxbVar.color = 0;
        } else {
            zxbVar.flags = i6 | TLObject.FLAG_27;
            zxbVar.color = i2;
        }
        gj7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!fj3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new gj4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            zxb zxbVar2 = f4eVar.filter;
            if (i8 == 0) {
                arrayList4 = zxbVar2.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = zxbVar2.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = zxbVar2.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                ze zeVar3 = zeVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !fj3.B(longValue)) {
                    if (longValue > 0) {
                        qzc b2 = messagesController.b2(l);
                        if (b2 != null) {
                            z5c z5cVar = new z5c();
                            z5cVar.user_id = longValue;
                            z5cVar.access_hash = b2.access_hash;
                            arrayList4.add(z5cVar);
                        }
                    } else {
                        long j = -longValue;
                        tub O0 = messagesController.O0(Long.valueOf(j));
                        if (O0 != null) {
                            if (pe2.T(O0)) {
                                r5c r5cVar = new r5c();
                                r5cVar.channel_id = j;
                                r5cVar.access_hash = O0.access_hash;
                                arrayList4.add(r5cVar);
                            } else {
                                v5c v5cVar = new v5c();
                                v5cVar.chat_id = j;
                                arrayList4.add(v5cVar);
                            }
                        }
                    }
                }
                i4++;
                zeVar = zeVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final ze zeVar4 = zeVar;
        eVar.getConnectionsManager().sendRequest(f4eVar, new RequestDelegate() { // from class: hj4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final ze zeVar5 = zeVar4;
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
                nm.h3(new Runnable() { // from class: lj4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            ze zeVar6 = zeVar5;
                            if (zeVar6 != null) {
                                try {
                                    zeVar6.dismiss();
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                            }
                            hk4.D0(ni7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        D0(ni7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!gj7.g1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = h50.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -nm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - nm.M(8.0f));
                    spannableString.setSpan(new pj4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = h50.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = h50.e(context, R.drawable.msg_other_new_filled_text);
                    int v0 = aje.v0(null, aje.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.Bi, false), mode));
                    vo2 vo2Var = new vo2(e2, e3);
                    vo2Var.setBounds(0, 0, vo2Var.getIntrinsicWidth(), vo2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(vo2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean r0(tub tubVar) {
        if (pe2.y(3, tubVar)) {
            return true;
        }
        return pe2.t0(tubVar) && !tubVar.join_request;
    }

    public static boolean v0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            nn[] nnVarArr = (nn[]) spanned.getSpans(0, spanned.length(), nn.class);
            if (nnVarArr != null && nnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.P;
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
        K0();
    }

    public final void B0(int i, boolean z) {
        ni7 ni7Var;
        if (this.W || (ni7Var = this.r) == null || !ni7Var.c() || !ni7Var.e()) {
            return;
        }
        this.W = true;
        this.X = new fa4((Object) this, z, i, (byte) 1);
        if (getLayoutContainer() != null) {
            this.X.run();
            this.X = null;
        }
    }

    public final void C0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                B0(size, false);
            }
        } else if (size > 0 && size > i) {
            B0(size, true);
        } else if (i > 0) {
            B0(i, false);
        }
    }

    public final void E0() {
        ym5 ym5Var = this.V;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.V = null;
        }
        G0(new jj4(this, (byte) 0), true);
    }

    public final void G0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), !this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new mj4(this, runnable, (byte) 1));
    }

    public final void I0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.H, z ? this.J : this.K, z);
        usersSelectActivity.J = this.r.c();
        usersSelectActivity.n = new j61(this, z, (byte) 6);
        presentFragment(usersSelectActivity);
    }

    public final void J0(zj4 zj4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = ki6.M0(2131750630, null);
            if (obj instanceof String) {
                zeVar.X = ki6.a0(null, null, 2131750631, charSequence);
            } else if (obj instanceof qzc) {
                zeVar.X = ki6.a0(null, null, 2131750629, charSequence);
            } else {
                zeVar.X = ki6.a0(null, null, 2131750632, charSequence);
            }
        } else {
            zeVar.V = ki6.M0(2131750635, null);
            if (obj instanceof String) {
                zeVar.X = ki6.a0(null, null, 2131750636, charSequence);
            } else if (obj instanceof qzc) {
                zeVar.X = ki6.a0(null, null, 2131750634, charSequence);
            } else {
                zeVar.X = ki6.a0(null, null, 2131750637, charSequence);
            }
        }
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131744308, null), new ii((Object) this, (Object) zj4Var, z, (byte) 8));
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, null);
        }
    }

    public final void K0() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.S;
        arrayList3.clear();
        ArrayList arrayList4 = this.T;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M0 = ki6.M0(2131750656, null);
        String M02 = v0(this.x) ? ki6.M0(this.y ? 2131750658 : 2131750657, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: nj4
            public final /* synthetic */ hk4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                hk4 hk4Var = this.b;
                switch (b2) {
                    case 0:
                        hk4Var.y0();
                        break;
                    case 1:
                        hk4Var.I0(true);
                        break;
                    case 2:
                        hk4Var.e = true;
                        hk4Var.K0();
                        break;
                    case 3:
                        hk4Var.I0(false);
                        break;
                    case 4:
                        hk4Var.f = true;
                        hk4Var.K0();
                        break;
                    default:
                        ni7 ni7Var = hk4Var.r;
                        if (ni7Var != null && ni7Var.c()) {
                            is4.X0(hk4Var, ni7Var.a, new ij4(hk4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                            String M03 = ki6.M0(2131750713, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M03;
                            zeVar.X = ki6.M0(2131750712, null);
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                            hk4Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        zj4 zj4Var = new zj4(11, false);
        zj4Var.d = M0;
        zj4Var.e = M02;
        zj4Var.c = onClickListener;
        arrayList4.add(zj4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new zj4(2, false));
        arrayList4.add(zj4.d(null));
        String M03 = ki6.M0(2131750696, null);
        zj4 zj4Var2 = new zj4(0, false);
        zj4Var2.d = M03;
        arrayList4.add(zj4Var2);
        zj4 b3 = zj4.b(R.drawable.msg2_chats_add, ki6.M0(2131750736, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: nj4
            public final /* synthetic */ hk4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                hk4 hk4Var = this.b;
                switch (b22) {
                    case 0:
                        hk4Var.y0();
                        break;
                    case 1:
                        hk4Var.I0(true);
                        break;
                    case 2:
                        hk4Var.e = true;
                        hk4Var.K0();
                        break;
                    case 3:
                        hk4Var.I0(false);
                        break;
                    case 4:
                        hk4Var.f = true;
                        hk4Var.K0();
                        break;
                    default:
                        ni7 ni7Var = hk4Var.r;
                        if (ni7Var != null && ni7Var.c()) {
                            is4.X0(hk4Var, ni7Var.a, new ij4(hk4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                            String M032 = ki6.M0(2131750713, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M032;
                            zeVar.X = ki6.M0(2131750712, null);
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                            hk4Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.H;
        int i3 = gj7.A5;
        if ((i2 & 1) != 0) {
            arrayList4.add(zj4.c(1, ki6.M0(2131750714, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(zj4.c(2, ki6.M0(2131750641, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.H & 4) != 0) {
            arrayList4.add(zj4.c(4, ki6.M0(2131750697, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(zj4.c(8, ki6.M0(2131750723, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(zj4.c(16, ki6.M0(2131750724, null), "bots", true));
        }
        int i4 = 5;
        if (this.J.isEmpty()) {
            i = 5;
        } else {
            int size = (this.e || this.J.size() < 8) ? this.J.size() : Math.min(5, this.J.size());
            int i5 = 0;
            while (true) {
                arrayList2 = this.J;
                if (i5 >= size) {
                    break;
                }
                int i6 = i4;
                long longValue = ((Long) arrayList2.get(i5)).longValue();
                zj4 zj4Var3 = new zj4(1, false);
                zj4Var3.g = true;
                zj4Var3.h = longValue;
                arrayList4.add(zj4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                zj4 b6 = zj4.b(R.drawable.arrow_more, ki6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: nj4
                    public final /* synthetic */ hk4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        hk4 hk4Var = this.b;
                        switch (b22) {
                            case 0:
                                hk4Var.y0();
                                break;
                            case 1:
                                hk4Var.I0(true);
                                break;
                            case 2:
                                hk4Var.e = true;
                                hk4Var.K0();
                                break;
                            case 3:
                                hk4Var.I0(false);
                                break;
                            case 4:
                                hk4Var.f = true;
                                hk4Var.K0();
                                break;
                            default:
                                ni7 ni7Var = hk4Var.r;
                                if (ni7Var != null && ni7Var.c()) {
                                    is4.X0(hk4Var, ni7Var.a, new ij4(hk4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                                    String M032 = ki6.M0(2131750713, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M032;
                                    zeVar.X = ki6.M0(2131750712, null);
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                                    hk4Var.showDialog(zeVar);
                                    TextView textView = (TextView) zeVar.d(-1);
                                    if (textView != null) {
                                        cke.X(textView, aje.k7, null);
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
        arrayList4.add(zj4.d(ki6.M0(2131750695, null)));
        ni7 ni7Var = this.r;
        if (!ni7Var.c()) {
            String M04 = ki6.M0(2131750701, null);
            zj4 zj4Var4 = new zj4(0, false);
            zj4Var4.d = M04;
            arrayList4.add(zj4Var4);
            zj4 b7 = zj4.b(R.drawable.msg2_chats_add, ki6.M0(2131750638, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: nj4
                public final /* synthetic */ hk4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    hk4 hk4Var = this.b;
                    switch (b22) {
                        case 0:
                            hk4Var.y0();
                            break;
                        case 1:
                            hk4Var.I0(true);
                            break;
                        case 2:
                            hk4Var.e = true;
                            hk4Var.K0();
                            break;
                        case 3:
                            hk4Var.I0(false);
                            break;
                        case 4:
                            hk4Var.f = true;
                            hk4Var.K0();
                            break;
                        default:
                            ni7 ni7Var2 = hk4Var.r;
                            if (ni7Var2 != null && ni7Var2.c()) {
                                is4.X0(hk4Var, ni7Var2.a, new ij4(hk4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                                String M032 = ki6.M0(2131750713, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M032;
                                zeVar.X = ki6.M0(2131750712, null);
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                                hk4Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.H;
            int i8 = gj7.A5;
            if ((i7 & 32) != 0) {
                arrayList4.add(zj4.c(32, ki6.M0(2131750659, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(zj4.c(64, ki6.M0(2131750640, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(zj4.c(128, ki6.M0(2131750727, null), "archived", false));
            }
            if (!this.K.isEmpty()) {
                int size2 = (this.f || this.K.size() < 8) ? this.K.size() : Math.min(i, this.K.size());
                int i9 = 0;
                while (true) {
                    arrayList = this.K;
                    if (i9 >= size2) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i9)).longValue();
                    zj4 zj4Var5 = new zj4(1, false);
                    zj4Var5.g = false;
                    zj4Var5.h = longValue2;
                    arrayList4.add(zj4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    zj4 b9 = zj4.b(R.drawable.arrow_more, ki6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: nj4
                        public final /* synthetic */ hk4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            hk4 hk4Var = this.b;
                            switch (b22) {
                                case 0:
                                    hk4Var.y0();
                                    break;
                                case 1:
                                    hk4Var.I0(true);
                                    break;
                                case 2:
                                    hk4Var.e = true;
                                    hk4Var.K0();
                                    break;
                                case 3:
                                    hk4Var.I0(false);
                                    break;
                                case 4:
                                    hk4Var.f = true;
                                    hk4Var.K0();
                                    break;
                                default:
                                    ni7 ni7Var2 = hk4Var.r;
                                    if (ni7Var2 != null && ni7Var2.c()) {
                                        is4.X0(hk4Var, ni7Var2.a, new ij4(hk4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                                        String M032 = ki6.M0(2131750713, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M032;
                                        zeVar.X = ki6.M0(2131750712, null);
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                                        hk4Var.showDialog(zeVar);
                                        TextView textView = (TextView) zeVar.d(-1);
                                        if (textView != null) {
                                            cke.X(textView, aje.k7, null);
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
            arrayList4.add(zj4.d(ki6.M0(2131750700, null)));
        }
        if (getMessagesController().s4 || !getUserConfig().p()) {
            arrayList4.add(new zj4(9, false));
            arrayList4.add(new zj4(10, false));
            arrayList4.add(zj4.d(ki6.M0(2131750539, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = ki6.M0(2131750626, null);
            zj4 zj4Var6 = new zj4(0, false);
            zj4Var6.d = M05;
            zj4Var6.f = true;
            arrayList4.add(zj4Var6);
            arrayList4.add(zj4.b(R.drawable.msg2_link2, ki6.M0(2131750625, null), false));
            arrayList4.add(zj4.d(ki6.M0(2131750666, null)));
        } else {
            String M06 = ki6.M0(2131750668, null);
            zj4 zj4Var7 = new zj4(0, false);
            zj4Var7.d = M06;
            zj4Var7.f = true;
            arrayList4.add(zj4Var7);
            arrayList4.add(new zj4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                zj4 zj4Var8 = new zj4(7, false);
                zj4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(zj4Var8);
            }
            arrayList4.add(zj4.d(ni7Var.c() ? ki6.M0(2131750666, null) : ki6.M0(2131750667, null)));
        }
        if (!this.s) {
            zj4 b10 = zj4.b(0, ki6.M0(2131750713, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: nj4
                public final /* synthetic */ hk4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    hk4 hk4Var = this.b;
                    switch (b22) {
                        case 0:
                            hk4Var.y0();
                            break;
                        case 1:
                            hk4Var.I0(true);
                            break;
                        case 2:
                            hk4Var.e = true;
                            hk4Var.K0();
                            break;
                        case 3:
                            hk4Var.I0(false);
                            break;
                        case 4:
                            hk4Var.f = true;
                            hk4Var.K0();
                            break;
                        default:
                            ni7 ni7Var2 = hk4Var.r;
                            if (ni7Var2 != null && ni7Var2.c()) {
                                is4.X0(hk4Var, ni7Var2.a, new ij4(hk4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                                String M032 = ki6.M0(2131750713, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M032;
                                zeVar.X = ki6.M0(2131750712, null);
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                                hk4Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(zj4.d(null));
        }
        ek4 ek4Var = this.b;
        if (ek4Var != null) {
            ek4Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = aje.v0(null, aje.s6, false);
                int v02 = aje.v0(null, aje.Rl, false);
                if (v0 == this.Z && v02 == this.a0) {
                    return;
                }
                this.Z = v0;
                this.a0 = v02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        ov ovVar = this.a;
                        hiddenChildCount = i == 1 ? ovVar.getHiddenChildCount() : i == 2 ? ovVar.getCachedChildCount() : ovVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            ov ovVar2 = this.a;
                            Z = i == 1 ? ovVar2.Z(i2) : i == 2 ? ovVar2.S(i2) : ovVar2.R(i2);
                        }
                        if (Z instanceof y5f) {
                            y5f y5fVar = (y5f) Z;
                            y5fVar.e0 = true;
                            y5fVar.U = v0;
                            y5fVar.V = v02;
                            if (i != 0) {
                                ((y5f) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.di));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return s0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.s;
        mta mtaVar = this.simpleActionBar;
        ni7 ni7Var = this.r;
        byte b2 = 0;
        if (z) {
            mtaVar.setTitle(ki6.M0(2131750651, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = mtaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(xa7.P5(nz3.m(ni7Var.b, titleFontMetricsInt, false, null, 0), ni7Var.c, titleFontMetricsInt, false));
            mta mtaVar2 = this.simpleActionBar;
            if (mtaVar2 != null) {
                if (mtaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        byte b3 = 17;
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, b3));
        this.c = this.simpleActionBar.D(1, ki6.M0(this.s ? 2131751676 : 2131745508, null), null, null);
        pa1 pa1Var = new pa1((byte) 2, context, this);
        this.fragmentView = pa1Var;
        ov ovVar = new ov(b3, context, this);
        this.a = ovVar;
        ovVar.z1();
        this.a.setLayoutManager(new tb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        pa1Var.addView(this.a, nqh.c(-1.0f, -1));
        ov ovVar2 = this.a;
        ek4 ek4Var = new ek4(this, context);
        this.b = ek4Var;
        ovVar2.setAdapter(ek4Var);
        this.a.setOnItemClickListener(new t(this, (byte) 28));
        this.a.setOnItemLongClickListener(new fj4(this, b));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.a.setItemAnimator(qe3Var);
        this.a.setOnScrollListener(new eq2(this, (byte) 12));
        t0(false);
        if (!this.R && ni7Var != null && ni7Var.c()) {
            this.R = true;
            ksd ksdVar = new ksd();
            v2c v2cVar = new v2c();
            ksdVar.chatlist = v2cVar;
            v2cVar.filter_id = ni7Var.a;
            this.Q = getConnectionsManager().sendRequest(ksdVar, new kj4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 4);
        arrayList.add(new eke(this.a, 16, new Class[]{zl5.class, tfe.class, y5f.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.k6));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"ImageView"}, (Drawable[]) null, (dke) null, aje.H6));
        arrayList.add(new eke(this.a, 0, new Class[]{y5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ax3 ax3Var;
        ck4 ck4Var = this.O;
        if (ck4Var == null || (ax3Var = ck4Var.b) == null || !ax3Var.e) {
            return s0(z);
        }
        if (!z) {
            return false;
        }
        ax3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        K0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Q != 0) {
            getConnectionsManager().cancelRequest(this.Q, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        ck4 ck4Var;
        View view = this.fragmentView;
        if (view == null || (ck4Var = this.O) == null || !ck4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        K0();
        fa4 fa4Var = this.X;
        if (fa4Var != null) {
            fa4Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ax3 ax3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                ck4 ck4Var = this.O;
                if (ck4Var != null && (ax3Var = ck4Var.b) != null && ax3Var.getEditText() != null && (themedColor = getThemedColor(aje.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    public final boolean s0(boolean z) {
        if (!this.c.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z2 = this.s;
            ze zeVar = alertDialog$Builder.a;
            if (z2) {
                zeVar.V = ki6.M0(2131750706, null);
                zeVar.X = ki6.M0(2131750708, null);
                alertDialog$Builder.j(ki6.M0(2131750707, null), new fj4(this, b));
            } else {
                zeVar.V = ki6.M0(2131750705, null);
                zeVar.X = ki6.M0(2131750709, null);
                alertDialog$Builder.j(ki6.M0(2131754169, null), new fj4(this, (byte) 3));
            }
            alertDialog$Builder.g(ki6.M0(2131747145, null), new fj4(this, (byte) 4));
            showDialog(zeVar);
        }
        return false;
    }

    public final void t0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.H & gj7.B5) == 0 && this.J.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                ni7 ni7Var = this.r;
                if (ni7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (ni7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (ni7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(ni7Var.h);
                    Collections.sort(this.J);
                    if (!ni7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(ni7Var.i);
                    Collections.sort(this.K);
                    if (!ni7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (ni7Var.n == (!this.y) && TextUtils.equals(ni7Var.b, this.x) && ni7Var.g == this.H) {
                    z2 = this.h;
                }
                z3 = z2;
            }
        }
        this.c.a(z3, z);
    }

    public final void u0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.H;
                int i2 = gj7.B5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = ki6.M0(2131750653, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = ki6.M0(2131750654, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = ki6.M0(2131750714, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = ki6.M0(2131750641, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = ki6.M0(2131750697, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = ki6.M0(2131750724, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = ki6.M0(2131750723, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                xj4 xj4Var = this.M;
                if (xj4Var != null) {
                    xj4Var.e(nn.cloneSpans(str, -1, xj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                kg9 N = this.a.N(this.d);
                if (N != null) {
                    this.b.y(N);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        gj7 messagesController = getMessagesController();
        ni7 ni7Var = this.r;
        messagesController.F5(ni7Var);
        ArrayList<p5c> arrayList = new ArrayList<>();
        for (int i = 0; i < ni7Var.h.size(); i++) {
            long longValue = ((Long) ni7Var.h.get(i)).longValue();
            if (longValue < 0 && r0(getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().n1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().r4.s1 : getMessagesController().r4.r1).f()) {
            showDialog(new gb6(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            ej4 ej4Var = new ej4(ni7Var, null);
            ej4Var.y = new ij4(this, (byte) 3);
            ej4Var.x = new ij4(this, (byte) 4);
            presentFragment(ej4Var);
            return;
        }
        isd isdVar = new isd();
        v2c v2cVar = new v2c();
        isdVar.chatlist = v2cVar;
        v2cVar.filter_id = ni7Var.a;
        isdVar.peers = arrayList;
        isdVar.title = "";
        getConnectionsManager().sendRequest(isdVar, new kj4(this, (byte) 1));
    }

    public final void x0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        ni7 ni7Var = this.r;
        Spannable P5 = xa7.P5(nz3.m(ni7Var.b, titleFontMetricsInt, false, null, 0), ni7Var.c, titleFontMetricsInt, false);
        mta mtaVar = this.simpleActionBar;
        mtaVar.getClass();
        h63 h63Var = h63.h;
        if (mtaVar.O()) {
            mtaVar.c.f(P5, true, 220L, h63Var);
        } else {
            mtaVar.setTitle(P5);
        }
    }

    public final void y0() {
        this.y = !this.y;
        yj4 yj4Var = this.N;
        if (yj4Var != null) {
            ck ckVar = yj4Var.r;
            String str = null;
            if (v0(this.x)) {
                str = ki6.M0(this.y ? 2131750658 : 2131750657, null);
            }
            ckVar.setText(str);
        }
        cn.r(this.currentAccount, this.y);
        t0(true);
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            if (mtaVar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
            }
        }
    }

    public final void z0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.P;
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
                    int i3 = gj7.A5;
                    ni7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }
}
