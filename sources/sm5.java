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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sm5 extends FrameLayout implements tie {
    public final sn H;
    public boolean I;
    public final sn J;
    public long K;
    public int L;
    public ot8 M;
    public Drawable N;
    public final cg0 a;
    public final yb b;
    public final sd0 c;
    public int d;
    public qzc e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final zz2 s;
    public final ji2 w;
    public final boolean x;
    public boolean y;

    public sm5(wie wieVar, Context context, boolean z) {
        super(context);
        this.c = new sd0((wie) null);
        this.h = b6f.w0;
        h63 h63Var = h63.h;
        this.H = new sn(this, 0L, 350L, h63Var);
        this.J = new sn(this, 0L, 350L, h63Var);
        this.L = aje.X5;
        this.x = z;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(27.0f));
        addView(cg0Var, nqh.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        yb ybVar = new yb(context, (byte) 25);
        this.b = ybVar;
        yv7.i(ybVar);
        cke.X(ybVar, aje.A6, wieVar);
        ybVar.setTextSize(1, 12.0f);
        ybVar.setMaxLines(1);
        ybVar.setGravity(49);
        ybVar.setLines(1);
        ybVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(ybVar, nqh.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        zz2 zz2Var = new zz2(context, wieVar);
        this.s = zz2Var;
        addView(zz2Var, nqh.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = aje.Q8;
        int i2 = aje.O8;
        yz2 yz2Var = zz2Var.a;
        yz2Var.u = i;
        yz2Var.v = i2;
        zz2Var.setGravity(5);
        if (z) {
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.w = ji2Var;
            ji2Var.b(aje.v5, aje.b5, aje.w5);
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(4);
            ji2Var.setProgressDelegate(new s15((Object) this, (byte) 14));
            addView(ji2Var, nqh.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            ji2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = fj3.D(j);
        cg0 cg0Var = this.a;
        int i = this.h;
        sd0 sd0Var = this.c;
        yb ybVar = this.b;
        if (D) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                ybVar.setText(charSequence);
            } else if (b2 != null) {
                ybVar.setText(n6f.k(b2, true));
            } else {
                ybVar.setText("");
            }
            sd0Var.p(this.e);
            cg0Var.g(this.e, sd0Var);
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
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
        int i3 = gj7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = gj7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        yxb yxbVar = (yxb) gj7.w1(i5).W.f(this.f);
        zz2 zz2Var = this.s;
        if (yxbVar == null || (i2 = yxbVar.unread_count) == 0) {
            this.d = 0;
            zz2Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            zz2Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        slc T2 = (!this.y || this.e == null) ? null : gj7.w1(this.h).T2(this.e.id);
        boolean z2 = T2 instanceof vlc;
        if (this.I == z2 && this.K == fj3.j(T2)) {
            return;
        }
        this.I = z2;
        this.K = fj3.j(T2);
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
        ot8 ot8Var;
        qzc qzcVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.I && (qzcVar = this.e) != null && !qzcVar.bot) {
                n0d n0dVar = qzcVar.status;
                int i = this.h;
                if ((n0dVar != null && n0dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || gj7.w1(i).f0.containsKey(Long.valueOf(this.e.id))) {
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
                        aje.q0.setColor(aje.v0(null, this.L, false));
                        canvas.drawCircle(width, height, nm.M(11.33f) * e, aje.q0);
                        ot8 ot8Var2 = this.M;
                        if (ot8Var2 == null) {
                            ot8 ot8Var3 = new ot8(aje.uk, aje.vk, -1, -1, null);
                            this.M = ot8Var3;
                            ot8Var = ot8Var3;
                        } else {
                            ot8Var = ot8Var2;
                        }
                        ot8Var.d((int) (width - nm.M(10.0f)), 0.0f, (int) (height - nm.M(10.0f)), (int) (nm.M(10.0f) + width), 0.0f, (int) (nm.M(10.0f) + height));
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
                        aje.q0.setColor(aje.v0(null, this.L, false));
                        canvas.drawCircle(f5, f6, nm.M(7.0f), aje.q0);
                        aje.q0.setColor(aje.v0(null, aje.N8, false));
                        canvas.drawCircle(f5, f6, nm.M(5.0f), aje.q0);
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
            aje.l0.setColor(aje.v0(null, aje.v5, false));
            aje.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, nm.M(28.0f), aje.l0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(86.0f), TLObject.FLAG_30));
        this.s.a.C = nm.M(13.0f);
    }

    @Override // tie
    public final void updateColors() {
        try {
            zz2 zz2Var = this.s;
            if (zz2Var != null) {
                zz2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
