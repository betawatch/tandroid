// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g52 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1 = 2;
    public final lm O1;
    public int P1;
    public final io Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g52(jxc jxcVar, Activity activity) {
        super(activity);
        this.R1 = jxcVar;
        this.P1 = 960;
        this.O1 = new lm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.b = 5;
        ioVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.N1;
        Object obj = this.R1;
        lm lmVar = this.O1;
        io ioVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ioVar.u(lmVar.a(brb.v0(this.P1 <= 0 ? brb.p7 : brb.P5, ((i52) obj).a), false));
                int L = hm.L(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                ioVar.setBounds(L - hm.L(48.0f), height - Math.min(hm.L(44.0f), getHeight()), L, height);
                ioVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                ioVar.u(lmVar.a(brb.v0(this.P1 < 0 ? brb.p7 : brb.P5, ((se6) obj).getResourceProvider()), false));
                ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                ioVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                ioVar.u(lmVar.a(brb.v0(this.P1 < 0 ? brb.p7 : brb.P5, (wqb) obj), false));
                ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                ioVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                ioVar.u(lmVar.a(brb.v0(this.P1 <= 0 ? brb.p7 : brb.P5, ((jxc) obj).getResourceProvider()), false));
                int L2 = hm.L(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                ioVar.setBounds(L2 - hm.L(48.0f), height2 - Math.min(hm.L(44.0f), getHeight()), L2, height2);
                ioVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView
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
    public g52(Activity activity, wqb wqbVar) {
        super(activity);
        this.R1 = wqbVar;
        this.O1 = new lm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g52(i52 i52Var, Context context) {
        super(context);
        this.R1 = i52Var;
        this.P1 = 960;
        this.O1 = new lm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.b = 5;
        ioVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g52(se6 se6Var, Activity activity) {
        super(activity);
        this.R1 = se6Var;
        this.O1 = new lm(this);
        io ioVar = new io(false, true, true);
        this.Q1 = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }
}
