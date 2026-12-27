// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k72 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1 = 2;
    public final en R1;
    public int S1;
    public final hp T1;
    public final /* synthetic */ Object U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k72(c1f c1fVar, Activity activity) {
        super(activity);
        this.U1 = c1fVar;
        this.S1 = 960;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        hpVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.Q1;
        Object obj = this.U1;
        en enVar = this.R1;
        hp hpVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                hpVar.u(enVar.a(ord.u0(this.S1 <= 0 ? ord.j7 : ord.J5, ((m72) obj).c), false));
                int M = an.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                hpVar.setBounds(M - an.M(48.0f), height - Math.min(an.M(44.0f), getHeight()), M, height);
                hpVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                hpVar.u(enVar.a(ord.u0(this.S1 < 0 ? ord.j7 : ord.J5, ((wp6) obj).getResourceProvider()), false));
                hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hpVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                hpVar.u(enVar.a(ord.u0(this.S1 < 0 ? ord.j7 : ord.J5, (krd) obj), false));
                hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hpVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                hpVar.u(enVar.a(ord.u0(this.S1 <= 0 ? ord.j7 : ord.J5, ((c1f) obj).getResourceProvider()), false));
                int M2 = an.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                hpVar.setBounds(M2 - an.M(48.0f), height2 - Math.min(an.M(44.0f), getHeight()), M2, height2);
                hpVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.Q1;
        hp hpVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hpVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    hpVar.a();
                    int i4 = this.S1;
                    hpVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hpVar != null) {
                    this.S1 = 96 - charSequence.length();
                    hpVar.a();
                    hpVar.t(this.S1 <= 12 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hpVar != null) {
                    this.S1 = 32 - charSequence.length();
                    hpVar.a();
                    hpVar.t(this.S1 <= 4 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hpVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    hpVar.a();
                    int i5 = this.S1;
                    hpVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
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
    public k72(Activity activity, krd krdVar) {
        super(activity);
        this.U1 = krdVar;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k72(m72 m72Var, Context context) {
        super(context);
        this.U1 = m72Var;
        this.S1 = 960;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        hpVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k72(wp6 wp6Var, Activity activity) {
        super(activity);
        this.U1 = wp6Var;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }
}
