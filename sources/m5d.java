// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class m5d extends e {
    public final SparseArray a;
    public if6 b;
    public l5d c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public m5d() {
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
            k5d k5dVar = (k5d) sparseArray.valueAt(i);
            if (k5dVar != null) {
                e eVar = k5dVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        l5d l5dVar = this.c;
        if (l5dVar != null) {
            this.d = l5dVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            k5d k5dVar = (k5d) sparseArray.valueAt(i);
            if (k5dVar != null) {
                e eVar = k5dVar.a;
                if (k5dVar.d) {
                    eVar.onPause();
                    k5dVar.d = false;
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
        sw6 sw6Var = (sw6) this;
        this.b = new if6((byte) 2, context, sw6Var);
        l5d l5dVar = new l5d(this, context);
        this.c = l5dVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = sw6Var.w;
            this.d = r2;
            i2 = r2;
        }
        l5dVar.setPosition(i2);
        this.c.setAdapter(new aq0((byte) 10, context, this));
        this.b.addView(this.c, mgf.c(-1.0f, -1));
        if6 if6Var = this.b;
        this.fragmentView = if6Var;
        jzb jzbVar = new jzb((Object) this, (byte) 27);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(if6Var, jzbVar);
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
            k5d k5dVar = (k5d) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (k5dVar != null) {
                e eVar = k5dVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (k5dVar.g <= 0.0f && p > 0.0f && z) {
                        ((rw6) eVar).K();
                    }
                    k5dVar.g = p;
                    float f2 = k5dVar.f;
                    float f3 = f * p;
                    k5dVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!k5dVar.d && p > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        k5dVar.d = true;
                    }
                    if (!k5dVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        k5dVar.e = true;
                    }
                    if (k5dVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (k5dVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        k5dVar.e = false;
                    }
                    boolean z5 = k5dVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        k5dVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        k5dVar.c = false;
                    }
                    if (k5dVar.d && ((f3 == 0.0f && !z) || p == 0.0f)) {
                        eVar.onPause();
                        k5dVar.d = false;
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
            k5d k5dVar = (k5d) sparseArray.valueAt(i);
            if (k5dVar != null) {
                e eVar = k5dVar.a;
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
        k5d k5dVar = (k5d) sparseArray.get(i);
        if (k5dVar != null) {
            e eVar = k5dVar.a;
            if (k5dVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (k5dVar.d) {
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
        l5d l5dVar = this.c;
        if (l5dVar == null) {
            return null;
        }
        k5d k5dVar = (k5d) this.a.get(l5dVar.getCurrentPosition());
        if (k5dVar != null) {
            return k5dVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e j0 = j0();
            v4b simpleActionBar = j0 != null ? j0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.i0 == null && (simpleActionBar.R || !simpleActionBar.Q))) {
                if (j0 == null || j0.onBackPressed(z)) {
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
            k5d k5dVar = (k5d) sparseArray.valueAt(i);
            boolean z = k5dVar.b;
            e eVar = k5dVar.a;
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
            k5d k5dVar = (k5d) sparseArray.valueAt(i);
            if (k5dVar != null) {
                e eVar = k5dVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        tk4.g(e, true);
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
            k5d k5dVar = (k5d) sparseArray.valueAt(i2);
            if (k5dVar != null) {
                k5dVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
