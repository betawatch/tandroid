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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sh5 extends FrameLayout implements xue {
    public final un H;
    public boolean I;
    public final un J;
    public long K;
    public int L;
    public jn8 M;
    public Drawable N;
    public final vf0 a;
    public final ac b;
    public final md0 c;
    public int d;
    public w8d e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final mx2 s;
    public final cg2 w;
    public final boolean x;
    public boolean y;

    public sh5(ave aveVar, Context context, boolean z) {
        super(context);
        this.c = new md0((ave) null);
        this.h = yhf.w0;
        q33 q33Var = q33.h;
        this.H = new un(this, 0L, 350L, q33Var);
        this.J = new un(this, 0L, 350L, q33Var);
        this.L = eve.X5;
        this.x = z;
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(27.0f));
        addView(vf0Var, f2i.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 25);
        this.b = acVar;
        jq7.i(acVar);
        fwe.X(acVar, eve.A6, aveVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, f2i.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        mx2 mx2Var = new mx2(context, aveVar);
        this.s = mx2Var;
        addView(mx2Var, f2i.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = eve.Q8;
        int i2 = eve.O8;
        lx2 lx2Var = mx2Var.a;
        lx2Var.u = i;
        lx2Var.v = i2;
        mx2Var.setGravity(5);
        if (z) {
            cg2 cg2Var = new cg2(21, aveVar, context);
            this.w = cg2Var;
            cg2Var.b(eve.v5, eve.b5, eve.w5);
            cg2Var.setDrawUnchecked(false);
            cg2Var.setDrawBackgroundAsArc(4);
            cg2Var.setProgressDelegate(new ix4((Object) this, (byte) 14));
            addView(cg2Var, f2i.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            cg2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = pth.D(j);
        vf0 vf0Var = this.a;
        int i = this.h;
        md0 md0Var = this.c;
        ac acVar = this.b;
        if (D) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (b2 != null) {
                acVar.setText(hif.k(b2, true));
            } else {
                acVar.setText("");
            }
            md0Var.p(this.e);
            vf0Var.h(this.e, md0Var);
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (O0 != null) {
                acVar.setText(O0.title);
            } else {
                acVar.setText("");
            }
            md0Var.o(O0);
            this.e = null;
            vf0Var.h(O0, md0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = rd7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = rd7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        krb krbVar = (krb) rd7.w1(i5).W.f(this.f);
        mx2 mx2Var = this.s;
        if (krbVar == null || (i2 = krbVar.unread_count) == 0) {
            this.d = 0;
            mx2Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            mx2Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        jrc R2 = (!this.y || this.e == null) ? null : rd7.w1(this.h).R2(this.e.id);
        boolean z2 = R2 instanceof mrc;
        if (this.I == z2 && this.K == pth.j(R2)) {
            return;
        }
        this.I = z2;
        this.K = pth.j(R2);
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
        jn8 jn8Var;
        w8d w8dVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.I && (w8dVar = this.e) != null && !w8dVar.bot) {
                x9d x9dVar = w8dVar.status;
                int i = this.h;
                if ((x9dVar != null && x9dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || rd7.w1(i).f0.containsKey(Long.valueOf(this.e.id))) {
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
                        float height = (view.getHeight() / 2.0f) + view.getY() + pm.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + pm.M(18.0f);
                        canvas.save();
                        eve.q0.setColor(eve.v0(null, this.L, false));
                        canvas.drawCircle(width, height, pm.M(11.33f) * e, eve.q0);
                        jn8 jn8Var2 = this.M;
                        if (jn8Var2 == null) {
                            jn8 jn8Var3 = new jn8(eve.uk, eve.vk, -1, -1, null);
                            this.M = jn8Var3;
                            jn8Var = jn8Var3;
                        } else {
                            jn8Var = jn8Var2;
                        }
                        jn8Var.d((int) (width - pm.M(10.0f)), 0.0f, (int) (height - pm.M(10.0f)), (int) (pm.M(10.0f) + width), 0.0f, (int) (pm.M(10.0f) + height));
                        canvas.drawCircle(width, height, pm.M(10.0f) * e, this.M.f);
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
                        int M = pm.M(53.0f);
                        int M2 = pm.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        eve.q0.setColor(eve.v0(null, this.L, false));
                        canvas.drawCircle(f5, f6, pm.M(7.0f), eve.q0);
                        eve.q0.setColor(eve.v0(null, eve.N8, false));
                        canvas.drawCircle(f5, f6, pm.M(5.0f), eve.q0);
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
            vf0 vf0Var = this.a;
            int measuredWidth = (vf0Var.getMeasuredWidth() / 2) + vf0Var.getLeft();
            int measuredHeight = (vf0Var.getMeasuredHeight() / 2) + vf0Var.getTop();
            eve.l0.setColor(eve.v0(null, eve.v5, false));
            eve.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, pm.M(28.0f), eve.l0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(86.0f), TLObject.FLAG_30));
        this.s.a.C = pm.M(13.0f);
    }

    @Override // xue
    public final void updateColors() {
        try {
            mx2 mx2Var = this.s;
            if (mx2Var != null) {
                mx2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
