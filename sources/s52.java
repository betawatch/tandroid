// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s52 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1 = 2;
    public final em O1;
    public int P1;
    public final ho Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(p2d p2dVar, Activity activity) {
        super(activity);
        this.R1 = p2dVar;
        this.P1 = 960;
        this.O1 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.Q1 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.b = 5;
        hoVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.N1;
        Object obj = this.R1;
        em emVar = this.O1;
        ho hoVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                hoVar.u(emVar.a(jwb.w0(this.P1 <= 0 ? jwb.p7 : jwb.P5, ((u52) obj).c), false));
                int M = am.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                hoVar.setBounds(M - am.M(48.0f), height - Math.min(am.M(44.0f), getHeight()), M, height);
                hoVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                hoVar.u(emVar.a(jwb.w0(this.P1 < 0 ? jwb.p7 : jwb.P5, ((oi6) obj).getResourceProvider()), false));
                hoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hoVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                hoVar.u(emVar.a(jwb.w0(this.P1 < 0 ? jwb.p7 : jwb.P5, (ewb) obj), false));
                hoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                hoVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                hoVar.u(emVar.a(jwb.w0(this.P1 <= 0 ? jwb.p7 : jwb.P5, ((p2d) obj).getResourceProvider()), false));
                int M2 = am.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                hoVar.setBounds(M2 - am.M(48.0f), height2 - Math.min(am.M(44.0f), getHeight()), M2, height2);
                hoVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.N1;
        ho hoVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hoVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    hoVar.a();
                    int i4 = this.P1;
                    hoVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hoVar != null) {
                    this.P1 = 96 - charSequence.length();
                    hoVar.a();
                    hoVar.t(this.P1 <= 12 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hoVar != null) {
                    this.P1 = 32 - charSequence.length();
                    hoVar.a();
                    hoVar.t(this.P1 <= 4 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (hoVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    hoVar.a();
                    int i5 = this.P1;
                    hoVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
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
    public s52(Activity activity, ewb ewbVar) {
        super(activity);
        this.R1 = ewbVar;
        this.O1 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.Q1 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.setCallback(this);
        hoVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(u52 u52Var, Context context) {
        super(context);
        this.R1 = u52Var;
        this.P1 = 960;
        this.O1 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.Q1 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.b = 5;
        hoVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(oi6 oi6Var, Activity activity) {
        super(activity);
        this.R1 = oi6Var;
        this.O1 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.Q1 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.setCallback(this);
        hoVar.b = 5;
    }
}
