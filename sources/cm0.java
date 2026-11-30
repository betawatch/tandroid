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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cm0 extends n7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public cm0(dm0 dm0Var) {
        this.a = (byte) 0;
        this.c = dm0Var;
        this.b = new oz(this, (byte) 14);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || jl9.s(" ", lowerCase2, lowerCase) || jl9.s(".", lowerCase2, lowerCase)) {
            return true;
        }
        String J3 = hl.J3(lowerCase);
        String J32 = hl.J3(lowerCase2);
        return J3.startsWith(J32) || J3.contains(" ".concat(J32)) || J3.contains(".".concat(J32));
    }

    @Override // n7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((qc8) this.c).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override // n7
    public final void h() {
        byte b = this.a;
        Object obj = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                dm0 dm0Var = (dm0) obj;
                dm0Var.w = null;
                hl.r((oz) this.b);
                db dbVar = dm0Var.f;
                if (dbVar != null) {
                    dbVar.c();
                    dm0Var.f = null;
                }
                wa waVar = dm0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    dm0Var.a.f3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                cv4 cv4Var = (cv4) obj;
                fu fuVar = cv4Var.d;
                s52 s52Var = cv4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                s52Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, (Property<s52, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, (Property<s52, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, (Property<s52, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = cv4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                fuVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(fuVar, (Property<fu, Float>) property3, 1.0f));
                fuVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(cv4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new su4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(v43.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 24));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                ri5 ri5Var = (ri5) obj;
                ri5Var.r = null;
                ri5Var.n = false;
                hl.r((ub5) this.b);
                wa waVar2 = ri5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    ri5Var.a.f3.g1(0, 0);
                }
                ri5Var.y.d.setText(xd6.M0(TextUtils.isEmpty(ri5Var.r) ? 2131742468 : 2131742467, null));
                break;
        }
    }

    @Override // n7
    public final void i() {
        switch (this.a) {
            case 1:
                cv4 cv4Var = (cv4) this.c;
                fu fuVar = cv4Var.d;
                FrameLayout frameLayout = cv4Var.h;
                s52 s52Var = cv4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, (Property<s52, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, (Property<s52, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, (Property<s52, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = cv4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(fuVar, (Property<fu, Float>) property3, 0.0f));
                fuVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 1.0f));
                cv4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new su4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(v43.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new mn2(this, (byte) 24));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((qc8) this.c).f0(editTextBoldCursor);
                break;
        }
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                dm0 dm0Var = (dm0) obj;
                boolean z = !TextUtils.isEmpty(dm0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(dm0Var.w, obj2)) {
                    dm0Var.w = obj2;
                    db dbVar = dm0Var.f;
                    if (dbVar != null) {
                        dbVar.c();
                    }
                    i = ((e) dm0Var).currentAccount;
                    db dbVar2 = new db(obj2, i, new oz(dm0Var, (byte) 13));
                    dm0Var.f = dbVar2;
                    dbVar2.a();
                    oz ozVar = (oz) this.b;
                    hl.r(ozVar);
                    hl.e3(ozVar, 500L);
                }
                wa waVar = dm0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        dm0Var.a.f3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                uu4 uu4Var = ((cv4) obj).r;
                qm4 qm4Var = uu4Var.w;
                if (!TextUtils.equals(uu4Var.f, obj3)) {
                    if (uu4Var.e != -1) {
                        ConnectionsManager.getInstance(uu4Var.x.a).cancelRequest(uu4Var.e, true);
                        uu4Var.e = -1;
                    }
                    uu4Var.d = false;
                    uu4Var.h = null;
                }
                uu4Var.f = obj3;
                hl.r(qm4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    uu4Var.F(true);
                    hl.e3(qm4Var, 1500L);
                    break;
                } else {
                    uu4Var.c.clear();
                    uu4Var.F(false);
                    uu4Var.f();
                    break;
                }
            case 2:
                ri5 ri5Var = (ri5) obj;
                boolean z2 = !TextUtils.isEmpty(ri5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(ri5Var.r, obj4)) {
                    ri5Var.r = obj4;
                    ri5Var.n = true;
                    ub5 ub5Var = (ub5) this.b;
                    hl.r(ub5Var);
                    hl.e3(ub5Var, 500L);
                    ri5Var.y.d.setText(xd6.M0(TextUtils.isEmpty(obj4) ? 2131742468 : 2131742467, null));
                }
                wa waVar2 = ri5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        ri5Var.a.f3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                a68 a68Var = (a68) this.b;
                qc8 qc8Var = (qc8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    hl.r(a68Var);
                    hl.e3(a68Var, 1200L);
                    break;
                } else {
                    qc8Var.f.clear();
                    qc8Var.h.clear();
                    qc8Var.w = null;
                    qc8Var.s = true;
                    qc8Var.r = false;
                    if (qc8Var.y != 0) {
                        i2 = ((e) qc8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(qc8Var.y, true);
                        qc8Var.y = 0;
                    }
                    qc8Var.O.d.setText(xd6.M0(2131747892, null));
                    qc8Var.O.e(false, true);
                    qc8Var.n0();
                    break;
                }
        }
    }

    public cm0(cv4 cv4Var) {
        this.a = (byte) 1;
        this.c = cv4Var;
    }

    public cm0(ri5 ri5Var) {
        this.a = (byte) 2;
        this.c = ri5Var;
        this.b = new ub5(this, (byte) 9);
    }

    public cm0(qc8 qc8Var) {
        this.a = (byte) 3;
        this.c = qc8Var;
        this.b = new a68(this, (byte) 9);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
