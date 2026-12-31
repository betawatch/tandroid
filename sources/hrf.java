// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class hrf extends e {
    public final SparseArray a;
    public ju5 b;
    public grf c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public hrf() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            frf frfVar = (frf) sparseArray.valueAt(i);
            if (frfVar != null) {
                e eVar = frfVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        grf grfVar = this.c;
        if (grfVar != null) {
            this.d = grfVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            frf frfVar = (frf) sparseArray.valueAt(i);
            if (frfVar != null) {
                e eVar = frfVar.a;
                if (frfVar.d) {
                    eVar.onPause();
                    frfVar.d = false;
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
        hn6 hn6Var = (hn6) this;
        this.b = new ju5((byte) 5, context, hn6Var);
        grf grfVar = new grf(this, context);
        this.c = grfVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = hn6Var.w;
            this.d = r2;
            i2 = r2;
        }
        grfVar.setPosition(i2);
        this.c.setAdapter(new to0((byte) 11, context, this));
        this.b.addView(this.c, g2i.c(-1.0f, -1));
        ju5 ju5Var = this.b;
        this.fragmentView = ju5Var;
        gpf gpfVar = new gpf(this, (byte) 2);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(ju5Var, gpfVar);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            frf frfVar = (frf) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (frfVar != null) {
                e eVar = frfVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (frfVar.g <= 0.0f && o > 0.0f && z) {
                        ((gn6) eVar).K();
                    }
                    frfVar.g = o;
                    float f2 = frfVar.f;
                    float f3 = f * o;
                    frfVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!frfVar.d && o > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        frfVar.d = true;
                    }
                    if (!frfVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        frfVar.e = true;
                    }
                    if (frfVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (frfVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        frfVar.e = false;
                    }
                    boolean z5 = frfVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        frfVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        frfVar.c = false;
                    }
                    if (frfVar.d && ((f3 == 0.0f && !z) || o == 0.0f)) {
                        eVar.onPause();
                        frfVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e f0(int i);

    @Override // org.telegram.ui.ActionBar.e
    public ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            frf frfVar = (frf) sparseArray.valueAt(i);
            if (frfVar != null) {
                e eVar = frfVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    public final void i0(int i) {
        SparseArray sparseArray = this.a;
        frf frfVar = (frf) sparseArray.get(i);
        if (frfVar != null) {
            e eVar = frfVar.a;
            if (frfVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (frfVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        e j0 = j0();
        return (j0 == null || j0.fragmentView == null) ? super.isLightStatusBar() : j0.isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final e j0() {
        grf grfVar = this.c;
        if (grfVar == null) {
            return null;
        }
        frf frfVar = (frf) this.a.get(grfVar.getCurrentPosition());
        if (frfVar != null) {
            return frfVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e j0 = j0();
            poa simpleActionBar = j0 != null ? j0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.i0 == null && (simpleActionBar.R || !simpleActionBar.Q))) {
                if (j0 == null || j0.onBackPressed(z)) {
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
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        e0();
        checkSystemBarColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            frf frfVar = (frf) sparseArray.valueAt(i);
            boolean z = frfVar.b;
            e eVar = frfVar.a;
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
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e j0 = j0();
        if (j0 != null) {
            j0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            frf frfVar = (frf) sparseArray.valueAt(i);
            if (frfVar != null) {
                e eVar = frfVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        qe4.g(e, true);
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
        e0();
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
            frf frfVar = (frf) sparseArray.valueAt(i2);
            if (frfVar != null) {
                frfVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
