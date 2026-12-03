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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ak5 extends FrameLayout implements ptb {
    public final um E;
    public boolean F;
    public final um G;
    public long H;
    public int I;
    public gq8 J;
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
    public final c03 s;
    public final ei2 w;
    public final boolean x;
    public boolean y;

    public ak5(stb stbVar, Context context, boolean z) {
        super(context);
        this.c = new pc0((stb) null);
        this.h = ygc.t0;
        k63 k63Var = k63.h;
        this.E = new um(this, 0L, 350L, k63Var);
        this.G = new um(this, 0L, 350L, k63Var);
        this.I = wtb.d6;
        this.x = z;
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(27.0f));
        addView(bf0Var, sye.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        xb xbVar = new xb(context, (byte) 21);
        this.b = xbVar;
        es7.i(xbVar);
        uub.X(xbVar, wtb.G6, stbVar);
        xbVar.setTextSize(1, 12.0f);
        xbVar.setMaxLines(1);
        xbVar.setGravity(49);
        xbVar.setLines(1);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(xbVar, sye.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        c03 c03Var = new c03(context, stbVar);
        this.s = c03Var;
        addView(c03Var, sye.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = wtb.W8;
        int i2 = wtb.U8;
        b03 b03Var = c03Var.a;
        b03Var.v = i;
        b03Var.w = i2;
        c03Var.setGravity(5);
        if (z) {
            ei2 ei2Var = new ei2(21, stbVar, context);
            this.w = ei2Var;
            ei2Var.b(wtb.B5, wtb.h5, wtb.C5);
            ei2Var.setDrawUnchecked(false);
            ei2Var.setDrawBackgroundAsArc(4);
            ei2Var.setProgressDelegate(new p35((Object) this, (byte) 10));
            addView(ei2Var, sye.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            ei2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = vh3.D(j);
        bf0 bf0Var = this.a;
        int i = this.h;
        pc0 pc0Var = this.c;
        xb xbVar = this.b;
        if (D) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (X1 != null) {
                xbVar.setText(mhc.k(X1, true));
            } else {
                xbVar.setText("");
            }
            pc0Var.q(this.e);
            bf0Var.g(this.e, pc0Var);
        } else {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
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
        int i3 = ah7.u5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = ah7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) ah7.s1(i5).T.f(this.f);
        c03 c03Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            c03Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            c03Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact P2 = (!this.y || this.e == null) ? null : ah7.s1(this.h).P2(this.e.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == vh3.j(P2)) {
            return;
        }
        this.F = z2;
        this.H = vh3.j(P2);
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
        gq8 gq8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ah7.s1(i).c0.containsKey(Long.valueOf(this.e.id))) {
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
                        wtb.s0.setColor(wtb.w0(null, this.I, false));
                        canvas.drawCircle(width, height, pl.M(11.33f) * d, wtb.s0);
                        gq8 gq8Var2 = this.J;
                        if (gq8Var2 == null) {
                            gq8 gq8Var3 = new gq8(wtb.Ck, wtb.Dk, -1, -1, null);
                            this.J = gq8Var3;
                            gq8Var = gq8Var3;
                        } else {
                            gq8Var = gq8Var2;
                        }
                        gq8Var.d((int) (width - pl.M(10.0f)), 0.0f, (int) (height - pl.M(10.0f)), (int) (pl.M(10.0f) + width), 0.0f, (int) (pl.M(10.0f) + height));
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
                        wtb.s0.setColor(wtb.w0(null, this.I, false));
                        canvas.drawCircle(f5, f6, pl.M(7.0f), wtb.s0);
                        wtb.s0.setColor(wtb.w0(null, wtb.T8, false));
                        canvas.drawCircle(f5, f6, pl.M(5.0f), wtb.s0);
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
            wtb.n0.setColor(wtb.w0(null, wtb.B5, false));
            wtb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, pl.M(28.0f), wtb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(86.0f), TLObject.FLAG_30));
        this.s.a.D = pl.M(13.0f);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            c03 c03Var = this.s;
            if (c03Var != null) {
                c03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
