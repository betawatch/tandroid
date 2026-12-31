// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hj4 extends FrameLayout implements tue, ss7, ka4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public yj4 H;
    public long I;
    public long J;
    public long K;
    public long L;
    public String M;
    public boolean N;
    public final Activity O;
    public final e P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public int V;
    public final bj4 W;
    public final zn0 a;
    public final xc a0;
    public final pv b;
    public final st b0;
    public final r5b c;
    public final dj4 c0;
    public qb9 d;
    public final fj4 d0;
    public ti4 e;
    public final dj4 e0;
    public final ArrayList f;
    public final dj4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final bt3 j0;
    public final wi4 k0;
    public zi4 l0;
    public h1a m0;
    public final ArrayList n;
    public final l86 n0;
    public final xi4 o0;
    public final ep p0;
    public final aj4 q0;
    public final HashMap r;
    public final xx3 r0;
    public byte s;
    public gj4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public hj4(e eVar) {
        super(eVar.getParentActivity());
        byte b = 0;
        this.a = new zn0(0, this, t43.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new bj4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        byte b2 = 7;
        this.j0 = new bt3(this, b2);
        this.k0 = new wi4(this);
        this.p0 = new ep((int[]) null);
        this.r0 = new xx3((Object) this, (byte) 28);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        bwe.h(ave.X5, null, this);
        pv pvVar = new pv((byte) 19, (Context) parentActivity, (Object) this);
        this.b = pvVar;
        pvVar.setOnItemClickListener(new si4(this, b));
        pvVar.setOnItemLongClickListener(new b93(this));
        l86 l86Var = new l86();
        this.n0 = l86Var;
        pvVar.setLayoutManager(l86Var);
        xi4 xi4Var = new xi4(b, parentActivity, this);
        this.o0 = xi4Var;
        addView(xi4Var);
        addView(pvVar);
        pvVar.setSectionsType(2);
        pvVar.setSkipDrawSection(true);
        pvVar.setOnScrollListener(new qo2(this, (byte) 14));
        aj4 aj4Var = new aj4(parentActivity);
        this.q0 = aj4Var;
        String u = rf6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(aj4Var.c, u)) {
            aj4Var.c = u;
            aj4Var.a.t(u, true, true);
        }
        addView(aj4Var, g2i.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new xc(this, (byte) 8);
        this.b0 = new st(b2, getContext(), this);
        this.c0 = new dj4(this, getContext(), 1);
        this.d0 = new fj4(this, getContext());
        this.e0 = new dj4(this, getContext(), 4);
        this.f0 = new dj4(this, getContext(), 2);
        r5b r5bVar = new r5b(parentActivity, xi4Var, 1, null);
        this.c = r5bVar;
        addView(r5bVar);
        pvVar.setEmptyView(r5bVar);
        r5bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(z77 z77Var, boolean z) {
        return c(z77Var, z, 0, null);
    }

    public static CharSequence c(z77 z77Var, boolean z, int i, TextPaint textPaint) {
        fac facVar;
        iqb O0;
        iqb O02;
        s8d s8dVar;
        fyb g;
        fyb g2;
        int i2;
        if (z77Var == null || (facVar = z77Var.k) == null) {
            return "";
        }
        if (z77.o4(facVar)) {
            b69 c = c69.f(z77Var.K1).c(z77.N1(z77Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (z77Var.E4()) {
            return z77Var.b1 ? rf6.M0(2131744676, null) : z77Var.U0 ? rf6.M0(2131744677, null) : rf6.M0(2131744678, null);
        }
        SpannableStringBuilder[] spannableStringBuilderArr = w0;
        if (spannableStringBuilderArr[i] == null) {
            spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
            if (i == 0) {
                i2 = R.drawable.attach_arrow_right;
            } else if (i == 1) {
                i2 = R.drawable.msg_mini_arrow_mediathin;
            } else {
                if (i != 2) {
                    return "";
                }
                i2 = R.drawable.msg_mini_arrow_mediabold;
            }
            fn2 fn2Var = new fn2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                fn2Var.L = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 0);
        }
        fac facVar2 = z77Var.k;
        if (facVar2.saved_peer_id != null) {
            if (z77Var.X1() >= 0) {
                s8dVar = gg7.w1(zhf.w0).b2(Long.valueOf(z77Var.X1()));
                O0 = null;
            } else if (z77Var.X1() < 0) {
                O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-z77Var.X1()));
                s8dVar = null;
                O02 = null;
            } else {
                s8dVar = null;
                O0 = null;
            }
            O02 = O0;
        } else {
            s8d b2 = facVar2.from_id.user_id != 0 ? gg7.w1(zhf.w0).b2(Long.valueOf(z77Var.k.from_id.user_id)) : null;
            O0 = z77Var.k.from_id.chat_id != 0 ? gg7.w1(zhf.w0).O0(Long.valueOf(z77Var.k.peer_id.chat_id)) : null;
            if (O0 == null) {
                O0 = z77Var.k.from_id.channel_id != 0 ? gg7.w1(zhf.w0).O0(Long.valueOf(z77Var.k.peer_id.channel_id)) : null;
            }
            O02 = z77Var.k.peer_id.channel_id != 0 ? gg7.w1(zhf.w0).O0(Long.valueOf(z77Var.k.peer_id.channel_id)) : null;
            if (O02 == null) {
                O02 = z77Var.k.peer_id.chat_id != 0 ? gg7.w1(zhf.w0).O0(Long.valueOf(z77Var.k.peer_id.chat_id)) : null;
            }
            if (!gd2.V(O02) && !z) {
                O02 = null;
            }
            s8dVar = b2;
        }
        if (s8dVar != null) {
            if (O02 != null) {
                CharSequence charSequence2 = O02.title;
                if (gd2.c0(O02) && (g2 = gg7.w1(zhf.w0).m4.g(O02.id, z77.j2(z77Var.K1, z77Var.k, true, false))) != null) {
                    charSequence2 = xq4.j(g2, null, null);
                }
                CharSequence m = wx3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(wx3.m(iif.k(s8dVar, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = wx3.m(iif.r(s8dVar), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (O0 != null) {
            CharSequence charSequence3 = O0.title;
            if (gd2.c0(O0) && (g = gg7.w1(zhf.w0).m4.g(O0.id, z77.j2(z77Var.K1, z77Var.k, true, false))) != null) {
                charSequence3 = xq4.j(g, null, null);
            }
            charSequence = wx3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        aj4 aj4Var = this.q0;
        aj4Var.setTranslationY((1.0f - f) * (-pm.M(24.0f)));
        aj4Var.setAlpha(f);
        aj4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.e7));
        hashSet.add(Integer.valueOf(ave.N8));
        hashSet.add(Integer.valueOf(ave.W8));
        hashSet.add(Integer.valueOf(ave.X8));
        hashSet.add(Integer.valueOf(ave.w9));
        hashSet.add(Integer.valueOf(ave.v9));
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.u9));
        hashSet.add(Integer.valueOf(ave.s9));
        hashSet.add(Integer.valueOf(ave.r9));
        hashSet.add(Integer.valueOf(ave.q9));
        hashSet.add(Integer.valueOf(ave.p9));
        hashSet.add(Integer.valueOf(ave.o9));
        hashSet.add(Integer.valueOf(ave.n9));
        hashSet.add(Integer.valueOf(ave.m9));
        hashSet.add(Integer.valueOf(ave.k9));
        hashSet.add(Integer.valueOf(ave.j9));
        hashSet.add(Integer.valueOf(ave.d9));
        hashSet.add(Integer.valueOf(ave.g9));
        hashSet.add(Integer.valueOf(ave.a9));
        hashSet.add(Integer.valueOf(ave.c9));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.V8));
        hashSet.add(Integer.valueOf(ave.U8));
        hashSet.add(Integer.valueOf(ave.Q8));
        hashSet.add(Integer.valueOf(ave.P8));
        hashSet.add(Integer.valueOf(ave.O8));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.si));
        hashSet.add(Integer.valueOf(ave.ti));
        hashSet.add(Integer.valueOf(ave.E6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.kj));
        hashSet.add(Integer.valueOf(ave.ri));
        hashSet.add(Integer.valueOf(ave.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (gd2.S(zhf.w0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        qb9 qb9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            z77 z77Var = (z77) arrayList2.get(i2);
            fac facVar = z77Var.k;
            String str = z77Var.Y;
            long E0 = z77.E0(facVar);
            if (E0 < 0) {
                i = (int) (-E0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (z77Var.j1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(z77Var.j1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(z77Var);
                        if (arrayList3.size() == 0) {
                            this.n.remove(str);
                            hashMap.remove(str);
                        }
                        i2--;
                        this.S--;
                        z = true;
                    }
                }
            }
            i2++;
        }
        if (!z || (qb9Var = this.d) == null) {
            return;
        }
        qb9Var.f();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            pv pvVar = this.b;
            int childCount = pvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (pvVar.getChildAt(i3) instanceof hh3) {
                    ((hh3) pvVar.getChildAt(i3)).h0(0, true);
                }
                pvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, z77 z77Var, int i2) {
        String str;
        if (z77Var != null) {
            if (this.s0.R()) {
                this.s0.m(z77Var, view, i2);
                return;
            }
            if (view instanceof hh3) {
                this.s0.H(z77Var);
                return;
            }
            byte b = this.H.d;
            wi4 wi4Var = this.k0;
            ArrayList arrayList = this.f;
            e eVar = this.P;
            if (b == 0) {
                PhotoViewer.q0().U1(null, eVar, null);
                PhotoViewer.q0().o1(arrayList, i, 0L, 0L, 0L, wi4Var);
                this.V = PhotoViewer.q0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof mia) {
                    ((mia) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof qia) {
                    qia qiaVar = (qia) view;
                    TLRPC.Document I0 = z77Var.I0();
                    if (!qiaVar.K) {
                        if (qiaVar.J) {
                            le4.I(l5.a(zhf.w0).a).g(I0);
                            qiaVar.f(true);
                            return;
                        } else {
                            z77 message = qiaVar.getMessage();
                            message.P = true;
                            le4.I(l5.a(zhf.w0).a).a0(I0, message, 0, 0);
                            qiaVar.f(true);
                            return;
                        }
                    }
                    if (!z77Var.x()) {
                        pm.u2(z77Var, this.O, eVar);
                        return;
                    }
                    PhotoViewer.q0().U1(null, eVar, null);
                    int indexOf = arrayList.indexOf(z77Var);
                    if (indexOf >= 0) {
                        PhotoViewer.q0().U1(null, eVar, null);
                        PhotoViewer.q0().o1(arrayList, indexOf, 0L, 0L, 0L, wi4Var);
                        this.V = PhotoViewer.q0().c;
                        return;
                    } else {
                        ArrayList t = zo6.t(z77Var);
                        PhotoViewer.q0().U1(null, eVar, null);
                        PhotoViewer.q0().o1(t, 0, 0L, 0L, 0L, wi4Var);
                        this.V = PhotoViewer.q0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    mfc mfcVar = z77Var.k.media;
                    tcd tcdVar = mfcVar != null ? mfcVar.webpage : null;
                    if (tcdVar == null || (tcdVar instanceof fdd)) {
                        str = null;
                    } else {
                        if (tcdVar.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(z77Var) == null) {
                                eVar.createArticleViewer(false).L(z77Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = tcdVar.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            px3.D0(this.P, z77Var, this.k0, tcdVar.site_name, tcdVar.description, tcdVar.url, tcdVar.embed_url, tcdVar.embed_width, tcdVar.embed_height, -1, false);
                            return;
                        }
                        str = tcdVar.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((tia) view).I;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
    }

    public final void f(z77 z77Var, View view, int i) {
        if (!this.s0.R()) {
            this.s0.j();
        }
        if (this.s0.R()) {
            this.s0.m(z77Var, view, i);
        }
    }

    public final void g(String str) {
        if (pm.I3(str)) {
            sk.n0(this.P, str, true, true);
        } else {
            j4h.u(this.O, str);
        }
    }

    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        arrayList.add(new dwe(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b5));
        arrayList.add(new dwe(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        int i = ave.c7;
        pv pvVar = this.b;
        arrayList.add(new dwe(pvVar, TLObject.FLAG_13, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.e7;
        arrayList.add(new dwe(pvVar, TLObject.FLAG_14, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(pvVar, 8, new Class[]{qia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (cwe) null, ave.ij));
        arrayList.add(new dwe(pvVar, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(pvVar, TLObject.FLAG_13, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(pvVar, TLObject.FLAG_14, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(pvVar, TLObject.FLAG_13, new Class[]{tia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(pvVar, TLObject.FLAG_14, new Class[]{tia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        r5b r5bVar = this.c;
        arrayList.add(new dwe(r5bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
        arrayList.add(new dwe(r5bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Runnable, ti4] */
    public final void h(final long j, final long j2, final long j3, final long j4, final yj4 yj4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (yj4Var == null ? (byte) -1 : yj4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.H = yj4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        ti4 ti4Var = this.e;
        if (ti4Var != null) {
            pm.r(ti4Var);
        }
        bt3 bt3Var = this.j0;
        pm.r(bt3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.h0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.g0;
        r5b r5bVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (yj4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.Q = true;
            r5bVar.setVisibility(0);
            qb9 qb9Var = this.d;
            if (qb9Var != null) {
                qb9Var.f();
            }
            this.T++;
            pv pvVar = this.b;
            if (pvVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                pvVar.getPinnedHeader().setAlpha(0.0f);
            } else {
                arrayList = arrayList4;
            }
            arrayList3.clear();
            arrayList2.clear();
            if (!z4) {
                return;
            }
        } else if (z2 && !arrayList4.isEmpty()) {
            return;
        } else {
            arrayList = arrayList4;
        }
        this.Q = true;
        qb9 qb9Var2 = this.d;
        if (qb9Var2 != null) {
            qb9Var2.f();
        }
        if (!z5) {
            bt3Var.run();
            r5bVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            zi4 zi4Var = this.l0;
            if (zi4Var != null) {
                ((ri3) zi4Var).i(false, null, null, false);
            }
        }
        final int i = this.T + 1;
        this.T = i;
        final int i2 = zhf.w0;
        ?? r0 = new Runnable() { // from class: ti4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                final yj4 yj4Var2;
                long j6;
                int i3;
                int i4;
                int i5;
                oee oeeVar;
                final hj4 hj4Var = hj4.this;
                ArrayList arrayList5 = hj4Var.f;
                long j7 = j;
                long j8 = j2;
                final String str5 = str2;
                yj4 yj4Var3 = yj4Var;
                int i6 = i2;
                long j9 = j3;
                long j10 = j4;
                final boolean z6 = z5;
                ArrayList arrayList6 = null;
                if (j7 == 0 || j8 != 0) {
                    j5 = j7;
                    boolean isEmpty = TextUtils.isEmpty(str5);
                    boolean z7 = z;
                    if (isEmpty) {
                        yj4Var2 = yj4Var3;
                        j6 = j9;
                        i3 = i6;
                        i4 = z7 ? 1 : 0;
                        i5 = 20;
                    } else {
                        ArrayList arrayList7 = new ArrayList();
                        j6 = j9;
                        yj4Var2 = yj4Var3;
                        i3 = i6;
                        i5 = 20;
                        wi7.c0(i6).R0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    oee oeeVar2 = new oee();
                    oeeVar2.limit = i5;
                    oeeVar2.q = str5;
                    oeeVar2.filter = yj4Var2 == null ? new ric((byte) 2) : yj4Var2.e;
                    oeeVar2.community = gg7.w1(i3).j1(j8);
                    if (j6 > 0) {
                        oeeVar2.min_date = (int) (j6 / 1000);
                    }
                    if (j10 > 0) {
                        oeeVar2.max_date = (int) (j10 / 1000);
                    }
                    if (z6 && str5.equals(hj4Var.x) && !arrayList5.isEmpty()) {
                        z77 z77Var = (z77) c50.g(1, arrayList5);
                        oeeVar2.offset_id = z77Var.j1();
                        oeeVar2.offset_rate = hj4Var.w;
                        oeeVar2.offset_peer = gg7.w1(i3).n1(z77.G1(z77Var.k.peer_id));
                    } else {
                        oeeVar2.offset_rate = 0;
                        oeeVar2.offset_id = 0;
                        oeeVar2.offset_peer = new p4c();
                    }
                    oeeVar2.flags |= 1;
                    oeeVar2.folder_id = i4;
                    oeeVar = oeeVar2;
                } else {
                    lee leeVar = new lee();
                    leeVar.q = str5;
                    leeVar.limit = 20;
                    leeVar.filter = yj4Var3 == null ? new ric((byte) 2) : yj4Var3.e;
                    leeVar.peer = gg7.w1(l5.a(i6).a).n1(j7);
                    j5 = j7;
                    if (j9 > 0) {
                        leeVar.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        leeVar.max_date = (int) (j10 / 1000);
                    }
                    if (z6 && str5.equals(hj4Var.x) && !arrayList5.isEmpty()) {
                        leeVar.offset_id = ((z77) c50.g(1, arrayList5)).j1();
                    } else {
                        leeVar.offset_id = 0;
                    }
                    yj4Var2 = yj4Var3;
                    j6 = j9;
                    i3 = i6;
                    oeeVar = leeVar;
                }
                final ArrayList arrayList8 = arrayList6;
                hj4Var.x = str5;
                hj4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                ak4.K1(hj4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i7 = i;
                final long j11 = j5;
                final long j12 = j6;
                final int i8 = i3;
                connectionsManager.sendRequestTyped(oeeVar, new rjf() { // from class: ui4
                    @Override // rjf
                    public final void a(Object obj, Object obj2) {
                        final pnd pndVar = (pnd) obj;
                        final jxb jxbVar = (jxb) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i9 = i8;
                        final String str6 = str5;
                        if (jxbVar == null) {
                            int size = pndVar.messages.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                z77 z77Var2 = new z77(i9, pndVar.messages.get(i10), false, true);
                                z77Var2.a6(str6, true);
                                arrayList10.add(z77Var2);
                            }
                        }
                        final hj4 hj4Var2 = hj4.this;
                        final int i11 = i7;
                        final boolean z8 = z6;
                        final yj4 yj4Var4 = yj4Var2;
                        final long j13 = j11;
                        final long j14 = j12;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        pm.h3(new Runnable() { // from class: vi4
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:109:0x02d3  */
                            /* JADX WARN: Type inference failed for: r12v12 */
                            /* JADX WARN: Type inference failed for: r12v13, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r12v16 */
                            /* JADX WARN: Type inference failed for: r16v0 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2 */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run() {
                                String str7;
                                View view;
                                int i12;
                                ?? r12;
                                zi4 zi4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                hj4 hj4Var3 = hj4.this;
                                xc xcVar = hj4Var3.a0;
                                st stVar = hj4Var3.b0;
                                ArrayList arrayList15 = hj4Var3.n;
                                SparseArray sparseArray2 = hj4Var3.h;
                                ArrayList arrayList16 = hj4Var3.h0;
                                HashMap hashMap = hj4Var3.r;
                                ArrayList arrayList17 = hj4Var3.g0;
                                ArrayList arrayList18 = hj4Var3.f;
                                pv pvVar2 = hj4Var3.b;
                                r5b r5bVar2 = hj4Var3.c;
                                if (i11 != hj4Var3.T) {
                                    return;
                                }
                                hj4Var3.Q = false;
                                if (jxbVar != null) {
                                    ysa ysaVar = r5bVar2.d;
                                    aa6 aa6Var = r5bVar2.e;
                                    ysaVar.setText(rf6.M0(2131745329, null));
                                    aa6Var.setVisibility(0);
                                    aa6Var.setText(rf6.M0(2131745336, null));
                                    r5bVar2.e(false, true);
                                    return;
                                }
                                r5bVar2.e(false, true);
                                ysa ysaVar2 = r5bVar2.d;
                                aa6 aa6Var2 = r5bVar2.e;
                                pnd pndVar2 = pndVar;
                                hj4Var3.w = pndVar2.next_rate;
                                int i13 = i9;
                                wi7.c0(i13).s1(pndVar2.users, pndVar2.chats, true, true);
                                gg7.w1(i13).o4(pndVar2.users, false);
                                gg7.w1(i13).h4(pndVar2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                hj4Var3.S = pndVar2.count;
                                String str8 = str6;
                                hj4Var3.U = str8;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    boolean z10 = z9;
                                    z77 z77Var3 = (z77) arrayList19.get(i14);
                                    ArrayList arrayList20 = arrayList19;
                                    String str9 = z77Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str9);
                                    int i15 = i14;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str9, arrayList13);
                                        arrayList15.add(str9);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(z77Var3);
                                    arrayList18.add(z77Var3);
                                    sparseArray2.put(z77Var3.j1(), z77Var3);
                                    if (PhotoViewer.q0().W0()) {
                                        PhotoViewer q0 = PhotoViewer.q0();
                                        int i16 = hj4Var3.V;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = q0.a7;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = q0.b7;
                                        if (i16 == q0.c) {
                                            if (sparseArrayArr[0].indexOfKey(z77Var3.j1()) < 0) {
                                                if (q0.S5) {
                                                    arrayList22.add(z77Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, z77Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(z77Var3.j1(), z77Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            q0.R5[r16] = arrayList22.size() == q0.L5 ? true : r16;
                                            q0.N1();
                                        }
                                    } else {
                                        arrayList14 = arrayList15;
                                        sparseArray = sparseArray2;
                                    }
                                    i14 = i15 + 1;
                                    arrayList19 = arrayList20;
                                    z9 = z10;
                                    arrayList15 = arrayList14;
                                    sparseArray2 = sparseArray;
                                }
                                boolean z11 = z9;
                                if (arrayList18.size() > hj4Var3.S) {
                                    hj4Var3.S = arrayList18.size();
                                }
                                hj4Var3.R = arrayList18.size() >= hj4Var3.S;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                yj4 yj4Var5 = yj4Var4;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str7 = str8;
                                } else if (yj4Var5 != null) {
                                    if (TextUtils.isEmpty(hj4Var3.U)) {
                                        str7 = str8;
                                        if (j13 == 0 && j14 == 0) {
                                            ysaVar2.setText(rf6.M0(2131745330, null));
                                            byte b2 = yj4Var5.d;
                                            String M0 = b2 == 1 ? rf6.M0(2131745335, null) : b2 == 0 ? rf6.M0(2131745333, null) : b2 == 2 ? rf6.M0(2131745334, null) : b2 == 3 ? rf6.M0(2131745332, null) : rf6.M0(2131745331, null);
                                            aa6Var2.setVisibility(0);
                                            aa6Var2.setText(M0);
                                        }
                                    } else {
                                        str7 = str8;
                                    }
                                    ysaVar2.setText(rf6.M0(2131745329, null));
                                    aa6Var2.setVisibility(0);
                                    aa6Var2.setText(rf6.M0(2131745336, null));
                                } else {
                                    str7 = str8;
                                    ysaVar2.setText(rf6.M0(2131745329, null));
                                    aa6Var2.setVisibility(8);
                                }
                                if (yj4Var5 != null) {
                                    byte b3 = yj4Var5.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            hj4Var3.d = hj4Var3.c0;
                                        } else if (b3 == 2) {
                                            hj4Var3.d = hj4Var3.d0;
                                        } else if (b3 == 3) {
                                            hj4Var3.d = hj4Var3.e0;
                                        } else if (b3 == 5) {
                                            hj4Var3.d = hj4Var3.f0;
                                        }
                                    } else if (TextUtils.isEmpty(hj4Var3.U)) {
                                        hj4Var3.d = stVar;
                                    } else {
                                        hj4Var3.d = xcVar;
                                    }
                                } else {
                                    hj4Var3.d = xcVar;
                                }
                                vb9 adapter = pvVar2.getAdapter();
                                qb9 qb9Var3 = hj4Var3.d;
                                if (adapter != qb9Var3) {
                                    pvVar2.setAdapter(qb9Var3);
                                }
                                if (z11) {
                                    view = null;
                                    i12 = 0;
                                } else {
                                    arrayList17.clear();
                                    ArrayList arrayList23 = arrayList11;
                                    if (arrayList23 != null) {
                                        arrayList17.addAll(arrayList23);
                                    }
                                    if (str7 != null && str7.length() >= 3 && (rf6.M0(2131745430, null).toLowerCase().startsWith(str7) || "saved messages".startsWith(str7))) {
                                        for (int i17 = 0; i17 < arrayList17.size(); i17++) {
                                            if (!(arrayList17.get(i17) instanceof s8d) || zhf.h(zhf.w0).f().id != ((s8d) arrayList17.get(i17)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, zhf.h(zhf.w0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        hj4Var3.i0 = r12;
                                        if (str7 != null || str7.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (rf6.M0(2131754103, null).toLowerCase().startsWith(str7) || "archive".startsWith(str7)) {
                                                hj4Var3.i0 = true;
                                            }
                                        }
                                        zi4Var2 = hj4Var3.l0;
                                        i12 = r12;
                                        if (zi4Var2 != null) {
                                            ((ri3) zi4Var2).i(TextUtils.isEmpty(hj4Var3.U), arrayList17, arrayList16, hj4Var3.i0);
                                            i12 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    hj4Var3.i0 = r12;
                                    if (str7 != null) {
                                    }
                                    view = null;
                                    zi4Var2 = hj4Var3.l0;
                                    i12 = r12;
                                    if (zi4Var2 != null) {
                                    }
                                }
                                int i18 = -1;
                                View view2 = view;
                                for (int i19 = i12; i19 < size2; i19++) {
                                    View childAt = pvVar2.getChildAt(i19);
                                    if (childAt instanceof zm4) {
                                        i18 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    pvVar2.removeView(view2);
                                }
                                if ((hj4Var3.o0.getVisibility() == 0 && pvVar2.getChildCount() == 0) || (pvVar2.getAdapter() != stVar && view2 != null)) {
                                    hj4Var3.getViewTreeObserver().addOnPreDrawListener(new v32(hj4Var3, (zm4) view2, i18, b));
                                }
                                hj4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        pm.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        xi4 xi4Var = this.o0;
        if (yj4Var == null) {
            xi4Var.setViewType(1);
            return;
        }
        byte b = yj4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.M)) {
                xi4Var.setViewType(2);
                return;
            } else {
                xi4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            xi4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            xi4Var.setViewType(4);
        } else if (b == 2) {
            xi4Var.setViewType(5);
        }
    }

    public final void i(zi4 zi4Var, boolean z) {
        this.l0 = zi4Var;
        if (!z || zi4Var == null) {
            return;
        }
        ArrayList arrayList = this.g0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((ri3) zi4Var).i(false, arrayList, this.h0, this.i0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        pv pvVar = this.b;
        if (z) {
            pvVar.y1(0, i, 0, i2);
        } else {
            pvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = zhf.w0;
        this.u0 = i;
        ws7.f(i).b(this, ws7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.u0).n(this, ws7.r4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qb9 qb9Var;
        byte b = this.s;
        byte b2 = 3;
        if (pm.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (qb9Var = this.d) == this.b0) {
            this.v0 = true;
            qb9Var.f();
            this.v0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.v0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(en0 en0Var) {
        hn0 hn0Var = new hn0(null);
        hn0Var.e = new fz((byte) 20);
        hn0Var.f(385875968, 402653183);
        hn0Var.e(385875968, 402653183);
        hn0Var.d(0, 0);
        hn0Var.f = 1.0f;
        hn0Var.h = 1.0f;
        aj4 aj4Var = this.q0;
        cn0 c = en0Var.c(aj4Var, hn0Var, false);
        aj4Var.b = c;
        c.s(pm.M(11.5f));
        aj4Var.b.r(pm.M(5.0f));
    }

    public void setChatPreviewDelegate(h1a h1aVar) {
        this.m0 = h1aVar;
    }

    public void setUiCallback(gj4 gj4Var) {
        this.s0 = gj4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override // tue
    public final void updateColors() {
        try {
            aj4 aj4Var = this.q0;
            if (aj4Var != null) {
                aj4Var.updateColors();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
