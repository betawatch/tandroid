// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class bwc extends e {
    public final SparseArray a;
    public bm6 b;
    public awc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public bwc() {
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
                if (eVar.fragmentView != null) {
                    float q = this.c.q(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (zvcVar.g <= 0.0f && q > 0.0f && z) {
                        ((pq6) eVar).F();
                    }
                    zvcVar.g = q;
                    float f2 = zvcVar.f;
                    float f3 = f * q;
                    zvcVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!zvcVar.d && q > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        zvcVar.d = true;
                    }
                    if (!zvcVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        zvcVar.e = true;
                    }
                    if (zvcVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (zvcVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        zvcVar.e = false;
                    }
                    boolean z5 = zvcVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        zvcVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || q == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        zvcVar.c = false;
                    }
                    if (zvcVar.d && ((f3 == 0.0f && !z) || q == 0.0f)) {
                        eVar.onPause();
                        zvcVar.d = false;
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public final void b0(int i) {
        SparseArray sparseArray = this.a;
        zvc zvcVar = (zvc) sparseArray.get(i);
        if (zvcVar != null) {
            e eVar = zvcVar.a;
            if (zvcVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (zvcVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e c0() {
        awc awcVar = this.c;
        if (awcVar == null) {
            return null;
        }
        zvc zvcVar = (zvc) this.a.get(awcVar.getCurrentPosition());
        if (zvcVar != null) {
            return zvcVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        awc awcVar = this.c;
        if (awcVar != null) {
            this.d = awcVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
                if (zvcVar.d) {
                    eVar.onPause();
                    zvcVar.d = false;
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
        qq6 qq6Var = (qq6) this;
        this.b = new bm6((byte) 1, context, qq6Var);
        awc awcVar = new awc(this, context);
        this.c = awcVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = qq6Var.w;
            this.d = r2;
            i2 = r2;
        }
        awcVar.setPosition(i2);
        this.c.setAdapter(new io0((byte) 10, context, this));
        this.b.addView(this.c, o6f.c(-1.0f, -1));
        bm6 bm6Var = this.b;
        this.fragmentView = bm6Var;
        ztb ztbVar = new ztb(this, (byte) 22);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(bm6Var, ztbVar);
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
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
            dxa simpleActionBar = c0 != null ? c0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.f0 == null && (simpleActionBar.O || !simpleActionBar.N))) {
                if (c0 == null || c0.onBackPressed(z)) {
                    return super.onBackPressed(z);
                }
            } else if (z) {
                simpleActionBar.Q();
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            boolean z = zvcVar.b;
            e eVar = zvcVar.a;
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i);
            if (zvcVar != null) {
                e eVar = zvcVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        zf4.g(e, true);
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
            zvc zvcVar = (zvc) sparseArray.valueAt(i2);
            if (zvcVar != null) {
                zvcVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
