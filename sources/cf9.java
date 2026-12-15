// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cf9 extends FrameLayout {
    public final dd6 a;
    public final gd6 b;
    public final CheckBoxSquare c;

    public cf9(Context context, ayb aybVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, j3f.d(18, 18.0f, (ii6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        dd6 dd6Var = new dd6(this);
        this.a = dd6Var;
        gd6 gd6Var = new gd6(context, dd6Var, aybVar);
        this.b = gd6Var;
        gzb.X(gd6Var, eyb.A6, aybVar);
        gzb.G(gd6Var, eyb.D6, aybVar);
        gd6Var.setTextSize(1, 15.0f);
        gd6Var.setMaxLines(2);
        gd6Var.setGravity((ii6.a0 ? 5 : 3) | 16);
        gd6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = ii6.a0;
        addView(gd6Var, j3f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        dd6 dd6Var = this.a;
        if (dd6Var != null) {
            canvas.save();
            gd6 gd6Var = this.b;
            canvas.translate(gd6Var.getLeft(), gd6Var.getTop());
            if (dd6Var.g(canvas)) {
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
