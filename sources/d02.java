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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d02 extends a89 {
    public final wn0 i3;
    public final wn0 j3;
    public final Paint k3;
    public final Paint l3;
    public boolean m3;
    public boolean n3;
    public final /* synthetic */ f12 o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d02(f12 f12Var, Context context) {
        super(context, null);
        this.o3 = f12Var;
        q33 q33Var = q33.h;
        this.i3 = new wn0(320L, this, q33Var);
        this.j3 = new wn0(320L, this, q33Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, pm.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pm.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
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

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.n3 = false;
        this.m3 = false;
        super.dispatchDraw(canvas);
        this.i3.a(this.m3, true);
        this.j3.a(this.n3, true);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float x = view.getX();
        float width = view.getWidth() + x;
        boolean z = true;
        boolean z2 = x < ((float) pm.M(10.0f));
        boolean z3 = width > ((float) (getMeasuredWidth() - pm.M(10.0f)));
        if (!z2 && !z3) {
            z = false;
        }
        this.m3 |= z2;
        this.n3 |= z3;
        canvas.save();
        if (z) {
            canvas.clipRect(pm.M(19.0f), 0, getMeasuredWidth() - pm.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z2) {
            float M = pm.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), pm.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(s98.t(1.0f, this.i3.e, pm.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.k3);
            canvas.restore();
            canvas.restore();
        }
        if (z3) {
            float measuredWidth = getMeasuredWidth() - pm.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - pm.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(vd4.A(1.0f, this.j3.e, pm.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.l3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        y02 y02Var = this.o3.H2;
        if (y02Var != null) {
            int b = y02Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                f12 f12Var = y02Var.T;
                int i5 = f12Var.Q2;
                SparseIntArray sparseIntArray = y02Var.O;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    v02 v02Var = y02Var.P;
                    if (v02Var == null) {
                        v02Var = new v02(f12Var, y02Var.c);
                        y02Var.P = v02Var;
                    }
                    r25 r25Var = v02Var.a;
                    String str = "";
                    w8d w8dVar = null;
                    if (y02Var.d(i4) == 1) {
                        int i7 = y02Var.e;
                        if (i4 < i7 || i4 >= y02Var.f) {
                            int i8 = i4 - y02Var.N;
                            ArrayList arrayList = ut6.e0(i5).n1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                w8dVar = rd7.w1(i5).b2(Long.valueOf(((z1d) arrayList.get(i8)).peer.user_id));
                            }
                            if (w8dVar != null) {
                                str = wu2.m(0, w8dVar.first_name, w8dVar.last_name);
                            }
                        } else {
                            str = ((efb) y02Var.h.get(i4 - i7)).short_name;
                        }
                    } else if (i4 == y02Var.d) {
                        str = md6.M0(2131752162, null);
                    } else if (i4 == y02Var.r) {
                        str = md6.M0(2131742539, null);
                    } else if (i4 == y02Var.n) {
                        str = md6.M0(2131752164, null);
                    } else if (i4 == y02Var.I) {
                        str = md6.M0(2131752144, null);
                    } else if (i4 == y02Var.s) {
                        str = md6.M0(2131753905, null);
                    } else if (i4 == y02Var.w) {
                        str = md6.M0(2131746716, null);
                    } else if (i4 == y02Var.y) {
                        str = md6.M0(2131753932, null);
                    } else if (i4 == y02Var.H) {
                        str = md6.M0(2131753895, null);
                    } else if (i4 == y02Var.x) {
                        str = md6.M0(2131743458, null);
                    } else if (i4 == y02Var.J) {
                        str = md6.M0(2131752132, null);
                    } else if (i4 == y02Var.L) {
                        str = md6.M0(2131752150, null);
                    } else if (i4 == y02Var.K) {
                        str = md6.M0(2131752163, null);
                    } else if (i4 == y02Var.M) {
                        str = md6.M0(2131753936, null);
                    }
                    r25Var.setText(str);
                    i6 = (int) y02Var.P.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            y02Var.S = b;
            if (b <= 0 || i3 >= size) {
                y02Var.Q = 0;
                y02Var.R = 0;
            } else {
                int i9 = size - i3;
                int i10 = i9 / b;
                y02Var.Q = i10;
                y02Var.R = i9 - (i10 * b);
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof w02) {
                    ((w02) childAt).a.setAdditionalWidth(y02Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
