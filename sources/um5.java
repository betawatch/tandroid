// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class um5 extends FrameLayout implements rle {
    public final sn H;
    public boolean I;
    public final sn J;
    public long K;
    public int L;
    public gv8 M;
    public Drawable N;
    public final cg0 a;
    public final yb b;
    public final sd0 c;
    public int d;
    public k2d e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final b03 s;
    public final ki2 w;
    public final boolean x;
    public boolean y;

    public um5(ule uleVar, Context context, boolean z) {
        super(context);
        this.c = new sd0((ule) null);
        this.h = t9f.w0;
        i63 i63Var = i63.h;
        this.H = new sn(this, 0L, 350L, i63Var);
        this.J = new sn(this, 0L, 350L, i63Var);
        this.L = yle.X5;
        this.x = z;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(27.0f));
        addView(cg0Var, euh.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        yb ybVar = new yb(context, (byte) 25);
        this.b = ybVar;
        ex7.i(ybVar);
        ane.X(ybVar, yle.A6, uleVar);
        ybVar.setTextSize(1, 12.0f);
        ybVar.setMaxLines(1);
        ybVar.setGravity(49);
        ybVar.setLines(1);
        ybVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(ybVar, euh.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        b03 b03Var = new b03(context, uleVar);
        this.s = b03Var;
        addView(b03Var, euh.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = yle.Q8;
        int i2 = yle.O8;
        a03 a03Var = b03Var.a;
        a03Var.u = i;
        a03Var.v = i2;
        b03Var.setGravity(5);
        if (z) {
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.w = ki2Var;
            ki2Var.b(yle.v5, yle.b5, yle.w5);
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(4);
            ki2Var.setProgressDelegate(new t15((Object) this, (byte) 14));
            addView(ki2Var, euh.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            ki2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = gj3.D(j);
        cg0 cg0Var = this.a;
        int i = this.h;
        sd0 sd0Var = this.c;
        yb ybVar = this.b;
        if (D) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                ybVar.setText(charSequence);
            } else if (b2 != null) {
                ybVar.setText(faf.k(b2, true));
            } else {
                ybVar.setText("");
            }
            sd0Var.p(this.e);
            cg0Var.g(this.e, sd0Var);
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            if (charSequence != null) {
                ybVar.setText(charSequence);
            } else if (O0 != null) {
                ybVar.setText(O0.title);
            } else {
                ybVar.setText("");
            }
            sd0Var.o(O0);
            this.e = null;
            cg0Var.g(O0, sd0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = mk7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = mk7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        g0c g0cVar = (g0c) mk7.w1(i5).W.f(this.f);
        b03 b03Var = this.s;
        if (g0cVar == null || (i2 = g0cVar.unread_count) == 0) {
            this.d = 0;
            b03Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            b03Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        koc R2 = (!this.y || this.e == null) ? null : mk7.w1(this.h).R2(this.e.id);
        boolean z2 = R2 instanceof noc;
        if (this.I == z2 && this.K == gj3.j(R2)) {
            return;
        }
        this.I = z2;
        this.K = gj3.j(R2);
        if (!z) {
            this.H.g(this.I, true);
            this.J.g(this.K > 0, true);
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        float e;
        gv8 gv8Var;
        k2d k2dVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.I && (k2dVar = this.e) != null && !k2dVar.bot) {
                h3d h3dVar = k2dVar.status;
                int i = this.h;
                if ((h3dVar != null && h3dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || mk7.w1(i).f0.containsKey(Long.valueOf(this.e.id))) {
                    z = true;
                    if (!this.r) {
                        this.n = z ? 1.0f : 0.0f;
                    }
                    float f = this.n;
                    if (z) {
                        if (f != 0.0f) {
                            float f2 = f - 0.10666667f;
                            this.n = f2;
                            if (f2 < 0.0f) {
                                this.n = 0.0f;
                            }
                            invalidate();
                        }
                    } else if (f != 1.0f) {
                        float f3 = f + 0.10666667f;
                        this.n = f3;
                        if (f3 > 1.0f) {
                            this.n = 1.0f;
                        }
                        invalidate();
                    }
                    e = this.H.e(this.I);
                    if (e <= 0.0f) {
                        float height = (view.getHeight() / 2.0f) + view.getY() + nm.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + nm.M(18.0f);
                        canvas.save();
                        yle.q0.setColor(yle.v0(null, this.L, false));
                        canvas.drawCircle(width, height, nm.M(11.33f) * e, yle.q0);
                        gv8 gv8Var2 = this.M;
                        if (gv8Var2 == null) {
                            gv8 gv8Var3 = new gv8(yle.uk, yle.vk, -1, -1, null);
                            this.M = gv8Var3;
                            gv8Var = gv8Var3;
                        } else {
                            gv8Var = gv8Var2;
                        }
                        gv8Var.d((int) (width - nm.M(10.0f)), 0.0f, (int) (height - nm.M(10.0f)), (int) (nm.M(10.0f) + width), 0.0f, (int) (nm.M(10.0f) + height));
                        canvas.drawCircle(width, height, nm.M(10.0f) * e, this.M.f);
                        if (this.N == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                            this.N = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        }
                        this.N.setBounds((int) (width - (((r6.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (height - (((this.N.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.N.getIntrinsicWidth() / 2.0f) * 0.875f * e) + width), (int) (((this.N.getIntrinsicHeight() / 2.0f) * 0.875f * e) + height));
                        this.N.setAlpha((int) (e * 255.0f));
                        this.N.draw(canvas);
                        canvas.restore();
                    } else if (this.n != 0.0f) {
                        int M = nm.M(53.0f);
                        int M2 = nm.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        yle.q0.setColor(yle.v0(null, this.L, false));
                        canvas.drawCircle(f5, f6, nm.M(7.0f), yle.q0);
                        yle.q0.setColor(yle.v0(null, yle.N8, false));
                        canvas.drawCircle(f5, f6, nm.M(5.0f), yle.q0);
                        canvas.restore();
                    }
                    this.r = true;
                }
            }
            z = false;
            if (!this.r) {
            }
            float f7 = this.n;
            if (z) {
            }
            e = this.H.e(this.I);
            if (e <= 0.0f) {
            }
            this.r = true;
        }
        return drawChild;
    }

    public long getDialogId() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            cg0 cg0Var = this.a;
            int measuredWidth = (cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft();
            int measuredHeight = (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop();
            yle.l0.setColor(yle.v0(null, yle.v5, false));
            yle.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, nm.M(28.0f), yle.l0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(86.0f), TLObject.FLAG_30));
        this.s.a.C = nm.M(13.0f);
    }

    @Override // rle
    public final void updateColors() {
        try {
            b03 b03Var = this.s;
            if (b03Var != null) {
                b03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
