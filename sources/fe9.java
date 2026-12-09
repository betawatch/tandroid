// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fe9 extends FrameLayout {
    public final fc6 a;
    public final ic6 b;
    public final CheckBoxSquare c;

    public fe9(Context context, iwb iwbVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, k1f.d(18, 18.0f, (kh6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        fc6 fc6Var = new fc6(this);
        this.a = fc6Var;
        ic6 ic6Var = new ic6(context, fc6Var, iwbVar);
        this.b = ic6Var;
        lxb.X(ic6Var, nwb.G6, iwbVar);
        lxb.G(ic6Var, nwb.J6, iwbVar);
        ic6Var.setTextSize(1, 15.0f);
        ic6Var.setMaxLines(2);
        ic6Var.setGravity((kh6.a0 ? 5 : 3) | 16);
        ic6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = kh6.a0;
        addView(ic6Var, k1f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        fc6 fc6Var = this.a;
        if (fc6Var != null) {
            canvas.save();
            ic6 ic6Var = this.b;
            canvas.translate(ic6Var.getLeft(), ic6Var.getTop());
            if (fc6Var.g(canvas)) {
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
