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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        if (lowerCase.startsWith(lowerCase2) || y69.s(" ", lowerCase2, lowerCase) || y69.s(".", lowerCase2, lowerCase)) {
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
                ((kj8) this.c).finishFragment();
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
                dz4 dz4Var = (dz4) obj;
                ov ovVar = dz4Var.d;
                w62 w62Var = dz4Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                w62Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(w62Var, (Property<w62, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(w62Var, (Property<w62, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(w62Var, (Property<w62, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = dz4Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                ovVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ovVar, (Property<ov, Float>) property3, 1.0f));
                ovVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(dz4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ty4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(i63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new u5((Object) this, (Object) searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                dn5 dn5Var = (dn5) obj;
                dn5Var.r = null;
                dn5Var.n = false;
                nm.r((s45) this.b);
                xa xaVar2 = dn5Var.a;
                if (xaVar2 != null) {
                    xaVar2.j3.O(true);
                    dn5Var.a.i3.g1(0, 0);
                }
                dn5Var.w.d.setText(fj6.M0(TextUtils.isEmpty(dn5Var.r) ? 2131742229 : 2131742228, null));
                break;
        }
    }

    @Override // n7
    public final void i() {
        switch (this.a) {
            case 1:
                dz4 dz4Var = (dz4) this.c;
                ov ovVar = dz4Var.d;
                FrameLayout frameLayout = dz4Var.h;
                w62 w62Var = dz4Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(w62Var, (Property<w62, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(w62Var, (Property<w62, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(w62Var, (Property<w62, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = dz4Var.K.getSearchField();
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
                dz4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ty4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(i63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new ui4((Object) this, (byte) 4));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((kj8) this.c).o0(editTextBoldCursor);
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
                vy4 vy4Var = ((dz4) obj).r;
                al4 al4Var = vy4Var.w;
                if (!TextUtils.equals(vy4Var.f, obj3)) {
                    if (vy4Var.e != -1) {
                        ConnectionsManager.getInstance(vy4Var.x.a).cancelRequest(vy4Var.e, true);
                        vy4Var.e = -1;
                    }
                    vy4Var.d = false;
                    vy4Var.h = null;
                }
                vy4Var.f = obj3;
                nm.r(al4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    vy4Var.F(true);
                    nm.i3(al4Var, 1500L);
                    break;
                } else {
                    vy4Var.c.clear();
                    vy4Var.F(false);
                    vy4Var.f();
                    break;
                }
            case 2:
                dn5 dn5Var = (dn5) obj;
                boolean z2 = !TextUtils.isEmpty(dn5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(dn5Var.r, obj4)) {
                    dn5Var.r = obj4;
                    dn5Var.n = true;
                    s45 s45Var = (s45) this.b;
                    nm.r(s45Var);
                    nm.i3(s45Var, 500L);
                    dn5Var.w.d.setText(fj6.M0(TextUtils.isEmpty(obj4) ? 2131742229 : 2131742228, null));
                }
                xa xaVar2 = dn5Var.a;
                if (xaVar2 != null) {
                    xaVar2.j3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        dn5Var.a.i3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                zh8 zh8Var = (zh8) this.b;
                kj8 kj8Var = (kj8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    nm.r(zh8Var);
                    nm.i3(zh8Var, 1200L);
                    break;
                } else {
                    kj8Var.f.clear();
                    kj8Var.h.clear();
                    kj8Var.w = null;
                    kj8Var.s = true;
                    kj8Var.r = false;
                    if (kj8Var.y != 0) {
                        i2 = ((e) kj8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(kj8Var.y, true);
                        kj8Var.y = 0;
                    }
                    kj8Var.R.d.setText(fj6.M0(2131747705, null));
                    kj8Var.R.e(false, true);
                    kj8Var.w0();
                    break;
                }
        }
    }

    public co0(dz4 dz4Var) {
        this.a = (byte) 1;
        this.c = dz4Var;
    }

    public co0(dn5 dn5Var) {
        this.a = (byte) 2;
        this.c = dn5Var;
        this.b = new s45(this, (byte) 23);
    }

    public co0(kj8 kj8Var) {
        this.a = (byte) 3;
        this.c = kj8Var;
        this.b = new zh8(this, (byte) 3);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
