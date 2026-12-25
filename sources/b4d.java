// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class b4d extends e {
    public final SparseArray a;
    public ff6 b;
    public a4d c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public b4d() {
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
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        a4d a4dVar = this.c;
        if (a4dVar != null) {
            this.d = a4dVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (z3dVar.d) {
                    eVar.onPause();
                    z3dVar.d = false;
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
        pw6 pw6Var = (pw6) this;
        this.b = new ff6((byte) 2, context, pw6Var);
        a4d a4dVar = new a4d(this, context);
        this.c = a4dVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = pw6Var.w;
            this.d = r2;
            i2 = r2;
        }
        a4dVar.setPosition(i2);
        this.c.setAdapter(new zp0((byte) 10, context, this));
        this.b.addView(this.c, eff.c(-1.0f, -1));
        ff6 ff6Var = this.b;
        this.fragmentView = ff6Var;
        p0c p0cVar = new p0c((Object) this, (byte) 26);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(ff6Var, p0cVar);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (z3dVar.g <= 0.0f && p > 0.0f && z) {
                        ((ow6) eVar).K();
                    }
                    z3dVar.g = p;
                    float f2 = z3dVar.f;
                    float f3 = f * p;
                    z3dVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!z3dVar.d && p > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        z3dVar.d = true;
                    }
                    if (!z3dVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        z3dVar.e = true;
                    }
                    if (z3dVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (z3dVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        z3dVar.e = false;
                    }
                    boolean z5 = z3dVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        z3dVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        z3dVar.c = false;
                    }
                    if (z3dVar.d && ((f3 == 0.0f && !z) || p == 0.0f)) {
                        eVar.onPause();
                        z3dVar.d = false;
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    public abstract e h0(int i);

    public final void i0(int i) {
        SparseArray sparseArray = this.a;
        z3d z3dVar = (z3d) sparseArray.get(i);
        if (z3dVar != null) {
            e eVar = z3dVar.a;
            if (z3dVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (z3dVar.d) {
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
        a4d a4dVar = this.c;
        if (a4dVar == null) {
            return null;
        }
        z3d z3dVar = (z3d) this.a.get(a4dVar.getCurrentPosition());
        if (z3dVar != null) {
            return z3dVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e j0 = j0();
            v3b simpleActionBar = j0 != null ? j0.getSimpleActionBar() : null;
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
        g0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        g0();
        checkSystemBarColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            boolean z = z3dVar.b;
            e eVar = z3dVar.a;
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
        g0();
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
        g0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i);
            if (z3dVar != null) {
                e eVar = z3dVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        rk4.g(e, true);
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
        g0();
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
            z3d z3dVar = (z3d) sparseArray.valueAt(i2);
            if (z3dVar != null) {
                z3dVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
