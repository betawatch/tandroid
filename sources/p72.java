// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p72 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1 = 2;
    public final gn R1;
    public int S1;
    public final jp T1;
    public final /* synthetic */ Object U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p72(kgd kgdVar, Activity activity) {
        super(activity);
        this.U1 = kgdVar;
        this.S1 = 960;
        this.R1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.T1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        jpVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.Q1;
        Object obj = this.U1;
        gn gnVar = this.R1;
        jp jpVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                jpVar.u(gnVar.a(d7c.u0(this.S1 <= 0 ? d7c.j7 : d7c.J5, ((r72) obj).c), false));
                int M = cn.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                jpVar.setBounds(M - cn.M(48.0f), height - Math.min(cn.M(44.0f), getHeight()), M, height);
                jpVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                jpVar.u(gnVar.a(d7c.u0(this.S1 < 0 ? d7c.j7 : d7c.J5, ((aq6) obj).getResourceProvider()), false));
                jpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                jpVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                jpVar.u(gnVar.a(d7c.u0(this.S1 < 0 ? d7c.j7 : d7c.J5, (z6c) obj), false));
                jpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                jpVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                jpVar.u(gnVar.a(d7c.u0(this.S1 <= 0 ? d7c.j7 : d7c.J5, ((kgd) obj).getResourceProvider()), false));
                int M2 = cn.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                jpVar.setBounds(M2 - cn.M(48.0f), height2 - Math.min(cn.M(44.0f), getHeight()), M2, height2);
                jpVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.Q1;
        jp jpVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (jpVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    jpVar.a();
                    int i4 = this.S1;
                    jpVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (jpVar != null) {
                    this.S1 = 96 - charSequence.length();
                    jpVar.a();
                    jpVar.t(this.S1 <= 12 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (jpVar != null) {
                    this.S1 = 32 - charSequence.length();
                    jpVar.a();
                    jpVar.t(this.S1 <= 4 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (jpVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    jpVar.a();
                    int i5 = this.S1;
                    jpVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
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
    public p72(Activity activity, z6c z6cVar) {
        super(activity);
        this.U1 = z6cVar;
        this.R1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.T1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.setCallback(this);
        jpVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p72(r72 r72Var, Context context) {
        super(context);
        this.U1 = r72Var;
        this.S1 = 960;
        this.R1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.T1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        jpVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p72(aq6 aq6Var, Activity activity) {
        super(activity);
        this.U1 = aq6Var;
        this.R1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.T1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.setCallback(this);
        jpVar.b = 5;
    }
}
