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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ln0 extends p7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public ln0(mn0 mn0Var) {
        this.a = (byte) 0;
        this.c = mn0Var;
        this.b = new uz(this, (byte) 17);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || qs9.s(" ", lowerCase2, lowerCase) || qs9.s(".", lowerCase2, lowerCase)) {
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
                ((ai8) this.c).finishFragment();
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
                mn0 mn0Var = (mn0) obj;
                mn0Var.w = null;
                bm.r((uz) this.b);
                gb gbVar = mn0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    mn0Var.f = null;
                }
                za zaVar = mn0Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    mn0Var.a.g3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                by4 by4Var = (by4) obj;
                cv cvVar = by4Var.d;
                c72 c72Var = by4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                c72Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, (Property<c72, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, (Property<c72, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, (Property<c72, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = by4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                cvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) property3, 1.0f));
                cvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(by4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new px4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(f73.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5((Object) this, (Object) searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                ym5 ym5Var = (ym5) obj;
                ym5Var.r = null;
                ym5Var.n = false;
                bm.r((xb5) this.b);
                za zaVar2 = ym5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    ym5Var.a.g3.g1(0, 0);
                }
                ym5Var.w.d.setText(ii6.M0(TextUtils.isEmpty(ym5Var.r) ? 2131742375 : 2131742374, null));
                break;
        }
    }

    @Override // p7
    public final void i() {
        switch (this.a) {
            case 1:
                by4 by4Var = (by4) this.c;
                cv cvVar = by4Var.d;
                FrameLayout frameLayout = by4Var.h;
                c72 c72Var = by4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, (Property<c72, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, (Property<c72, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(c72Var, (Property<c72, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = by4Var.H.getSearchField();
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
                by4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new px4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(f73.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new qx4(this, b));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((ai8) this.c).h0(editTextBoldCursor);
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
                mn0 mn0Var = (mn0) obj;
                boolean z = !TextUtils.isEmpty(mn0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(mn0Var.w, obj2)) {
                    mn0Var.w = obj2;
                    gb gbVar = mn0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    i = ((e) mn0Var).currentAccount;
                    gb gbVar2 = new gb(obj2, i, new uz(mn0Var, (byte) 16));
                    mn0Var.f = gbVar2;
                    gbVar2.a();
                    uz uzVar = (uz) this.b;
                    bm.r(uzVar);
                    bm.g3(uzVar, 500L);
                }
                za zaVar = mn0Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        mn0Var.a.g3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                sx4 sx4Var = ((by4) obj).r;
                ll4 ll4Var = sx4Var.w;
                if (!TextUtils.equals(sx4Var.f, obj3)) {
                    if (sx4Var.e != -1) {
                        ConnectionsManager.getInstance(sx4Var.x.a).cancelRequest(sx4Var.e, true);
                        sx4Var.e = -1;
                    }
                    sx4Var.d = false;
                    sx4Var.h = null;
                }
                sx4Var.f = obj3;
                bm.r(ll4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    sx4Var.F(true);
                    bm.g3(ll4Var, 1500L);
                    break;
                } else {
                    sx4Var.c.clear();
                    sx4Var.F(false);
                    sx4Var.f();
                    break;
                }
            case 2:
                ym5 ym5Var = (ym5) obj;
                boolean z2 = !TextUtils.isEmpty(ym5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(ym5Var.r, obj4)) {
                    ym5Var.r = obj4;
                    ym5Var.n = true;
                    xb5 xb5Var = (xb5) this.b;
                    bm.r(xb5Var);
                    bm.g3(xb5Var, 500L);
                    ym5Var.w.d.setText(ii6.M0(TextUtils.isEmpty(obj4) ? 2131742375 : 2131742374, null));
                }
                za zaVar2 = ym5Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        ym5Var.a.g3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                j38 j38Var = (j38) this.b;
                ai8 ai8Var = (ai8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    bm.r(j38Var);
                    bm.g3(j38Var, 1200L);
                    break;
                } else {
                    ai8Var.f.clear();
                    ai8Var.h.clear();
                    ai8Var.w = null;
                    ai8Var.s = true;
                    ai8Var.r = false;
                    if (ai8Var.y != 0) {
                        i2 = ((e) ai8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(ai8Var.y, true);
                        ai8Var.y = 0;
                    }
                    ai8Var.O.d.setText(ii6.M0(2131747815, null));
                    ai8Var.O.e(false, true);
                    ai8Var.p0();
                    break;
                }
        }
    }

    public ln0(by4 by4Var) {
        this.a = (byte) 1;
        this.c = by4Var;
    }

    public ln0(ym5 ym5Var) {
        this.a = (byte) 2;
        this.c = ym5Var;
        this.b = new xb5(this, (byte) 14);
    }

    public ln0(ai8 ai8Var) {
        this.a = (byte) 3;
        this.c = ai8Var;
        this.b = new j38(this, (byte) 21);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
