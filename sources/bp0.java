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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bp0 extends p7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public bp0(cp0 cp0Var) {
        this.a = (byte) 0;
        this.c = cp0Var;
        this.b = new h00(this, (byte) 18);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || hd9.s(" ", lowerCase2, lowerCase) || hd9.s(".", lowerCase2, lowerCase)) {
            return true;
        }
        String M3 = cn.M3(lowerCase);
        String M32 = cn.M3(lowerCase2);
        return M3.startsWith(M32) || M3.contains(" ".concat(M32)) || M3.contains(".".concat(M32));
    }

    @Override // p7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((gp8) this.c).finishFragment();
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
                cp0 cp0Var = (cp0) obj;
                cp0Var.w = null;
                cn.r((h00) this.b);
                gb gbVar = cp0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    cp0Var.f = null;
                }
                za zaVar = cp0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    cp0Var.a.i3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                g35 g35Var = (g35) obj;
                ew ewVar = g35Var.d;
                a92 a92Var = g35Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                a92Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(a92Var, (Property<a92, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(a92Var, (Property<a92, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(a92Var, (Property<a92, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = g35Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                ewVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ewVar, (Property<ew, Float>) property3, 1.0f));
                ewVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(g35Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new w25(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(k93.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5((Object) this, (Object) searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                vs5 vs5Var = (vs5) obj;
                vs5Var.r = null;
                vs5Var.n = false;
                cn.r((w85) this.b);
                za zaVar2 = vs5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    vs5Var.a.i3.g1(0, 0);
                }
                vs5Var.w.d.setText(uo6.M0(TextUtils.isEmpty(vs5Var.r) ? 2131742264 : 2131742263, null));
                break;
        }
    }

    @Override // p7
    public final void i() {
        switch (this.a) {
            case 1:
                g35 g35Var = (g35) this.c;
                ew ewVar = g35Var.d;
                FrameLayout frameLayout = g35Var.h;
                a92 a92Var = g35Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(a92Var, (Property<a92, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(a92Var, (Property<a92, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(a92Var, (Property<a92, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = g35Var.K.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ewVar, (Property<ew, Float>) property3, 0.0f));
                ewVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 1.0f));
                g35Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new w25(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(k93.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new qo4((Object) this, (byte) 3));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((gp8) this.c).n0(editTextBoldCursor);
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
                cp0 cp0Var = (cp0) obj;
                boolean z = !TextUtils.isEmpty(cp0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(cp0Var.w, obj2)) {
                    cp0Var.w = obj2;
                    gb gbVar = cp0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    i = ((e) cp0Var).currentAccount;
                    gb gbVar2 = new gb(obj2, i, new h00(cp0Var, (byte) 17));
                    cp0Var.f = gbVar2;
                    gbVar2.a();
                    h00 h00Var = (h00) this.b;
                    cn.r(h00Var);
                    cn.h3(h00Var, 500L);
                }
                za zaVar = cp0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        cp0Var.a.i3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                y25 y25Var = ((g35) obj).r;
                yo4 yo4Var = y25Var.w;
                if (!TextUtils.equals(y25Var.f, obj3)) {
                    if (y25Var.e != -1) {
                        ConnectionsManager.getInstance(y25Var.x.a).cancelRequest(y25Var.e, true);
                        y25Var.e = -1;
                    }
                    y25Var.d = false;
                    y25Var.h = null;
                }
                y25Var.f = obj3;
                cn.r(yo4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    y25Var.F(true);
                    cn.h3(yo4Var, 1500L);
                    break;
                } else {
                    y25Var.c.clear();
                    y25Var.F(false);
                    y25Var.f();
                    break;
                }
            case 2:
                vs5 vs5Var = (vs5) obj;
                boolean z2 = !TextUtils.isEmpty(vs5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(vs5Var.r, obj4)) {
                    vs5Var.r = obj4;
                    vs5Var.n = true;
                    w85 w85Var = (w85) this.b;
                    cn.r(w85Var);
                    cn.h3(w85Var, 500L);
                    vs5Var.w.d.setText(uo6.M0(TextUtils.isEmpty(obj4) ? 2131742264 : 2131742263, null));
                }
                za zaVar2 = vs5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        vs5Var.a.i3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                uo8 uo8Var = (uo8) this.b;
                gp8 gp8Var = (gp8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    cn.r(uo8Var);
                    cn.h3(uo8Var, 1200L);
                    break;
                } else {
                    gp8Var.f.clear();
                    gp8Var.h.clear();
                    gp8Var.w = null;
                    gp8Var.s = true;
                    gp8Var.r = false;
                    if (gp8Var.y != 0) {
                        i2 = ((e) gp8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(gp8Var.y, true);
                        gp8Var.y = 0;
                    }
                    gp8Var.R.d.setText(uo6.M0(2131747738, null));
                    gp8Var.R.e(false, true);
                    gp8Var.w0();
                    break;
                }
        }
    }

    public bp0(g35 g35Var) {
        this.a = (byte) 1;
        this.c = g35Var;
    }

    public bp0(vs5 vs5Var) {
        this.a = (byte) 2;
        this.c = vs5Var;
        this.b = new w85(this, (byte) 23);
    }

    public bp0(gp8 gp8Var) {
        this.a = (byte) 3;
        this.c = gp8Var;
        this.b = new uo8(this, (byte) 1);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
