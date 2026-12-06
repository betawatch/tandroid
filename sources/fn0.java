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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fn0 extends p7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public fn0(gn0 gn0Var) {
        this.a = (byte) 0;
        this.c = gn0Var;
        this.b = new k00(this, (byte) 16);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || to9.t(" ", lowerCase2, lowerCase) || to9.t(".", lowerCase2, lowerCase)) {
            return true;
        }
        String K3 = ul.K3(lowerCase);
        String K32 = ul.K3(lowerCase2);
        return K3.startsWith(K32) || K3.contains(" ".concat(K32)) || K3.contains(".".concat(K32));
    }

    @Override // p7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((zf8) this.c).finishFragment();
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
                gn0 gn0Var = (gn0) obj;
                gn0Var.w = null;
                ul.r((k00) this.b);
                fb fbVar = gn0Var.f;
                if (fbVar != null) {
                    fbVar.c();
                    gn0Var.f = null;
                }
                ya yaVar = gn0Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    gn0Var.a.g3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                hx4 hx4Var = (hx4) obj;
                xu xuVar = hx4Var.d;
                c72 c72Var = hx4Var.G;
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
                EditTextBoldCursor searchField = hx4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                xuVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(xuVar, (Property<xu, Float>) property3, 1.0f));
                xuVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(hx4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ww4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(n63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 25));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                xk5 xk5Var = (xk5) obj;
                xk5Var.r = null;
                xk5Var.n = false;
                ul.r((dd5) this.b);
                ya yaVar2 = xk5Var.a;
                if (yaVar2 != null) {
                    yaVar2.h3.O(true);
                    xk5Var.a.g3.g1(0, 0);
                }
                xk5Var.y.d.setText(fg6.M0(TextUtils.isEmpty(xk5Var.r) ? 2131742418 : 2131742417, null));
                break;
        }
    }

    @Override // p7
    public final void i() {
        switch (this.a) {
            case 1:
                hx4 hx4Var = (hx4) this.c;
                xu xuVar = hx4Var.d;
                FrameLayout frameLayout = hx4Var.h;
                c72 c72Var = hx4Var.G;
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
                EditTextBoldCursor searchField = hx4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(xuVar, (Property<xu, Float>) property3, 0.0f));
                xuVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 1.0f));
                hx4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ww4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(n63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new xw4(this, b));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((zf8) this.c).g0(editTextBoldCursor);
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
                gn0 gn0Var = (gn0) obj;
                boolean z = !TextUtils.isEmpty(gn0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(gn0Var.w, obj2)) {
                    gn0Var.w = obj2;
                    fb fbVar = gn0Var.f;
                    if (fbVar != null) {
                        fbVar.c();
                    }
                    i = ((e) gn0Var).currentAccount;
                    fb fbVar2 = new fb(obj2, i, new k00(gn0Var, (byte) 15));
                    gn0Var.f = fbVar2;
                    fbVar2.a();
                    k00 k00Var = (k00) this.b;
                    ul.r(k00Var);
                    ul.f3(k00Var, 500L);
                }
                ya yaVar = gn0Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        gn0Var.a.g3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                zw4 zw4Var = ((hx4) obj).r;
                sk4 sk4Var = zw4Var.w;
                if (!TextUtils.equals(zw4Var.f, obj3)) {
                    if (zw4Var.e != -1) {
                        ConnectionsManager.getInstance(zw4Var.x.a).cancelRequest(zw4Var.e, true);
                        zw4Var.e = -1;
                    }
                    zw4Var.d = false;
                    zw4Var.h = null;
                }
                zw4Var.f = obj3;
                ul.r(sk4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    zw4Var.F(true);
                    ul.f3(sk4Var, 1500L);
                    break;
                } else {
                    zw4Var.c.clear();
                    zw4Var.F(false);
                    zw4Var.f();
                    break;
                }
            case 2:
                xk5 xk5Var = (xk5) obj;
                boolean z2 = !TextUtils.isEmpty(xk5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(xk5Var.r, obj4)) {
                    xk5Var.r = obj4;
                    xk5Var.n = true;
                    dd5 dd5Var = (dd5) this.b;
                    ul.r(dd5Var);
                    ul.f3(dd5Var, 500L);
                    xk5Var.y.d.setText(fg6.M0(TextUtils.isEmpty(obj4) ? 2131742418 : 2131742417, null));
                }
                ya yaVar2 = xk5Var.a;
                if (yaVar2 != null) {
                    yaVar2.h3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        xk5Var.a.g3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                k58 k58Var = (k58) this.b;
                zf8 zf8Var = (zf8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    ul.r(k58Var);
                    ul.f3(k58Var, 1200L);
                    break;
                } else {
                    zf8Var.f.clear();
                    zf8Var.h.clear();
                    zf8Var.w = null;
                    zf8Var.s = true;
                    zf8Var.r = false;
                    if (zf8Var.y != 0) {
                        i2 = ((e) zf8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(zf8Var.y, true);
                        zf8Var.y = 0;
                    }
                    zf8Var.O.d.setText(fg6.M0(2131747848, null));
                    zf8Var.O.e(false, true);
                    zf8Var.o0();
                    break;
                }
        }
    }

    public fn0(hx4 hx4Var) {
        this.a = (byte) 1;
        this.c = hx4Var;
    }

    public fn0(xk5 xk5Var) {
        this.a = (byte) 2;
        this.c = xk5Var;
        this.b = new dd5(this, (byte) 12);
    }

    public fn0(zf8 zf8Var) {
        this.a = (byte) 3;
        this.c = zf8Var;
        this.b = new k58(this, (byte) 17);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
