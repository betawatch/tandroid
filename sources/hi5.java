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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hi5 extends FrameLayout implements qrb {
    public final mm E;
    public boolean F;
    public final mm G;
    public long H;
    public int I;
    public lo8 J;
    public Drawable K;
    public final de0 a;
    public final xb b;
    public final rb0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final py2 s;
    public final yg2 w;
    public final boolean x;
    public boolean y;

    public hi5(trb trbVar, Context context, boolean z) {
        super(context);
        this.c = new rb0((trb) null);
        this.h = wec.t0;
        v43 v43Var = v43.h;
        this.E = new mm(this, 0L, 350L, v43Var);
        this.G = new mm(this, 0L, 350L, v43Var);
        this.I = xrb.d6;
        this.x = z;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(27.0f));
        addView(de0Var, rwe.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        xb xbVar = new xb(context, (byte) 21);
        this.b = xbVar;
        lq7.i(xbVar);
        vsb.X(xbVar, xrb.G6, trbVar);
        xbVar.setTextSize(1, 12.0f);
        xbVar.setMaxLines(1);
        xbVar.setGravity(49);
        xbVar.setLines(1);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(xbVar, rwe.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        py2 py2Var = new py2(context, trbVar);
        this.s = py2Var;
        addView(py2Var, rwe.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = xrb.W8;
        int i2 = xrb.U8;
        oy2 oy2Var = py2Var.a;
        oy2Var.v = i;
        oy2Var.w = i2;
        py2Var.setGravity(5);
        if (z) {
            yg2 yg2Var = new yg2(21, trbVar, context);
            this.w = yg2Var;
            yg2Var.b(xrb.B5, xrb.h5, xrb.C5);
            yg2Var.setDrawUnchecked(false);
            yg2Var.setDrawBackgroundAsArc(4);
            yg2Var.setProgressDelegate(new n25((Object) this, (byte) 9));
            addView(yg2Var, rwe.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            yg2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = ig3.D(j);
        de0 de0Var = this.a;
        int i = this.h;
        rb0 rb0Var = this.c;
        xb xbVar = this.b;
        if (D) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (X1 != null) {
                xbVar.setText(jfc.k(X1, true));
            } else {
                xbVar.setText("");
            }
            rb0Var.q(this.e);
            de0Var.g(this.e, rb0Var);
        } else {
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (M0 != null) {
                xbVar.setText(M0.title);
            } else {
                xbVar.setText("");
            }
            rb0Var.p(M0);
            this.e = null;
            de0Var.g(M0, rb0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = ef7.s5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = ef7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) ef7.s1(i5).R.f(this.f);
        py2 py2Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            py2Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            py2Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact P2 = (!this.y || this.e == null) ? null : ef7.s1(this.h).P2(this.e.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == ig3.j(P2)) {
            return;
        }
        this.F = z2;
        this.H = ig3.j(P2);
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
        lo8 lo8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ef7.s1(i).a0.containsKey(Long.valueOf(this.e.id))) {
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
                        float height = (view.getHeight() / 2.0f) + view.getY() + hl.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + hl.M(18.0f);
                        canvas.save();
                        xrb.s0.setColor(xrb.w0(null, this.I, false));
                        canvas.drawCircle(width, height, hl.M(11.33f) * d, xrb.s0);
                        lo8 lo8Var2 = this.J;
                        if (lo8Var2 == null) {
                            lo8 lo8Var3 = new lo8(xrb.Ck, xrb.Dk, -1, -1, null);
                            this.J = lo8Var3;
                            lo8Var = lo8Var3;
                        } else {
                            lo8Var = lo8Var2;
                        }
                        lo8Var.d((int) (width - hl.M(10.0f)), 0.0f, (int) (height - hl.M(10.0f)), (int) (hl.M(10.0f) + width), 0.0f, (int) (hl.M(10.0f) + height));
                        canvas.drawCircle(width, height, hl.M(10.0f) * d, this.J.f);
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
                        int M = hl.M(53.0f);
                        int M2 = hl.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        xrb.s0.setColor(xrb.w0(null, this.I, false));
                        canvas.drawCircle(f5, f6, hl.M(7.0f), xrb.s0);
                        xrb.s0.setColor(xrb.w0(null, xrb.T8, false));
                        canvas.drawCircle(f5, f6, hl.M(5.0f), xrb.s0);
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
            de0 de0Var = this.a;
            int measuredWidth = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
            int measuredHeight = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
            xrb.n0.setColor(xrb.w0(null, xrb.B5, false));
            xrb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, hl.M(28.0f), xrb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(86.0f), TLObject.FLAG_30));
        this.s.a.D = hl.M(13.0f);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            py2 py2Var = this.s;
            if (py2Var != null) {
                py2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
