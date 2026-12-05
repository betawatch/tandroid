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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ik5 extends FrameLayout implements evb {
    public final um E;
    public boolean F;
    public final um G;
    public long H;
    public int I;
    public pr8 J;
    public Drawable K;
    public final bf0 a;
    public final xb b;
    public final pc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final b03 s;
    public final di2 w;
    public final boolean x;
    public boolean y;

    public ik5(hvb hvbVar, Context context, boolean z) {
        super(context);
        this.c = new pc0((hvb) null);
        this.h = nic.t0;
        j63 j63Var = j63.h;
        this.E = new um(this, 0L, 350L, j63Var);
        this.G = new um(this, 0L, 350L, j63Var);
        this.I = lvb.d6;
        this.x = z;
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(27.0f));
        addView(bf0Var, j0f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        xb xbVar = new xb(context, (byte) 21);
        this.b = xbVar;
        rt7.i(xbVar);
        jwb.X(xbVar, lvb.G6, hvbVar);
        xbVar.setTextSize(1, 12.0f);
        xbVar.setMaxLines(1);
        xbVar.setGravity(49);
        xbVar.setLines(1);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(xbVar, j0f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        b03 b03Var = new b03(context, hvbVar);
        this.s = b03Var;
        addView(b03Var, j0f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = lvb.W8;
        int i2 = lvb.U8;
        a03 a03Var = b03Var.a;
        a03Var.v = i;
        a03Var.w = i2;
        b03Var.setGravity(5);
        if (z) {
            di2 di2Var = new di2(21, hvbVar, context);
            this.w = di2Var;
            di2Var.b(lvb.B5, lvb.h5, lvb.C5);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(4);
            di2Var.setProgressDelegate(new x35((Object) this, (byte) 10));
            addView(di2Var, j0f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            di2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = uh3.D(j);
        bf0 bf0Var = this.a;
        int i = this.h;
        pc0 pc0Var = this.c;
        xb xbVar = this.b;
        if (D) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (X1 != null) {
                xbVar.setText(bjc.k(X1, true));
            } else {
                xbVar.setText("");
            }
            pc0Var.q(this.e);
            bf0Var.g(this.e, pc0Var);
        } else {
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (M0 != null) {
                xbVar.setText(M0.title);
            } else {
                xbVar.setText("");
            }
            pc0Var.p(M0);
            this.e = null;
            bf0Var.g(M0, pc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = kh7.u5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = kh7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) kh7.s1(i5).T.f(this.f);
        b03 b03Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            b03Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            b03Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact P2 = (!this.y || this.e == null) ? null : kh7.s1(this.h).P2(this.e.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == uh3.j(P2)) {
            return;
        }
        this.F = z2;
        this.H = uh3.j(P2);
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
        pr8 pr8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || kh7.s1(i).c0.containsKey(Long.valueOf(this.e.id))) {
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
                        float height = (view.getHeight() / 2.0f) + view.getY() + pl.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + pl.M(18.0f);
                        canvas.save();
                        lvb.s0.setColor(lvb.w0(null, this.I, false));
                        canvas.drawCircle(width, height, pl.M(11.33f) * d, lvb.s0);
                        pr8 pr8Var2 = this.J;
                        if (pr8Var2 == null) {
                            pr8 pr8Var3 = new pr8(lvb.Ck, lvb.Dk, -1, -1, null);
                            this.J = pr8Var3;
                            pr8Var = pr8Var3;
                        } else {
                            pr8Var = pr8Var2;
                        }
                        pr8Var.d((int) (width - pl.M(10.0f)), 0.0f, (int) (height - pl.M(10.0f)), (int) (pl.M(10.0f) + width), 0.0f, (int) (pl.M(10.0f) + height));
                        canvas.drawCircle(width, height, pl.M(10.0f) * d, this.J.f);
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
                        int M = pl.M(53.0f);
                        int M2 = pl.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        lvb.s0.setColor(lvb.w0(null, this.I, false));
                        canvas.drawCircle(f5, f6, pl.M(7.0f), lvb.s0);
                        lvb.s0.setColor(lvb.w0(null, lvb.T8, false));
                        canvas.drawCircle(f5, f6, pl.M(5.0f), lvb.s0);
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
            bf0 bf0Var = this.a;
            int measuredWidth = (bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft();
            int measuredHeight = (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop();
            lvb.n0.setColor(lvb.w0(null, lvb.B5, false));
            lvb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, pl.M(28.0f), lvb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(86.0f), TLObject.FLAG_30));
        this.s.a.D = pl.M(13.0f);
    }

    @Override // evb
    public final void updateColors() {
        try {
            b03 b03Var = this.s;
            if (b03Var != null) {
                b03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
