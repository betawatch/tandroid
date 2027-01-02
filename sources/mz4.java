// default package

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mz4 extends nz0 implements fq7 {
    public static mz4 r2;
    public final boolean R1;
    public final m7g S1;
    public final qg2 T1;
    public final g09 U1;
    public mm2 V1;
    public mm2 W1;
    public mm2 X1;
    public final LinkedHashMap Y1;
    public final e61 Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public jgf h2;
    public final boolean i2;
    public String j2;
    public int k2;
    public boolean l2;
    public int m2;
    public int n2;
    public final sja o2;
    public final t15 p2;
    public final dz4 q2;

    public mz4(Context context, int i, boolean z, m7g m7gVar, qg2 qg2Var, g09 g09Var, ave aveVar) {
        super(context, (e) null, true, false, aveVar);
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.Y1 = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.a2 = arrayList;
        HashMap hashMap = new HashMap();
        this.b2 = hashMap;
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.d2 = arrayList3;
        this.e2 = new ArrayList();
        this.f2 = new ArrayList();
        this.g2 = new ArrayList();
        this.k2 = -1;
        this.q2 = new dz4(this, (byte) 0);
        this.a = i;
        this.R1 = z;
        this.S1 = qg2Var != null ? null : m7gVar;
        this.T1 = qg2Var;
        this.U1 = g09Var;
        this.t1 = 0.35f;
        int i2 = eve.U6;
        q0(i2);
        G(i2);
        pm.F2(this.n1);
        this.u1 = false;
        wh0 wh0Var = new wh0(this.Y0, new ix4((Object) this, (byte) 2));
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, 0, i3, 0);
        this.m1.z1();
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        this.m1.setOnScrollListener(new un2(this, (byte) 17));
        this.m1.addOnLayoutChangeListener(new fl1(this, (byte) 4));
        this.m1.setOnItemClickListener(new ws((Object) this, (Object) g09Var, (Object) qg2Var, (byte) 1));
        sja sjaVar = new sja(context, aveVar);
        this.o2 = sjaVar;
        sjaVar.setBackButtonImage(R.drawable.ic_ab_back);
        sjaVar.setTitle(F0());
        if (qg2Var != null) {
            sjaVar.setSubtitle(null);
        }
        sjaVar.setActionBarMenuOnItemClick(new yf2(this, (byte) 21));
        zja a = sjaVar.E().a(2, R.drawable.outline_header_search);
        a.setContentDescription(md6.M0(2131745365, null));
        a.O();
        a.H0 = new m30(this, (byte) 11);
        sjaVar.setSearchFieldHint(md6.M0(2131745365, null));
        wh0Var.j((FrameLayout) this.b, this.m1, sjaVar, aveVar);
        int i4 = this.v0;
        pm.A3(sjaVar, i4, 0, i4, 0);
        t15 b = wh0Var.b(sjaVar);
        this.p2 = b;
        sjaVar.setBackground(b);
        this.Y0.i(this.b);
        if (qg2Var != null) {
            int M = pm.M(72.0f);
            a89 a89Var2 = this.m1;
            int i5 = this.v0;
            a89Var2.setPadding(i5, 0, i5, M);
            this.m1.setClipToPadding(false);
            xy1 xy1Var = new xy1(context);
            xy1Var.setupColorKey(i2);
            xy1Var.setFadeZoneBottom(M);
            xy1Var.setFadeHeightBottom(pm.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.v0;
            viewGroup.addView(xy1Var, f2i.f(72.0f, -1, 80, i6, 0, i6, 0));
            e61 g = dja.g(24, aveVar, context, true);
            this.Z1 = g;
            g.setShowZero(false);
            g.i((String) qg2Var.c, false, true);
            g.setOnClickListener(new gz4(this, (byte) 0));
            this.b.addView(g, f2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(12.0f)));
            g.c(linkedHashMap.size(), false);
            g.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(wu2.r(i).i0);
        hashMap.putAll(wu2.r(i).k0);
        arrayList2.addAll(wu2.r(i).l0);
        arrayList3.addAll(ut6.e0(i).m1);
        if (!z && qg2Var == null && g09Var == null) {
            z2 = true;
            cp0.l(i, null, new ez4(this, 1 == true ? 1 : 0));
            z3 = false;
            nva.v(i, false).U();
        } else {
            z2 = true;
            z3 = false;
        }
        this.i2 = z2;
        this.h2.O(z3);
    }

    public static SpannableStringBuilder X0(int i, String str) {
        int length = str.length();
        int i2 = length - 8;
        int i3 = length - 4;
        String[] strArr = {str.substring(0, 4), str.substring(4, 8), str.substring(8, 10).concat(str.substring(length - 10, i2)), str.substring(i2, i3), str.substring(i3, length)};
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i4 = 0;
        while (i4 < 5) {
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) strArr[i4]);
            spannableStringBuilder.setSpan(new hz4(i, i4 == 2), length2, spannableStringBuilder.length(), 33);
            i4++;
        }
        return spannableStringBuilder;
    }

    public static boolean Z0(Intent intent) {
        String path;
        Uri data = intent.getData();
        if (data != null && data.getScheme() != null) {
            String scheme = data.getScheme();
            if (scheme.equals("http") || scheme.equals("https")) {
                String lowerCase = data.getHost() == null ? "" : data.getHost().toLowerCase();
                if ((lowerCase.equals("telegram.me") || lowerCase.equals("t.me") || lowerCase.equals("telegram.dog")) && (path = data.getPath()) != null && path.startsWith("/premium_multigift")) {
                    c1(false, null);
                    return true;
                }
            } else if (scheme.equals("tg")) {
                String uri = data.toString();
                if (uri.startsWith("tg:premium_multigift") || uri.startsWith("tg://premium_multigift")) {
                    c1(false, null);
                    return true;
                }
            }
        }
        return false;
    }

    public static mz4 b1(e eVar, boolean z, m7g m7gVar, qg2 qg2Var) {
        if (eVar == null || eVar.getContext() == null) {
            return null;
        }
        mz4 mz4Var = r2;
        if (mz4Var != null) {
            return mz4Var;
        }
        mz4 mz4Var2 = new mz4(eVar.getContext(), eVar.getCurrentAccount(), z, m7gVar, qg2Var, null, eVar.getResourceProvider());
        if (!pm.S1() && !pm.w1(eVar)) {
            mz4Var2.U(eVar);
        }
        eVar.showDialog(mz4Var2);
        r2 = mz4Var2;
        return mz4Var2;
    }

    public static mz4 c1(boolean z, m7g m7gVar) {
        return b1(LaunchActivity.R(), z, m7gVar, null);
    }

    public static void d1(m7g m7gVar) {
        c1(true, m7gVar);
    }

    public static int f1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(zef.E(null));
            i = pm.M(12.0f);
        } else {
            i = 0;
        }
        if (str == null) {
            return i;
        }
        arrayList.add(zef.v(str));
        return pm.M(40.0f) + i;
    }

    @Override // ny0
    public final void C() {
        super.C();
        r2 = null;
        pm.r(this.q2);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, false, new zu4((Object) this, (byte) 2), this.K0);
        this.h2 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        qg2 qg2Var = this.T1;
        if (qg2Var != null) {
            return (String) qg2Var.b;
        }
        g09 g09Var = this.U1;
        if (g09Var != null) {
            return (String) g09Var.d;
        }
        return md6.M0(this.R1 ? 2131749278 : 2131749272, null);
    }

    @Override // nz0
    public final void J0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size != this.m2) {
            this.m2 = size;
            this.n2 = 0;
        }
        int max = Math.max(this.n2, this.p1);
        this.n2 = max;
        this.p1 = max;
    }

    @Override // nz0
    public final void N0(Canvas canvas, View view) {
        g1();
        super.N0(canvas, view);
    }

    public final void U0(ArrayList arrayList, HashSet hashSet) {
        rd7 w1 = rd7.w1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = pth.n((ylc) obj);
            if (n != 0 && hashSet.add(Long.valueOf(n))) {
                if (n < 0) {
                    jlb O0 = w1.O0(Long.valueOf(-n));
                    if (this.U1 != null && O0 != null && lc2.V(O0)) {
                        this.f2.add(O0);
                    }
                } else {
                    w8d b2 = w1.b2(Long.valueOf(n));
                    if (b2 != null) {
                        this.e2.add(b2);
                    }
                }
            }
        }
    }

    public final int V0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        qg2 qg2Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            w8d w8dVar = (w8d) obj;
            if (w8dVar != null && !w8dVar.bot && !hif.C(w8dVar.id) && ((qg2Var = this.T1) == null || (!w8dVar.self && !hif.z(w8dVar)))) {
                if (z) {
                    i2 += f1(str, arrayList);
                    z = false;
                }
                if (qg2Var != null) {
                    boolean containsKey = this.Y1.containsKey(Long.valueOf(w8dVar.id));
                    int i4 = jz4.b;
                    zef M = zef.M(jz4.class);
                    M.d = i;
                    M.y = w8dVar.id;
                    M.H = w8dVar;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    sf3 sf3Var = (str2 == null && this.U1 == null) ? new sf3(this, w8dVar, (byte) 22) : null;
                    int i5 = lz4.b;
                    zef M2 = zef.M(lz4.class);
                    M2.d = i;
                    M2.y = w8dVar.id;
                    M2.H = w8dVar;
                    M2.n = str2;
                    M2.E = sf3Var;
                    arrayList.add(M2);
                }
                i2 += pm.M(56.0f);
            }
        }
        return i2;
    }

    @Override // ny0
    public final void W(Configuration configuration) {
        this.h2.O(false);
    }

    public final mm2 W0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        mm2 mm2Var = new mm2(eve.I(pm.M(40.0f), i2), mutate);
        int M = pm.M(24.0f);
        int M2 = pm.M(24.0f);
        mm2Var.e = M;
        mm2Var.f = M2;
        return mm2Var;
    }

    public final float Y0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            a89 a89Var = this.m1;
            if (i >= a89Var.getChildCount()) {
                return f;
            }
            View childAt = a89Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return a89Var.getY() + childAt.getY();
            }
            if (U > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void a1(String str) {
        if (TextUtils.equals(this.j2, str)) {
            return;
        }
        this.j2 = str;
        dz4 dz4Var = this.q2;
        pm.r(dz4Var);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
        this.e2.clear();
        this.f2.clear();
        if (!TextUtils.isEmpty(this.j2)) {
            this.k2 = 0;
            pm.i3(dz4Var, 350L);
        }
        this.h2.O(true);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V2) {
            dismiss();
            return;
        }
        if (i == jq7.N) {
            ArrayList arrayList = this.a2;
            if (arrayList.isEmpty()) {
                wu2 r = wu2.r(this.a);
                arrayList.addAll(r.i0);
                this.b2.putAll(r.k0);
                this.c2.addAll(r.l0);
                this.h2.O(true);
                return;
            }
            return;
        }
        if (i != jq7.U0) {
            if (i == jq7.G0) {
                this.h2.O(true);
            }
        } else {
            ArrayList arrayList2 = this.d2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(ut6.e0(this.a).m1);
                this.h2.O(true);
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        pm.x1(this.o2);
        super.dismiss();
    }

    public final void e1(long j) {
        pm.x1(this.o2);
        xjf xjfVar = (xjf) this.U1.e;
        if (xjfVar != null) {
            xjfVar.a(Long.valueOf(j));
        }
    }

    public final void g1() {
        float Y0 = Y0();
        if (Y0 == Float.MAX_VALUE) {
            Y0 = this.m1.getHeight();
        }
        float max = Math.max(0.0f, Y0 - pm.m);
        this.o2.setTranslationY(max);
        this.p2.setAlpha((int) (Utilities.l(1.0f - (max / pm.M(24.0f))) * 255.0f));
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        if (this.V1 == null && this.W1 == null && this.X1 == null) {
            return;
        }
        this.X1 = null;
        this.W1 = null;
        this.V1 = null;
        this.h2.O(false);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7 f = jq7.f(this.a);
        f.b(this, jq7.V2);
        f.b(this, jq7.G0);
        f.b(this, jq7.N);
        f.b(this, jq7.U0);
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        if (this.o2.S()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7 f = jq7.f(this.a);
        f.n(this, jq7.V2);
        f.n(this, jq7.G0);
        f.n(this, jq7.N);
        f.n(this, jq7.U0);
    }
}
