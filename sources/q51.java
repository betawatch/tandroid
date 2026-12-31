// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q51 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final tm R1;
    public int S1;
    public final wo T1;
    public final /* synthetic */ wue U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q51(Activity activity, wue wueVar, byte b) {
        super(activity);
        this.Q1 = b;
        switch (b) {
            case 1:
                this.U1 = wueVar;
                super(activity);
                this.R1 = new tm(this);
                wo woVar = new wo(false, true, true);
                this.T1 = woVar;
                woVar.n(0.2f, 160L, t43.h);
                woVar.w(pm.M(15.33f));
                woVar.setCallback(this);
                woVar.b = 5;
                break;
            default:
                this.U1 = wueVar;
                this.R1 = new tm(this);
                wo woVar2 = new wo(false, true, true);
                this.T1 = woVar2;
                woVar2.n(0.2f, 160L, t43.h);
                woVar2.w(pm.M(15.33f));
                woVar2.setCallback(this);
                woVar2.b = 5;
                break;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.Q1;
        wue wueVar = this.U1;
        tm tmVar = this.R1;
        wo woVar = this.T1;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                woVar.u(tmVar.a(ave.u0(this.S1 < 0 ? ave.j7 : ave.J5, wueVar), false));
                woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                woVar.draw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                woVar.u(tmVar.a(ave.u0(this.S1 < 0 ? ave.j7 : ave.J5, wueVar), false));
                woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                woVar.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                woVar.u(tmVar.a(ave.u0(this.S1 < 0 ? ave.j7 : ave.J5, wueVar), false));
                woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
                woVar.draw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), TLObject.FLAG_30));
                break;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), TLObject.FLAG_30));
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.Q1;
        wo woVar = this.T1;
        switch (b) {
            case 0:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 32 - charSequence.length();
                    woVar.a();
                    woVar.t(this.S1 <= 4 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            case 1:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 32 - charSequence.length();
                    woVar.a();
                    woVar.t(this.S1 <= 4 ? String.valueOf(this.S1) : "", true, true);
                    break;
                }
                break;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                if (woVar != null) {
                    this.S1 = 12 - charSequence.length();
                    woVar.a();
                    woVar.t(this.S1 <= 4 ? String.valueOf(this.S1) : "", true, true);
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
    public q51(Context context, wue wueVar) {
        super(context);
        this.Q1 = (byte) 2;
        this.U1 = wueVar;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.T1 = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.setCallback(this);
        woVar.b = 5;
    }
}
