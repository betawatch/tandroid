// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jv0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public jv0(kv0 kv0Var, boolean z, Context context) {
        super(context);
        this.a = kv0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(cm.M(20.0f));
        m7c.O(radioButton, j6c.x5, j6c.y5, null);
        addView(radioButton, zdf.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = ymf.b(context, 16.0f, j6c.A6, true, null);
        b.setText(kv0Var.c);
        addView(b, zdf.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = ymf.b(context, 14.0f, j6c.s6, false, null);
        b2.setText(on6.a0(null, null, 2131752968, on6.a0(null, null, 2131742202, on6.T(kv0Var.d / 1000), on6.D0().o0().format(new Date(kv0Var.d / 1000)))));
        addView(b2, zdf.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(cm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, j6c.h0);
        }
    }
}
