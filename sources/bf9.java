// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bf9 extends FrameLayout {
    public final cd6 a;
    public final fd6 b;
    public final CheckBoxSquare c;

    public bf9(Context context, yxb yxbVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, h3f.d(18, 18.0f, (hi6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        cd6 cd6Var = new cd6(this);
        this.a = cd6Var;
        fd6 fd6Var = new fd6(context, cd6Var, yxbVar);
        this.b = fd6Var;
        ezb.X(fd6Var, cyb.A6, yxbVar);
        ezb.G(fd6Var, cyb.D6, yxbVar);
        fd6Var.setTextSize(1, 15.0f);
        fd6Var.setMaxLines(2);
        fd6Var.setGravity((hi6.a0 ? 5 : 3) | 16);
        fd6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = hi6.a0;
        addView(fd6Var, h3f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        cd6 cd6Var = this.a;
        if (cd6Var != null) {
            canvas.save();
            fd6 fd6Var = this.b;
            canvas.translate(fd6Var.getLeft(), fd6Var.getTop());
            if (cd6Var.g(canvas)) {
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
