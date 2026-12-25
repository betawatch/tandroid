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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ms5 extends FrameLayout implements w6c {
    public final io H;
    public boolean I;
    public final io J;
    public long K;
    public int L;
    public d19 M;
    public Drawable N;
    public final yg0 a;
    public final ac b;
    public final le0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final a33 s;
    public final dl2 w;
    public final boolean x;
    public boolean y;

    public ms5(z6c z6cVar, Context context, boolean z) {
        super(context);
        this.c = new le0((z6c) null);
        this.h = yuc.w0;
        k93 k93Var = k93.h;
        this.H = new io(this, 0L, 350L, k93Var);
        this.J = new io(this, 0L, 350L, k93Var);
        this.L = d7c.X5;
        this.x = z;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(27.0f));
        addView(yg0Var, eff.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        v28.i(acVar);
        f8c.X(acVar, d7c.A6, z6cVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, eff.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        a33 a33Var = new a33(context, z6cVar);
        this.s = a33Var;
        addView(a33Var, eff.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = d7c.Q8;
        int i2 = d7c.O8;
        z23 z23Var = a33Var.a;
        z23Var.u = i;
        z23Var.v = i2;
        a33Var.setGravity(5);
        if (z) {
            dl2 dl2Var = new dl2(21, z6cVar, context);
            this.w = dl2Var;
            dl2Var.b(d7c.v5, d7c.b5, d7c.w5);
            dl2Var.setDrawUnchecked(false);
            dl2Var.setDrawBackgroundAsArc(4);
            dl2Var.setProgressDelegate(new w55((Object) this, (byte) 14));
            addView(dl2Var, eff.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            dl2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = im3.D(j);
        yg0 yg0Var = this.a;
        int i = this.h;
        le0 le0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (b2 != null) {
                acVar.setText(lvc.k(b2, true));
            } else {
                acVar.setText("");
            }
            le0Var.q(this.e);
            yg0Var.g(this.e, le0Var);
        } else {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (O0 != null) {
                acVar.setText(O0.title);
            } else {
                acVar.setText("");
            }
            le0Var.p(O0);
            this.e = null;
            yg0Var.g(O0, le0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = cq7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = cq7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) cq7.w1(i5).W.f(this.f);
        a33 a33Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            a33Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            a33Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact T2 = (!this.y || this.e == null) ? null : cq7.w1(this.h).T2(this.e.id);
        boolean z2 = T2 instanceof TL_account.requirementToContactPremium;
        if (this.I == z2 && this.K == im3.j(T2)) {
            return;
        }
        this.I = z2;
        this.K = im3.j(T2);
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
        d19 d19Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.I && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || cq7.w1(i).f0.containsKey(Long.valueOf(this.e.id))) {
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
                        float height = (view.getHeight() / 2.0f) + view.getY() + cn.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + cn.M(18.0f);
                        canvas.save();
                        d7c.q0.setColor(d7c.v0(null, this.L, false));
                        canvas.drawCircle(width, height, cn.M(11.33f) * e, d7c.q0);
                        d19 d19Var2 = this.M;
                        if (d19Var2 == null) {
                            d19 d19Var3 = new d19(d7c.uk, d7c.vk, -1, -1, null);
                            this.M = d19Var3;
                            d19Var = d19Var3;
                        } else {
                            d19Var = d19Var2;
                        }
                        d19Var.d((int) (width - cn.M(10.0f)), 0.0f, (int) (height - cn.M(10.0f)), (int) (cn.M(10.0f) + width), 0.0f, (int) (cn.M(10.0f) + height));
                        canvas.drawCircle(width, height, cn.M(10.0f) * e, this.M.f);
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
                        int M = cn.M(53.0f);
                        int M2 = cn.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        d7c.q0.setColor(d7c.v0(null, this.L, false));
                        canvas.drawCircle(f5, f6, cn.M(7.0f), d7c.q0);
                        d7c.q0.setColor(d7c.v0(null, d7c.N8, false));
                        canvas.drawCircle(f5, f6, cn.M(5.0f), d7c.q0);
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
            yg0 yg0Var = this.a;
            int measuredWidth = (yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft();
            int measuredHeight = (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop();
            d7c.l0.setColor(d7c.v0(null, d7c.v5, false));
            d7c.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, cn.M(28.0f), d7c.l0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(86.0f), TLObject.FLAG_30));
        this.s.a.C = cn.M(13.0f);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            a33 a33Var = this.s;
            if (a33Var != null) {
                a33Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
