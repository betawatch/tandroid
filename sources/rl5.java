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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rl5 extends FrameLayout implements bwb {
    public final fn E;
    public boolean F;
    public final fn G;
    public long H;
    public int I;
    public rs8 J;
    public Drawable K;
    public final lf0 a;
    public final zb b;
    public final zc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final i03 s;
    public final mi2 w;
    public final boolean x;
    public boolean y;

    public rl5(ewb ewbVar, Context context, boolean z) {
        super(context);
        this.c = new zc0((ewb) null);
        this.h = djc.t0;
        r63 r63Var = r63.h;
        this.E = new fn(this, 0L, 350L, r63Var);
        this.G = new fn(this, 0L, 350L, r63Var);
        this.I = jwb.d6;
        this.x = z;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(27.0f));
        addView(lf0Var, b1f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        zb zbVar = new zb(context, (byte) 21);
        this.b = zbVar;
        ru7.i(zbVar);
        hxb.X(zbVar, jwb.G6, ewbVar);
        zbVar.setTextSize(1, 12.0f);
        zbVar.setMaxLines(1);
        zbVar.setGravity(49);
        zbVar.setLines(1);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(zbVar, b1f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        i03 i03Var = new i03(context, ewbVar);
        this.s = i03Var;
        addView(i03Var, b1f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = jwb.W8;
        int i2 = jwb.U8;
        h03 h03Var = i03Var.a;
        h03Var.v = i;
        h03Var.w = i2;
        i03Var.setGravity(5);
        if (z) {
            mi2 mi2Var = new mi2(21, ewbVar, context);
            this.w = mi2Var;
            mi2Var.b(jwb.B5, jwb.h5, jwb.C5);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(4);
            mi2Var.setProgressDelegate(new c35((Object) this, (byte) 11));
            addView(mi2Var, b1f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            mi2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = fi3.D(j);
        lf0 lf0Var = this.a;
        int i = this.h;
        zc0 zc0Var = this.c;
        zb zbVar = this.b;
        if (D) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                zbVar.setText(charSequence);
            } else if (X1 != null) {
                zbVar.setText(rjc.k(X1, true));
            } else {
                zbVar.setText("");
            }
            zc0Var.q(this.e);
            lf0Var.g(this.e, zc0Var);
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                zbVar.setText(charSequence);
            } else if (M0 != null) {
                zbVar.setText(M0.title);
            } else {
                zbVar.setText("");
            }
            zc0Var.p(M0);
            this.e = null;
            lf0Var.g(M0, zc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = li7.w5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = li7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) li7.s1(i5).T.f(this.f);
        i03 i03Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            i03Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            i03Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact P2 = (!this.y || this.e == null) ? null : li7.s1(this.h).P2(this.e.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == fi3.j(P2)) {
            return;
        }
        this.F = z2;
        this.H = fi3.j(P2);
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
        rs8 rs8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || li7.s1(i).c0.containsKey(Long.valueOf(this.e.id))) {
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
                        float height = (view.getHeight() / 2.0f) + view.getY() + am.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + am.M(18.0f);
                        canvas.save();
                        jwb.s0.setColor(jwb.x0(null, this.I, false));
                        canvas.drawCircle(width, height, am.M(11.33f) * d, jwb.s0);
                        rs8 rs8Var2 = this.J;
                        if (rs8Var2 == null) {
                            rs8 rs8Var3 = new rs8(jwb.Ak, jwb.Bk, -1, -1, null);
                            this.J = rs8Var3;
                            rs8Var = rs8Var3;
                        } else {
                            rs8Var = rs8Var2;
                        }
                        rs8Var.d((int) (width - am.M(10.0f)), 0.0f, (int) (height - am.M(10.0f)), (int) (am.M(10.0f) + width), 0.0f, (int) (am.M(10.0f) + height));
                        canvas.drawCircle(width, height, am.M(10.0f) * d, this.J.f);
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
                        int M = am.M(53.0f);
                        int M2 = am.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        jwb.s0.setColor(jwb.x0(null, this.I, false));
                        canvas.drawCircle(f5, f6, am.M(7.0f), jwb.s0);
                        jwb.s0.setColor(jwb.x0(null, jwb.T8, false));
                        canvas.drawCircle(f5, f6, am.M(5.0f), jwb.s0);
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
            lf0 lf0Var = this.a;
            int measuredWidth = (lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft();
            int measuredHeight = (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop();
            jwb.n0.setColor(jwb.x0(null, jwb.B5, false));
            jwb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, am.M(28.0f), jwb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(86.0f), TLObject.FLAG_30));
        this.s.a.D = am.M(13.0f);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            i03 i03Var = this.s;
            if (i03Var != null) {
                i03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
