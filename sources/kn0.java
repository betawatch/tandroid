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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kn0 extends p7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public kn0(ln0 ln0Var) {
        this.a = (byte) 0;
        this.c = ln0Var;
        this.b = new bz(this, (byte) 18);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || op9.t(" ", lowerCase2, lowerCase) || op9.t(".", lowerCase2, lowerCase)) {
            return true;
        }
        String L3 = bm.L3(lowerCase);
        String L32 = bm.L3(lowerCase2);
        return L3.startsWith(L32) || L3.contains(" ".concat(L32)) || L3.contains(".".concat(L32));
    }

    @Override // p7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((eh8) this.c).finishFragment();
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
                ln0 ln0Var = (ln0) obj;
                ln0Var.w = null;
                bm.r((bz) this.b);
                gb gbVar = ln0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    ln0Var.f = null;
                }
                za zaVar = ln0Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    ln0Var.a.g3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                mx4 mx4Var = (mx4) obj;
                cv cvVar = mx4Var.d;
                g72 g72Var = mx4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                g72Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(g72Var, (Property<g72, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(g72Var, (Property<g72, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(g72Var, (Property<g72, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = mx4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                cvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) property3, 1.0f));
                cvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(mx4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bx4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(t63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 25));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                bm5 bm5Var = (bm5) obj;
                bm5Var.r = null;
                bm5Var.n = false;
                bm.r((k75) this.b);
                za zaVar2 = bm5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    bm5Var.a.g3.g1(0, 0);
                }
                bm5Var.y.d.setText(kh6.M0(TextUtils.isEmpty(bm5Var.r) ? 2131742409 : 2131742408, null));
                break;
        }
    }

    @Override // p7
    public final void i() {
        switch (this.a) {
            case 1:
                mx4 mx4Var = (mx4) this.c;
                cv cvVar = mx4Var.d;
                FrameLayout frameLayout = mx4Var.h;
                g72 g72Var = mx4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(g72Var, (Property<g72, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(g72Var, (Property<g72, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(g72Var, (Property<g72, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = mx4Var.H.getSearchField();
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
                mx4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bx4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(t63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new cx4(this, b));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((eh8) this.c).g0(editTextBoldCursor);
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
                ln0 ln0Var = (ln0) obj;
                boolean z = !TextUtils.isEmpty(ln0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(ln0Var.w, obj2)) {
                    ln0Var.w = obj2;
                    gb gbVar = ln0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    i = ((e) ln0Var).currentAccount;
                    gb gbVar2 = new gb(obj2, i, new bz(ln0Var, (byte) 17));
                    ln0Var.f = gbVar2;
                    gbVar2.a();
                    bz bzVar = (bz) this.b;
                    bm.r(bzVar);
                    bm.g3(bzVar, 500L);
                }
                za zaVar = ln0Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        ln0Var.a.g3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                ex4 ex4Var = ((mx4) obj).r;
                ok4 ok4Var = ex4Var.w;
                if (!TextUtils.equals(ex4Var.f, obj3)) {
                    if (ex4Var.e != -1) {
                        ConnectionsManager.getInstance(ex4Var.x.a).cancelRequest(ex4Var.e, true);
                        ex4Var.e = -1;
                    }
                    ex4Var.d = false;
                    ex4Var.h = null;
                }
                ex4Var.f = obj3;
                bm.r(ok4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    ex4Var.F(true);
                    bm.g3(ok4Var, 1500L);
                    break;
                } else {
                    ex4Var.c.clear();
                    ex4Var.F(false);
                    ex4Var.f();
                    break;
                }
            case 2:
                bm5 bm5Var = (bm5) obj;
                boolean z2 = !TextUtils.isEmpty(bm5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(bm5Var.r, obj4)) {
                    bm5Var.r = obj4;
                    bm5Var.n = true;
                    k75 k75Var = (k75) this.b;
                    bm.r(k75Var);
                    bm.g3(k75Var, 500L);
                    bm5Var.y.d.setText(kh6.M0(TextUtils.isEmpty(obj4) ? 2131742409 : 2131742408, null));
                }
                za zaVar2 = bm5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        bm5Var.a.g3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                o28 o28Var = (o28) this.b;
                eh8 eh8Var = (eh8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    bm.r(o28Var);
                    bm.g3(o28Var, 1200L);
                    break;
                } else {
                    eh8Var.f.clear();
                    eh8Var.h.clear();
                    eh8Var.w = null;
                    eh8Var.s = true;
                    eh8Var.r = false;
                    if (eh8Var.y != 0) {
                        i2 = ((e) eh8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(eh8Var.y, true);
                        eh8Var.y = 0;
                    }
                    eh8Var.O.d.setText(kh6.M0(2131747839, null));
                    eh8Var.O.e(false, true);
                    eh8Var.o0();
                    break;
                }
        }
    }

    public kn0(mx4 mx4Var) {
        this.a = (byte) 1;
        this.c = mx4Var;
    }

    public kn0(bm5 bm5Var) {
        this.a = (byte) 2;
        this.c = bm5Var;
        this.b = new k75(this, (byte) 16);
    }

    public kn0(eh8 eh8Var) {
        this.a = (byte) 3;
        this.c = eh8Var;
        this.b = new o28(this, (byte) 21);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
