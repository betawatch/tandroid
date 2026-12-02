// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sa9 extends FrameLayout {
    public final q96 a;
    public final t96 b;
    public final CheckBoxSquare c;

    public sa9(Context context, atb atbVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, vxe.d(18, 18.0f, (ue6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        q96 q96Var = new q96(this);
        this.a = q96Var;
        t96 t96Var = new t96(context, q96Var, atbVar);
        this.b = t96Var;
        cub.X(t96Var, etb.G6, atbVar);
        cub.G(t96Var, etb.J6, atbVar);
        t96Var.setTextSize(1, 15.0f);
        t96Var.setMaxLines(2);
        t96Var.setGravity((ue6.a0 ? 5 : 3) | 16);
        t96Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = ue6.a0;
        addView(t96Var, vxe.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        q96 q96Var = this.a;
        if (q96Var != null) {
            canvas.save();
            t96 t96Var = this.b;
            canvas.translate(t96Var.getLeft(), t96Var.getTop());
            if (q96Var.g(canvas)) {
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
