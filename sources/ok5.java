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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ok5 extends FrameLayout implements kvb {
    public final zm E;
    public boolean F;
    public final zm G;
    public long H;
    public int I;
    public wr8 J;
    public Drawable K;
    public final gf0 a;
    public final zb b;
    public final uc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final g03 s;
    public final ii2 w;
    public final boolean x;
    public boolean y;

    public ok5(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.c = new uc0((nvb) null);
        this.h = uic.t0;
        n63 n63Var = n63.h;
        this.E = new zm(this, 0L, 350L, n63Var);
        this.G = new zm(this, 0L, 350L, n63Var);
        this.I = svb.d6;
        this.x = z;
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(27.0f));
        addView(gf0Var, n0f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        zb zbVar = new zb(context, (byte) 21);
        this.b = zbVar;
        yt7.i(zbVar);
        qwb.X(zbVar, svb.G6, nvbVar);
        zbVar.setTextSize(1, 12.0f);
        zbVar.setMaxLines(1);
        zbVar.setGravity(49);
        zbVar.setLines(1);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(zbVar, n0f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        g03 g03Var = new g03(context, nvbVar);
        this.s = g03Var;
        addView(g03Var, n0f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = svb.W8;
        int i2 = svb.U8;
        f03 f03Var = g03Var.a;
        f03Var.v = i;
        f03Var.w = i2;
        g03Var.setGravity(5);
        if (z) {
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.w = ii2Var;
            ii2Var.b(svb.B5, svb.h5, svb.C5);
            ii2Var.setDrawUnchecked(false);
            ii2Var.setDrawBackgroundAsArc(4);
            ii2Var.setProgressDelegate(new d45((Object) this, (byte) 10));
            addView(ii2Var, n0f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            ii2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = ai3.D(j);
        gf0 gf0Var = this.a;
        int i = this.h;
        uc0 uc0Var = this.c;
        zb zbVar = this.b;
        if (D) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                zbVar.setText(charSequence);
            } else if (X1 != null) {
                zbVar.setText(ijc.k(X1, true));
            } else {
                zbVar.setText("");
            }
            uc0Var.q(this.e);
            gf0Var.g(this.e, uc0Var);
        } else {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                zbVar.setText(charSequence);
            } else if (M0 != null) {
                zbVar.setText(M0.title);
            } else {
                zbVar.setText("");
            }
            uc0Var.p(M0);
            this.e = null;
            gf0Var.g(M0, uc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = qh7.w5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = qh7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) qh7.s1(i5).T.f(this.f);
        g03 g03Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            g03Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            g03Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact P2 = (!this.y || this.e == null) ? null : qh7.s1(this.h).P2(this.e.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == ai3.j(P2)) {
            return;
        }
        this.F = z2;
        this.H = ai3.j(P2);
        if (!z) {
            this.E.f(this.F, true);
            this.G.f(this.H > 0, true);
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
        float d;
        wr8 wr8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || qh7.s1(i).c0.containsKey(Long.valueOf(this.e.id))) {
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
                    d = this.E.d(this.F);
                    if (d <= 0.0f) {
                        float height = (view.getHeight() / 2.0f) + view.getY() + ul.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + ul.M(18.0f);
                        canvas.save();
                        svb.s0.setColor(svb.x0(null, this.I, false));
                        canvas.drawCircle(width, height, ul.M(11.33f) * d, svb.s0);
                        wr8 wr8Var2 = this.J;
                        if (wr8Var2 == null) {
                            wr8 wr8Var3 = new wr8(svb.Ak, svb.Bk, -1, -1, null);
                            this.J = wr8Var3;
                            wr8Var = wr8Var3;
                        } else {
                            wr8Var = wr8Var2;
                        }
                        wr8Var.d((int) (width - ul.M(10.0f)), 0.0f, (int) (height - ul.M(10.0f)), (int) (ul.M(10.0f) + width), 0.0f, (int) (ul.M(10.0f) + height));
                        canvas.drawCircle(width, height, ul.M(10.0f) * d, this.J.f);
                        if (this.K == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                            this.K = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        }
                        this.K.setBounds((int) (width - (((r6.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (height - (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.K.getIntrinsicWidth() / 2.0f) * 0.875f * d) + width), (int) (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f * d) + height));
                        this.K.setAlpha((int) (d * 255.0f));
                        this.K.draw(canvas);
                        canvas.restore();
                    } else if (this.n != 0.0f) {
                        int M = ul.M(53.0f);
                        int M2 = ul.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        svb.s0.setColor(svb.x0(null, this.I, false));
                        canvas.drawCircle(f5, f6, ul.M(7.0f), svb.s0);
                        svb.s0.setColor(svb.x0(null, svb.T8, false));
                        canvas.drawCircle(f5, f6, ul.M(5.0f), svb.s0);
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
            d = this.E.d(this.F);
            if (d <= 0.0f) {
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
            gf0 gf0Var = this.a;
            int measuredWidth = (gf0Var.getMeasuredWidth() / 2) + gf0Var.getLeft();
            int measuredHeight = (gf0Var.getMeasuredHeight() / 2) + gf0Var.getTop();
            svb.n0.setColor(svb.x0(null, svb.B5, false));
            svb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, ul.M(28.0f), svb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(86.0f), TLObject.FLAG_30));
        this.s.a.D = ul.M(13.0f);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            g03 g03Var = this.s;
            if (g03Var != null) {
                g03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
