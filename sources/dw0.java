// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dw0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public dw0(ew0 ew0Var, boolean z, Context context) {
        super(context);
        this.a = ew0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(an.M(20.0f));
        hrd.O(radioButton, fqd.x5, fqd.y5, null);
        addView(radioButton, hyg.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = q7h.b(context, 16.0f, fqd.A6, true, null);
        b.setText(ew0Var.c);
        addView(b, hyg.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = q7h.b(context, 14.0f, fqd.s6, false, null);
        b2.setText(oo6.a0(null, null, 2131752936, oo6.a0(null, null, 2131742129, oo6.T(ew0Var.d / 1000), oo6.D0().o0().format(new Date(ew0Var.d / 1000)))));
        addView(b2, hyg.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(an.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, fqd.h0);
        }
    }
}
