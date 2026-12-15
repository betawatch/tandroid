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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class ojb extends ScrollView implements oxb {
    public final gn E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public int L;
    public boolean M;
    public final rxb a;
    public final n7 b;
    public final int c;
    public final vba d;
    public final ArrayList e;
    public gj5 f;
    public final cjb h;
    public boolean n;
    public qmc r;
    public final gn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public ojb(Context context, rxb rxbVar, cjb cjbVar) {
        super(context);
        this.e = new ArrayList();
        f73 f73Var = f73.h;
        this.s = new gn(this, 0L, 300L, f73Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new gn(this, 0L, 300L, f73Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = rxbVar;
        this.h = cjbVar;
        setVerticalScrollBarEnabled(false);
        bm.x3(this, vxb.v0(null, vxb.X5, false));
        vba vbaVar = new vba(this, context);
        this.d = vbaVar;
        addView(vbaVar, x2f.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 8, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        xyb.l(n7Var, 34, vxb.Gi, rxbVar);
        xyb.X(n7Var, vxb.A6, rxbVar);
        int i = vxb.Hi;
        xyb.l(n7Var, 30, i, rxbVar);
        xyb.l(n7Var, 36, i, rxbVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | ov7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((fi6.a0 ? 5 : 3) | 16);
        vbaVar.addView(n7Var);
        n7Var.setHintText(fi6.M0(2131745476, null));
        this.c = (int) n7Var.getPaint().measureText(fi6.M0(2131745476, null));
        n7Var.addTextChangedListener(new nm6(this, (byte) 17));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, ov7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), bm.M(8.0f) + r0, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - bm.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - bm.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = ms9.v(20.0f, this.J, rect.top);
        rect.bottom = ms9.v(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        vba vbaVar = this.d;
        if (vbaVar != null) {
            vbaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(qmc qmcVar) {
        this.r = qmcVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override // oxb
    public final void updateColors() {
        rxb rxbVar = this.a;
        n7 n7Var = this.b;
        if (n7Var != null) {
            try {
                n7Var.setHintColor(vxb.u0(vxb.Gi, rxbVar));
                int i = vxb.Hi;
                n7Var.setCursorColor(vxb.u0(i, rxbVar));
                n7Var.setHandlesColor(vxb.u0(i, rxbVar));
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        bm.x3(this, vxb.v0(null, vxb.X5, false));
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
