// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s52 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1 = 2;
    public final fm O1;
    public int P1;
    public final io Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(t4d t4dVar, Activity activity) {
        super(activity);
        this.R1 = t4dVar;
        this.P1 = 960;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        ioVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.N1;
        Object obj = this.R1;
        fm fmVar = this.O1;
        io ioVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ioVar.u(fmVar.a(cyb.u0(this.P1 <= 0 ? cyb.j7 : cyb.J5, ((u52) obj).c), false));
                int M = bm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                ioVar.setBounds(M - bm.M(48.0f), height - Math.min(bm.M(44.0f), getHeight()), M, height);
                ioVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                ioVar.u(fmVar.a(cyb.u0(this.P1 < 0 ? cyb.j7 : cyb.J5, ((mj6) obj).getResourceProvider()), false));
                ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                ioVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                ioVar.u(fmVar.a(cyb.u0(this.P1 < 0 ? cyb.j7 : cyb.J5, (yxb) obj), false));
                ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                ioVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                ioVar.u(fmVar.a(cyb.u0(this.P1 <= 0 ? cyb.j7 : cyb.J5, ((t4d) obj).getResourceProvider()), false));
                int M2 = bm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                ioVar.setBounds(M2 - bm.M(48.0f), height2 - Math.min(bm.M(44.0f), getHeight()), M2, height2);
                ioVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.N1;
        io ioVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (ioVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    ioVar.a();
                    int i4 = this.P1;
                    ioVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (ioVar != null) {
                    this.P1 = 96 - charSequence.length();
                    ioVar.a();
                    ioVar.t(this.P1 <= 12 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (ioVar != null) {
                    this.P1 = 32 - charSequence.length();
                    ioVar.a();
                    ioVar.t(this.P1 <= 4 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (ioVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    ioVar.a();
                    int i5 = this.P1;
                    ioVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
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
    public s52(Activity activity, yxb yxbVar) {
        super(activity);
        this.R1 = yxbVar;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(u52 u52Var, Context context) {
        super(context);
        this.R1 = u52Var;
        this.P1 = 960;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        ioVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(mj6 mj6Var, Activity activity) {
        super(activity);
        this.R1 = mj6Var;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }
}
