// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ef9 extends FrameLayout {
    public final fd6 a;
    public final id6 b;
    public final CheckBoxSquare c;

    public ef9(Context context, cyb cybVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, l3f.d(18, 18.0f, (ki6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        fd6 fd6Var = new fd6(this);
        this.a = fd6Var;
        id6 id6Var = new id6(context, fd6Var, cybVar);
        this.b = id6Var;
        izb.X(id6Var, gyb.A6, cybVar);
        izb.G(id6Var, gyb.D6, cybVar);
        id6Var.setTextSize(1, 15.0f);
        id6Var.setMaxLines(2);
        id6Var.setGravity((ki6.a0 ? 5 : 3) | 16);
        id6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = ki6.a0;
        addView(id6Var, l3f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        fd6 fd6Var = this.a;
        if (fd6Var != null) {
            canvas.save();
            id6 id6Var = this.b;
            canvas.translate(id6Var.getLeft(), id6Var.getTop());
            if (fd6Var.g(canvas)) {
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
