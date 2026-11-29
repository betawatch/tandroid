// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q89 extends FrameLayout {
    public final k86 a;
    public final n86 b;
    public final CheckBoxSquare c;

    public q89(Context context, wqb wqbVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, dve.d(18, 18.0f, (nd6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        k86 k86Var = new k86(this);
        this.a = k86Var;
        n86 n86Var = new n86(context, k86Var, wqbVar);
        this.b = n86Var;
        asb.X(n86Var, brb.G6, wqbVar);
        asb.G(n86Var, brb.J6, wqbVar);
        n86Var.setTextSize(1, 15.0f);
        n86Var.setMaxLines(2);
        n86Var.setGravity((nd6.a0 ? 5 : 3) | 16);
        n86Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = nd6.a0;
        addView(n86Var, dve.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        k86 k86Var = this.a;
        if (k86Var != null) {
            canvas.save();
            n86 n86Var = this.b;
            canvas.translate(n86Var.getLeft(), n86Var.getTop());
            if (k86Var.g(canvas)) {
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
