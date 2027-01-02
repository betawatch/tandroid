// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u32 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1 = 2;
    public final tm R1;
    public int S1;
    public final wo T1;
    public final /* synthetic */ fq7 U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u32(b3g b3gVar, Activity activity) {
        super(activity);
        this.U1 = b3gVar;
        this.S1 = 960;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.T1 = woVar;
        woVar.n(0.2f, 160L, q33.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        woVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.Q1;
        fq7 fq7Var = this.U1;
        tm tmVar = this.R1;
        wo woVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                woVar.u(tmVar.a(eve.u0(this.S1 <= 0 ? eve.j7 : eve.J5, ((w32) fq7Var).c), false));
                int M = pm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                woVar.setBounds(M - pm.M(48.0f), height - Math.min(pm.M(44.0f), getHeight()), M, height);
                woVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                woVar.u(tmVar.a(eve.u0(this.S1 < 0 ? eve.j7 : eve.J5, ((pe6) fq7Var).getResourceProvider()), false));
                woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                woVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                woVar.u(tmVar.a(eve.u0(this.S1 <= 0 ? eve.j7 : eve.J5, ((b3g) fq7Var).getResourceProvider()), false));
                int M2 = pm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                woVar.setBounds(M2 - pm.M(48.0f), height2 - Math.min(pm.M(44.0f), getHeight()), M2, height2);
                woVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.Q1;
        wo woVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    woVar.a();
                    int i4 = this.S1;
                    woVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 96 - charSequence.length();
                    woVar.a();
                    woVar.t(this.S1 <= 12 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    woVar.a();
                    int i5 = this.S1;
                    woVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.Q1) {
            case 0:
                if (drawable == this.T1 || super.verifyDrawable(drawable)) {
                }
                break;
            case 1:
                if (drawable == this.T1 || super.verifyDrawable(drawable)) {
                }
                break;
            default:
                if (drawable == this.T1 || super.verifyDrawable(drawable)) {
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u32(w32 w32Var, Context context) {
        super(context);
        this.U1 = w32Var;
        this.S1 = 960;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.T1 = woVar;
        woVar.n(0.2f, 160L, q33.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        woVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u32(pe6 pe6Var, Activity activity) {
        super(activity);
        this.U1 = pe6Var;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.T1 = woVar;
        woVar.n(0.2f, 160L, q33.h);
        woVar.w(pm.M(15.33f));
        woVar.setCallback(this);
        woVar.b = 5;
    }
}
