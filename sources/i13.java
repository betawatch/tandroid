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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i13 extends wz0 implements qb4 {
    public static final /* synthetic */ int i2 = 0;
    public final rb4 O1;
    public final on0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public vjc U1;
    public final o61 V1;
    public final w8 W1;
    public final sp0 X1;
    public final tu4 Y1;
    public final yb5 Z1;
    public final HashMap a2;
    public bw9 b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public lj5 h2;

    public i13(Context context, cyb cybVar) {
        super(cybVar, context, true);
        f73 f73Var = f73.h;
        this.O1 = new rb4(3, this, f73Var, 350L);
        this.P1 = new on0(4, this, f73Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = oj7.s1(this.a).n4.U.f();
        bm.T(getWindow());
        gg9 gg9Var = this.j1;
        int i = this.s0;
        gg9Var.setPadding(i, 0, i, bm.M(68.0f) + bm.n);
        this.j1.setClipToPadding(false);
        this.j1.k(new br2(this, (byte) 4));
        this.j1.setOnItemClickListener(new f13(this, cybVar, context));
        o61 o61Var = new o61(cybVar, context, true);
        this.V1 = o61Var;
        o61Var.f();
        o61Var.setCountFilled(true);
        o61Var.setText(ki6.M0(2131745586, null));
        o61Var.setOnClickListener(new c13(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.W1 = w8Var;
        izb.X(w8Var, gyb.Bi, cybVar);
        w8Var.setText(ki6.M0(2131745586, null));
        w8Var.setTypeface(bm.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        w8Var.setVisibility(8);
        v9f.a(w8Var);
        this.k1.x().addView(w8Var, l3f.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new c13(this, (byte) 1));
        pu4 pu4Var = new pu4(context, cybVar);
        String M0 = ki6.M0(2131746769, null);
        n7 n7Var = pu4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 15));
        tu4 tu4Var = new tu4(context, this.a);
        this.Y1 = tu4Var;
        tu4Var.setDelegate(new d13(this));
        sp0 sp0Var = new sp0(this, cybVar, context);
        this.X1 = sp0Var;
        int i3 = this.s0;
        sp0Var.setPadding(i3, 0, i3, 0);
        sp0Var.addView(pu4Var, l3f.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        sp0Var.addView(tu4Var, l3f.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        yb5 yb5Var = new yb5(18, cybVar, context);
        this.Z1 = yb5Var;
        yb5Var.setTranslationY(bm.M(48.0f));
        yb5Var.b(ki6.M0(2131745450, null), ki6.M0(2131751416, null), new c13(this, (byte) 2));
        sp0Var.addView(yb5Var, l3f.e(-1, 32, 48));
        this.b.addView(sp0Var, l3f.e(-1, uv7.s3, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(10.0f) + this.s0, bm.M(10.0f), bm.M(10.0f) + this.s0, bm.M(10.0f) + bm.n);
        frameLayout.addView(o61Var, l3f.c(48.0f, -1));
        this.b.addView(frameLayout, l3f.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-bm.n) - bm.M(68.0f));
        this.b.addView(frameLayout2, l3f.e(-1, uv7.f2, 80));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73Var);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        this.j1.i(new g13(this, cybVar));
        ah2 ah2Var = new ah2(this, (byte) 29);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ilc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        tL_help_getCountriesList.lang_code = ki6.D0().B != null ? ki6.D0().B.c() : Locale.getDefault().getCountry();
        connectionsManager.sendRequest(tL_help_getCountriesList, new tf(ah2Var, (byte) 5));
        my0 my0Var = this.c;
        d13 d13Var = new d13(this);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(my0Var, d13Var);
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 13), this.H0);
        this.U1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ki6.M0(2131753275, null);
    }

    public final void T0() {
        int M = bm.M(56.0f) + a.getCurrentActionBarHeight() + bm.m + ((int) this.O1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - bm.n) - bm.M(34.0f);
        Rect rect = this.g2;
        boolean z = (rect.top == M && rect.bottom == measuredHeight) ? false : true;
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        gg9 gg9Var = this.j1;
        gg9Var.setClipBounds(rect);
        if (z) {
            gg9Var.invalidate();
        }
    }

    public final void U0() {
        gg9 gg9Var;
        float f = bm.q.y;
        int i = 0;
        while (true) {
            gg9Var = this.j1;
            if (i >= gg9Var.getChildCount()) {
                break;
            }
            View childAt = gg9Var.getChildAt(i);
            if (RecyclerView.T(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + bm.m, f + bm.M(8.0f));
        sp0 sp0Var = this.X1;
        if (sp0Var.getTranslationY() != max) {
            sp0Var.setTranslationY(max);
            gg9Var.invalidate();
        }
    }

    public final void V0(Pair pair) {
        Map map = (Map) pair.first;
        HashMap hashMap = this.Q1;
        hashMap.putAll(map);
        Collection collection = (Collection) pair.second;
        ArrayList arrayList = this.R1;
        arrayList.addAll(collection);
        Map.-EL.forEach(hashMap, new e13(this, (byte) 0));
        HashSet hashSet = this.f2;
        HashMap hashMap2 = this.a2;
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
                    lj5 lj5Var = new lj5(getContext(), tL_help_country);
                    lj5Var.setOnClickListener(new c13(this, (byte) 3));
                    this.Y1.a(lj5Var);
                    hashMap2.put(tL_help_country.iso2, lj5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        lj5 lj5Var = (lj5) view;
        if (!lj5Var.E) {
            lj5 lj5Var2 = this.h2;
            if (lj5Var2 != null) {
                lj5Var2.a();
            }
            this.h2 = lj5Var;
            lj5Var.b();
            return;
        }
        this.h2 = null;
        this.Y1.c(lj5Var);
        String countryIso2 = lj5Var.getCountryIso2();
        HashMap hashMap = this.a2;
        hashMap.remove(countryIso2);
        this.V1.c(hashMap.size(), true);
        this.U1.O(true);
    }

    @Override // vy0
    public final void Y() {
        T0();
        U0();
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i != 3) {
            if (i == 4) {
                wt4.d(this.W1, f);
            }
        } else {
            T0();
            this.Z1.setTranslationY(bm.M(48.0f) + f);
            this.X1.invalidate();
        }
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
