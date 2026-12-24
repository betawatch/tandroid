// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jn0 extends p7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public jn0(kn0 kn0Var) {
        this.a = (byte) 0;
        this.c = kn0Var;
        this.b = new vz(this, (byte) 17);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || nu9.t(" ", lowerCase2, lowerCase) || nu9.t(".", lowerCase2, lowerCase)) {
            return true;
        }
        String M3 = bm.M3(lowerCase);
        String M32 = bm.M3(lowerCase2);
        return M3.startsWith(M32) || M3.contains(" ".concat(M32)) || M3.contains(".".concat(M32));
    }

    @Override // p7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((rj8) this.c).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override // p7
    public final void h() {
        byte b = this.a;
        Object obj = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                kn0 kn0Var = (kn0) obj;
                kn0Var.w = null;
                bm.r((vz) this.b);
                gb gbVar = kn0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    kn0Var.f = null;
                }
                za zaVar = kn0Var.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                    kn0Var.a.f3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                hy4 hy4Var = (hy4) obj;
                cv cvVar = hy4Var.d;
                x62 x62Var = hy4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                x62Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = hy4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                cvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) property3, 1.0f));
                cvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(hy4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wx4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(a73.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5((Object) this, (Object) searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                ln5 ln5Var = (ln5) obj;
                ln5Var.r = null;
                ln5Var.n = false;
                bm.r((ya5) this.b);
                za zaVar2 = ln5Var.a;
                if (zaVar2 != null) {
                    zaVar2.g3.O(true);
                    ln5Var.a.f3.g1(0, 0);
                }
                ln5Var.w.d.setText(wi6.M0(TextUtils.isEmpty(ln5Var.r) ? 2131742292 : 2131742291, null));
                break;
        }
    }

    @Override // p7
    public final void i() {
        switch (this.a) {
            case 1:
                hy4 hy4Var = (hy4) this.c;
                cv cvVar = hy4Var.d;
                FrameLayout frameLayout = hy4Var.h;
                x62 x62Var = hy4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = hy4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) property3, 0.0f));
                cvVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 1.0f));
                hy4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wx4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(a73.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new xx4(this, b));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((rj8) this.c).g0(editTextBoldCursor);
                break;
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                kn0 kn0Var = (kn0) obj;
                boolean z = !TextUtils.isEmpty(kn0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(kn0Var.w, obj2)) {
                    kn0Var.w = obj2;
                    gb gbVar = kn0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    i = ((e) kn0Var).currentAccount;
                    gb gbVar2 = new gb(obj2, i, new vz(kn0Var, (byte) 16));
                    kn0Var.f = gbVar2;
                    gbVar2.a();
                    vz vzVar = (vz) this.b;
                    bm.r(vzVar);
                    bm.h3(vzVar, 500L);
                }
                za zaVar = kn0Var.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        kn0Var.a.f3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                zx4 zx4Var = ((hy4) obj).r;
                mn4 mn4Var = zx4Var.w;
                if (!TextUtils.equals(zx4Var.f, obj3)) {
                    if (zx4Var.e != -1) {
                        ConnectionsManager.getInstance(zx4Var.x.a).cancelRequest(zx4Var.e, true);
                        zx4Var.e = -1;
                    }
                    zx4Var.d = false;
                    zx4Var.h = null;
                }
                zx4Var.f = obj3;
                bm.r(mn4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    zx4Var.F(true);
                    bm.h3(mn4Var, 1500L);
                    break;
                } else {
                    zx4Var.c.clear();
                    zx4Var.F(false);
                    zx4Var.f();
                    break;
                }
            case 2:
                ln5 ln5Var = (ln5) obj;
                boolean z2 = !TextUtils.isEmpty(ln5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(ln5Var.r, obj4)) {
                    ln5Var.r = obj4;
                    ln5Var.n = true;
                    ya5 ya5Var = (ya5) this.b;
                    bm.r(ya5Var);
                    bm.h3(ya5Var, 500L);
                    ln5Var.w.d.setText(wi6.M0(TextUtils.isEmpty(obj4) ? 2131742292 : 2131742291, null));
                }
                za zaVar2 = ln5Var.a;
                if (zaVar2 != null) {
                    zaVar2.g3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        ln5Var.a.f3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                a58 a58Var = (a58) this.b;
                rj8 rj8Var = (rj8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    bm.r(a58Var);
                    bm.h3(a58Var, 1200L);
                    break;
                } else {
                    rj8Var.f.clear();
                    rj8Var.h.clear();
                    rj8Var.w = null;
                    rj8Var.s = true;
                    rj8Var.r = false;
                    if (rj8Var.y != 0) {
                        i2 = ((e) rj8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(rj8Var.y, true);
                        rj8Var.y = 0;
                    }
                    rj8Var.O.d.setText(wi6.M0(2131747766, null));
                    rj8Var.O.e(false, true);
                    rj8Var.p0();
                    break;
                }
        }
    }

    public jn0(hy4 hy4Var) {
        this.a = (byte) 1;
        this.c = hy4Var;
    }

    public jn0(ln5 ln5Var) {
        this.a = (byte) 2;
        this.c = ln5Var;
        this.b = new ya5(this, (byte) 15);
    }

    public jn0(rj8 rj8Var) {
        this.a = (byte) 3;
        this.c = rj8Var;
        this.b = new a58(this, (byte) 21);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
