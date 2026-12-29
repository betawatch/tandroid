// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bg9 extends FrameLayout {
    public final ld6 a;
    public final od6 b;
    public final CheckBoxSquare c;

    public bg9(Context context, ule uleVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, euh.d(18, 18.0f, (fj6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        ld6 ld6Var = new ld6(this);
        this.a = ld6Var;
        od6 od6Var = new od6(context, ld6Var, uleVar);
        this.b = od6Var;
        ane.X(od6Var, yle.A6, uleVar);
        ane.G(od6Var, yle.D6, uleVar);
        od6Var.setTextSize(1, 15.0f);
        od6Var.setMaxLines(2);
        od6Var.setGravity((fj6.a0 ? 5 : 3) | 16);
        od6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = fj6.a0;
        addView(od6Var, euh.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        ld6 ld6Var = this.a;
        if (ld6Var != null) {
            canvas.save();
            od6 od6Var = this.b;
            canvas.translate(od6Var.getLeft(), od6Var.getTop());
            if (ld6Var.g(canvas)) {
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
