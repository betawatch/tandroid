// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n52 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1 = 2;
    public final sl O1;
    public int P1;
    public final tn Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(j0d j0dVar, Activity activity) {
        super(activity);
        this.R1 = j0dVar;
        this.P1 = 960;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.Q1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.b = 5;
        tnVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.N1;
        Object obj = this.R1;
        sl slVar = this.O1;
        tn tnVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                tnVar.u(slVar.a(wtb.v0(this.P1 <= 0 ? wtb.p7 : wtb.P5, ((p52) obj).c), false));
                int M = ol.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                tnVar.setBounds(M - ol.M(48.0f), height - Math.min(ol.M(44.0f), getHeight()), M, height);
                tnVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                tnVar.u(slVar.a(wtb.v0(this.P1 < 0 ? wtb.p7 : wtb.P5, ((tg6) obj).getResourceProvider()), false));
                tnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                tnVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                tnVar.u(slVar.a(wtb.v0(this.P1 < 0 ? wtb.p7 : wtb.P5, (rtb) obj), false));
                tnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                tnVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                tnVar.u(slVar.a(wtb.v0(this.P1 <= 0 ? wtb.p7 : wtb.P5, ((j0d) obj).getResourceProvider()), false));
                int M2 = ol.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                tnVar.setBounds(M2 - ol.M(48.0f), height2 - Math.min(ol.M(44.0f), getHeight()), M2, height2);
                tnVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.N1;
        tn tnVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (tnVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    tnVar.a();
                    int i4 = this.P1;
                    tnVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (tnVar != null) {
                    this.P1 = 96 - charSequence.length();
                    tnVar.a();
                    tnVar.t(this.P1 <= 12 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (tnVar != null) {
                    this.P1 = 32 - charSequence.length();
                    tnVar.a();
                    tnVar.t(this.P1 <= 4 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (tnVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    tnVar.a();
                    int i5 = this.P1;
                    tnVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.N1) {
            case 0:
                if (drawable == this.Q1 || super.verifyDrawable(drawable)) {
                }
                break;
            case 1:
                if (drawable == this.Q1 || super.verifyDrawable(drawable)) {
                }
                break;
            case 2:
                if (drawable == this.Q1 || super.verifyDrawable(drawable)) {
                }
                break;
            default:
                if (drawable == this.Q1 || super.verifyDrawable(drawable)) {
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(Activity activity, rtb rtbVar) {
        super(activity);
        this.R1 = rtbVar;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.Q1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.setCallback(this);
        tnVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(p52 p52Var, Context context) {
        super(context);
        this.R1 = p52Var;
        this.P1 = 960;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.Q1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.b = 5;
        tnVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(tg6 tg6Var, Activity activity) {
        super(activity);
        this.R1 = tg6Var;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.Q1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.setCallback(this);
        tnVar.b = 5;
    }
}
