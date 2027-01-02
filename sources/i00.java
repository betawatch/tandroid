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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i00 extends cya {
    public final /* synthetic */ byte q0 = 1;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i00(o00 o00Var, Context context, ave aveVar) {
        super(context, aveVar);
        this.r0 = o00Var;
    }

    @Override // cya
    public final boolean d(float f) {
        switch (this.q0) {
            case 0:
                byte b = 0;
                if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
                    return false;
                }
                o00 o00Var = (o00) this.r0;
                Context context = o00Var.getContext();
                Activity X = pm.X(context);
                e R = LaunchActivity.R();
                if (X != null) {
                    X.getCurrentFocus();
                }
                View[] viewArr = new View[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o00Var.K0, context);
                String M0 = md6.M0(2131750223, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.a0(null, null, 2131750222, Integer.valueOf(o00Var.f2.d.gifts_per_round));
                k00 k00Var = new k00(context, o00Var.K0, b50.e(context, R.drawable.star_small_inner));
                k00Var.setTextSize(1, 18.0f);
                fwe.X(k00Var, eve.d5, o00Var.K0);
                fwe.l(k00Var, 34, eve.Gi, o00Var.K0);
                k00Var.setHintText(md6.M0(2131750221, null));
                k00Var.setFocusable(true);
                byte b2 = 2;
                k00Var.setInputType(2);
                k00Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
                fwe.F(k00Var, eve.e6, eve.f6, eve.j7, o00Var.K0);
                k00Var.setImeOptions(268435462);
                k00Var.setBackgroundDrawable(null);
                k00Var.o1 = pm.M(24.0f);
                k00Var.setPadding(pm.M(24.0f), pm.M(6.0f), 0, pm.M(6.0f));
                k00Var.addTextChangedListener(new l00(o00Var, viewArr, b));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(k00Var, f2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
                alertDialog$Builder.b();
                alertDialog$Builder.n(linearLayout);
                bfVar.a = pm.M(300.0f);
                alertDialog$Builder.j(md6.M0(2131750225, null), new n(o00Var, k00Var, (byte) 15));
                alertDialog$Builder.g(md6.M0(2131752532, null), new ez((byte) 1));
                bf[] bfVarArr = {bfVar};
                if (R != null) {
                    pm.Z2(X, R.getClassGuid());
                }
                bfVarArr[0].setOnDismissListener(new yg(k00Var, R, X, b2));
                bfVarArr[0].setOnShowListener(new gi(k00Var, (byte) 1));
                bfVarArr[0].show();
                View d = bfVarArr[0].d(-1);
                viewArr[0] = d;
                d.setAlpha(0.6f);
                bfVarArr[0].n0 = false;
                k00Var.setSelection(k00Var.getText().length());
                return true;
            default:
                return super.d(f);
        }
    }

    @Override // cya, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 0:
                if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - pm.M(48.0f)) {
                    return false;
                }
                super.dispatchTouchEvent(motionEvent);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // cya
    public final void e(int i) {
        byte b = this.q0;
        Object obj = this.r0;
        switch (b) {
            case 0:
                ((o00) obj).W0(i);
                break;
            default:
                ((xjf[]) obj)[0].a(Integer.valueOf(i));
                break;
        }
    }

    @Override // cya
    public final void setValue(int i) {
        switch (this.q0) {
            case 0:
                super.setValue(i);
                ((o00) this.r0).W0(i);
                break;
            default:
                super.setValue(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i00(Context context, e53 e53Var, xjf[] xjfVarArr) {
        super(context, e53Var);
        this.r0 = xjfVarArr;
    }
}
