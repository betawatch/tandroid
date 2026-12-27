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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fs5 extends FrameLayout implements ypd {
    public final go H;
    public boolean I;
    public final go J;
    public long K;
    public int L;
    public z09 M;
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
    public final t23 s;
    public final vk2 w;
    public final boolean x;
    public boolean y;

    public fs5(bqd bqdVar, Context context, boolean z) {
        super(context);
        this.c = new je0((bqd) null);
        this.h = aee.w0;
        c93 c93Var = c93.h;
        this.H = new go(this, 0L, 350L, c93Var);
        this.J = new go(this, 0L, 350L, c93Var);
        this.L = fqd.X5;
        this.x = z;
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(27.0f));
        addView(vg0Var, hyg.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        q28.i(acVar);
        hrd.X(acVar, fqd.A6, bqdVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, hyg.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        t23 t23Var = new t23(context, bqdVar);
        this.s = t23Var;
        addView(t23Var, hyg.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = fqd.Q8;
        int i2 = fqd.O8;
        s23 s23Var = t23Var.a;
        s23Var.u = i;
        s23Var.v = i2;
        t23Var.setGravity(5);
        if (z) {
            vk2 vk2Var = new vk2(21, bqdVar, context);
            this.w = vk2Var;
            vk2Var.b(fqd.v5, fqd.b5, fqd.w5);
            vk2Var.setDrawUnchecked(false);
            vk2Var.setDrawBackgroundAsArc(4);
            vk2Var.setProgressDelegate(new s55((Object) this, (byte) 14));
            addView(vk2Var, hyg.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            vk2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = cm3.D(j);
        vg0 vg0Var = this.a;
        int i = this.h;
        je0 je0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
            this.e = b2;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (b2 != null) {
                acVar.setText(nee.k(b2, true));
            } else {
                acVar.setText("");
            }
            je0Var.q(this.e);
            vg0Var.g(this.e, je0Var);
        } else {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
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
        int i3 = wp7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = wp7.w1(i5).b2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) wp7.w1(i5).W.f(this.f);
        t23 t23Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            t23Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            t23Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact T2 = (!this.y || this.e == null) ? null : wp7.w1(this.h).T2(this.e.id);
        boolean z2 = T2 instanceof TL_account.requirementToContactPremium;
        if (this.I == z2 && this.K == cm3.j(T2)) {
            return;
        }
        this.I = z2;
        this.K = cm3.j(T2);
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
        z09 z09Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.I && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || wp7.w1(i).f0.containsKey(Long.valueOf(this.e.id))) {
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
                        fqd.q0.setColor(fqd.v0(null, this.L, false));
                        canvas.drawCircle(width, height, an.M(11.33f) * e, fqd.q0);
                        z09 z09Var2 = this.M;
                        if (z09Var2 == null) {
                            z09 z09Var3 = new z09(fqd.uk, fqd.vk, -1, -1, null);
                            this.M = z09Var3;
                            z09Var = z09Var3;
                        } else {
                            z09Var = z09Var2;
                        }
                        z09Var.d((int) (width - an.M(10.0f)), 0.0f, (int) (height - an.M(10.0f)), (int) (an.M(10.0f) + width), 0.0f, (int) (an.M(10.0f) + height));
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
                        fqd.q0.setColor(fqd.v0(null, this.L, false));
                        canvas.drawCircle(f5, f6, an.M(7.0f), fqd.q0);
                        fqd.q0.setColor(fqd.v0(null, fqd.N8, false));
                        canvas.drawCircle(f5, f6, an.M(5.0f), fqd.q0);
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
            fqd.l0.setColor(fqd.v0(null, fqd.v5, false));
            fqd.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, an.M(28.0f), fqd.l0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(86.0f), TLObject.FLAG_30));
        this.s.a.C = an.M(13.0f);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            t23 t23Var = this.s;
            if (t23Var != null) {
                t23Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
