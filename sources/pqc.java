// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class pqc extends e {
    public final SparseArray a;
    public u76 b;
    public oqc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public pqc() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (eVar.fragmentView != null) {
                    float n = this.c.n(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (nqcVar.g <= 0.0f && n > 0.0f && z) {
                        ((ap6) eVar).G();
                    }
                    nqcVar.g = n;
                    float f2 = nqcVar.f;
                    float f3 = f * n;
                    nqcVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!nqcVar.d && n > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        nqcVar.d = true;
                    }
                    if (!nqcVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        nqcVar.e = true;
                    }
                    if (nqcVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (nqcVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        nqcVar.e = false;
                    }
                    boolean z5 = nqcVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        nqcVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || n == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        nqcVar.c = false;
                    }
                    if (nqcVar.d && ((f3 == 0.0f && !z) || n == 0.0f)) {
                        eVar.onPause();
                        nqcVar.d = false;
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public abstract e b0(int i);

    public final void c0(int i) {
        SparseArray sparseArray = this.a;
        nqc nqcVar = (nqc) sparseArray.get(i);
        if (nqcVar != null) {
            e eVar = nqcVar.a;
            if (nqcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (nqcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        oqc oqcVar = this.c;
        if (oqcVar != null) {
            this.d = oqcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (nqcVar.d) {
                    eVar.onPause();
                    nqcVar.d = false;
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
        bp6 bp6Var = (bp6) this;
        this.b = new u76((byte) 2, context, bp6Var);
        oqc oqcVar = new oqc(this, context);
        this.c = oqcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = bp6Var.w;
            this.d = r2;
            i2 = r2;
        }
        oqcVar.setPosition(i2);
        this.c.setAdapter(new ko0((byte) 10, context, this));
        this.b.addView(this.c, b1f.c(-1.0f, -1));
        u76 u76Var = this.b;
        this.fragmentView = u76Var;
        cyb cybVar = new cyb(this, (byte) 15);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(u76Var, cybVar);
        return this.fragmentView;
    }

    public final e d0() {
        oqc oqcVar = this.c;
        if (oqcVar == null) {
            return null;
        }
        nqc nqcVar = (nqc) this.a.get(oqcVar.getCurrentPosition());
        if (nqcVar != null) {
            return nqcVar.a;
        }
        return null;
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
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        e d0 = d0();
        return (d0 == null || d0.fragmentView == null) ? super.isLightStatusBar() : d0.isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e d0 = d0();
            qta simpleActionBar = d0 != null ? d0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.f0 == null && (simpleActionBar.O || !simpleActionBar.N))) {
                if (d0 == null || d0.onBackPressed(z)) {
                    return super.onBackPressed(z);
                }
            } else if (z) {
                simpleActionBar.R();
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
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        a0();
        checkSystemBarColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            boolean z = nqcVar.b;
            e eVar = nqcVar.a;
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
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e d0 = d0();
        if (d0 != null) {
            d0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i);
            if (nqcVar != null) {
                e eVar = nqcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        lf4.g(e, true);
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
        a0();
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
            nqc nqcVar = (nqc) sparseArray.valueAt(i2);
            if (nqcVar != null) {
                nqcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
