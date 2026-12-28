// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class gff extends e {
    public final SparseArray a;
    public sx5 b;
    public fff c;
    public int d;
    public float e;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;

    public gff() {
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
            eff effVar = (eff) sparseArray.valueAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        fff fffVar = this.c;
        if (fffVar != null) {
            this.d = fffVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            eff effVar = (eff) sparseArray.valueAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
                if (effVar.d) {
                    eVar.onPause();
                    effVar.d = false;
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
        dq6 dq6Var = (dq6) this;
        this.b = new sx5((byte) 5, context, dq6Var);
        fff fffVar = new fff(this, context);
        this.c = fffVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r2 = dq6Var.w;
            this.d = r2;
            i2 = r2;
        }
        fffVar.setPosition(i2);
        this.c.setAdapter(new ap0((byte) 11, context, this));
        this.b.addView(this.c, nqh.c(-1.0f, -1));
        sx5 sx5Var = this.b;
        this.fragmentView = sx5Var;
        uce uceVar = new uce((Object) this, (byte) 26);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(sx5Var, uceVar);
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
            eff effVar = (eff) sparseArray.valueAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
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
            eff effVar = (eff) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (effVar.g <= 0.0f && p > 0.0f && z) {
                        ((cq6) eVar).L();
                    }
                    effVar.g = p;
                    float f2 = effVar.f;
                    float f3 = f * p;
                    effVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!effVar.d && p > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        effVar.d = true;
                    }
                    if (!effVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        effVar.e = true;
                    }
                    if (effVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (effVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        effVar.e = false;
                    }
                    boolean z5 = effVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        effVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        effVar.c = false;
                    }
                    if (effVar.d && ((f3 == 0.0f && !z) || p == 0.0f)) {
                        eVar.onPause();
                        effVar.d = false;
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
        eff effVar = (eff) sparseArray.get(i);
        if (effVar != null) {
            e eVar = effVar.a;
            if (effVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (effVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e k0() {
        fff fffVar = this.c;
        if (fffVar == null) {
            return null;
        }
        eff effVar = (eff) this.a.get(fffVar.getCurrentPosition());
        if (effVar != null) {
            return effVar.a;
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            e k0 = k0();
            mta simpleActionBar = k0 != null ? k0.getSimpleActionBar() : null;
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
            eff effVar = (eff) sparseArray.valueAt(i);
            boolean z = effVar.b;
            e eVar = effVar.a;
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
            eff effVar = (eff) sparseArray.valueAt(i);
            if (effVar != null) {
                e eVar = effVar.a;
                if (eVar.fragmentView != null) {
                    try {
                        eVar.onThemeColorsChanged();
                    } catch (Exception e) {
                        tg4.g(e, true);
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
            eff effVar = (eff) sparseArray.valueAt(i2);
            if (effVar != null) {
                effVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }
}
