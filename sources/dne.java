// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class dne extends e {
    public final SparseArray a;
    public ye6 b;
    public cne c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public dne() {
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
            bne bneVar = (bne) sparseArray.valueAt(i);
            if (bneVar != null) {
                e eVar = bneVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        cne cneVar = this.c;
        if (cneVar != null) {
            this.d = cneVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            bne bneVar = (bne) sparseArray.valueAt(i);
            if (bneVar != null) {
                e eVar = bneVar.a;
                if (bneVar.d) {
                    eVar.onPause();
                    bneVar.d = false;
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
        jw6 jw6Var = (jw6) this;
        this.b = new ye6((byte) 2, context, jw6Var);
        cne cneVar = new cne(this, context);
        this.c = cneVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = jw6Var.w;
            this.d = r2;
            i2 = r2;
        }
        cneVar.setPosition(i2);
        this.c.setAdapter(new wp0((byte) 10, context, this));
        this.b.addView(this.c, hyg.c(-1.0f, -1));
        ye6 ye6Var = this.b;
        this.fragmentView = ye6Var;
        tjd tjdVar = new tjd((Object) this, (byte) 26);
        WeakHashMap weakHashMap = dme.a;
        vle.i(ye6Var, tjdVar);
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
            bne bneVar = (bne) sparseArray.valueAt(i);
            if (bneVar != null) {
                e eVar = bneVar.a;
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
            bne bneVar = (bne) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (bneVar != null) {
                e eVar = bneVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (bneVar.g <= 0.0f && o > 0.0f && z) {
                        ((iw6) eVar).J();
                    }
                    bneVar.g = o;
                    float f2 = bneVar.f;
                    float f3 = f * o;
                    bneVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!bneVar.d && o > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        bneVar.d = true;
                    }
                    if (!bneVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        bneVar.e = true;
                    }
                    if (bneVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (bneVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        bneVar.e = false;
                    }
                    boolean z5 = bneVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        bneVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        bneVar.c = false;
                    }
                    if (bneVar.d && ((f3 == 0.0f && !z) || o == 0.0f)) {
                        eVar.onPause();
                        bneVar.d = false;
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
        bne bneVar = (bne) sparseArray.get(i);
        if (bneVar != null) {
            e eVar = bneVar.a;
            if (bneVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (bneVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e k0() {
        cne cneVar = this.c;
        if (cneVar == null) {
            return null;
        }
        bne bneVar = (bne) this.a.get(cneVar.getCurrentPosition());
        if (bneVar != null) {
            return bneVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e k0 = k0();
            o3b simpleActionBar = k0 != null ? k0.getSimpleActionBar() : null;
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
            bne bneVar = (bne) sparseArray.valueAt(i);
            boolean z = bneVar.b;
            e eVar = bneVar.a;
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
            bne bneVar = (bne) sparseArray.valueAt(i);
            if (bneVar != null) {
                e eVar = bneVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        lk4.g(e, true);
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
            bne bneVar = (bne) sparseArray.valueAt(i2);
            if (bneVar != null) {
                bneVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
