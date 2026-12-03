// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class ioc extends e {
    public final SparseArray a;
    public z56 b;
    public hoc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public ioc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (gocVar.g <= 0.0f && o > 0.0f && z) {
                        ((dn6) eVar).H();
                    }
                    gocVar.g = o;
                    float f2 = gocVar.f;
                    float f3 = f * o;
                    gocVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!gocVar.d && o > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        gocVar.d = true;
                    }
                    if (!gocVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        gocVar.e = true;
                    }
                    if (gocVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (gocVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        gocVar.e = false;
                    }
                    boolean z5 = gocVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        gocVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        gocVar.c = false;
                    }
                    if (gocVar.d && ((f3 == 0.0f && !z) || o == 0.0f)) {
                        eVar.onPause();
                        gocVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e a0(int i);

    @Override // org.telegram.ui.ActionBar.e
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        goc gocVar = (goc) sparseArray.get(i);
        if (gocVar != null) {
            e eVar = gocVar.a;
            if (gocVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (gocVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        hoc hocVar = this.c;
        if (hocVar == null) {
            return null;
        }
        goc gocVar = (goc) this.a.get(hocVar.getCurrentPosition());
        if (gocVar != null) {
            return gocVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        hoc hocVar = this.c;
        if (hocVar != null) {
            this.d = hocVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (gocVar.d) {
                    eVar.onPause();
                    gocVar.d = false;
                }
                eVar.clearViews();
            }
        }
        super.clearViews();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        this.hasOwnBackground = true;
        en6 en6Var = (en6) this;
        this.b = new z56((byte) 2, context, en6Var);
        hoc hocVar = new hoc(this, context);
        this.c = hocVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = en6Var.w;
            this.d = r2;
            i2 = r2;
        }
        hocVar.setPosition(i2);
        this.c.setAdapter(new yn0((byte) 10, context, this));
        this.b.addView(this.c, sye.c(-1.0f, -1));
        z56 z56Var = this.b;
        this.fragmentView = z56Var;
        dzb dzbVar = new dzb(this, (byte) 13);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(z56Var, dzbVar);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        e c0 = c0();
        return (c0 == null || c0.fragmentView == null) ? super.isLightStatusBar() : c0.isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e c0 = c0();
            ara simpleActionBar = c0 != null ? c0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.f0 == null && (simpleActionBar.O || !simpleActionBar.N))) {
                if (c0 == null || c0.onBackPressed(z)) {
                    return super.onBackPressed(z);
                }
            } else if (z) {
                simpleActionBar.S();
                return false;
            }
        } else if (z) {
            closeSheet();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        this.e = 0.0f;
        this.h = false;
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        Z();
        checkSystemBarColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            boolean z = gocVar.b;
            e eVar = gocVar.a;
            if (z) {
                eVar.onFragmentDestroy();
                eVar.setParentLayout(null);
            }
        }
        sparseArray.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onPause() {
        super.onPause();
        this.f = false;
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e c0 = c0();
        if (c0 != null) {
            c0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            goc gocVar = (goc) sparseArray.valueAt(i);
            if (gocVar != null) {
                e eVar = gocVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        if (!z) {
            f = 1.0f - f;
        }
        this.e = f;
        Z();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        super.setTitleOverlayText(str, i, runnable);
        this.n = str;
        this.r = i;
        this.s = runnable;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            goc gocVar = (goc) sparseArray.valueAt(i2);
            if (gocVar != null) {
                gocVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
