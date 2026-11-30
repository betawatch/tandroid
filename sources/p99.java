// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p99 extends FrameLayout {
    public final s86 a;
    public final v86 b;
    public final CheckBoxSquare c;

    public p99(Context context, trb trbVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, rwe.d(18, 18.0f, (xd6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        s86 s86Var = new s86(this);
        this.a = s86Var;
        v86 v86Var = new v86(context, s86Var, trbVar);
        this.b = v86Var;
        vsb.X(v86Var, xrb.G6, trbVar);
        vsb.G(v86Var, xrb.J6, trbVar);
        v86Var.setTextSize(1, 15.0f);
        v86Var.setMaxLines(2);
        v86Var.setGravity((xd6.a0 ? 5 : 3) | 16);
        v86Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = xd6.a0;
        addView(v86Var, rwe.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        s86 s86Var = this.a;
        if (s86Var != null) {
            canvas.save();
            v86 v86Var = this.b;
            canvas.translate(v86Var.getLeft(), v86Var.getTop());
            if (s86Var.g(canvas)) {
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
