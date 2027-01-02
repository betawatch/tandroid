// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pu0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public pu0(qu0 qu0Var, boolean z, Context context) {
        super(context);
        this.a = qu0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(pm.M(20.0f));
        fwe.O(radioButton, eve.x5, eve.y5, null);
        addView(radioButton, f2i.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = wdi.b(context, 16.0f, eve.A6, true, null);
        b.setText(qu0Var.c);
        addView(b, f2i.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = wdi.b(context, 14.0f, eve.s6, false, null);
        b2.setText(md6.a0(null, null, 2131752936, md6.a0(null, null, 2131742030, md6.T(qu0Var.d / 1000), md6.D0().o0().format(new Date(qu0Var.d / 1000)))));
        addView(b2, f2i.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(pm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, eve.h0);
        }
    }
}
