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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hs5 extends FrameLayout implements hrd {
    public final go H;
    public boolean I;
    public final go J;
    public long K;
    public int L;
    public z19 M;
    public Drawable N;
    public final vg0 a;
    public final ac b;
    public final je0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final u23 s;
    public final wk2 w;
    public final boolean x;
    public boolean y;

    public hs5(krd krdVar, Context context, boolean z) {
        super(context);
        this.c = new je0((krd) null);
        this.h = mfe.w0;
        d93 d93Var = d93.h;
        this.H = new go(this, 0L, 350L, d93Var);
        this.J = new go(this, 0L, 350L, d93Var);
        this.L = ord.X5;
        this.x = z;
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(27.0f));
        addView(vg0Var, tzg.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        e38.i(acVar);
        qsd.X(acVar, ord.A6, krdVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, tzg.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        u23 u23Var = new u23(context, krdVar);
        this.s = u23Var;
        addView(u23Var, tzg.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = ord.Q8;
        int i2 = ord.O8;
        t23 t23Var = u23Var.a;
        t23Var.u = i;
        t23Var.v = i2;
        u23Var.setGravity(5);
        if (z) {
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.w = wk2Var;
            wk2Var.b(ord.v5, ord.b5, ord.w5);
            wk2Var.setDrawUnchecked(false);
            wk2Var.setDrawBackgroundAsArc(4);
            wk2Var.setProgressDelegate(new t55((Object) this, (byte) 14));
            addView(wk2Var, tzg.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            wk2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = dm3.D(j);
        vg0 vg0Var = this.a;
        int i = this.h;
        je0 je0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (b2 != null) {
                acVar.setText(zfe.k(b2, true));
            } else {
                acVar.setText("");
            }
            je0Var.q(this.e);
            vg0Var.g(this.e, je0Var);
        } else {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (O0 != null) {
                acVar.setText(O0.title);
            } else {
                acVar.setText("");
            }
            je0Var.p(O0);
            this.e = null;
            vg0Var.g(O0, je0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = kq7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = kq7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) kq7.w1(i5).W.f(this.f);
        u23 u23Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            u23Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            u23Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact T2 = (!this.y || this.e == null) ? null : kq7.w1(this.h).T2(this.e.id);
        boolean z2 = T2 instanceof TL_account.requirementToContactPremium;
        if (this.I == z2 && this.K == dm3.j(T2)) {
            return;
        }
        this.I = z2;
        this.K = dm3.j(T2);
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
        z19 z19Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.I && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || kq7.w1(i).f0.containsKey(Long.valueOf(this.e.id))) {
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
                        float height = (view.getHeight() / 2.0f) + view.getY() + an.M(18.0f);
                        float width = (view.getWidth() / 2.0f) + view.getX() + an.M(18.0f);
                        canvas.save();
                        ord.q0.setColor(ord.v0(null, this.L, false));
                        canvas.drawCircle(width, height, an.M(11.33f) * e, ord.q0);
                        z19 z19Var2 = this.M;
                        if (z19Var2 == null) {
                            z19 z19Var3 = new z19(ord.uk, ord.vk, -1, -1, null);
                            this.M = z19Var3;
                            z19Var = z19Var3;
                        } else {
                            z19Var = z19Var2;
                        }
                        z19Var.d((int) (width - an.M(10.0f)), 0.0f, (int) (height - an.M(10.0f)), (int) (an.M(10.0f) + width), 0.0f, (int) (an.M(10.0f) + height));
                        canvas.drawCircle(width, height, an.M(10.0f) * e, this.M.f);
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
                        int M = an.M(53.0f);
                        int M2 = an.M(59.0f);
                        canvas.save();
                        float f4 = this.n;
                        float f5 = M2;
                        float f6 = M;
                        canvas.scale(f4, f4, f5, f6);
                        ord.q0.setColor(ord.v0(null, this.L, false));
                        canvas.drawCircle(f5, f6, an.M(7.0f), ord.q0);
                        ord.q0.setColor(ord.v0(null, ord.N8, false));
                        canvas.drawCircle(f5, f6, an.M(5.0f), ord.q0);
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
            vg0 vg0Var = this.a;
            int measuredWidth = (vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft();
            int measuredHeight = (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop();
            ord.l0.setColor(ord.v0(null, ord.v5, false));
            ord.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, an.M(28.0f), ord.l0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(86.0f), TLObject.FLAG_30));
        this.s.a.C = an.M(13.0f);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            u23 u23Var = this.s;
            if (u23Var != null) {
                u23Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
