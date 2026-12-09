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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sl5 extends FrameLayout implements fwb {
    public final gn E;
    public boolean F;
    public final gn G;
    public long H;
    public int I;
    public bt8 J;
    public Drawable K;
    public final lf0 a;
    public final ac b;
    public final zc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final l03 s;
    public final mi2 w;
    public final boolean x;
    public boolean y;

    public sl5(iwb iwbVar, Context context, boolean z) {
        super(context);
        this.c = new zc0((iwb) null);
        this.h = njc.t0;
        t63 t63Var = t63.h;
        this.E = new gn(this, 0L, 350L, t63Var);
        this.G = new gn(this, 0L, 350L, t63Var);
        this.I = nwb.d6;
        this.x = z;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(27.0f));
        addView(lf0Var, k1f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        dv7.i(acVar);
        lxb.X(acVar, nwb.G6, iwbVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, k1f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        l03 l03Var = new l03(context, iwbVar);
        this.s = l03Var;
        addView(l03Var, k1f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = nwb.W8;
        int i2 = nwb.U8;
        k03 k03Var = l03Var.a;
        k03Var.v = i;
        k03Var.w = i2;
        l03Var.setGravity(5);
        if (z) {
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.w = mi2Var;
            mi2Var.b(nwb.B5, nwb.h5, nwb.C5);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(4);
            mi2Var.setProgressDelegate(new c35((Object) this, (byte) 11));
            addView(mi2Var, k1f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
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
        boolean D = gi3.D(j);
        lf0 lf0Var = this.a;
        int i = this.h;
        zc0 zc0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (X1 != null) {
                acVar.setText(bkc.k(X1, true));
            } else {
                acVar.setText("");
            }
            zc0Var.q(this.e);
            lf0Var.g(this.e, zc0Var);
        } else {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (M0 != null) {
                acVar.setText(M0.title);
            } else {
                acVar.setText("");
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
        int i3 = xi7.w5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = xi7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) xi7.s1(i5).T.f(this.f);
        l03 l03Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            l03Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            l03Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact P2 = (!this.y || this.e == null) ? null : xi7.s1(this.h).P2(this.e.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == gi3.j(P2)) {
            return;
        }
        this.F = z2;
        this.H = gi3.j(P2);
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
        bt8 bt8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || xi7.s1(i).c0.containsKey(Long.valueOf(this.e.id))) {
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
                        float height = (view.getHeight() / 2.0f) + view.getY() + bm.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + bm.M(18.0f);
                        canvas.save();
                        nwb.s0.setColor(nwb.x0(null, this.I, false));
                        canvas.drawCircle(width, height, bm.M(11.33f) * d, nwb.s0);
                        bt8 bt8Var2 = this.J;
                        if (bt8Var2 == null) {
                            bt8 bt8Var3 = new bt8(nwb.Ak, nwb.Bk, -1, -1, null);
                            this.J = bt8Var3;
                            bt8Var = bt8Var3;
                        } else {
                            bt8Var = bt8Var2;
                        }
                        bt8Var.d((int) (width - bm.M(10.0f)), 0.0f, (int) (height - bm.M(10.0f)), (int) (bm.M(10.0f) + width), 0.0f, (int) (bm.M(10.0f) + height));
                        canvas.drawCircle(width, height, bm.M(10.0f) * d, this.J.f);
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
                        int M = bm.M(53.0f);
                        int M2 = bm.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        nwb.s0.setColor(nwb.x0(null, this.I, false));
                        canvas.drawCircle(f5, f6, bm.M(7.0f), nwb.s0);
                        nwb.s0.setColor(nwb.x0(null, nwb.T8, false));
                        canvas.drawCircle(f5, f6, bm.M(5.0f), nwb.s0);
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
            nwb.n0.setColor(nwb.x0(null, nwb.B5, false));
            nwb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, bm.M(28.0f), nwb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(86.0f), TLObject.FLAG_30));
        this.s.a.D = bm.M(13.0f);
    }

    @Override // fwb
    public final void updateColors() {
        try {
            l03 l03Var = this.s;
            if (l03Var != null) {
                l03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
