// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t12 extends kf9 {
    public final fo0 i3;
    public final fo0 j3;
    public final Paint k3;
    public final Paint l3;
    public boolean m3;
    public boolean n3;
    public final /* synthetic */ v22 o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t12(v22 v22Var, Context context) {
        super(context, null);
        this.o3 = v22Var;
        h63 h63Var = h63.h;
        this.i3 = new fo0(320L, this, h63Var);
        this.j3 = new fo0(320L, this, h63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, nm.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, nm.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
        Paint paint = new Paint(1);
        this.k3 = paint;
        Paint paint2 = new Paint(1);
        this.l3 = paint2;
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.n3 = false;
        this.m3 = false;
        super.dispatchDraw(canvas);
        this.i3.a(this.m3, true);
        this.j3.a(this.n3, true);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float x = view.getX();
        float width = view.getWidth() + x;
        boolean z = true;
        boolean z2 = x < ((float) nm.M(10.0f));
        boolean z3 = width > ((float) (getMeasuredWidth() - nm.M(10.0f)));
        if (!z2 && !z3) {
            z = false;
        }
        this.m3 |= z2;
        this.n3 |= z3;
        canvas.save();
        if (z) {
            canvas.clipRect(nm.M(19.0f), 0, getMeasuredWidth() - nm.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z2) {
            float M = nm.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), nm.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(g59.d(1.0f, this.i3.e, nm.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.k3);
            canvas.restore();
            canvas.restore();
        }
        if (z3) {
            float measuredWidth = getMeasuredWidth() - nm.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - nm.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(rh4.z(1.0f, this.j3.e, nm.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.l3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        o22 o22Var = this.o3.H2;
        if (o22Var != null) {
            int b = o22Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                v22 v22Var = o22Var.T;
                int i5 = v22Var.Q2;
                SparseIntArray sparseIntArray = o22Var.O;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    l22 l22Var = o22Var.P;
                    if (l22Var == null) {
                        l22Var = new l22(v22Var, o22Var.c);
                        o22Var.P = l22Var;
                    }
                    g75 g75Var = l22Var.a;
                    String str = "";
                    qzc qzcVar = null;
                    if (o22Var.d(i4) == 1) {
                        int i7 = o22Var.e;
                        if (i4 < i7 || i4 >= o22Var.f) {
                            int i8 = i4 - o22Var.N;
                            ArrayList arrayList = sy6.e0(i5).n1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                qzcVar = gj7.w1(i5).b2(Long.valueOf(((tsc) arrayList.get(i8)).peer.user_id));
                            }
                            if (qzcVar != null) {
                                str = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                            }
                        } else {
                            str = ((ppb) o22Var.h.get(i4 - i7)).short_name;
                        }
                    } else if (i4 == o22Var.d) {
                        str = ki6.M0(2131752162, null);
                    } else if (i4 == o22Var.r) {
                        str = ki6.M0(2131742638, null);
                    } else if (i4 == o22Var.n) {
                        str = ki6.M0(2131752164, null);
                    } else if (i4 == o22Var.I) {
                        str = ki6.M0(2131752144, null);
                    } else if (i4 == o22Var.s) {
                        str = ki6.M0(2131753905, null);
                    } else if (i4 == o22Var.w) {
                        str = ki6.M0(2131746749, null);
                    } else if (i4 == o22Var.y) {
                        str = ki6.M0(2131753932, null);
                    } else if (i4 == o22Var.H) {
                        str = ki6.M0(2131753895, null);
                    } else if (i4 == o22Var.x) {
                        str = ki6.M0(2131743556, null);
                    } else if (i4 == o22Var.J) {
                        str = ki6.M0(2131752132, null);
                    } else if (i4 == o22Var.L) {
                        str = ki6.M0(2131752150, null);
                    } else if (i4 == o22Var.K) {
                        str = ki6.M0(2131752163, null);
                    } else if (i4 == o22Var.M) {
                        str = ki6.M0(2131753936, null);
                    }
                    g75Var.setText(str);
                    i6 = (int) o22Var.P.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            o22Var.S = b;
            if (b <= 0 || i3 >= size) {
                o22Var.Q = 0;
                o22Var.R = 0;
            } else {
                int i9 = size - i3;
                int i10 = i9 / b;
                o22Var.Q = i10;
                o22Var.R = i9 - (i10 * b);
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof m22) {
                    ((m22) childAt).a.setAdditionalWidth(o22Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
