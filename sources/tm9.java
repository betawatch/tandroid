// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tm9 extends FrameLayout {
    public final qj6 a;
    public final tj6 b;
    public final CheckBoxSquare c;

    public tm9(Context context, z6c z6cVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, eff.d(18, 18.0f, (uo6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        qj6 qj6Var = new qj6(this);
        this.a = qj6Var;
        tj6 tj6Var = new tj6(context, qj6Var, z6cVar);
        this.b = tj6Var;
        f8c.X(tj6Var, d7c.A6, z6cVar);
        f8c.G(tj6Var, d7c.D6, z6cVar);
        tj6Var.setTextSize(1, 15.0f);
        tj6Var.setMaxLines(2);
        tj6Var.setGravity((uo6.a0 ? 5 : 3) | 16);
        tj6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = uo6.a0;
        addView(tj6Var, eff.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        qj6 qj6Var = this.a;
        if (qj6Var != null) {
            canvas.save();
            tj6 tj6Var = this.b;
            canvas.translate(tj6Var.getLeft(), tj6Var.getTop());
            if (qj6Var.g(canvas)) {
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
