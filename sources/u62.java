// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u62 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1 = 2;
    public final gm R1;
    public int S1;
    public final jo T1;
    public final /* synthetic */ Object U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u62(ffd ffdVar, Activity activity) {
        super(activity);
        this.U1 = ffdVar;
        this.S1 = 960;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.T1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.b = 5;
        joVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.Q1;
        Object obj = this.U1;
        gm gmVar = this.R1;
        jo joVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                joVar.u(gmVar.a(j6c.u0(this.S1 <= 0 ? j6c.j7 : j6c.J5, ((w62) obj).c), false));
                int M = cm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                joVar.setBounds(M - cm.M(48.0f), height - Math.min(cm.M(44.0f), getHeight()), M, height);
                joVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                joVar.u(gmVar.a(j6c.u0(this.S1 < 0 ? j6c.j7 : j6c.J5, ((uo6) obj).getResourceProvider()), false));
                joVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                joVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                joVar.u(gmVar.a(j6c.u0(this.S1 < 0 ? j6c.j7 : j6c.J5, (f6c) obj), false));
                joVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                joVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                joVar.u(gmVar.a(j6c.u0(this.S1 <= 0 ? j6c.j7 : j6c.J5, ((ffd) obj).getResourceProvider()), false));
                int M2 = cm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                joVar.setBounds(M2 - cm.M(48.0f), height2 - Math.min(cm.M(44.0f), getHeight()), M2, height2);
                joVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.Q1;
        jo joVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (joVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    joVar.a();
                    int i4 = this.S1;
                    joVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (joVar != null) {
                    this.S1 = 96 - charSequence.length();
                    joVar.a();
                    joVar.t(this.S1 <= 12 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (joVar != null) {
                    this.S1 = 32 - charSequence.length();
                    joVar.a();
                    joVar.t(this.S1 <= 4 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (joVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    joVar.a();
                    int i5 = this.S1;
                    joVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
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
            case 2:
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
    public u62(Activity activity, f6c f6cVar) {
        super(activity);
        this.U1 = f6cVar;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.T1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.setCallback(this);
        joVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u62(w62 w62Var, Context context) {
        super(context);
        this.U1 = w62Var;
        this.S1 = 960;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.T1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.b = 5;
        joVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u62(uo6 uo6Var, Activity activity) {
        super(activity);
        this.U1 = uo6Var;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.T1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.setCallback(this);
        joVar.b = 5;
    }
}
