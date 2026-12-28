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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class co0 extends n7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public co0(do0 do0Var) {
        this.a = (byte) 0;
        this.c = do0Var;
        this.b = new qz(this, (byte) 18);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || g59.s(" ", lowerCase2, lowerCase) || g59.s(".", lowerCase2, lowerCase)) {
            return true;
        }
        String N3 = nm.N3(lowerCase);
        String N32 = nm.N3(lowerCase2);
        return N3.startsWith(N32) || N3.contains(" ".concat(N32)) || N3.contains(".".concat(N32));
    }

    @Override // n7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((sh8) this.c).finishFragment();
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
                do0 do0Var = (do0) obj;
                do0Var.w = null;
                nm.r((qz) this.b);
                eb ebVar = do0Var.f;
                if (ebVar != null) {
                    ebVar.c();
                    do0Var.f = null;
                }
                xa xaVar = do0Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    do0Var.a.i3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                cz4 cz4Var = (cz4) obj;
                ov ovVar = cz4Var.d;
                v62 v62Var = cz4Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                v62Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(v62Var, (Property<v62, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(v62Var, (Property<v62, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(v62Var, (Property<v62, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = cz4Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                ovVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ovVar, (Property<ov, Float>) property3, 1.0f));
                ovVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(cz4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new sy4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(h63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new u5((Object) this, (Object) searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                bn5 bn5Var = (bn5) obj;
                bn5Var.r = null;
                bn5Var.n = false;
                nm.r((r45) this.b);
                xa xaVar2 = bn5Var.a;
                if (xaVar2 != null) {
                    xaVar2.j3.O(true);
                    bn5Var.a.i3.g1(0, 0);
                }
                bn5Var.w.d.setText(ki6.M0(TextUtils.isEmpty(bn5Var.r) ? 2131742264 : 2131742263, null));
                break;
        }
    }

    @Override // n7
    public final void i() {
        switch (this.a) {
            case 1:
                cz4 cz4Var = (cz4) this.c;
                ov ovVar = cz4Var.d;
                FrameLayout frameLayout = cz4Var.h;
                v62 v62Var = cz4Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(v62Var, (Property<v62, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(v62Var, (Property<v62, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(v62Var, (Property<v62, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = cz4Var.K.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ovVar, (Property<ov, Float>) property3, 0.0f));
                ovVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 1.0f));
                cz4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new sy4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(h63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new ti4((Object) this, (byte) 4));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((sh8) this.c).o0(editTextBoldCursor);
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
                do0 do0Var = (do0) obj;
                boolean z = !TextUtils.isEmpty(do0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(do0Var.w, obj2)) {
                    do0Var.w = obj2;
                    eb ebVar = do0Var.f;
                    if (ebVar != null) {
                        ebVar.c();
                    }
                    i = ((e) do0Var).currentAccount;
                    eb ebVar2 = new eb(obj2, i, new qz(do0Var, (byte) 17));
                    do0Var.f = ebVar2;
                    ebVar2.a();
                    qz qzVar = (qz) this.b;
                    nm.r(qzVar);
                    nm.i3(qzVar, 500L);
                }
                xa xaVar = do0Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        do0Var.a.i3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                uy4 uy4Var = ((cz4) obj).r;
                zk4 zk4Var = uy4Var.w;
                if (!TextUtils.equals(uy4Var.f, obj3)) {
                    if (uy4Var.e != -1) {
                        ConnectionsManager.getInstance(uy4Var.x.a).cancelRequest(uy4Var.e, true);
                        uy4Var.e = -1;
                    }
                    uy4Var.d = false;
                    uy4Var.h = null;
                }
                uy4Var.f = obj3;
                nm.r(zk4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    uy4Var.F(true);
                    nm.i3(zk4Var, 1500L);
                    break;
                } else {
                    uy4Var.c.clear();
                    uy4Var.F(false);
                    uy4Var.f();
                    break;
                }
            case 2:
                bn5 bn5Var = (bn5) obj;
                boolean z2 = !TextUtils.isEmpty(bn5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(bn5Var.r, obj4)) {
                    bn5Var.r = obj4;
                    bn5Var.n = true;
                    r45 r45Var = (r45) this.b;
                    nm.r(r45Var);
                    nm.i3(r45Var, 500L);
                    bn5Var.w.d.setText(ki6.M0(TextUtils.isEmpty(obj4) ? 2131742264 : 2131742263, null));
                }
                xa xaVar2 = bn5Var.a;
                if (xaVar2 != null) {
                    xaVar2.j3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        bn5Var.a.i3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                hh8 hh8Var = (hh8) this.b;
                sh8 sh8Var = (sh8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    nm.r(hh8Var);
                    nm.i3(hh8Var, 1200L);
                    break;
                } else {
                    sh8Var.f.clear();
                    sh8Var.h.clear();
                    sh8Var.w = null;
                    sh8Var.s = true;
                    sh8Var.r = false;
                    if (sh8Var.y != 0) {
                        i2 = ((e) sh8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(sh8Var.y, true);
                        sh8Var.y = 0;
                    }
                    sh8Var.R.d.setText(ki6.M0(2131747738, null));
                    sh8Var.R.e(false, true);
                    sh8Var.w0();
                    break;
                }
        }
    }

    public co0(cz4 cz4Var) {
        this.a = (byte) 1;
        this.c = cz4Var;
    }

    public co0(bn5 bn5Var) {
        this.a = (byte) 2;
        this.c = bn5Var;
        this.b = new r45(this, (byte) 23);
    }

    public co0(sh8 sh8Var) {
        this.a = (byte) 3;
        this.c = sh8Var;
        this.b = new hh8(this, (byte) 1);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
