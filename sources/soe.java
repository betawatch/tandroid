// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class soe extends e {
    public final SparseArray a;
    public af6 b;
    public roe c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public soe() {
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
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        roe roeVar = this.c;
        if (roeVar != null) {
            this.d = roeVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
                if (qoeVar.d) {
                    eVar.onPause();
                    qoeVar.d = false;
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
        lw6 lw6Var = (lw6) this;
        this.b = new af6((byte) 2, context, lw6Var);
        roe roeVar = new roe(this, context);
        this.c = roeVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = lw6Var.w;
            this.d = r2;
            i2 = r2;
        }
        roeVar.setPosition(i2);
        this.c.setAdapter(new wp0((byte) 10, context, this));
        this.b.addView(this.c, tzg.c(-1.0f, -1));
        af6 af6Var = this.b;
        this.fragmentView = af6Var;
        ryb rybVar = new ryb((Object) this, (byte) 28);
        WeakHashMap weakHashMap = sne.a;
        kne.i(af6Var, rybVar);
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
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (qoeVar.g <= 0.0f && o > 0.0f && z) {
                        ((kw6) eVar).J();
                    }
                    qoeVar.g = o;
                    float f2 = qoeVar.f;
                    float f3 = f * o;
                    qoeVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!qoeVar.d && o > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        qoeVar.d = true;
                    }
                    if (!qoeVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        qoeVar.e = true;
                    }
                    if (qoeVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (qoeVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        qoeVar.e = false;
                    }
                    boolean z5 = qoeVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        qoeVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        qoeVar.c = false;
                    }
                    if (qoeVar.d && ((f3 == 0.0f && !z) || o == 0.0f)) {
                        eVar.onPause();
                        qoeVar.d = false;
                    }
                }
            }
        }
    }

    public abstract e i0(int i);

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        e k0 = k0();
        return (k0 == null || k0.fragmentView == null) ? super.isLightStatusBar() : k0.isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i) {
        SparseArray sparseArray = this.a;
        qoe qoeVar = (qoe) sparseArray.get(i);
        if (qoeVar != null) {
            e eVar = qoeVar.a;
            if (qoeVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (qoeVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e k0() {
        roe roeVar = this.c;
        if (roeVar == null) {
            return null;
        }
        qoe qoeVar = (qoe) this.a.get(roeVar.getCurrentPosition());
        if (qoeVar != null) {
            return qoeVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e k0 = k0();
            n4b simpleActionBar = k0 != null ? k0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.i0 == null && (simpleActionBar.R || !simpleActionBar.Q))) {
                if (k0 == null || k0.onBackPressed(z)) {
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
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        h0();
        checkSystemBarColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            boolean z = qoeVar.b;
            e eVar = qoeVar.a;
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
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e k0 = k0();
        if (k0 != null) {
            k0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            qoe qoeVar = (qoe) sparseArray.valueAt(i);
            if (qoeVar != null) {
                e eVar = qoeVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        mk4.g(e, true);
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
        h0();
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
            qoe qoeVar = (qoe) sparseArray.valueAt(i2);
            if (qoeVar != null) {
                qoeVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
