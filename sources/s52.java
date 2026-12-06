// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s52 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1 = 2;
    public final yl O1;
    public int P1;
    public final zn Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(e2d e2dVar, Activity activity) {
        super(activity);
        this.R1 = e2dVar;
        this.P1 = 960;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.Q1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        znVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.N1;
        Object obj = this.R1;
        yl ylVar = this.O1;
        zn znVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                znVar.u(ylVar.a(svb.w0(this.P1 <= 0 ? svb.p7 : svb.P5, ((u52) obj).c), false));
                int M = ul.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                znVar.setBounds(M - ul.M(48.0f), height - Math.min(ul.M(44.0f), getHeight()), M, height);
                znVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                znVar.u(ylVar.a(svb.w0(this.P1 < 0 ? svb.p7 : svb.P5, ((kh6) obj).getResourceProvider()), false));
                znVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                znVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                znVar.u(ylVar.a(svb.w0(this.P1 < 0 ? svb.p7 : svb.P5, (nvb) obj), false));
                znVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                znVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                znVar.u(ylVar.a(svb.w0(this.P1 <= 0 ? svb.p7 : svb.P5, ((e2d) obj).getResourceProvider()), false));
                int M2 = ul.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                znVar.setBounds(M2 - ul.M(48.0f), height2 - Math.min(ul.M(44.0f), getHeight()), M2, height2);
                znVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.N1;
        zn znVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (znVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    znVar.a();
                    int i4 = this.P1;
                    znVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (znVar != null) {
                    this.P1 = 96 - charSequence.length();
                    znVar.a();
                    znVar.t(this.P1 <= 12 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (znVar != null) {
                    this.P1 = 32 - charSequence.length();
                    znVar.a();
                    znVar.t(this.P1 <= 4 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (znVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    znVar.a();
                    int i5 = this.P1;
                    znVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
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
    public s52(Activity activity, nvb nvbVar) {
        super(activity);
        this.R1 = nvbVar;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.Q1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.setCallback(this);
        znVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(u52 u52Var, Context context) {
        super(context);
        this.R1 = u52Var;
        this.P1 = 960;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.Q1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        znVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(kh6 kh6Var, Activity activity) {
        super(activity);
        this.R1 = kh6Var;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.Q1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.setCallback(this);
        znVar.b = 5;
    }
}
