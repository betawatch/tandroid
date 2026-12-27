// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class nsb extends ScrollView implements ypd {
    public final go H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public int O;
    public boolean P;
    public final bqd a;
    public final n7 b;
    public final int c;
    public final fka d;
    public final ArrayList e;
    public ap5 f;
    public final csb h;
    public boolean n;
    public ege r;
    public final go s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public nsb(Context context, bqd bqdVar, csb csbVar) {
        super(context);
        this.e = new ArrayList();
        c93 c93Var = c93.h;
        this.s = new go(this, 0L, 300L, c93Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new go(this, 0L, 300L, c93Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = bqdVar;
        this.h = csbVar;
        setVerticalScrollBarEnabled(false);
        an.z3(this, fqd.v0(null, fqd.X5, false));
        fka fkaVar = new fka(this, context);
        this.d = fkaVar;
        addView(fkaVar, hyg.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 8, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        hrd.l(n7Var, 34, fqd.Gi, bqdVar);
        hrd.X(n7Var, fqd.A6, bqdVar);
        int i = fqd.Hi;
        hrd.l(n7Var, 30, i, bqdVar);
        hrd.l(n7Var, 36, i, bqdVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | q28.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((oo6.a0 ? 5 : 3) | 16);
        fkaVar.addView(n7Var);
        n7Var.setHintText(oo6.M0(2131745398, null));
        this.c = (int) n7Var.getPaint().measureText(oo6.M0(2131745398, null));
        n7Var.addTextChangedListener(new gs6(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, q28.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), an.M(8.0f) + r0, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - an.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - an.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = dd9.v(20.0f, this.M, rect.top);
        rect.bottom = dd9.v(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        fka fkaVar = this.d;
        if (fkaVar != null) {
            fkaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(ege egeVar) {
        this.r = egeVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override // ypd
    public final void updateColors() {
        bqd bqdVar = this.a;
        n7 n7Var = this.b;
        if (n7Var != null) {
            try {
                n7Var.setHintColor(fqd.u0(fqd.Gi, bqdVar));
                int i = fqd.Hi;
                n7Var.setCursorColor(fqd.u0(i, bqdVar));
                n7Var.setHandlesColor(fqd.u0(i, bqdVar));
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        an.z3(this, fqd.v0(null, fqd.X5, false));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
