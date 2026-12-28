// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class je9 extends FrameLayout {
    public final hd6 a;
    public final kd6 b;
    public final CheckBoxSquare c;

    public je9(Context context, wie wieVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, nqh.d(18, 18.0f, (ki6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        hd6 hd6Var = new hd6(this);
        this.a = hd6Var;
        kd6 kd6Var = new kd6(context, hd6Var, wieVar);
        this.b = kd6Var;
        cke.X(kd6Var, aje.A6, wieVar);
        cke.G(kd6Var, aje.D6, wieVar);
        kd6Var.setTextSize(1, 15.0f);
        kd6Var.setMaxLines(2);
        kd6Var.setGravity((ki6.a0 ? 5 : 3) | 16);
        kd6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = ki6.a0;
        addView(kd6Var, nqh.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
        setWillNotDraw(false);
    }

    public CheckBoxSquare getCheckBox() {
        return this.c;
    }

    public TextView getTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        hd6 hd6Var = this.a;
        if (hd6Var != null) {
            canvas.save();
            kd6 kd6Var = this.b;
            canvas.translate(kd6Var.getLeft(), kd6Var.getTop());
            if (hd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    public void setChecked(boolean z) {
        this.c.a(z, true);
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
