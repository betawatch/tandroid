// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class fqc extends e {
    public final SparseArray a;
    public p66 b;
    public eqc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public fqc() {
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
                if (eVar.fragmentView != null) {
                    float n = this.c.n(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (dqcVar.g <= 0.0f && n > 0.0f && z) {
                        ((vn6) eVar).G();
                    }
                    dqcVar.g = n;
                    float f2 = dqcVar.f;
                    float f3 = f * n;
                    dqcVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!dqcVar.d && n > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        dqcVar.d = true;
                    }
                    if (!dqcVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        dqcVar.e = true;
                    }
                    if (dqcVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (dqcVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        dqcVar.e = false;
                    }
                    boolean z5 = dqcVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        dqcVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || n == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        dqcVar.c = false;
                    }
                    if (dqcVar.d && ((f3 == 0.0f && !z) || n == 0.0f)) {
                        eVar.onPause();
                        dqcVar.d = false;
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        dqc dqcVar = (dqc) sparseArray.get(i);
        if (dqcVar != null) {
            e eVar = dqcVar.a;
            if (dqcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (dqcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        eqc eqcVar = this.c;
        if (eqcVar == null) {
            return null;
        }
        dqc dqcVar = (dqc) this.a.get(eqcVar.getCurrentPosition());
        if (dqcVar != null) {
            return dqcVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        eqc eqcVar = this.c;
        if (eqcVar != null) {
            this.d = eqcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
                if (dqcVar.d) {
                    eVar.onPause();
                    dqcVar.d = false;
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
        wn6 wn6Var = (wn6) this;
        this.b = new p66((byte) 2, context, wn6Var);
        eqc eqcVar = new eqc(this, context);
        this.c = eqcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = wn6Var.w;
            this.d = r2;
            i2 = r2;
        }
        eqcVar.setPosition(i2);
        this.c.setAdapter(new eo0((byte) 10, context, this));
        this.b.addView(this.c, n0f.c(-1.0f, -1));
        p66 p66Var = this.b;
        this.fragmentView = p66Var;
        a1c a1cVar = new a1c(this, (byte) 13);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(p66Var, a1cVar);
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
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
            ata simpleActionBar = c0 != null ? c0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.f0 == null && (simpleActionBar.O || !simpleActionBar.N))) {
                if (c0 == null || c0.onBackPressed(z)) {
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            boolean z = dqcVar.b;
            e eVar = dqcVar.a;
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i);
            if (dqcVar != null) {
                e eVar = dqcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        if4.g(e, true);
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
            dqc dqcVar = (dqc) sparseArray.valueAt(i2);
            if (dqcVar != null) {
                dqcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
