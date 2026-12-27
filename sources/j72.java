// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j72 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1 = 2;
    public final en R1;
    public int S1;
    public final hp T1;
    public final /* synthetic */ Object U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j72(nze nzeVar, Activity activity) {
        super(activity);
        this.U1 = nzeVar;
        this.S1 = 960;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, c93.h);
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
                hpVar.u(enVar.a(fqd.u0(this.S1 <= 0 ? fqd.j7 : fqd.J5, ((l72) obj).c), false));
                int M = an.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                hpVar.setBounds(M - an.M(48.0f), height - Math.min(an.M(44.0f), getHeight()), M, height);
                hpVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                hpVar.u(enVar.a(fqd.u0(this.S1 < 0 ? fqd.j7 : fqd.J5, ((up6) obj).getResourceProvider()), false));
                hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hpVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                hpVar.u(enVar.a(fqd.u0(this.S1 < 0 ? fqd.j7 : fqd.J5, (bqd) obj), false));
                hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hpVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                hpVar.u(enVar.a(fqd.u0(this.S1 <= 0 ? fqd.j7 : fqd.J5, ((nze) obj).getResourceProvider()), false));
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView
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
    public j72(Activity activity, bqd bqdVar) {
        super(activity);
        this.U1 = bqdVar;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, c93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j72(l72 l72Var, Context context) {
        super(context);
        this.U1 = l72Var;
        this.S1 = 960;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, c93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        hpVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j72(up6 up6Var, Activity activity) {
        super(activity);
        this.U1 = up6Var;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.T1 = hpVar;
        hpVar.n(0.2f, 160L, c93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }
}
