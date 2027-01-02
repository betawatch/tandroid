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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fg4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public yf4 M;
    public zf4 N;
    public cg4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public yh5 V;
    public boolean W;
    public n64 X;
    public int Y;
    public int Z;
    public pv a;
    public int a0;
    public z71 b;
    public vja c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final xc7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public fg4(xc7 xc7Var, ArrayList arrayList) {
        super(null);
        xc7 xc7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = xc7Var;
        if (xc7Var == null) {
            xc7 xc7Var3 = new xc7();
            this.r = xc7Var3;
            xc7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
                xc7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    xc7Var2.a++;
                }
            }
            xc7Var2.b = "";
            xc7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(pm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = lw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = n57.Q5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        en.r(this.currentAccount, z);
        xc7 xc7Var4 = this.r;
        this.H = xc7Var4.g;
        this.I = xc7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void D0(xc7 xc7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (xc7Var.g != i || z4) {
            xc7Var.e = -1;
            if (z5) {
                xc7Var.d = -1;
            }
        }
        xc7Var.g = i;
        xc7Var.b = str;
        xc7Var.c = arrayList;
        xc7Var.m = i2;
        xc7Var.i = arrayList3;
        xc7Var.h = arrayList2;
        xc7Var.n = z;
        byte b = 5;
        if (z2) {
            rd7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.u4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = jq7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((xc7) messagesController.L0.get(i4)).f);
                }
                xc7Var.f = i3 - 1;
                boolean d = ((xc7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, xc7Var);
                } else {
                    arrayList5.add(0, xc7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((xc7) messagesController.L0.get(i6)).f);
                }
                xc7Var.f = i5 + 1;
                messagesController.L0.add(xc7Var);
            }
            messagesController.O0.put(xc7Var.a, xc7Var);
            int i7 = xc7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.P4();
            }
            if (hashSet.contains(0)) {
                messagesController.m5(null);
            }
            if (messagesController.L0.size() == 1 && yda.m(messagesController.currentAccount) != 5) {
                yda.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", yda.n1).apply();
            }
            messagesController.t3();
        } else {
            eVar.getMessagesController().K3(xc7Var);
        }
        hg7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new pq6(messagesStorage, xc7Var, z3, b));
        if (z3) {
            mge mgeVar = new mge();
            ArrayList V0 = eVar.getMessagesController().V0();
            int size3 = V0.size();
            for (int i8 = 0; i8 < size3; i8 = tm6.i(((xc7) V0.get(i8)).a, i8, 1, mgeVar.order)) {
            }
            eVar.getConnectionsManager().sendRequest(mgeVar, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void F0(bvb bvbVar, e eVar, d41 d41Var) {
        if (bvbVar == null || TextUtils.isEmpty(bvbVar.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(bvbVar.text)) {
            new u56(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(bvbVar.text)) {
            dja.u(null, 2131750571, d41Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(bvbVar.text)) {
            dja.u(null, 2131750570, d41Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(bvbVar.text)) {
            new u56(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(bvbVar.text)) {
            new u56(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(bvbVar.text)) {
            new u56(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(bvbVar.text)) {
            dja.u(null, 2131747745, d41Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(bvbVar.text)) {
            new u56(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(bvbVar.text)) {
            dja.u(null, 2131743230, d41Var, null);
        } else {
            new u56(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void H0(final xc7 xc7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<r2c> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        bf bfVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            bf bfVar2 = new bf(3, null, eVar.getParentActivity());
            bfVar2.m0 = false;
            bfVar2.show();
            bfVar = bfVar2;
        }
        lge lgeVar = new lge();
        lgeVar.id = xc7Var.a;
        nrb nrbVar = new nrb();
        lgeVar.filter = nrbVar;
        int i5 = rd7.A5;
        nrbVar.contacts = (i & 1) != 0;
        nrbVar.non_contacts = (i & 2) != 0;
        nrbVar.groups = (i & 4) != 0;
        nrbVar.broadcasts = (i & 8) != 0;
        nrbVar.bots = (i & 16) != 0;
        nrbVar.exclude_muted = (i & 32) != 0;
        nrbVar.exclude_read = (i & 64) != 0;
        nrbVar.exclude_archived = (i & 128) != 0;
        nrbVar.id = xc7Var.a;
        nrbVar.title = new h1d();
        lrb lrbVar = lgeVar.filter;
        h1d h1dVar = lrbVar.title;
        h1dVar.text = str;
        h1dVar.entities = arrayList;
        lrbVar.title_noanimate = z;
        int i6 = lrbVar.flags;
        if (i2 < 0) {
            lrbVar.flags = i6 & (-134217729);
            lrbVar.color = 0;
        } else {
            lrbVar.flags = i6 | TLObject.FLAG_27;
            lrbVar.color = i2;
        }
        rd7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!pth.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new if4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            lrb lrbVar2 = lgeVar.filter;
            if (i8 == 0) {
                arrayList4 = lrbVar2.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = lrbVar2.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = lrbVar2.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                bf bfVar3 = bfVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !pth.B(longValue)) {
                    if (longValue > 0) {
                        w8d b2 = messagesController.b2(l);
                        if (b2 != null) {
                            b3c b3cVar = new b3c();
                            b3cVar.user_id = longValue;
                            b3cVar.access_hash = b2.access_hash;
                            arrayList4.add(b3cVar);
                        }
                    } else {
                        long j = -longValue;
                        jlb O0 = messagesController.O0(Long.valueOf(j));
                        if (O0 != null) {
                            if (lc2.T(O0)) {
                                t2c t2cVar = new t2c();
                                t2cVar.channel_id = j;
                                t2cVar.access_hash = O0.access_hash;
                                arrayList4.add(t2cVar);
                            } else {
                                x2c x2cVar = new x2c();
                                x2cVar.chat_id = j;
                                arrayList4.add(x2cVar);
                            }
                        }
                    }
                }
                i4++;
                bfVar = bfVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final bf bfVar4 = bfVar;
        eVar.getConnectionsManager().sendRequest(lgeVar, new RequestDelegate() { // from class: jf4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                final boolean z7 = z6;
                final bf bfVar5 = bfVar4;
                final xc7 xc7Var2 = xc7Var;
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
                pm.h3(new Runnable() { // from class: kf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            bf bfVar6 = bfVar5;
                            if (bfVar6 != null) {
                                try {
                                    bfVar6.dismiss();
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                            }
                            fg4.D0(xc7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        D0(xc7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!rd7.g1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = b50.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -pm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - pm.M(8.0f));
                    spannableString.setSpan(new sf4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = b50.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = b50.e(context, R.drawable.msg_other_new_filled_text);
                    int v0 = eve.v0(null, eve.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.Bi, false), mode));
                    mm2 mm2Var = new mm2(e2, e3);
                    mm2Var.setBounds(0, 0, mm2Var.getIntrinsicWidth(), mm2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(mm2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean r0(jlb jlbVar) {
        if (lc2.y(3, jlbVar)) {
            return true;
        }
        return lc2.t0(jlbVar) && !jlbVar.join_request;
    }

    public static boolean v0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            pn[] pnVarArr = (pn[]) spanned.getSpans(0, spanned.length(), pn.class);
            if (pnVarArr != null && pnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A0(hvb hvbVar) {
        ArrayList arrayList;
        if (hvbVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.P;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (TextUtils.equals(((hvb) arrayList.get(i)).url, hvbVar.url)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            arrayList.add(hvbVar);
        } else {
            arrayList.set(i, hvbVar);
        }
        K0();
    }

    public final void B0(int i, boolean z) {
        xc7 xc7Var;
        if (this.W || (xc7Var = this.r) == null || !xc7Var.c() || !xc7Var.e()) {
            return;
        }
        this.W = true;
        this.X = new n64((Object) this, z, i, (byte) 1);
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
        yh5 yh5Var = this.V;
        if (yh5Var != null) {
            yh5Var.f(true);
            this.V = null;
        }
        G0(new mf4(this, (byte) 0), true);
    }

    public final void G0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), !this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new of4(this, runnable, (byte) 1));
    }

    public final void I0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.H, z ? this.J : this.K, z);
        usersSelectActivity.J = this.r.c();
        usersSelectActivity.n = new s51(this, z, (byte) 6);
        presentFragment(usersSelectActivity);
    }

    public final void J0(ag4 ag4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = md6.M0(2131750630, null);
            if (obj instanceof String) {
                bfVar.X = md6.a0(null, null, 2131750631, charSequence);
            } else if (obj instanceof w8d) {
                bfVar.X = md6.a0(null, null, 2131750629, charSequence);
            } else {
                bfVar.X = md6.a0(null, null, 2131750632, charSequence);
            }
        } else {
            bfVar.V = md6.M0(2131750635, null);
            if (obj instanceof String) {
                bfVar.X = md6.a0(null, null, 2131750636, charSequence);
            } else if (obj instanceof w8d) {
                bfVar.X = md6.a0(null, null, 2131750634, charSequence);
            } else {
                bfVar.X = md6.a0(null, null, 2131750637, charSequence);
            }
        }
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(md6.M0(2131744238, null), new mi((Object) this, (Object) ag4Var, z, (byte) 8));
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, null);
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
        String M0 = md6.M0(2131750656, null);
        String M02 = v0(this.x) ? md6.M0(this.y ? 2131750658 : 2131750657, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: qf4
            public final /* synthetic */ fg4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                fg4 fg4Var = this.b;
                switch (b2) {
                    case 0:
                        fg4Var.y0();
                        break;
                    case 1:
                        fg4Var.I0(true);
                        break;
                    case 2:
                        fg4Var.e = true;
                        fg4Var.K0();
                        break;
                    case 3:
                        fg4Var.I0(false);
                        break;
                    case 4:
                        fg4Var.f = true;
                        fg4Var.K0();
                        break;
                    default:
                        xc7 xc7Var = fg4Var.r;
                        if (xc7Var != null && xc7Var.c()) {
                            bo4.X0(fg4Var, xc7Var.a, new lf4(fg4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fg4Var.getParentActivity());
                            String M03 = md6.M0(2131750713, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M03;
                            bfVar.X = md6.M0(2131750712, null);
                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                            alertDialog$Builder.j(md6.M0(2131751521, null), new hf4(fg4Var, (byte) 2));
                            fg4Var.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                fwe.X(textView, eve.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        ag4 ag4Var = new ag4(11, false);
        ag4Var.d = M0;
        ag4Var.e = M02;
        ag4Var.c = onClickListener;
        arrayList4.add(ag4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new ag4(2, false));
        arrayList4.add(ag4.d(null));
        String M03 = md6.M0(2131750696, null);
        ag4 ag4Var2 = new ag4(0, false);
        ag4Var2.d = M03;
        arrayList4.add(ag4Var2);
        ag4 b3 = ag4.b(R.drawable.msg2_chats_add, md6.M0(2131750736, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: qf4
            public final /* synthetic */ fg4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                fg4 fg4Var = this.b;
                switch (b22) {
                    case 0:
                        fg4Var.y0();
                        break;
                    case 1:
                        fg4Var.I0(true);
                        break;
                    case 2:
                        fg4Var.e = true;
                        fg4Var.K0();
                        break;
                    case 3:
                        fg4Var.I0(false);
                        break;
                    case 4:
                        fg4Var.f = true;
                        fg4Var.K0();
                        break;
                    default:
                        xc7 xc7Var = fg4Var.r;
                        if (xc7Var != null && xc7Var.c()) {
                            bo4.X0(fg4Var, xc7Var.a, new lf4(fg4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fg4Var.getParentActivity());
                            String M032 = md6.M0(2131750713, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M032;
                            bfVar.X = md6.M0(2131750712, null);
                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                            alertDialog$Builder.j(md6.M0(2131751521, null), new hf4(fg4Var, (byte) 2));
                            fg4Var.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                fwe.X(textView, eve.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.H;
        int i3 = rd7.A5;
        if ((i2 & 1) != 0) {
            arrayList4.add(ag4.c(1, md6.M0(2131750714, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(ag4.c(2, md6.M0(2131750641, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.H & 4) != 0) {
            arrayList4.add(ag4.c(4, md6.M0(2131750697, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(ag4.c(8, md6.M0(2131750723, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(ag4.c(16, md6.M0(2131750724, null), "bots", true));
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
                ag4 ag4Var3 = new ag4(1, false);
                ag4Var3.g = true;
                ag4Var3.h = longValue;
                arrayList4.add(ag4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                ag4 b6 = ag4.b(R.drawable.arrow_more, md6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: qf4
                    public final /* synthetic */ fg4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        fg4 fg4Var = this.b;
                        switch (b22) {
                            case 0:
                                fg4Var.y0();
                                break;
                            case 1:
                                fg4Var.I0(true);
                                break;
                            case 2:
                                fg4Var.e = true;
                                fg4Var.K0();
                                break;
                            case 3:
                                fg4Var.I0(false);
                                break;
                            case 4:
                                fg4Var.f = true;
                                fg4Var.K0();
                                break;
                            default:
                                xc7 xc7Var = fg4Var.r;
                                if (xc7Var != null && xc7Var.c()) {
                                    bo4.X0(fg4Var, xc7Var.a, new lf4(fg4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fg4Var.getParentActivity());
                                    String M032 = md6.M0(2131750713, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M032;
                                    bfVar.X = md6.M0(2131750712, null);
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(md6.M0(2131751521, null), new hf4(fg4Var, (byte) 2));
                                    fg4Var.showDialog(bfVar);
                                    TextView textView = (TextView) bfVar.d(-1);
                                    if (textView != null) {
                                        fwe.X(textView, eve.k7, null);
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
        arrayList4.add(ag4.d(md6.M0(2131750695, null)));
        xc7 xc7Var = this.r;
        if (!xc7Var.c()) {
            String M04 = md6.M0(2131750701, null);
            ag4 ag4Var4 = new ag4(0, false);
            ag4Var4.d = M04;
            arrayList4.add(ag4Var4);
            ag4 b7 = ag4.b(R.drawable.msg2_chats_add, md6.M0(2131750638, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: qf4
                public final /* synthetic */ fg4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    fg4 fg4Var = this.b;
                    switch (b22) {
                        case 0:
                            fg4Var.y0();
                            break;
                        case 1:
                            fg4Var.I0(true);
                            break;
                        case 2:
                            fg4Var.e = true;
                            fg4Var.K0();
                            break;
                        case 3:
                            fg4Var.I0(false);
                            break;
                        case 4:
                            fg4Var.f = true;
                            fg4Var.K0();
                            break;
                        default:
                            xc7 xc7Var2 = fg4Var.r;
                            if (xc7Var2 != null && xc7Var2.c()) {
                                bo4.X0(fg4Var, xc7Var2.a, new lf4(fg4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fg4Var.getParentActivity());
                                String M032 = md6.M0(2131750713, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M032;
                                bfVar.X = md6.M0(2131750712, null);
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                alertDialog$Builder.j(md6.M0(2131751521, null), new hf4(fg4Var, (byte) 2));
                                fg4Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.H;
            int i8 = rd7.A5;
            if ((i7 & 32) != 0) {
                arrayList4.add(ag4.c(32, md6.M0(2131750659, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(ag4.c(64, md6.M0(2131750640, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(ag4.c(128, md6.M0(2131750727, null), "archived", false));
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
                    ag4 ag4Var5 = new ag4(1, false);
                    ag4Var5.g = false;
                    ag4Var5.h = longValue2;
                    arrayList4.add(ag4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    ag4 b9 = ag4.b(R.drawable.arrow_more, md6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: qf4
                        public final /* synthetic */ fg4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            fg4 fg4Var = this.b;
                            switch (b22) {
                                case 0:
                                    fg4Var.y0();
                                    break;
                                case 1:
                                    fg4Var.I0(true);
                                    break;
                                case 2:
                                    fg4Var.e = true;
                                    fg4Var.K0();
                                    break;
                                case 3:
                                    fg4Var.I0(false);
                                    break;
                                case 4:
                                    fg4Var.f = true;
                                    fg4Var.K0();
                                    break;
                                default:
                                    xc7 xc7Var2 = fg4Var.r;
                                    if (xc7Var2 != null && xc7Var2.c()) {
                                        bo4.X0(fg4Var, xc7Var2.a, new lf4(fg4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fg4Var.getParentActivity());
                                        String M032 = md6.M0(2131750713, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M032;
                                        bfVar.X = md6.M0(2131750712, null);
                                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(md6.M0(2131751521, null), new hf4(fg4Var, (byte) 2));
                                        fg4Var.showDialog(bfVar);
                                        TextView textView = (TextView) bfVar.d(-1);
                                        if (textView != null) {
                                            fwe.X(textView, eve.k7, null);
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
            arrayList4.add(ag4.d(md6.M0(2131750700, null)));
        }
        if (getMessagesController().s4 || !getUserConfig().p()) {
            arrayList4.add(new ag4(9, false));
            arrayList4.add(new ag4(10, false));
            arrayList4.add(ag4.d(md6.M0(2131750539, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = md6.M0(2131750626, null);
            ag4 ag4Var6 = new ag4(0, false);
            ag4Var6.d = M05;
            ag4Var6.f = true;
            arrayList4.add(ag4Var6);
            arrayList4.add(ag4.b(R.drawable.msg2_link2, md6.M0(2131750625, null), false));
            arrayList4.add(ag4.d(md6.M0(2131750666, null)));
        } else {
            String M06 = md6.M0(2131750668, null);
            ag4 ag4Var7 = new ag4(0, false);
            ag4Var7.d = M06;
            ag4Var7.f = true;
            arrayList4.add(ag4Var7);
            arrayList4.add(new ag4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                hvb hvbVar = (hvb) arrayList5.get(i10);
                ag4 ag4Var8 = new ag4(7, false);
                ag4Var8.m = hvbVar;
                arrayList4.add(ag4Var8);
            }
            arrayList4.add(ag4.d(xc7Var.c() ? md6.M0(2131750666, null) : md6.M0(2131750667, null)));
        }
        if (!this.s) {
            ag4 b10 = ag4.b(0, md6.M0(2131750713, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: qf4
                public final /* synthetic */ fg4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    fg4 fg4Var = this.b;
                    switch (b22) {
                        case 0:
                            fg4Var.y0();
                            break;
                        case 1:
                            fg4Var.I0(true);
                            break;
                        case 2:
                            fg4Var.e = true;
                            fg4Var.K0();
                            break;
                        case 3:
                            fg4Var.I0(false);
                            break;
                        case 4:
                            fg4Var.f = true;
                            fg4Var.K0();
                            break;
                        default:
                            xc7 xc7Var2 = fg4Var.r;
                            if (xc7Var2 != null && xc7Var2.c()) {
                                bo4.X0(fg4Var, xc7Var2.a, new lf4(fg4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fg4Var.getParentActivity());
                                String M032 = md6.M0(2131750713, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M032;
                                bfVar.X = md6.M0(2131750712, null);
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                alertDialog$Builder.j(md6.M0(2131751521, null), new hf4(fg4Var, (byte) 2));
                                fg4Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(ag4.d(null));
        }
        z71 z71Var = this.b;
        if (z71Var != null) {
            z71Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = eve.v0(null, eve.s6, false);
                int v02 = eve.v0(null, eve.Rl, false);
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
                        pv pvVar = this.a;
                        hiddenChildCount = i == 1 ? pvVar.getHiddenChildCount() : i == 2 ? pvVar.getCachedChildCount() : pvVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            pv pvVar2 = this.a;
                            Z = i == 1 ? pvVar2.Z(i2) : i == 2 ? pvVar2.S(i2) : pvVar2.R(i2);
                        }
                        if (Z instanceof vhf) {
                            vhf vhfVar = (vhf) Z;
                            vhfVar.e0 = true;
                            vhfVar.U = v0;
                            vhfVar.V = v02;
                            if (i != 0) {
                                ((vhf) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.di));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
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
        sja sjaVar = this.simpleActionBar;
        xc7 xc7Var = this.r;
        byte b2 = 0;
        if (z) {
            sjaVar.setTitle(md6.M0(2131750651, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = sjaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(n57.Q5(lw3.m(xc7Var.b, titleFontMetricsInt, false, null, 0), xc7Var.c, titleFontMetricsInt, false));
            sja sjaVar2 = this.simpleActionBar;
            if (sjaVar2 != null) {
                if (sjaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 18));
        this.c = this.simpleActionBar.D(1, md6.M0(this.s ? 2131751676 : 2131745475, null), null, null);
        w91 w91Var = new w91((byte) 2, context, this);
        this.fragmentView = w91Var;
        pv pvVar = new pv((byte) 17, context, (Object) this);
        this.a = pvVar;
        pvVar.z1();
        this.a.setLayoutManager(new h66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        w91Var.addView(this.a, f2i.c(-1.0f, -1));
        pv pvVar2 = this.a;
        z71 z71Var = new z71(this, context, b);
        this.b = z71Var;
        pvVar2.setAdapter(z71Var);
        this.a.setOnItemClickListener(new t(this, (byte) 28));
        this.a.setOnItemLongClickListener(new hf4(this, b));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.a.setItemAnimator(wb3Var);
        this.a.setOnScrollListener(new un2(this, (byte) 12));
        t0(false);
        if (!this.R && xc7Var != null && xc7Var.c()) {
            this.R = true;
            m4e m4eVar = new m4e();
            vyb vybVar = new vyb();
            m4eVar.chatlist = vybVar;
            vybVar.filter_id = xc7Var.a;
            this.Q = getConnectionsManager().sendRequest(m4eVar, new nf4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        w92 w92Var = new w92(this, (byte) 4);
        arrayList.add(new hwe(this.a, 16, new Class[]{bh5.class, wre.class, vhf.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.j7));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.k6));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"ImageView"}, (Drawable[]) null, (gwe) null, eve.H6));
        arrayList.add(new hwe(this.a, 0, new Class[]{vhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, w92Var, eve.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        bu3 bu3Var;
        cg4 cg4Var = this.O;
        if (cg4Var == null || (bu3Var = cg4Var.b) == null || !bu3Var.e) {
            return s0(z);
        }
        if (!z) {
            return false;
        }
        bu3Var.m(true);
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
        cg4 cg4Var;
        View view = this.fragmentView;
        if (view == null || (cg4Var = this.O) == null || !cg4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        K0();
        n64 n64Var = this.X;
        if (n64Var != null) {
            n64Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        bu3 bu3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                cg4 cg4Var = this.O;
                if (cg4Var != null && (bu3Var = cg4Var.b) != null && bu3Var.getEditText() != null && (themedColor = getThemedColor(eve.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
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
            bf bfVar = alertDialog$Builder.a;
            if (z2) {
                bfVar.V = md6.M0(2131750706, null);
                bfVar.X = md6.M0(2131750708, null);
                alertDialog$Builder.j(md6.M0(2131750707, null), new hf4(this, b));
            } else {
                bfVar.V = md6.M0(2131750705, null);
                bfVar.X = md6.M0(2131750709, null);
                alertDialog$Builder.j(md6.M0(2131754169, null), new hf4(this, (byte) 3));
            }
            alertDialog$Builder.g(md6.M0(2131747112, null), new hf4(this, (byte) 4));
            showDialog(bfVar);
        }
        return false;
    }

    public final void t0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.H & rd7.B5) == 0 && this.J.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                xc7 xc7Var = this.r;
                if (xc7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (xc7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (xc7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(xc7Var.h);
                    Collections.sort(this.J);
                    if (!xc7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(xc7Var.i);
                    Collections.sort(this.K);
                    if (!xc7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (xc7Var.n == (!this.y) && TextUtils.equals(xc7Var.b, this.x) && xc7Var.g == this.H) {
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
                int i2 = rd7.B5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = md6.M0(2131750653, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = md6.M0(2131750654, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = md6.M0(2131750714, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = md6.M0(2131750641, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = md6.M0(2131750697, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = md6.M0(2131750724, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = md6.M0(2131750723, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                yf4 yf4Var = this.M;
                if (yf4Var != null) {
                    yf4Var.e(pn.cloneSpans(str, -1, yf4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                z89 N = this.a.N(this.d);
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
        rd7 messagesController = getMessagesController();
        xc7 xc7Var = this.r;
        messagesController.D5(xc7Var);
        ArrayList<r2c> arrayList = new ArrayList<>();
        for (int i = 0; i < xc7Var.h.size(); i++) {
            long longValue = ((Long) xc7Var.h.get(i)).longValue();
            if (longValue < 0 && r0(getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().n1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().r4.u1 : getMessagesController().r4.t1).f()) {
            showDialog(new u56(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            gf4 gf4Var = new gf4(xc7Var, null);
            gf4Var.y = new lf4(this, (byte) 3);
            gf4Var.x = new lf4(this, (byte) 4);
            presentFragment(gf4Var);
            return;
        }
        k4e k4eVar = new k4e();
        vyb vybVar = new vyb();
        k4eVar.chatlist = vybVar;
        vybVar.filter_id = xc7Var.a;
        k4eVar.peers = arrayList;
        k4eVar.title = "";
        getConnectionsManager().sendRequest(k4eVar, new nf4(this, (byte) 1));
    }

    public final void x0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        xc7 xc7Var = this.r;
        Spannable Q5 = n57.Q5(lw3.m(xc7Var.b, titleFontMetricsInt, false, null, 0), xc7Var.c, titleFontMetricsInt, false);
        sja sjaVar = this.simpleActionBar;
        sjaVar.getClass();
        q33 q33Var = q33.h;
        if (sjaVar.O()) {
            sjaVar.c.f(Q5, true, 220L, q33Var);
        } else {
            sjaVar.setTitle(Q5);
        }
    }

    public final void y0() {
        this.y = !this.y;
        zf4 zf4Var = this.N;
        if (zf4Var != null) {
            ek ekVar = zf4Var.r;
            String str = null;
            if (v0(this.x)) {
                str = md6.M0(this.y ? 2131750658 : 2131750657, null);
            }
            ekVar.setText(str);
        }
        en.r(this.currentAccount, this.y);
        t0(true);
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            if (sjaVar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
            }
        }
    }

    public final void z0(hvb hvbVar) {
        ArrayList arrayList;
        if (hvbVar != null) {
            int i = 0;
            while (true) {
                arrayList = this.P;
                if (i >= arrayList.size()) {
                    i = -1;
                    break;
                } else if (TextUtils.equals(((hvb) arrayList.get(i)).url, hvbVar.url)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    xc7 xc7Var = this.r;
                    int i2 = xc7Var.g;
                    int i3 = rd7.A5;
                    xc7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }
}
