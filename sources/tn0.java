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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tn0 extends p7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public tn0(un0 un0Var) {
        this.a = (byte) 0;
        this.c = un0Var;
        this.b = new lz(this, (byte) 18);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || sr2.A(" ", lowerCase2, lowerCase) || sr2.A(".", lowerCase2, lowerCase)) {
            return true;
        }
        String N3 = pm.N3(lowerCase);
        String N32 = pm.N3(lowerCase2);
        return N3.startsWith(N32) || N3.contains(" ".concat(N32)) || N3.contains(".".concat(N32));
    }

    @Override // p7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((wb8) this.c).finishFragment();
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
                un0 un0Var = (un0) obj;
                un0Var.w = null;
                pm.r((lz) this.b);
                gb gbVar = un0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    un0Var.f = null;
                }
                za zaVar = un0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    un0Var.a.i3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                tu4 tu4Var = (tu4) obj;
                pv pvVar = tu4Var.d;
                f52 f52Var = tu4Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                f52Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(f52Var, (Property<f52, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(f52Var, (Property<f52, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f52Var, (Property<f52, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = tu4Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                pvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(pvVar, (Property<pv, Float>) property3, 1.0f));
                pvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(tu4Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ju4(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(q33.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new w5((Object) this, (Object) searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                bi5 bi5Var = (bi5) obj;
                bi5Var.r = null;
                bi5Var.n = false;
                pm.r((c55) this.b);
                za zaVar2 = bi5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    bi5Var.a.i3.g1(0, 0);
                }
                bi5Var.w.d.setText(md6.M0(TextUtils.isEmpty(bi5Var.r) ? 2131742165 : 2131742164, null));
                break;
        }
    }

    @Override // p7
    public final void i() {
        switch (this.a) {
            case 1:
                tu4 tu4Var = (tu4) this.c;
                pv pvVar = tu4Var.d;
                FrameLayout frameLayout = tu4Var.h;
                f52 f52Var = tu4Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(f52Var, (Property<f52, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(f52Var, (Property<f52, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f52Var, (Property<f52, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = tu4Var.K.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(pvVar, (Property<pv, Float>) property3, 0.0f));
                pvVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 1.0f));
                tu4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ju4(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(q33.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new xe4((Object) this, (byte) 4));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((wb8) this.c).m0(editTextBoldCursor);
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
                un0 un0Var = (un0) obj;
                boolean z = !TextUtils.isEmpty(un0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(un0Var.w, obj2)) {
                    un0Var.w = obj2;
                    gb gbVar = un0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    i = ((e) un0Var).currentAccount;
                    gb gbVar2 = new gb(obj2, i, new lz(un0Var, (byte) 17));
                    un0Var.f = gbVar2;
                    gbVar2.a();
                    lz lzVar = (lz) this.b;
                    pm.r(lzVar);
                    pm.i3(lzVar, 500L);
                }
                za zaVar = un0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        un0Var.a.i3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                lu4 lu4Var = ((tu4) obj).r;
                sh4 sh4Var = lu4Var.w;
                if (!TextUtils.equals(lu4Var.f, obj3)) {
                    if (lu4Var.e != -1) {
                        ConnectionsManager.getInstance(lu4Var.x.a).cancelRequest(lu4Var.e, true);
                        lu4Var.e = -1;
                    }
                    lu4Var.d = false;
                    lu4Var.h = null;
                }
                lu4Var.f = obj3;
                pm.r(sh4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    lu4Var.F(true);
                    pm.i3(sh4Var, 1500L);
                    break;
                } else {
                    lu4Var.c.clear();
                    lu4Var.F(false);
                    lu4Var.f();
                    break;
                }
            case 2:
                bi5 bi5Var = (bi5) obj;
                boolean z2 = !TextUtils.isEmpty(bi5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(bi5Var.r, obj4)) {
                    bi5Var.r = obj4;
                    bi5Var.n = true;
                    c55 c55Var = (c55) this.b;
                    pm.r(c55Var);
                    pm.i3(c55Var, 500L);
                    bi5Var.w.d.setText(md6.M0(TextUtils.isEmpty(obj4) ? 2131742165 : 2131742164, null));
                }
                za zaVar2 = bi5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        bi5Var.a.i3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                xp7 xp7Var = (xp7) this.b;
                wb8 wb8Var = (wb8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    pm.r(xp7Var);
                    pm.i3(xp7Var, 1200L);
                    break;
                } else {
                    wb8Var.f.clear();
                    wb8Var.h.clear();
                    wb8Var.w = null;
                    wb8Var.s = true;
                    wb8Var.r = false;
                    if (wb8Var.y != 0) {
                        i2 = ((e) wb8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(wb8Var.y, true);
                        wb8Var.y = 0;
                    }
                    wb8Var.R.d.setText(md6.M0(2131747705, null));
                    wb8Var.R.e(false, true);
                    wb8Var.w0();
                    break;
                }
        }
    }

    public tn0(tu4 tu4Var) {
        this.a = (byte) 1;
        this.c = tu4Var;
    }

    public tn0(bi5 bi5Var) {
        this.a = (byte) 2;
        this.c = bi5Var;
        this.b = new c55(this, (byte) 19);
    }

    public tn0(wb8 wb8Var) {
        this.a = (byte) 3;
        this.c = wb8Var;
        this.b = new xp7(this, (byte) 29);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
