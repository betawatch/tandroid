// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c61 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final rm R1;
    public int S1;
    public final uo T1;
    public final /* synthetic */ ule U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c61(Activity activity, ule uleVar, byte b) {
        super(activity);
        this.Q1 = b;
        switch (b) {
            case 1:
                this.U1 = uleVar;
                super(activity);
                this.R1 = new rm(this);
                uo uoVar = new uo(false, true, true);
                this.T1 = uoVar;
                uoVar.n(0.2f, 160L, i63.h);
                uoVar.w(nm.M(15.33f));
                uoVar.setCallback(this);
                uoVar.b = 5;
                break;
            default:
                this.U1 = uleVar;
                this.R1 = new rm(this);
                uo uoVar2 = new uo(false, true, true);
                this.T1 = uoVar2;
                uoVar2.n(0.2f, 160L, i63.h);
                uoVar2.w(nm.M(15.33f));
                uoVar2.setCallback(this);
                uoVar2.b = 5;
                break;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.Q1;
        ule uleVar = this.U1;
        rm rmVar = this.R1;
        uo uoVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                uoVar.u(rmVar.a(yle.u0(this.S1 < 0 ? yle.j7 : yle.J5, uleVar), false));
                uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                uoVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                uoVar.u(rmVar.a(yle.u0(this.S1 < 0 ? yle.j7 : yle.J5, uleVar), false));
                uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                uoVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), TLObject.FLAG_30));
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
                    this.S1 = 32 - charSequence.length();
                    uoVar.a();
                    uoVar.t(this.S1 <= 4 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (uoVar != null) {
                    this.S1 = 32 - charSequence.length();
                    uoVar.a();
                    uoVar.t(this.S1 <= 4 ? String.valueOf(this.S1) : "", true, true);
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
            default:
                if (drawable == this.T1 || super.verifyDrawable(drawable)) {
                }
                break;
        }
        return true;
    }
}
