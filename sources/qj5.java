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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qj5 extends FrameLayout implements tue {
    public final un H;
    public boolean I;
    public final un J;
    public long K;
    public int L;
    public jq8 M;
    public Drawable N;
    public final wf0 a;
    public final ac b;
    public final nd0 c;
    public int d;
    public s8d e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final my2 s;
    public final xg2 w;
    public final boolean x;
    public boolean y;

    public qj5(wue wueVar, Context context, boolean z) {
        super(context);
        this.c = new nd0((wue) null);
        this.h = zhf.w0;
        t43 t43Var = t43.h;
        this.H = new un(this, 0L, 350L, t43Var);
        this.J = new un(this, 0L, 350L, t43Var);
        this.L = ave.X5;
        this.x = z;
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(27.0f));
        addView(wf0Var, g2i.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 25);
        this.b = acVar;
        ws7.i(acVar);
        bwe.X(acVar, ave.A6, wueVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, g2i.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        my2 my2Var = new my2(context, wueVar);
        this.s = my2Var;
        addView(my2Var, g2i.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = ave.Q8;
        int i2 = ave.O8;
        ly2 ly2Var = my2Var.a;
        ly2Var.u = i;
        ly2Var.v = i2;
        my2Var.setGravity(5);
        if (z) {
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.w = xg2Var;
            xg2Var.b(ave.v5, ave.b5, ave.w5);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(4);
            xg2Var.setProgressDelegate(new dz4((Object) this, (byte) 14));
            addView(xg2Var, g2i.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            xg2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = nth.D(j);
        wf0 wf0Var = this.a;
        int i = this.h;
        nd0 nd0Var = this.c;
        ac acVar = this.b;
        if (D) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (b2 != null) {
                acVar.setText(iif.k(b2, true));
            } else {
                acVar.setText("");
            }
            nd0Var.p(this.e);
            wf0Var.g(this.e, nd0Var);
        } else {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (O0 != null) {
                acVar.setText(O0.title);
            } else {
                acVar.setText("");
            }
            nd0Var.o(O0);
            this.e = null;
            wf0Var.g(O0, nd0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = gg7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = gg7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        qub qubVar = (qub) gg7.w1(i5).W.f(this.f);
        my2 my2Var = this.s;
        if (qubVar == null || (i2 = qubVar.unread_count) == 0) {
            this.d = 0;
            my2Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            my2Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        nrc R2 = (!this.y || this.e == null) ? null : gg7.w1(this.h).R2(this.e.id);
        boolean z2 = R2 instanceof qrc;
        if (this.I == z2 && this.K == nth.j(R2)) {
            return;
        }
        this.I = z2;
        this.K = nth.j(R2);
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
        jq8 jq8Var;
        s8d s8dVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.I && (s8dVar = this.e) != null && !s8dVar.bot) {
                t9d t9dVar = s8dVar.status;
                int i = this.h;
                if ((t9dVar != null && t9dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || gg7.w1(i).f0.containsKey(Long.valueOf(this.e.id))) {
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
                        ave.q0.setColor(ave.v0(null, this.L, false));
                        canvas.drawCircle(width, height, pm.M(11.33f) * e, ave.q0);
                        jq8 jq8Var2 = this.M;
                        if (jq8Var2 == null) {
                            jq8 jq8Var3 = new jq8(ave.uk, ave.vk, -1, -1, null);
                            this.M = jq8Var3;
                            jq8Var = jq8Var3;
                        } else {
                            jq8Var = jq8Var2;
                        }
                        jq8Var.d((int) (width - pm.M(10.0f)), 0.0f, (int) (height - pm.M(10.0f)), (int) (pm.M(10.0f) + width), 0.0f, (int) (pm.M(10.0f) + height));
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
                        ave.q0.setColor(ave.v0(null, this.L, false));
                        canvas.drawCircle(f5, f6, pm.M(7.0f), ave.q0);
                        ave.q0.setColor(ave.v0(null, ave.N8, false));
                        canvas.drawCircle(f5, f6, pm.M(5.0f), ave.q0);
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
            wf0 wf0Var = this.a;
            int measuredWidth = (wf0Var.getMeasuredWidth() / 2) + wf0Var.getLeft();
            int measuredHeight = (wf0Var.getMeasuredHeight() / 2) + wf0Var.getTop();
            ave.l0.setColor(ave.v0(null, ave.v5, false));
            ave.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, pm.M(28.0f), ave.l0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(86.0f), TLObject.FLAG_30));
        this.s.a.C = pm.M(13.0f);
    }

    @Override // tue
    public final void updateColors() {
        try {
            my2 my2Var = this.s;
            if (my2Var != null) {
                my2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
