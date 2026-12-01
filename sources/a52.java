// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class a52 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1 = 2;
    public final kl O1;
    public int P1;
    public final gn Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a52(pzc pzcVar, Activity activity) {
        super(activity);
        this.R1 = pzcVar;
        this.P1 = 960;
        this.O1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.Q1 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        gnVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.N1;
        Object obj = this.R1;
        kl klVar = this.O1;
        gn gnVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                gnVar.u(klVar.a(etb.v0(this.P1 <= 0 ? etb.p7 : etb.P5, ((c52) obj).c), false));
                int M = gl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                gnVar.setBounds(M - gl.M(48.0f), height - Math.min(gl.M(44.0f), getHeight()), M, height);
                gnVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                gnVar.u(klVar.a(etb.v0(this.P1 < 0 ? etb.p7 : etb.P5, ((zf6) obj).getResourceProvider()), false));
                gnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                gnVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                gnVar.u(klVar.a(etb.v0(this.P1 < 0 ? etb.p7 : etb.P5, (atb) obj), false));
                gnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                gnVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                gnVar.u(klVar.a(etb.v0(this.P1 <= 0 ? etb.p7 : etb.P5, ((pzc) obj).getResourceProvider()), false));
                int M2 = gl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                gnVar.setBounds(M2 - gl.M(48.0f), height2 - Math.min(gl.M(44.0f), getHeight()), M2, height2);
                gnVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jv3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.N1;
        gn gnVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (gnVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    gnVar.a();
                    int i4 = this.P1;
                    gnVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (gnVar != null) {
                    this.P1 = 96 - charSequence.length();
                    gnVar.a();
                    gnVar.t(this.P1 <= 12 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (gnVar != null) {
                    this.P1 = 32 - charSequence.length();
                    gnVar.a();
                    gnVar.t(this.P1 <= 4 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (gnVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    gnVar.a();
                    int i5 = this.P1;
                    gnVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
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
    public a52(Activity activity, atb atbVar) {
        super(activity);
        this.R1 = atbVar;
        this.O1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.Q1 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.setCallback(this);
        gnVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a52(c52 c52Var, Context context) {
        super(context);
        this.R1 = c52Var;
        this.P1 = 960;
        this.O1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.Q1 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        gnVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a52(zf6 zf6Var, Activity activity) {
        super(activity);
        this.R1 = zf6Var;
        this.O1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.Q1 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.setCallback(this);
        gnVar.b = 5;
    }
}
