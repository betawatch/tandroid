// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class c3d extends e {
    public final SparseArray a;
    public la6 b;
    public b3d c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public c3d() {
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        b3d b3dVar = this.c;
        if (b3dVar != null) {
            this.d = b3dVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
                if (a3dVar.d) {
                    eVar.onPause();
                    a3dVar.d = false;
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
        iv6 iv6Var = (iv6) this;
        this.b = new la6((byte) 3, context, iv6Var);
        b3d b3dVar = new b3d(this, context);
        this.c = b3dVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = iv6Var.w;
            this.d = r2;
            i2 = r2;
        }
        b3dVar.setPosition(i2);
        this.c.setAdapter(new ap0((byte) 10, context, this));
        this.b.addView(this.c, zdf.c(-1.0f, -1));
        la6 la6Var = this.b;
        this.fragmentView = la6Var;
        t6c t6cVar = new t6c((Object) this, (byte) 20);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(la6Var, t6cVar);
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
                if (eVar.fragmentView != null) {
                    float q = this.c.q(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (a3dVar.g <= 0.0f && q > 0.0f && z) {
                        ((hv6) eVar).J();
                    }
                    a3dVar.g = q;
                    float f2 = a3dVar.f;
                    float f3 = f * q;
                    a3dVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!a3dVar.d && q > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        a3dVar.d = true;
                    }
                    if (!a3dVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        a3dVar.e = true;
                    }
                    if (a3dVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (a3dVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        a3dVar.e = false;
                    }
                    boolean z5 = a3dVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        a3dVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || q == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        a3dVar.c = false;
                    }
                    if (a3dVar.d && ((f3 == 0.0f && !z) || q == 0.0f)) {
                        eVar.onPause();
                        a3dVar.d = false;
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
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
        a3d a3dVar = (a3d) sparseArray.get(i);
        if (a3dVar != null) {
            e eVar = a3dVar.a;
            if (a3dVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (a3dVar.d) {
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
        b3d b3dVar = this.c;
        if (b3dVar == null) {
            return null;
        }
        a3d a3dVar = (a3d) this.a.get(b3dVar.getCurrentPosition());
        if (a3dVar != null) {
            return a3dVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e j0 = j0();
            z2b simpleActionBar = j0 != null ? j0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.i0 == null && (simpleActionBar.R || !simpleActionBar.Q))) {
                if (j0 == null || j0.onBackPressed(z)) {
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            boolean z = a3dVar.b;
            e eVar = a3dVar.a;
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i);
            if (a3dVar != null) {
                e eVar = a3dVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        pj4.g(e, true);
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
            a3d a3dVar = (a3d) sparseArray.valueAt(i2);
            if (a3dVar != null) {
                a3dVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
