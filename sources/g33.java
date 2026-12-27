// default package

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g33 extends e11 implements zf4 {
    public static final /* synthetic */ int l2 = 0;
    public final ag4 R1;
    public final bp0 S1;
    public final HashMap T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public String W1;
    public kce X1;
    public final y71 Y1;
    public final w8 Z1;
    public final dr0 a2;
    public final lz4 b2;
    public final kh5 c2;
    public final HashMap d2;
    public jb5 e2;
    public int f2;
    public final int g2;
    public final FrameLayout h2;
    public HashSet i2;
    public final Rect j2;
    public ap5 k2;

    public g33(Context context, bqd bqdVar) {
        super(2, 0, bqdVar, context, true);
        c93 c93Var = c93.h;
        this.R1 = new ag4(3, this, c93Var, 350L);
        this.S1 = new bp0(4, this, c93Var, 320L, false);
        this.T1 = new HashMap();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.d2 = new HashMap();
        this.j2 = new Rect();
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.u1 = false;
        this.g2 = wp7.w1(this.a).r4.Y.f();
        an.T(getWindow());
        pn9 pn9Var = this.m1;
        int i = this.v0;
        pn9Var.setPadding(i, 0, i, an.M(68.0f) + an.n);
        this.m1.setClipToPadding(false);
        byte b = 5;
        this.m1.l(new ss2(this, b));
        this.m1.setOnItemClickListener(new d33(this, bqdVar, context));
        y71 y71Var = new y71(bqdVar, context, true);
        this.Y1 = y71Var;
        y71Var.f();
        y71Var.setCountFilled(true);
        y71Var.setText(oo6.M0(2131745508, null));
        y71Var.setOnClickListener(new a33(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.Z1 = w8Var;
        hrd.X(w8Var, fqd.Bi, bqdVar);
        w8Var.setText(oo6.M0(2131745508, null));
        w8Var.setTypeface(an.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        w8Var.setVisibility(8);
        y4h.a(w8Var);
        this.n1.y().addView(w8Var, hyg.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new a33(this, (byte) 1));
        hz4 hz4Var = new hz4(context, bqdVar);
        String M0 = oo6.M0(2131746691, null);
        n7 n7Var = hz4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 16));
        lz4 lz4Var = new lz4(context, this.a);
        this.b2 = lz4Var;
        lz4Var.setDelegate(new b33(this));
        dr0 dr0Var = new dr0(this, bqdVar, context);
        this.a2 = dr0Var;
        int i2 = this.v0;
        dr0Var.setPadding(i2, 0, i2, 0);
        dr0Var.addView(hz4Var, hyg.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        dr0Var.addView(lz4Var, hyg.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        kh5 kh5Var = new kh5(18, bqdVar, context);
        this.c2 = kh5Var;
        kh5Var.setTranslationY(an.M(48.0f));
        kh5Var.b(oo6.M0(2131745372, null), oo6.M0(2131751380, null), new a33(this, (byte) 2));
        dr0Var.addView(kh5Var, hyg.e(-1, 32, 48));
        this.b.addView(dr0Var, hyg.e(-1, q28.s3, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(an.M(10.0f) + this.v0, an.M(10.0f), an.M(10.0f) + this.v0, an.M(10.0f) + an.n);
        frameLayout.addView(y71Var, hyg.c(48.0f, -1));
        this.b.addView(frameLayout, hyg.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        frameLayout2.setTranslationY((-an.n) - an.M(68.0f));
        this.b.addView(frameLayout2, hyg.e(-1, q28.f2, 80));
        kh3 kh3Var = new kh3();
        kh3Var.n(350L);
        kh3Var.o(c93Var);
        kh3Var.C = false;
        kh3Var.m = false;
        this.m1.setItemAnimator(kh3Var);
        this.m1.i(new e33(this, bqdVar));
        xi2 xi2Var = new xi2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
        l1d l1dVar = new l1d();
        l1dVar.lang_code = oo6.D0().B != null ? oo6.D0().B.c() : Locale.getDefault().getCountry();
        connectionsManager.sendRequest(l1dVar, new sg(xi2Var, b));
        uz0 uz0Var = this.c;
        b33 b33Var = new b33(this);
        WeakHashMap weakHashMap = dme.a;
        vle.i(uz0Var, b33Var);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new gc2(this, (byte) 13), this.K0);
        this.X1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i != 3) {
            if (i == 4) {
                py4.d(this.Z1, f);
            }
        } else {
            U0();
            this.c2.setTranslationY(an.M(48.0f) + f);
            this.a2.invalidate();
        }
    }

    public final void U0() {
        int M = an.M(56.0f) + a.getCurrentActionBarHeight() + an.m + ((int) this.R1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - an.n) - an.M(34.0f);
        Rect rect = this.j2;
        boolean z = (rect.top == M && rect.bottom == measuredHeight) ? false : true;
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        pn9 pn9Var = this.m1;
        pn9Var.setClipBounds(rect);
        if (z) {
            pn9Var.invalidate();
        }
    }

    public final void V0() {
        pn9 pn9Var;
        float f = an.q.y;
        int i = 0;
        while (true) {
            pn9Var = this.m1;
            if (i >= pn9Var.getChildCount()) {
                break;
            }
            View childAt = pn9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + an.m, f + an.M(8.0f));
        dr0 dr0Var = this.a2;
        if (dr0Var.getTranslationY() != max) {
            dr0Var.setTranslationY(max);
            pn9Var.invalidate();
        }
    }

    public final void W0(Pair pair) {
        Map map = (Map) pair.first;
        HashMap hashMap = this.T1;
        hashMap.putAll(map);
        Collection collection = (Collection) pair.second;
        ArrayList arrayList = this.U1;
        arrayList.addAll(collection);
        Map.-EL.forEach(hashMap, new c33(this, (byte) 0));
        HashSet hashSet = this.i2;
        HashMap hashMap2 = this.d2;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        r8 = null;
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    for (TLRPC.TL_help_country tL_help_country : (List) hashMap.get((String) obj)) {
                        if (TextUtils.equals(str, tL_help_country.iso2)) {
                            break;
                        }
                    }
                }
                if (tL_help_country != null) {
                    ap5 ap5Var = new ap5(getContext(), tL_help_country);
                    ap5Var.setOnClickListener(new a33(this, (byte) 3));
                    this.b2.a(ap5Var);
                    hashMap2.put(tL_help_country.iso2, ap5Var);
                }
            }
        }
        this.X1.O(true);
        this.Y1.c(hashMap2.size(), true);
    }

    public final void X0(View view) {
        ap5 ap5Var = (ap5) view;
        if (!ap5Var.H) {
            ap5 ap5Var2 = this.k2;
            if (ap5Var2 != null) {
                ap5Var2.a();
            }
            this.k2 = ap5Var;
            ap5Var.b();
            return;
        }
        this.k2 = null;
        this.b2.c(ap5Var);
        String countryIso2 = ap5Var.getCountryIso2();
        HashMap hashMap = this.d2;
        hashMap.remove(countryIso2);
        this.Y1.c(hashMap.size(), true);
        this.X1.O(true);
    }

    @Override // d01
    public final void Y() {
        U0();
        V0();
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
