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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class rrb extends ScrollView implements c6c {
    public final hn H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public int O;
    public boolean P;
    public final f6c a;
    public final n7 b;
    public final int c;
    public final uja d;
    public final ArrayList e;
    public eo5 f;
    public final frb h;
    public boolean n;
    public yvc r;
    public final hn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public rrb(Context context, f6c f6cVar, frb frbVar) {
        super(context);
        this.e = new ArrayList();
        i83 i83Var = i83.h;
        this.s = new hn(this, 0L, 300L, i83Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new hn(this, 0L, 300L, i83Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = f6cVar;
        this.h = frbVar;
        setVerticalScrollBarEnabled(false);
        cm.x3(this, j6c.v0(null, j6c.X5, false));
        uja ujaVar = new uja(this, context);
        this.d = ujaVar;
        addView(ujaVar, zdf.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 8, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        m7c.l(n7Var, 34, j6c.Gi, f6cVar);
        m7c.X(n7Var, j6c.A6, f6cVar);
        int i = j6c.Hi;
        m7c.l(n7Var, 30, i, f6cVar);
        m7c.l(n7Var, 36, i, f6cVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | v18.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((on6.a0 ? 5 : 3) | 16);
        ujaVar.addView(n7Var);
        n7Var.setHintText(on6.M0(2131745440, null));
        this.c = (int) n7Var.getPaint().measureText(on6.M0(2131745440, null));
        n7Var.addTextChangedListener(new xr6(this, (byte) 17));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, v18.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), cm.M(8.0f) + r0, paint);
        float d2 = this.H.d(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - cm.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - cm.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = le9.w(20.0f, this.M, rect.top);
        rect.bottom = le9.w(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        uja ujaVar = this.d;
        if (ujaVar != null) {
            ujaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(yvc yvcVar) {
        this.r = yvcVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override // c6c
    public final void updateColors() {
        f6c f6cVar = this.a;
        n7 n7Var = this.b;
        if (n7Var != null) {
            try {
                n7Var.setHintColor(j6c.u0(j6c.Gi, f6cVar));
                int i = j6c.Hi;
                n7Var.setCursorColor(j6c.u0(i, f6cVar));
                n7Var.setHandlesColor(j6c.u0(i, f6cVar));
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        cm.x3(this, j6c.v0(null, j6c.X5, false));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
