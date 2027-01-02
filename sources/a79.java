// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a79 extends FrameLayout {
    public final u76 a;
    public final x76 b;
    public final CheckBoxSquare c;

    public a79(Context context, ave aveVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, f2i.d(18, 18.0f, (md6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        u76 u76Var = new u76(this);
        this.a = u76Var;
        x76 x76Var = new x76(context, u76Var, aveVar);
        this.b = x76Var;
        fwe.X(x76Var, eve.A6, aveVar);
        fwe.G(x76Var, eve.D6, aveVar);
        x76Var.setTextSize(1, 15.0f);
        x76Var.setMaxLines(2);
        x76Var.setGravity((md6.a0 ? 5 : 3) | 16);
        x76Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = md6.a0;
        addView(x76Var, f2i.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        u76 u76Var = this.a;
        if (u76Var != null) {
            canvas.save();
            x76 x76Var = this.b;
            canvas.translate(x76Var.getLeft(), x76Var.getTop());
            if (u76Var.h(canvas)) {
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
