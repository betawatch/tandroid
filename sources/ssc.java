// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class ssc extends e {
    public final SparseArray a;
    public t86 b;
    public rsc c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public ssc() {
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
            qsc qscVar = (qsc) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (qscVar != null) {
                e eVar = qscVar.a;
                if (eVar.fragmentView != null) {
                    float o = this.c.o(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (qscVar.g <= 0.0f && o > 0.0f && z) {
                        ((yp6) eVar).H();
                    }
                    qscVar.g = o;
                    float f2 = qscVar.f;
                    float f3 = f * o;
                    qscVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!qscVar.d && o > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        qscVar.d = true;
                    }
                    if (!qscVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        qscVar.e = true;
                    }
                    if (qscVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (qscVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        qscVar.e = false;
                    }
                    boolean z5 = qscVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        qscVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || o == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        qscVar.c = false;
                    }
                    if (qscVar.d && ((f3 == 0.0f && !z) || o == 0.0f)) {
                        eVar.onPause();
                        qscVar.d = false;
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
            qsc qscVar = (qsc) sparseArray.valueAt(i);
            if (qscVar != null) {
                e eVar = qscVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    public abstract e b0(int i);

    public final void c0(int i) {
        SparseArray sparseArray = this.a;
        qsc qscVar = (qsc) sparseArray.get(i);
        if (qscVar != null) {
            e eVar = qscVar.a;
            if (qscVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (qscVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        rsc rscVar = this.c;
        if (rscVar != null) {
            this.d = rscVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            qsc qscVar = (qsc) sparseArray.valueAt(i);
            if (qscVar != null) {
                e eVar = qscVar.a;
                if (qscVar.d) {
                    eVar.onPause();
                    qscVar.d = false;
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
        zp6 zp6Var = (zp6) this;
        this.b = new t86((byte) 2, context, zp6Var);
        rsc rscVar = new rsc(this, context);
        this.c = rscVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = zp6Var.w;
            this.d = r2;
            i2 = r2;
        }
        rscVar.setPosition(i2);
        this.c.setAdapter(new ko0((byte) 10, context, this));
        this.b.addView(this.c, j3f.c(-1.0f, -1));
        t86 t86Var = this.b;
        this.fragmentView = t86Var;
        f3c f3cVar = new f3c(this, (byte) 14);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(t86Var, f3cVar);
        return this.fragmentView;
    }

    public final e d0() {
        rsc rscVar = this.c;
        if (rscVar == null) {
            return null;
        }
        qsc qscVar = (qsc) this.a.get(rscVar.getCurrentPosition());
        if (qscVar != null) {
            return qscVar.a;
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
            qsc qscVar = (qsc) sparseArray.valueAt(i);
            if (qscVar != null) {
                e eVar = qscVar.a;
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
            cva simpleActionBar = d0 != null ? d0.getSimpleActionBar() : null;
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
            qsc qscVar = (qsc) sparseArray.valueAt(i);
            boolean z = qscVar.b;
            e eVar = qscVar.a;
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
            qsc qscVar = (qsc) sparseArray.valueAt(i);
            if (qscVar != null) {
                e eVar = qscVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        cg4.g(e, true);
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
            qsc qscVar = (qsc) sparseArray.valueAt(i2);
            if (qscVar != null) {
                qscVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
