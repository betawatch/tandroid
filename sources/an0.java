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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class an0 extends n7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public an0(bn0 bn0Var) {
        this.a = (byte) 0;
        this.c = bn0Var;
        this.b = new f00(this, (byte) 16);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || ep9.s(" ", lowerCase2, lowerCase) || ep9.s(".", lowerCase2, lowerCase)) {
            return true;
        }
        String K3 = pl.K3(lowerCase);
        String K32 = pl.K3(lowerCase2);
        return K3.startsWith(K32) || K3.contains(" ".concat(K32)) || K3.contains(".".concat(K32));
    }

    @Override // n7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((ke8) this.c).finishFragment();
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
                bn0 bn0Var = (bn0) obj;
                bn0Var.w = null;
                pl.r((f00) this.b);
                db dbVar = bn0Var.f;
                if (dbVar != null) {
                    dbVar.c();
                    bn0Var.f = null;
                }
                wa waVar = bn0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    bn0Var.a.f3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                tw4 tw4Var = (tw4) obj;
                su suVar = tw4Var.d;
                y62 y62Var = tw4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                y62Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(y62Var, (Property<y62, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(y62Var, (Property<y62, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(y62Var, (Property<y62, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = tw4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                suVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(suVar, (Property<su, Float>) property3, 1.0f));
                suVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(tw4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new jw4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(k63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 24));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                jk5 jk5Var = (jk5) obj;
                jk5Var.r = null;
                jk5Var.n = false;
                pl.r((sc5) this.b);
                wa waVar2 = jk5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    jk5Var.a.f3.g1(0, 0);
                }
                jk5Var.y.d.setText(qf6.M0(TextUtils.isEmpty(jk5Var.r) ? 2131742460 : 2131742459, null));
                break;
        }
    }

    @Override // n7
    public final void i() {
        switch (this.a) {
            case 1:
                tw4 tw4Var = (tw4) this.c;
                su suVar = tw4Var.d;
                FrameLayout frameLayout = tw4Var.h;
                y62 y62Var = tw4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(y62Var, (Property<y62, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(y62Var, (Property<y62, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(y62Var, (Property<y62, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = tw4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(suVar, (Property<su, Float>) property3, 0.0f));
                suVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 1.0f));
                tw4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new jw4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(k63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new fi2(this, (byte) 26));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((ke8) this.c).g0(editTextBoldCursor);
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
                bn0 bn0Var = (bn0) obj;
                boolean z = !TextUtils.isEmpty(bn0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(bn0Var.w, obj2)) {
                    bn0Var.w = obj2;
                    db dbVar = bn0Var.f;
                    if (dbVar != null) {
                        dbVar.c();
                    }
                    i = ((e) bn0Var).currentAccount;
                    db dbVar2 = new db(obj2, i, new f00(bn0Var, (byte) 15));
                    bn0Var.f = dbVar2;
                    dbVar2.a();
                    f00 f00Var = (f00) this.b;
                    pl.r(f00Var);
                    pl.f3(f00Var, 500L);
                }
                wa waVar = bn0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        bn0Var.a.f3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                lw4 lw4Var = ((tw4) obj).r;
                vl4 vl4Var = lw4Var.w;
                if (!TextUtils.equals(lw4Var.f, obj3)) {
                    if (lw4Var.e != -1) {
                        ConnectionsManager.getInstance(lw4Var.x.a).cancelRequest(lw4Var.e, true);
                        lw4Var.e = -1;
                    }
                    lw4Var.d = false;
                    lw4Var.h = null;
                }
                lw4Var.f = obj3;
                pl.r(vl4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    lw4Var.F(true);
                    pl.f3(vl4Var, 1500L);
                    break;
                } else {
                    lw4Var.c.clear();
                    lw4Var.F(false);
                    lw4Var.f();
                    break;
                }
            case 2:
                jk5 jk5Var = (jk5) obj;
                boolean z2 = !TextUtils.isEmpty(jk5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(jk5Var.r, obj4)) {
                    jk5Var.r = obj4;
                    jk5Var.n = true;
                    sc5 sc5Var = (sc5) this.b;
                    pl.r(sc5Var);
                    pl.f3(sc5Var, 500L);
                    jk5Var.y.d.setText(qf6.M0(TextUtils.isEmpty(obj4) ? 2131742460 : 2131742459, null));
                }
                wa waVar2 = jk5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        jk5Var.a.f3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                v58 v58Var = (v58) this.b;
                ke8 ke8Var = (ke8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    pl.r(v58Var);
                    pl.f3(v58Var, 1200L);
                    break;
                } else {
                    ke8Var.f.clear();
                    ke8Var.h.clear();
                    ke8Var.w = null;
                    ke8Var.s = true;
                    ke8Var.r = false;
                    if (ke8Var.y != 0) {
                        i2 = ((e) ke8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(ke8Var.y, true);
                        ke8Var.y = 0;
                    }
                    ke8Var.O.d.setText(qf6.M0(2131747887, null));
                    ke8Var.O.e(false, true);
                    ke8Var.o0();
                    break;
                }
        }
    }

    public an0(tw4 tw4Var) {
        this.a = (byte) 1;
        this.c = tw4Var;
    }

    public an0(jk5 jk5Var) {
        this.a = (byte) 2;
        this.c = jk5Var;
        this.b = new sc5(this, (byte) 11);
    }

    public an0(ke8 ke8Var) {
        this.a = (byte) 3;
        this.c = ke8Var;
        this.b = new v58(this, (byte) 12);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
