// default package

import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class a61 extends x76 {
    private final Path P;
    public final RectF Q;
    public b61 R;
    public b61 S;

    public a61(Context context) {
        super(context, null);
        this.P = new Path();
        this.Q = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.S == null || getMeasuredWidth() <= 0) {
            return;
        }
        SpannableString spannableString = new SpannableString(" btn");
        spannableString.setSpan(this.S, 1, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.S.a()) - pm.M(4.0f), TextUtils.TruncateAt.END));
        spannableStringBuilder.append((CharSequence) spannableString);
        setText(spannableStringBuilder);
        this.S = null;
    }

    @Override // x76, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b61 b61Var;
        Runnable runnable;
        b61 b61Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            b61[] b61VarArr = (b61[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), b61.class);
            for (int i = 0; i < b61VarArr.length; i++) {
                b61Var = b61VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(b61Var), spanned.getSpanEnd(b61Var), this.P);
                Path path = this.P;
                RectF rectF = this.Q;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        b61Var = null;
        if (action == 0) {
            this.R = b61Var;
            if (b61Var != null) {
                u51 u51Var = b61Var.e;
                if (u51Var == null) {
                    u51Var = new u51(this);
                    b61Var.e = u51Var;
                }
                u51Var.c(true);
                return true;
            }
        } else if (action == 1 || action == 3) {
            b61 b61Var3 = this.R;
            if (b61Var3 != null) {
                u51 u51Var2 = b61Var3.e;
                if (u51Var2 == null) {
                    u51Var2 = new u51(this);
                    b61Var3.e = u51Var2;
                }
                u51Var2.c(false);
                if (action == 1 && (runnable = this.R.d) != null) {
                    runnable.run();
                }
            }
            this.R = null;
        } else if (action == 2 && (b61Var2 = this.R) != null && b61Var2 != b61Var) {
            u51 u51Var3 = b61Var2.e;
            if (u51Var3 == null) {
                u51Var3 = new u51(this);
                b61Var2.e = u51Var3;
            }
            u51Var3.c(false);
            this.R = null;
        }
        return this.R != null || super.onTouchEvent(motionEvent);
    }

    public a61(Context context, ave aveVar) {
        super(context, aveVar);
        this.P = new Path();
        this.Q = new RectF();
    }
}
