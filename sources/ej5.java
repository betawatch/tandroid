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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ej5 extends FrameLayout implements xsb {
    public final lm E;
    public boolean F;
    public final lm G;
    public long H;
    public int I;
    public rp8 J;
    public Drawable K;
    public final ne0 a;
    public final wb b;
    public final bc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final iz2 s;
    public final qh2 w;
    public final boolean x;
    public boolean y;

    public ej5(atb atbVar, Context context, boolean z) {
        super(context);
        this.c = new bc0((atb) null);
        this.h = dgc.t0;
        q53 q53Var = q53.h;
        this.E = new lm(this, 0L, 350L, q53Var);
        this.G = new lm(this, 0L, 350L, q53Var);
        this.I = etb.d6;
        this.x = z;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(27.0f));
        addView(ne0Var, vxe.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        wb wbVar = new wb(context, (byte) 21);
        this.b = wbVar;
        or7.i(wbVar);
        cub.X(wbVar, etb.G6, atbVar);
        wbVar.setTextSize(1, 12.0f);
        wbVar.setMaxLines(1);
        wbVar.setGravity(49);
        wbVar.setLines(1);
        wbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(wbVar, vxe.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        iz2 iz2Var = new iz2(context, atbVar);
        this.s = iz2Var;
        addView(iz2Var, vxe.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = etb.W8;
        int i2 = etb.U8;
        hz2 hz2Var = iz2Var.a;
        hz2Var.v = i;
        hz2Var.w = i2;
        iz2Var.setGravity(5);
        if (z) {
            qh2 qh2Var = new qh2(21, atbVar, context);
            this.w = qh2Var;
            qh2Var.b(etb.B5, etb.h5, etb.C5);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(4);
            qh2Var.setProgressDelegate(new t25((Object) this, (byte) 10));
            addView(qh2Var, vxe.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            qh2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = bh3.D(j);
        ne0 ne0Var = this.a;
        int i = this.h;
        bc0 bc0Var = this.c;
        wb wbVar = this.b;
        if (D) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                wbVar.setText(charSequence);
            } else if (X1 != null) {
                wbVar.setText(rgc.k(X1, true));
            } else {
                wbVar.setText("");
            }
            bc0Var.q(this.e);
            ne0Var.g(this.e, bc0Var);
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                wbVar.setText(charSequence);
            } else if (M0 != null) {
                wbVar.setText(M0.title);
            } else {
                wbVar.setText("");
            }
            bc0Var.p(M0);
            this.e = null;
            ne0Var.g(M0, bc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = fg7.s5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = fg7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) fg7.s1(i5).R.f(this.f);
        iz2 iz2Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            iz2Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            iz2Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact P2 = (!this.y || this.e == null) ? null : fg7.s1(this.h).P2(this.e.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == bh3.j(P2)) {
            return;
        }
        this.F = z2;
        this.H = bh3.j(P2);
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
        rp8 rp8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || fg7.s1(i).a0.containsKey(Long.valueOf(this.e.id))) {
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
                        float height = (view.getHeight() / 2.0f) + view.getY() + gl.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + gl.M(18.0f);
                        canvas.save();
                        etb.s0.setColor(etb.w0(null, this.I, false));
                        canvas.drawCircle(width, height, gl.M(11.33f) * d, etb.s0);
                        rp8 rp8Var2 = this.J;
                        if (rp8Var2 == null) {
                            rp8 rp8Var3 = new rp8(etb.Ck, etb.Dk, -1, -1, null);
                            this.J = rp8Var3;
                            rp8Var = rp8Var3;
                        } else {
                            rp8Var = rp8Var2;
                        }
                        rp8Var.d((int) (width - gl.M(10.0f)), 0.0f, (int) (height - gl.M(10.0f)), (int) (gl.M(10.0f) + width), 0.0f, (int) (gl.M(10.0f) + height));
                        canvas.drawCircle(width, height, gl.M(10.0f) * d, this.J.f);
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
                        int M = gl.M(53.0f);
                        int M2 = gl.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        etb.s0.setColor(etb.w0(null, this.I, false));
                        canvas.drawCircle(f5, f6, gl.M(7.0f), etb.s0);
                        etb.s0.setColor(etb.w0(null, etb.T8, false));
                        canvas.drawCircle(f5, f6, gl.M(5.0f), etb.s0);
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
            ne0 ne0Var = this.a;
            int measuredWidth = (ne0Var.getMeasuredWidth() / 2) + ne0Var.getLeft();
            int measuredHeight = (ne0Var.getMeasuredHeight() / 2) + ne0Var.getTop();
            etb.n0.setColor(etb.w0(null, etb.B5, false));
            etb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, gl.M(28.0f), etb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(86.0f), TLObject.FLAG_30));
        this.s.a.D = gl.M(13.0f);
    }

    @Override // xsb
    public final void updateColors() {
        try {
            iz2 iz2Var = this.s;
            if (iz2Var != null) {
                iz2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
