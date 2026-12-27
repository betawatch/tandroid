// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class om9 extends FrameLayout {
    public final kj6 a;
    public final nj6 b;
    public final CheckBoxSquare c;

    public om9(Context context, bqd bqdVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, hyg.d(18, 18.0f, (oo6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        kj6 kj6Var = new kj6(this);
        this.a = kj6Var;
        nj6 nj6Var = new nj6(context, kj6Var, bqdVar);
        this.b = nj6Var;
        hrd.X(nj6Var, fqd.A6, bqdVar);
        hrd.G(nj6Var, fqd.D6, bqdVar);
        nj6Var.setTextSize(1, 15.0f);
        nj6Var.setMaxLines(2);
        nj6Var.setGravity((oo6.a0 ? 5 : 3) | 16);
        nj6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = oo6.a0;
        addView(nj6Var, hyg.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        kj6 kj6Var = this.a;
        if (kj6Var != null) {
            canvas.save();
            nj6 nj6Var = this.b;
            canvas.translate(nj6Var.getLeft(), nj6Var.getTop());
            if (kj6Var.g(canvas)) {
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
