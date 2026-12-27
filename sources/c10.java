// default package

import android.app.Activity;
import android.content.Context;
import android.text.InputFilter;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c10 extends lib {
    public final /* synthetic */ i10 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c10(i10 i10Var, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.q0 = i10Var;
    }

    @Override // lib
    public final boolean d(float f) {
        byte b = 0;
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        i10 i10Var = this.q0;
        Context context = i10Var.getContext();
        Activity X = an.X(context);
        e R = LaunchActivity.R();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i10Var.K0, context);
        String M0 = oo6.M0(2131750223, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.a0(null, null, 2131750222, Integer.valueOf(i10Var.f2.d.gifts_per_round));
        e10 e10Var = new e10(context, i10Var.K0, w50.e(context, R.drawable.star_small_inner));
        e10Var.setTextSize(1, 18.0f);
        hrd.X(e10Var, fqd.d5, i10Var.K0);
        hrd.l(e10Var, 34, fqd.Gi, i10Var.K0);
        e10Var.setHintText(oo6.M0(2131750221, null));
        e10Var.setFocusable(true);
        byte b2 = 2;
        e10Var.setInputType(2);
        e10Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        hrd.F(e10Var, fqd.e6, fqd.f6, fqd.j7, i10Var.K0);
        e10Var.setImeOptions(268435462);
        e10Var.setBackgroundDrawable(null);
        e10Var.o1 = an.M(24.0f);
        e10Var.setPadding(an.M(24.0f), an.M(6.0f), 0, an.M(6.0f));
        e10Var.addTextChangedListener(new f10(i10Var, viewArr, b));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(e10Var, hyg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        dfVar.a = an.M(300.0f);
        alertDialog$Builder.j(oo6.M0(2131750225, null), new n(i10Var, e10Var, (byte) 15));
        alertDialog$Builder.g(oo6.M0(2131752532, null), new yz((byte) 1));
        df[] dfVarArr = {dfVar};
        if (R != null) {
            an.Z2(X, R.getClassGuid());
        }
        dfVarArr[0].setOnDismissListener(new xg(e10Var, R, X, b2));
        dfVarArr[0].setOnShowListener(new ci(e10Var, (byte) 1));
        dfVarArr[0].show();
        View d = dfVarArr[0].d(-1);
        viewArr[0] = d;
        d.setAlpha(0.6f);
        dfVarArr[0].n0 = false;
        e10Var.setSelection(e10Var.getText().length());
        return true;
    }

    @Override // lib, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - an.M(48.0f)) {
            return false;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // lib
    public final void e(int i) {
        this.q0.W0(i);
    }

    @Override // lib
    public final void setValue(int i) {
        super.setValue(i);
        this.q0.W0(i);
    }
}
