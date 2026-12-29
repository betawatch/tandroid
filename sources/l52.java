// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l52 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1 = 2;
    public final rm R1;
    public int S1;
    public final uo T1;
    public final /* synthetic */ ax7 U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l52(gvf gvfVar, Activity activity) {
        super(activity);
        this.U1 = gvfVar;
        this.S1 = 960;
        this.R1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.T1 = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        uoVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.Q1;
        ax7 ax7Var = this.U1;
        rm rmVar = this.R1;
        uo uoVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                uoVar.u(rmVar.a(yle.u0(this.S1 <= 0 ? yle.j7 : yle.J5, ((n52) ax7Var).c), false));
                int M = nm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height = getHeight() + getScrollY();
                uoVar.setBounds(M - nm.M(48.0f), height - Math.min(nm.M(44.0f), getHeight()), M, height);
                uoVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                uoVar.u(rmVar.a(yle.u0(this.S1 < 0 ? yle.j7 : yle.J5, ((kk6) ax7Var).getResourceProvider()), false));
                uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                uoVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                uoVar.u(rmVar.a(yle.u0(this.S1 <= 0 ? yle.j7 : yle.J5, ((gvf) ax7Var).getResourceProvider()), false));
                int M2 = nm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
                int height2 = getHeight() + getScrollY();
                uoVar.setBounds(M2 - nm.M(48.0f), height2 - Math.min(nm.M(44.0f), getHeight()), M2, height2);
                uoVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, sx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.Q1;
        uo uoVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (uoVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    uoVar.a();
                    int i4 = this.S1;
                    uoVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
                    invalidate();
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (uoVar != null) {
                    this.S1 = 96 - charSequence.length();
                    uoVar.a();
                    uoVar.t(this.S1 <= 12 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (uoVar != null) {
                    this.S1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
                    uoVar.a();
                    int i5 = this.S1;
                    uoVar.t(i5 <= 100 ? Integer.toString(i5) : "", isAttachedToWindow(), true);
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
            default:
                if (drawable == this.T1 || super.verifyDrawable(drawable)) {
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l52(n52 n52Var, Context context) {
        super(context);
        this.U1 = n52Var;
        this.S1 = 960;
        this.R1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.T1 = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        uoVar.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l52(kk6 kk6Var, Activity activity) {
        super(activity);
        this.U1 = kk6Var;
        this.R1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.T1 = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.setCallback(this);
        uoVar.b = 5;
    }
}
