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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n00 extends z9b {
    public final /* synthetic */ t00 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n00(t00 t00Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.q0 = t00Var;
    }

    @Override // z9b
    public final boolean d(float f) {
        byte b = 0;
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        t00 t00Var = this.q0;
        Context context = t00Var.getContext();
        Activity X = nm.X(context);
        e R = LaunchActivity.R();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t00Var.K0, context);
        String M0 = fj6.M0(2131750223, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.a0(null, null, 2131750222, Integer.valueOf(t00Var.f2.d.gifts_per_round));
        p00 p00Var = new p00(context, t00Var.K0, h50.e(context, R.drawable.star_small_inner));
        p00Var.setTextSize(1, 18.0f);
        ane.X(p00Var, yle.d5, t00Var.K0);
        ane.l(p00Var, 34, yle.Gi, t00Var.K0);
        p00Var.setHintText(fj6.M0(2131750221, null));
        p00Var.setFocusable(true);
        byte b2 = 2;
        p00Var.setInputType(2);
        p00Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        ane.F(p00Var, yle.e6, yle.f6, yle.j7, t00Var.K0);
        p00Var.setImeOptions(268435462);
        p00Var.setBackgroundDrawable(null);
        p00Var.o1 = nm.M(24.0f);
        p00Var.setPadding(nm.M(24.0f), nm.M(6.0f), 0, nm.M(6.0f));
        p00Var.addTextChangedListener(new q00(t00Var, viewArr, b));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(p00Var, euh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        zeVar.a = nm.M(300.0f);
        alertDialog$Builder.j(fj6.M0(2131750225, null), new n(t00Var, p00Var, (byte) 15));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new jz((byte) 1));
        ze[] zeVarArr = {zeVar};
        if (R != null) {
            nm.Z2(X, R.getClassGuid());
        }
        zeVarArr[0].setOnDismissListener(new ug(p00Var, R, X, b2));
        zeVarArr[0].setOnShowListener(new ci(p00Var, (byte) 1));
        zeVarArr[0].show();
        View d = zeVarArr[0].d(-1);
        viewArr[0] = d;
        d.setAlpha(0.6f);
        zeVarArr[0].n0 = false;
        p00Var.setSelection(p00Var.getText().length());
        return true;
    }

    @Override // z9b, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - nm.M(48.0f)) {
            return false;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // z9b
    public final void e(int i) {
        this.q0.W0(i);
    }

    @Override // z9b
    public final void setValue(int i) {
        super.setValue(i);
        this.q0.W0(i);
    }
}
