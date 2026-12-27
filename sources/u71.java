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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class u71 extends nj6 {
    private final Path P;
    public final RectF Q;
    public v71 R;
    public v71 S;

    public u71(Context context) {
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.S.a()) - an.M(4.0f), TextUtils.TruncateAt.END));
        spannableStringBuilder.append((CharSequence) spannableString);
        setText(spannableStringBuilder);
        this.S = null;
    }

    @Override // nj6, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v71 v71Var;
        Runnable runnable;
        v71 v71Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            v71[] v71VarArr = (v71[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), v71.class);
            for (int i = 0; i < v71VarArr.length; i++) {
                v71Var = v71VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(v71Var), spanned.getSpanEnd(v71Var), this.P);
                Path path = this.P;
                RectF rectF = this.Q;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        v71Var = null;
        if (action == 0) {
            this.R = v71Var;
            if (v71Var != null) {
                o71 o71Var = v71Var.e;
                if (o71Var == null) {
                    o71Var = new o71(this);
                    v71Var.e = o71Var;
                }
                o71Var.c(true);
                return true;
            }
        } else if (action == 1 || action == 3) {
            v71 v71Var3 = this.R;
            if (v71Var3 != null) {
                o71 o71Var2 = v71Var3.e;
                if (o71Var2 == null) {
                    o71Var2 = new o71(this);
                    v71Var3.e = o71Var2;
                }
                o71Var2.c(false);
                if (action == 1 && (runnable = this.R.d) != null) {
                    runnable.run();
                }
            }
            this.R = null;
        } else if (action == 2 && (v71Var2 = this.R) != null && v71Var2 != v71Var) {
            o71 o71Var3 = v71Var2.e;
            if (o71Var3 == null) {
                o71Var3 = new o71(this);
                v71Var2.e = o71Var3;
            }
            o71Var3.c(false);
            this.R = null;
        }
        return this.R != null || super.onTouchEvent(motionEvent);
    }

    public u71(Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.P = new Path();
        this.Q = new RectF();
    }
}
