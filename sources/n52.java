// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.nio.charset.StandardCharsets;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n52 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1 = 2;
    public final tl O1;
    public int P1;
    public final un Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(x1d x1dVar, Activity activity) {
        super(activity);
        this.R1 = x1dVar;
        this.P1 = 960;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        unVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.N1;
        Object obj = this.R1;
        tl tlVar = this.O1;
        un unVar = this.Q1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                unVar.u(tlVar.a(lvb.v0(this.P1 <= 0 ? lvb.p7 : lvb.P5, ((p52) obj).c), false));
                int M = pl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                unVar.setBounds(M - pl.M(48.0f), height - Math.min(pl.M(44.0f), getHeight()), M, height);
                unVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                unVar.u(tlVar.a(lvb.v0(this.P1 < 0 ? lvb.p7 : lvb.P5, ((fh6) obj).getResourceProvider()), false));
                unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                unVar.draw(canvas);
                break;
            case 2:
                super.dispatchDraw(canvas);
                unVar.u(tlVar.a(lvb.v0(this.P1 < 0 ? lvb.p7 : lvb.P5, (hvb) obj), false));
                unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                unVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                unVar.u(tlVar.a(lvb.v0(this.P1 <= 0 ? lvb.p7 : lvb.P5, ((x1d) obj).getResourceProvider()), false));
                int M2 = pl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                unVar.setBounds(M2 - pl.M(48.0f), height2 - Math.min(pl.M(44.0f), getHeight()), M2, height2);
                unVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, fw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.N1;
        un unVar = this.Q1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (unVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    unVar.a();
                    int i4 = this.P1;
                    unVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (unVar != null) {
                    this.P1 = 96 - charSequence.length();
                    unVar.a();
                    unVar.t(this.P1 <= 12 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            case 2:
                super.onTextChanged(charSequence, i, i2, i3);
                if (unVar != null) {
                    this.P1 = 32 - charSequence.length();
                    unVar.a();
                    unVar.t(this.P1 <= 4 ? String.valueOf(this.P1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (unVar != null) {
                    this.P1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    unVar.a();
                    int i5 = this.P1;
                    unVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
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
    public n52(Activity activity, hvb hvbVar) {
        super(activity);
        this.R1 = hvbVar;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(p52 p52Var, Context context) {
        super(context);
        this.R1 = p52Var;
        this.P1 = 960;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        unVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(fh6 fh6Var, Activity activity) {
        super(activity);
        this.R1 = fh6Var;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.Q1 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }
}
