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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class co0 extends p7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public co0(do0 do0Var) {
        this.a = (byte) 0;
        this.c = do0Var;
        this.b = new a00(this, (byte) 16);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || le9.t(" ", lowerCase2, lowerCase) || le9.t(".", lowerCase2, lowerCase)) {
            return true;
        }
        String L3 = cm.L3(lowerCase);
        String L32 = cm.L3(lowerCase2);
        return L3.startsWith(L32) || L3.contains(" ".concat(L32)) || L3.contains(".".concat(L32));
    }

    @Override // p7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((so8) this.c).finishFragment();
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
                do0 do0Var = (do0) obj;
                do0Var.w = null;
                cm.r((a00) this.b);
                gb gbVar = do0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    do0Var.f = null;
                }
                za zaVar = do0Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                    do0Var.a.j3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                e25 e25Var = (e25) obj;
                ev evVar = e25Var.d;
                f82 f82Var = e25Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                f82Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, (Property<f82, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, (Property<f82, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, (Property<f82, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = e25Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                evVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(evVar, (Property<ev, Float>) property3, 1.0f));
                evVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(e25Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new u15(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(i83.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5((Object) this, (Object) searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                sr5 sr5Var = (sr5) obj;
                sr5Var.r = null;
                sr5Var.n = false;
                cm.r((ff5) this.b);
                za zaVar2 = sr5Var.a;
                if (zaVar2 != null) {
                    zaVar2.k3.O(true);
                    sr5Var.a.j3.g1(0, 0);
                }
                sr5Var.w.d.setText(on6.M0(TextUtils.isEmpty(sr5Var.r) ? 2131742337 : 2131742336, null));
                break;
        }
    }

    @Override // p7
    public final void i() {
        switch (this.a) {
            case 1:
                e25 e25Var = (e25) this.c;
                ev evVar = e25Var.d;
                FrameLayout frameLayout = e25Var.h;
                f82 f82Var = e25Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 1;
                byte b2 = 0;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, (Property<f82, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, (Property<f82, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f82Var, (Property<f82, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = e25Var.K.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(evVar, (Property<ev, Float>) property3, 0.0f));
                evVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 1.0f));
                e25Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new u15(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(i83.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new g15(this, b));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((so8) this.c).n0(editTextBoldCursor);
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
                do0 do0Var = (do0) obj;
                boolean z = !TextUtils.isEmpty(do0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(do0Var.w, obj2)) {
                    do0Var.w = obj2;
                    gb gbVar = do0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    i = ((e) do0Var).currentAccount;
                    gb gbVar2 = new gb(obj2, i, new a00(do0Var, (byte) 15));
                    do0Var.f = gbVar2;
                    gbVar2.a();
                    a00 a00Var = (a00) this.b;
                    cm.r(a00Var);
                    cm.g3(a00Var, 500L);
                }
                za zaVar = do0Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        do0Var.a.j3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                w15 w15Var = ((e25) obj).r;
                cp4 cp4Var = w15Var.w;
                if (!TextUtils.equals(w15Var.f, obj3)) {
                    if (w15Var.e != -1) {
                        ConnectionsManager.getInstance(w15Var.x.a).cancelRequest(w15Var.e, true);
                        w15Var.e = -1;
                    }
                    w15Var.d = false;
                    w15Var.h = null;
                }
                w15Var.f = obj3;
                cm.r(cp4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    w15Var.F(true);
                    cm.g3(cp4Var, 1500L);
                    break;
                } else {
                    w15Var.c.clear();
                    w15Var.F(false);
                    w15Var.f();
                    break;
                }
            case 2:
                sr5 sr5Var = (sr5) obj;
                boolean z2 = !TextUtils.isEmpty(sr5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(sr5Var.r, obj4)) {
                    sr5Var.r = obj4;
                    sr5Var.n = true;
                    ff5 ff5Var = (ff5) this.b;
                    cm.r(ff5Var);
                    cm.g3(ff5Var, 500L);
                    sr5Var.w.d.setText(on6.M0(TextUtils.isEmpty(obj4) ? 2131742337 : 2131742336, null));
                }
                za zaVar2 = sr5Var.a;
                if (zaVar2 != null) {
                    zaVar2.k3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        sr5Var.a.j3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                p88 p88Var = (p88) this.b;
                so8 so8Var = (so8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    cm.r(p88Var);
                    cm.g3(p88Var, 1200L);
                    break;
                } else {
                    so8Var.f.clear();
                    so8Var.h.clear();
                    so8Var.w = null;
                    so8Var.s = true;
                    so8Var.r = false;
                    if (so8Var.y != 0) {
                        i2 = ((e) so8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(so8Var.y, true);
                        so8Var.y = 0;
                    }
                    so8Var.R.d.setText(on6.M0(2131747779, null));
                    so8Var.R.e(false, true);
                    so8Var.v0();
                    break;
                }
        }
    }

    public co0(e25 e25Var) {
        this.a = (byte) 1;
        this.c = e25Var;
    }

    public co0(sr5 sr5Var) {
        this.a = (byte) 2;
        this.c = sr5Var;
        this.b = new ff5(this, (byte) 15);
    }

    public co0(so8 so8Var) {
        this.a = (byte) 3;
        this.c = so8Var;
        this.b = new p88(this, (byte) 23);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
