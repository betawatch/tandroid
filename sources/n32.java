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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n32 extends pn9 {
    public final bp0 i3;
    public final bp0 j3;
    public final Paint k3;
    public final Paint l3;
    public boolean m3;
    public boolean n3;
    public final /* synthetic */ s42 o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n32(s42 s42Var, Context context) {
        super(context, null);
        this.o3 = s42Var;
        c93 c93Var = c93.h;
        this.i3 = new bp0(320L, this, c93Var);
        this.j3 = new bp0(320L, this, c93Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, an.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, an.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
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

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.n3 = false;
        this.m3 = false;
        super.dispatchDraw(canvas);
        this.i3.a(this.m3, true);
        this.j3.a(this.n3, true);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float x = view.getX();
        float width = view.getWidth() + x;
        boolean z = true;
        boolean z2 = x < ((float) an.M(10.0f));
        boolean z3 = width > ((float) (getMeasuredWidth() - an.M(10.0f)));
        if (!z2 && !z3) {
            z = false;
        }
        this.m3 |= z2;
        this.n3 |= z3;
        canvas.save();
        if (z) {
            canvas.clipRect(an.M(19.0f), 0, getMeasuredWidth() - an.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z2) {
            float M = an.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), an.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(dd9.d(1.0f, this.i3.e, an.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.k3);
            canvas.restore();
            canvas.restore();
        }
        if (z3) {
            float measuredWidth = getMeasuredWidth() - an.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - an.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(jl4.z(1.0f, this.j3.e, an.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.l3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        l42 l42Var = this.o3.H2;
        if (l42Var != null) {
            int b = l42Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                s42 s42Var = l42Var.T;
                int i5 = s42Var.Q2;
                SparseIntArray sparseIntArray = l42Var.O;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    i42 i42Var = l42Var.P;
                    if (i42Var == null) {
                        i42Var = new i42(s42Var, l42Var.c);
                        l42Var.P = i42Var;
                    }
                    hb5 hb5Var = i42Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (l42Var.d(i4) == 1) {
                        int i7 = l42Var.e;
                        if (i4 < i7 || i4 >= l42Var.f) {
                            int i8 = i4 - l42Var.N;
                            ArrayList arrayList = c57.e0(i5).n1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = wp7.w1(i5).b2(Long.valueOf(((l8c) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = a03.m(0, user.first_name, user.last_name);
                            }
                        } else {
                            str = ((TLRPC.TL_attachMenuBot) l42Var.h.get(i4 - i7)).short_name;
                        }
                    } else if (i4 == l42Var.d) {
                        str = oo6.M0(2131752162, null);
                    } else if (i4 == l42Var.r) {
                        str = oo6.M0(2131742638, null);
                    } else if (i4 == l42Var.n) {
                        str = oo6.M0(2131752164, null);
                    } else if (i4 == l42Var.I) {
                        str = oo6.M0(2131752144, null);
                    } else if (i4 == l42Var.s) {
                        str = oo6.M0(2131753905, null);
                    } else if (i4 == l42Var.w) {
                        str = oo6.M0(2131746749, null);
                    } else if (i4 == l42Var.y) {
                        str = oo6.M0(2131753932, null);
                    } else if (i4 == l42Var.H) {
                        str = oo6.M0(2131753895, null);
                    } else if (i4 == l42Var.x) {
                        str = oo6.M0(2131743556, null);
                    } else if (i4 == l42Var.J) {
                        str = oo6.M0(2131752132, null);
                    } else if (i4 == l42Var.L) {
                        str = oo6.M0(2131752150, null);
                    } else if (i4 == l42Var.K) {
                        str = oo6.M0(2131752163, null);
                    } else if (i4 == l42Var.M) {
                        str = oo6.M0(2131753936, null);
                    }
                    hb5Var.setText(str);
                    i6 = (int) l42Var.P.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            l42Var.S = b;
            if (b <= 0 || i3 >= size) {
                l42Var.Q = 0;
                l42Var.R = 0;
            } else {
                int i9 = size - i3;
                int i10 = i9 / b;
                l42Var.Q = i10;
                l42Var.R = i9 - (i10 * b);
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof j42) {
                    ((j42) childAt).a.setAdditionalWidth(l42Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
