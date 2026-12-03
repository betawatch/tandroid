// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jb9 extends FrameLayout {
    public final ja6 a;
    public final ma6 b;
    public final CheckBoxSquare c;

    public jb9(Context context, rtb rtbVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, sye.d(18, 18.0f, (of6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        ja6 ja6Var = new ja6(this);
        this.a = ja6Var;
        ma6 ma6Var = new ma6(context, ja6Var, rtbVar);
        this.b = ma6Var;
        uub.X(ma6Var, wtb.G6, rtbVar);
        uub.G(ma6Var, wtb.J6, rtbVar);
        ma6Var.setTextSize(1, 15.0f);
        ma6Var.setMaxLines(2);
        ma6Var.setGravity((of6.a0 ? 5 : 3) | 16);
        ma6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = of6.a0;
        addView(ma6Var, sye.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        ja6 ja6Var = this.a;
        if (ja6Var != null) {
            canvas.save();
            ma6 ma6Var = this.b;
            canvas.translate(ma6Var.getLeft(), ma6Var.getTop());
            if (ja6Var.g(canvas)) {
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
