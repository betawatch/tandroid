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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qs5 extends FrameLayout implements e8c {
    public final io H;
    public boolean I;
    public final io J;
    public long K;
    public int L;
    public c29 M;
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
    public final c33 s;
    public final fl2 w;
    public final boolean x;
    public boolean y;

    public qs5(h8c h8cVar, Context context, boolean z) {
        super(context);
        this.c = new le0((h8c) null);
        this.h = hwc.w0;
        m93 m93Var = m93.h;
        this.H = new io(this, 0L, 350L, m93Var);
        this.J = new io(this, 0L, 350L, m93Var);
        this.L = l8c.X5;
        this.x = z;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(27.0f));
        addView(yg0Var, mgf.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        ac acVar = new ac(context, (byte) 21);
        this.b = acVar;
        j38.i(acVar);
        n9c.X(acVar, l8c.A6, h8cVar);
        acVar.setTextSize(1, 12.0f);
        acVar.setMaxLines(1);
        acVar.setGravity(49);
        acVar.setLines(1);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(acVar, mgf.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        c33 c33Var = new c33(context, h8cVar);
        this.s = c33Var;
        addView(c33Var, mgf.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = l8c.Q8;
        int i2 = l8c.O8;
        b33 b33Var = c33Var.a;
        b33Var.u = i;
        b33Var.v = i2;
        c33Var.setGravity(5);
        if (z) {
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.w = fl2Var;
            fl2Var.b(l8c.v5, l8c.b5, l8c.w5);
            fl2Var.setDrawUnchecked(false);
            fl2Var.setDrawBackgroundAsArc(4);
            fl2Var.setProgressDelegate(new g75((Object) this, (byte) 13));
            addView(fl2Var, mgf.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            fl2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = km3.D(j);
        yg0 yg0Var = this.a;
        int i = this.h;
        le0 le0Var = this.c;
        ac acVar = this.b;
        if (D) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            this.e = a2;
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (a2 != null) {
                acVar.setText(uwc.k(a2, true));
            } else {
                acVar.setText("");
            }
            le0Var.q(this.e);
            yg0Var.g(this.e, le0Var);
        } else {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            if (charSequence != null) {
                acVar.setText(charSequence);
            } else if (N0 != null) {
                acVar.setText(N0.title);
            } else {
                acVar.setText("");
            }
            le0Var.p(N0);
            this.e = null;
            yg0Var.g(N0, le0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = pq7.A5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = pq7.v1(i5).a2(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) pq7.v1(i5).W.f(this.f);
        c33 c33Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            c33Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            c33Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact S2 = (!this.y || this.e == null) ? null : pq7.v1(this.h).S2(this.e.id);
        boolean z2 = S2 instanceof TL_account.requirementToContactPremium;
        if (this.I == z2 && this.K == km3.j(S2)) {
            return;
        }
        this.I = z2;
        this.K = km3.j(S2);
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
        c29 c29Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.I && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || pq7.v1(i).f0.containsKey(Long.valueOf(this.e.id))) {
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
                        l8c.q0.setColor(l8c.v0(null, this.L, false));
                        canvas.drawCircle(width, height, cn.M(11.33f) * e, l8c.q0);
                        c29 c29Var2 = this.M;
                        if (c29Var2 == null) {
                            c29 c29Var3 = new c29(l8c.uk, l8c.vk, -1, -1, null);
                            this.M = c29Var3;
                            c29Var = c29Var3;
                        } else {
                            c29Var = c29Var2;
                        }
                        c29Var.d((int) (width - cn.M(10.0f)), 0.0f, (int) (height - cn.M(10.0f)), (int) (cn.M(10.0f) + width), 0.0f, (int) (cn.M(10.0f) + height));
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
                        l8c.q0.setColor(l8c.v0(null, this.L, false));
                        canvas.drawCircle(f5, f6, cn.M(7.0f), l8c.q0);
                        l8c.q0.setColor(l8c.v0(null, l8c.N8, false));
                        canvas.drawCircle(f5, f6, cn.M(5.0f), l8c.q0);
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
            l8c.l0.setColor(l8c.v0(null, l8c.v5, false));
            l8c.l0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, cn.M(28.0f), l8c.l0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(86.0f), TLObject.FLAG_30));
        this.s.a.C = cn.M(13.0f);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            c33 c33Var = this.s;
            if (c33Var != null) {
                c33Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
