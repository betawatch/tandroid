// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kb9 extends FrameLayout {
    public final ka6 a;
    public final na6 b;
    public final CheckBoxSquare c;

    public kb9(Context context, stb stbVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, tye.d(18, 18.0f, (pf6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        ka6 ka6Var = new ka6(this);
        this.a = ka6Var;
        na6 na6Var = new na6(context, ka6Var, stbVar);
        this.b = na6Var;
        vub.X(na6Var, xtb.G6, stbVar);
        vub.G(na6Var, xtb.J6, stbVar);
        na6Var.setTextSize(1, 15.0f);
        na6Var.setMaxLines(2);
        na6Var.setGravity((pf6.a0 ? 5 : 3) | 16);
        na6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = pf6.a0;
        addView(na6Var, tye.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        ka6 ka6Var = this.a;
        if (ka6Var != null) {
            canvas.save();
            na6 na6Var = this.b;
            canvas.translate(na6Var.getLeft(), na6Var.getTop());
            if (ka6Var.g(canvas)) {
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
