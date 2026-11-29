// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class klc extends e {
    public final SparseArray a;
    public a46 b;
    public jlc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public klc() {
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (ilcVar.g <= 0.0f && p > 0.0f && z) {
                        ((el6) eVar).F();
                    }
                    ilcVar.g = p;
                    float f2 = ilcVar.f;
                    float f3 = f * p;
                    ilcVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!ilcVar.d && p > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        ilcVar.d = true;
                    }
                    if (!ilcVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        ilcVar.e = true;
                    }
                    if (ilcVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (ilcVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        ilcVar.e = false;
                    }
                    boolean z5 = ilcVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        ilcVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        ilcVar.c = false;
                    }
                    if (ilcVar.d && ((f3 == 0.0f && !z) || p == 0.0f)) {
                        eVar.onPause();
                        ilcVar.d = false;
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        ilc ilcVar = (ilc) sparseArray.get(i);
        if (ilcVar != null) {
            e eVar = ilcVar.a;
            if (ilcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (ilcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        jlc jlcVar = this.c;
        if (jlcVar == null) {
            return null;
        }
        ilc ilcVar = (ilc) this.a.get(jlcVar.getCurrentPosition());
        if (ilcVar != null) {
            return ilcVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        jlc jlcVar = this.c;
        if (jlcVar != null) {
            this.d = jlcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
                if (ilcVar.d) {
                    eVar.onPause();
                    ilcVar.d = false;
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

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        this.hasOwnBackground = true;
        this.b = new a46((byte) 2, context, (fl6) this);
        jlc jlcVar = new jlc(this, context);
        this.c = jlcVar;
        int i = this.d;
        if (i == -1) {
            i = 0;
            this.d = 0;
        }
        jlcVar.setPosition(i);
        this.c.setAdapter(new bo0((byte) 10, context, this));
        this.b.addView(this.c, dve.c(-1.0f, -1));
        a46 a46Var = this.b;
        this.fragmentView = a46Var;
        lrb lrbVar = new lrb(this, (byte) 16);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(a46Var, lrbVar);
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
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
            eoa simpleActionBar = c0 != null ? c0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.a0 == null && (simpleActionBar.M || !simpleActionBar.L))) {
                if (c0 == null || c0.onBackPressed(z)) {
                    return super.onBackPressed(z);
                }
            } else if (z) {
                simpleActionBar.F();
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            boolean z = ilcVar.b;
            e eVar = ilcVar.a;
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i);
            if (ilcVar != null) {
                e eVar = ilcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        fd4.g(e, true);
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
            ilc ilcVar = (ilc) sparseArray.valueAt(i2);
            if (ilcVar != null) {
                ilcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
