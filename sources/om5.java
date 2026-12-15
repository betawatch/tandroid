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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class om5 extends FrameLayout implements vxb {
    public final gn E;
    public boolean F;
    public final gn G;
    public long H;
    public int I;
    public ut8 J;
    public Drawable K;
    public final mf0 a;
    public final ac b;
    public final ad0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final v03 s;
    public final yi2 w;
    public final boolean x;
    public boolean y;

    public om5(yxb yxbVar, Context context, boolean z) {
        super(context);
        this.c = new ad0((yxb) null);
        this.h = dlc.t0;
        f73 f73Var = f73.h;
        this.E = new gn(this, 0L, 350L, f73Var);
        this.G = new gn(this, 0L, 350L, f73Var);
        this.I = cyb.X5;
        this.x = z;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(27.0f));
        addView(mf0Var, h3f.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        rv7.i(acVar);
        ezb.X(acVar, cyb.A6, yxbVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, h3f.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        v03 v03Var = new v03(context, yxbVar);
        this.s = v03Var;
        addView(v03Var, h3f.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = cyb.Q8;
        int i2 = cyb.O8;
        u03 u03Var = v03Var.a;
        u03Var.u = i;
        u03Var.v = i2;
        v03Var.setGravity(5);
        if (z) {
            yi2 yi2Var = new yi2(21, yxbVar, context);
            this.w = yi2Var;
            yi2Var.b(cyb.v5, cyb.b5, cyb.w5);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(4);
            yi2Var.setProgressDelegate(new z55((Object) this, (byte) 10));
            addView(yi2Var, h3f.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            yi2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = si3.D(j);
        mf0 mf0Var = this.a;
        int i = this.h;
        ad0 ad0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (X1 != null) {
                acVar.setText(rlc.k(X1, true));
            } else {
                acVar.setText("");
            }
            ad0Var.q(this.e);
            mf0Var.g(this.e, ad0Var);
        } else {
            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (M0 != null) {
                acVar.setText(M0.title);
            } else {
                acVar.setText("");
            }
            ad0Var.p(M0);
            this.e = null;
            mf0Var.g(M0, ad0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = lj7.w5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = lj7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) lj7.s1(i5).T.f(this.f);
        v03 v03Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            v03Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            v03Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact P2 = (!this.y || this.e == null) ? null : lj7.s1(this.h).P2(this.e.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == si3.j(P2)) {
            return;
        }
        this.F = z2;
        this.H = si3.j(P2);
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
        ut8 ut8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || lj7.s1(i).c0.containsKey(Long.valueOf(this.e.id))) {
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
                        cyb.q0.setColor(cyb.v0(null, this.I, false));
                        canvas.drawCircle(width, height, bm.M(11.33f) * d, cyb.q0);
                        ut8 ut8Var2 = this.J;
                        if (ut8Var2 == null) {
                            ut8 ut8Var3 = new ut8(cyb.uk, cyb.vk, -1, -1, null);
                            this.J = ut8Var3;
                            ut8Var = ut8Var3;
                        } else {
                            ut8Var = ut8Var2;
                        }
                        ut8Var.d((int) (width - bm.M(10.0f)), 0.0f, (int) (height - bm.M(10.0f)), (int) (bm.M(10.0f) + width), 0.0f, (int) (bm.M(10.0f) + height));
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
                        cyb.q0.setColor(cyb.v0(null, this.I, false));
                        canvas.drawCircle(f5, f6, bm.M(7.0f), cyb.q0);
                        cyb.q0.setColor(cyb.v0(null, cyb.N8, false));
                        canvas.drawCircle(f5, f6, bm.M(5.0f), cyb.q0);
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
            mf0 mf0Var = this.a;
            int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
            int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
            cyb.l0.setColor(cyb.v0(null, cyb.v5, false));
            cyb.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, bm.M(28.0f), cyb.l0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(86.0f), TLObject.FLAG_30));
        this.s.a.C = bm.M(13.0f);
    }

    @Override // vxb
    public final void updateColors() {
        try {
            v03 v03Var = this.s;
            if (v03Var != null) {
                v03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
