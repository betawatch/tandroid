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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        if (lowerCase.startsWith(lowerCase2) || ck9.t(" ", lowerCase2, lowerCase) || ck9.t(".", lowerCase2, lowerCase)) {
            return true;
        }
        String J3 = gl.J3(lowerCase);
        String J32 = gl.J3(lowerCase2);
        return J3.startsWith(J32) || J3.contains(" ".concat(J32)) || J3.contains(".".concat(J32));
    }

    @Override // n7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((jb8) this.c).finishFragment();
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
                gl.r((oz) this.b);
                cb cbVar = dm0Var.f;
                if (cbVar != null) {
                    cbVar.c();
                    dm0Var.f = null;
                }
                va vaVar = dm0Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    dm0Var.a.f3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                tu4 tu4Var = (tu4) obj;
                fu fuVar = tu4Var.d;
                s52 s52Var = tu4Var.G;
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
                EditTextBoldCursor searchField = tu4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                fuVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(fuVar, (Property<fu, Float>) property3, 1.0f));
                fuVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(tu4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ju4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(t43.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 24));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                mh5 mh5Var = (mh5) obj;
                mh5Var.r = null;
                mh5Var.n = false;
                gl.r((ib5) this.b);
                va vaVar2 = mh5Var.a;
                if (vaVar2 != null) {
                    vaVar2.g3.O(true);
                    mh5Var.a.f3.g1(0, 0);
                }
                mh5Var.y.d.setText(sc6.M0(TextUtils.isEmpty(mh5Var.r) ? 2131742541 : 2131742540, null));
                break;
        }
    }

    @Override // n7
    public final void i() {
        switch (this.a) {
            case 1:
                tu4 tu4Var = (tu4) this.c;
                fu fuVar = tu4Var.d;
                FrameLayout frameLayout = tu4Var.h;
                s52 s52Var = tu4Var.G;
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
                EditTextBoldCursor searchField = tu4Var.H.getSearchField();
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
                tu4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ju4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(t43.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new ln2(this, (byte) 24));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((jb8) this.c).e0(editTextBoldCursor);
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
                    cb cbVar = dm0Var.f;
                    if (cbVar != null) {
                        cbVar.c();
                    }
                    i = ((e) dm0Var).currentAccount;
                    cb cbVar2 = new cb(obj2, i, new oz(dm0Var, (byte) 13));
                    dm0Var.f = cbVar2;
                    cbVar2.a();
                    oz ozVar = (oz) this.b;
                    gl.r(ozVar);
                    gl.e3(ozVar, 500L);
                }
                va vaVar = dm0Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        dm0Var.a.f3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                lu4 lu4Var = ((tu4) obj).r;
                lm4 lm4Var = lu4Var.w;
                if (!TextUtils.equals(lu4Var.f, obj3)) {
                    if (lu4Var.e != -1) {
                        ConnectionsManager.getInstance(lu4Var.x.a).cancelRequest(lu4Var.e, true);
                        lu4Var.e = -1;
                    }
                    lu4Var.d = false;
                    lu4Var.h = null;
                }
                lu4Var.f = obj3;
                gl.r(lm4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    lu4Var.F(true);
                    gl.e3(lm4Var, 1500L);
                    break;
                } else {
                    lu4Var.c.clear();
                    lu4Var.F(false);
                    lu4Var.f();
                    break;
                }
            case 2:
                mh5 mh5Var = (mh5) obj;
                boolean z2 = !TextUtils.isEmpty(mh5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(mh5Var.r, obj4)) {
                    mh5Var.r = obj4;
                    mh5Var.n = true;
                    ib5 ib5Var = (ib5) this.b;
                    gl.r(ib5Var);
                    gl.e3(ib5Var, 500L);
                    mh5Var.y.d.setText(sc6.M0(TextUtils.isEmpty(obj4) ? 2131742541 : 2131742540, null));
                }
                va vaVar2 = mh5Var.a;
                if (vaVar2 != null) {
                    vaVar2.g3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        mh5Var.a.f3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                h58 h58Var = (h58) this.b;
                jb8 jb8Var = (jb8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    gl.r(h58Var);
                    gl.e3(h58Var, 1200L);
                    break;
                } else {
                    jb8Var.f.clear();
                    jb8Var.h.clear();
                    jb8Var.w = null;
                    jb8Var.s = true;
                    jb8Var.r = false;
                    if (jb8Var.y != 0) {
                        i2 = ((e) jb8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(jb8Var.y, true);
                        jb8Var.y = 0;
                    }
                    jb8Var.O.d.setText(sc6.M0(2131747892, null));
                    jb8Var.O.e(false, true);
                    jb8Var.m0();
                    break;
                }
        }
    }

    public cm0(tu4 tu4Var) {
        this.a = (byte) 1;
        this.c = tu4Var;
    }

    public cm0(mh5 mh5Var) {
        this.a = (byte) 2;
        this.c = mh5Var;
        this.b = new ib5(this, (byte) 7);
    }

    public cm0(jb8 jb8Var) {
        this.a = (byte) 3;
        this.c = jb8Var;
        this.b = new h58(this, (byte) 8);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
