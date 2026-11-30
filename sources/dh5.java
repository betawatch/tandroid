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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dh5 extends FrameLayout implements hqb {
    public final lm E;
    public boolean F;
    public final lm G;
    public long H;
    public int I;
    public dn8 J;
    public Drawable K;
    public final de0 a;
    public final wb b;
    public final rb0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final ny2 s;
    public final xg2 w;
    public final boolean x;
    public boolean y;

    public dh5(kqb kqbVar, Context context, boolean z) {
        super(context);
        this.c = new rb0((kqb) null);
        this.h = pdc.t0;
        t43 t43Var = t43.h;
        this.E = new lm(this, 0L, 350L, t43Var);
        this.G = new lm(this, 0L, 350L, t43Var);
        this.I = pqb.d6;
        this.x = z;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(27.0f));
        addView(de0Var, que.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        wb wbVar = new wb(context, (byte) 21);
        this.b = wbVar;
        ep7.i(wbVar);
        nrb.X(wbVar, pqb.G6, kqbVar);
        wbVar.setTextSize(1, 12.0f);
        wbVar.setMaxLines(1);
        wbVar.setGravity(49);
        wbVar.setLines(1);
        wbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(wbVar, que.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        ny2 ny2Var = new ny2(context, kqbVar);
        this.s = ny2Var;
        addView(ny2Var, que.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = pqb.W8;
        int i2 = pqb.U8;
        my2 my2Var = ny2Var.a;
        my2Var.v = i;
        my2Var.w = i2;
        ny2Var.setGravity(5);
        if (z) {
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.w = xg2Var;
            xg2Var.b(pqb.B5, pqb.h5, pqb.C5);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(4);
            xg2Var.setProgressDelegate(new b15((Object) this, (byte) 10));
            addView(xg2Var, que.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            xg2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = fg3.D(j);
        de0 de0Var = this.a;
        int i = this.h;
        rb0 rb0Var = this.c;
        wb wbVar = this.b;
        if (D) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                wbVar.setText(charSequence);
            } else if (X1 != null) {
                wbVar.setText(cec.k(X1, true));
            } else {
                wbVar.setText("");
            }
            rb0Var.q(this.e);
            de0Var.g(this.e, rb0Var);
        } else {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                wbVar.setText(charSequence);
            } else if (M0 != null) {
                wbVar.setText(M0.title);
            } else {
                wbVar.setText("");
            }
            rb0Var.p(M0);
            this.e = null;
            de0Var.g(M0, rb0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = ce7.s5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = ce7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i != 0 && (i & 256) == 0 && (i & 2048) == 0) {
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) ce7.s1(i5).R.f(this.f);
        ny2 ny2Var = this.s;
        if (dialog == null || (i2 = dialog.unread_count) == 0) {
            this.d = 0;
            ny2Var.a.c(0, this.r);
        } else if (this.d != i2) {
            this.d = i2;
            ny2Var.a.c(i2, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact P2 = (!this.y || this.e == null) ? null : ce7.s1(this.h).P2(this.e.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.F == z2 && this.H == fg3.j(P2)) {
            return;
        }
        this.F = z2;
        this.H = fg3.j(P2);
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
        dn8 dn8Var;
        TLRPC.User user;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.a) {
            if (!this.F && (user = this.e) != null && !user.bot) {
                TLRPC.UserStatus userStatus = user.status;
                int i = this.h;
                if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ce7.s1(i).a0.containsKey(Long.valueOf(this.e.id))) {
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
                        pqb.s0.setColor(pqb.w0(null, this.I, false));
                        canvas.drawCircle(width, height, gl.M(11.33f) * d, pqb.s0);
                        dn8 dn8Var2 = this.J;
                        if (dn8Var2 == null) {
                            dn8 dn8Var3 = new dn8(pqb.Ck, pqb.Dk, -1, -1, null);
                            this.J = dn8Var3;
                            dn8Var = dn8Var3;
                        } else {
                            dn8Var = dn8Var2;
                        }
                        dn8Var.d((int) (width - gl.M(10.0f)), 0.0f, (int) (height - gl.M(10.0f)), (int) (gl.M(10.0f) + width), 0.0f, (int) (gl.M(10.0f) + height));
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
                        pqb.s0.setColor(pqb.w0(null, this.I, false));
                        canvas.drawCircle(f5, f6, gl.M(7.0f), pqb.s0);
                        pqb.s0.setColor(pqb.w0(null, pqb.T8, false));
                        canvas.drawCircle(f5, f6, gl.M(5.0f), pqb.s0);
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
            de0 de0Var = this.a;
            int measuredWidth = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
            int measuredHeight = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
            pqb.n0.setColor(pqb.w0(null, pqb.B5, false));
            pqb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, gl.M(28.0f), pqb.n0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(86.0f), TLObject.FLAG_30));
        this.s.a.D = gl.M(13.0f);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            ny2 ny2Var = this.s;
            if (ny2Var != null) {
                ny2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
