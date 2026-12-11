// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b39 extends rg0 implements nu7, bwb {
    public final RectF A0;
    public final mi2 B0;
    public boolean C0;
    public xkc D0;
    public TLRPC.Chat E;
    public qkc E0;
    public TLRPC.EncryptedChat F;
    public boolean F0;
    public mx2 G;
    public TextPaint G0;
    public long H;
    public TextPaint H0;
    public String I;
    public boolean I0;
    public int J;
    public final e61 J0;
    public TLRPC.FileLocation K;
    public final Paint K0;
    public boolean L;
    public final RectF L0;
    public boolean M;
    public ysb M0;
    public final int N;
    public boolean N0;
    public int O;
    public boolean O0;
    public int P;
    public rs8 P0;
    public StaticLayout Q;
    public Drawable Q0;
    public boolean R;
    public int R0;
    public int S;
    public int T;
    public int U;
    public kc1 V;
    public StaticLayout W;
    public int a0;
    public int b0;
    public int c0;
    public boolean d0;
    public boolean e;
    public int e0;
    public pf8 f;
    public final int f0;
    public int g0;
    public CharSequence h;
    public int h0;
    public StaticLayout i0;
    public boolean[] j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final ImageReceiver n;
    public final fn n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public final zc0 r;
    public int r0;
    public CharSequence s;
    public StaticLayout s0;
    public final nm t0;
    public final nm u0;
    public final zeb v0;
    public final ewb w;
    public final RectF w0;
    public TLRPC.TL_sponsoredPeer x;
    public ysb x0;
    public TLRPC.User y;
    public Paint y0;
    public final e61 z0;

    public b39(Context context, ewb ewbVar) {
        super(context);
        this.N = djc.t0;
        this.f0 = am.M(19.0f);
        this.n0 = new fn(this, 0L, 350L, r63.h);
        this.v0 = new zeb(null, false);
        this.w0 = new RectF();
        this.z0 = new e61(this);
        this.A0 = new RectF();
        this.I0 = true;
        this.J0 = new e61(this);
        this.K0 = new Paint(1);
        this.L0 = new RectF();
        this.R0 = hxb.b;
        this.w = ewbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.q0(am.M(23.0f));
        this.r = new zc0((ewb) null);
        mi2 mi2Var = new mi2(21, ewbVar, context);
        this.B0 = mi2Var;
        mi2Var.b(-1, jwb.d6, jwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var);
        nm nmVar = new nm(am.M(20.0f), this);
        this.t0 = nmVar;
        nmVar.setCallback(this);
        nm nmVar2 = new nm(am.M(20.0f), this);
        this.u0 = nmVar2;
        nmVar2.setCallback(this);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.z9));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.p6));
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            invalidate();
            return;
        }
        if (i == ru7.l3) {
            TLRPC.User user = this.y;
            TL_account.RequirementToContact requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            int i3 = this.N;
            if (user == null) {
                TLRPC.Chat chat = this.E;
                if (chat == null) {
                    mx2 mx2Var = this.G;
                    if (mx2Var == null) {
                        return;
                    }
                    if (this.m0 && mx2Var.m != null) {
                        requirementToContact = li7.s1(i3).P2(this.G.m.id);
                    }
                } else if (chat.send_paid_messages_stars != 0) {
                    TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                    requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
                    requirementToContact = requirementtocontactpaidmessages;
                }
            } else if (this.m0) {
                requirementToContact = li7.s1(i3).P2(this.y.id);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.o0 == z && this.p0 == fi3.j(requirementToContact)) {
                return;
            }
            this.o0 = z;
            this.p0 = fi3.j(requirementToContact);
            invalidate();
        }
    }

    public TLRPC.Chat getChat() {
        return this.E;
    }

    public long getDialogId() {
        return this.H;
    }

    public TLRPC.User getUser() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.I();
        ru7.e().b(this, ru7.n4);
        if (this.m0) {
            ru7.e().b(this, ru7.l3);
        }
        this.u0.a();
        this.t0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.K();
        ru7.e().n(this, ru7.n4);
        if (this.m0) {
            ru7.e().n(this, ru7.l3);
        }
        this.u0.b();
        this.t0.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        rs8 rs8Var;
        int ceil;
        if (this.y == null && this.E == null && this.F == null && this.G == null) {
            return;
        }
        boolean z = this.M;
        ewb ewbVar = this.w;
        if (z) {
            Paint e = (!this.F0 || ewbVar == null) ? null : ewbVar.e("paintDivider");
            if (e == null) {
                e = jwb.j0;
            }
            Paint paint = e;
            if (jh6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - am.M(am.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(am.M(am.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.R) {
            rg0.s(this.S, this.T, jwb.Z0);
            jwb.Z0.draw(canvas2);
        }
        StaticLayout staticLayout = this.Q;
        if (staticLayout != null) {
            boolean z2 = jh6.a0;
            nm nmVar = this.t0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.O + am.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.O - am.M(3.0f)) - nmVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.O + this.U) - Math.ceil(this.Q.getLineWidth(0))) - am.M(3.0f)) - nmVar.s);
                rg0.t(nmVar, ceil, ((this.Q.getHeight() - nmVar.s) / 2.0f) + this.P);
                nmVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.O, this.P);
                this.Q.draw(canvas2);
                canvas2.restore();
                boolean z3 = jh6.a0;
                nm nmVar2 = this.u0;
                rg0.t(nmVar2, !z3 ? this.Q.getLineLeft(0) == 0.0f ? (this.O - am.M(3.0f)) - nmVar2.s : (int) ((((this.O + this.U) - Math.ceil(this.Q.getLineWidth(0))) - am.M(3.0f)) - nmVar2.s) : (int) (this.Q.getLineRight(0) + this.O + am.M(f)), ((this.Q.getHeight() - nmVar2.s) / 2.0f) + this.P);
                nmVar2.draw(canvas2);
                if (this.l0) {
                    m1a m1aVar = jwb.h1;
                    int M = jh6.a0 ? this.Q.getLineLeft(0) == 0.0f ? (this.O - am.M(f)) - m1aVar.getIntrinsicWidth() : (int) ((((this.O + this.U) - Math.ceil(this.Q.getLineWidth(0))) - am.M(f)) - m1aVar.getIntrinsicWidth()) : (int) (this.Q.getLineRight(0) + this.O + am.M(f));
                    float f6 = this.P;
                    int height = this.Q.getHeight();
                    m1aVar.getClass();
                    rg0.t(m1aVar, M, ((height - am.M(16.0f)) / 2.0f) + f6);
                    m1aVar.draw(canvas2);
                }
            }
            f = 6.0f;
            rg0.t(nmVar, ceil, ((this.Q.getHeight() - nmVar.s) / 2.0f) + this.P);
            nmVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.O, this.P);
            this.Q.draw(canvas2);
            canvas2.restore();
            boolean z32 = jh6.a0;
            nm nmVar22 = this.u0;
            rg0.t(nmVar22, !z32 ? this.Q.getLineLeft(0) == 0.0f ? (this.O - am.M(3.0f)) - nmVar22.s : (int) ((((this.O + this.U) - Math.ceil(this.Q.getLineWidth(0))) - am.M(3.0f)) - nmVar22.s) : (int) (this.Q.getLineRight(0) + this.O + am.M(f)), ((this.Q.getHeight() - nmVar22.s) / 2.0f) + this.P);
            nmVar22.draw(canvas2);
            if (this.l0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.x == null || this.x0 == null || this.y0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int w0 = jwb.w0(jwb.Di, ewbVar);
            this.y0.setColor(jwb.r1(0.1f, w0));
            int M2 = am.M(12.66f) + ((int) this.x0.j());
            int M3 = am.M(17.33f);
            float M4 = jh6.a0 ? am.M(12.0f) : xz6.x(12.0f, getWidth(), M2);
            int i = this.P;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.w0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-am.M(f), -am.M(f));
            canvas2.save();
            float a = this.z0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.P);
            RectF rectF2 = am.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.y0);
            this.x0.c(am.M(6.33f), f8, 1.0f, w0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.s0 != null) {
            canvas2.save();
            canvas2.translate(this.r0 + this.b0, am.M(this.N0 ? 35.0f : 33.0f) + this.c0);
            this.s0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.i0;
        int i2 = this.f0;
        if (staticLayout2 != null) {
            int M5 = this.g0 - am.M(5.5f);
            float M6 = am.M(11.0f) + M5 + this.h0;
            float M7 = am.M(23.0f) + i2;
            RectF rectF3 = this.A0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = am.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, li7.s1(this.N).p2(this.H, 0L, null) ? jwb.x0 : jwb.v0);
            canvas2.save();
            canvas2.translate(this.g0, am.M(4.0f) + i2);
            this.i0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.W != null) {
            kc1 kc1Var = this.V;
            int x0 = jwb.x0(null, jwb.U8, false);
            int x02 = jwb.x0(null, jwb.W8, false);
            kc1Var.g.setColor(x0);
            pg0 pg0Var = kc1Var.e;
            if (pg0Var != null) {
                jwb.H1(pg0Var, x02, true);
            }
            RectF rectF4 = am.P;
            rectF4.set(this.a0, i2, this.W.getWidth() + r4, am.M(f4) + i2);
            rectF4.inset(-am.M(f2), -am.M(f5));
            kc1 kc1Var2 = this.V;
            kc1Var2.i = false;
            kc1Var2.c = 0;
            kc1Var2.a(rectF4);
            kc1 kc1Var3 = this.V;
            kc1Var3.n = true;
            kc1Var3.c(canvas2, kc1Var3.g);
            pg0 pg0Var2 = kc1Var3.e;
            if (pg0Var2 != null) {
                pg0Var2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.a0, am.M(f5) + i2);
            this.W.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.e;
        ImageReceiver imageReceiver = this.n;
        if (!z4) {
            TLRPC.Chat chat = this.E;
            zeb zebVar = this.v0;
            if (chat == null || !chat.monoforum) {
                TLRPC.User user = this.y;
                if (user != null) {
                    cfb.h(user.id, canvas2, imageReceiver, zebVar);
                } else if (chat != null) {
                    if (ve2.Y(chat)) {
                        Drawable drawable = jwb.R0;
                        RectF rectF5 = zebVar.F;
                        RectF rectF6 = zebVar.F;
                        kt3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    cfb.h(-this.E.id, canvas2, imageReceiver, zebVar);
                } else {
                    imageReceiver.k0(zebVar.F);
                    imageReceiver.h(canvas2, null);
                }
            } else {
                pf8 pf8Var = this.f;
                if (pf8Var == null) {
                    pf8Var = new pf8();
                    this.f = pf8Var;
                }
                RectF rectF7 = zebVar.F;
                RectF rectF8 = zebVar.F;
                pf8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.f);
                imageReceiver.k0(rectF8);
                imageReceiver.h(canvas2, null);
                canvas2.restore();
            }
        }
        float d = this.n0.d(this.o0);
        if (d > 0.0f) {
            float s = imageReceiver.s() + am.M(14.0f);
            float r = imageReceiver.r() + am.M(f2);
            canvas2.save();
            jwb.s0.setColor(jwb.w0(jwb.d6, ewbVar));
            canvas2.drawCircle(r, s, am.M(11.33f) * d, jwb.s0);
            rs8 rs8Var2 = this.P0;
            if (rs8Var2 == null) {
                rs8Var = new rs8(jwb.Ak, jwb.Bk, -1, -1, this.w);
                this.P0 = rs8Var;
            } else {
                rs8Var = rs8Var2;
            }
            rs8Var.d((int) (r - am.M(10.0f)), 0.0f, (int) (s - am.M(10.0f)), (int) (am.M(10.0f) + r), 0.0f, (int) (am.M(10.0f) + s));
            canvas2.drawCircle(r, s, am.M(10.0f) * d, this.P0.f);
            if (this.Q0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.Q0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.Q0.setBounds((int) (r - (((r6.getIntrinsicWidth() / f3) * 0.875f) * d)), (int) (s - (((this.Q0.getIntrinsicHeight() / f3) * 0.875f) * d)), (int) (((this.Q0.getIntrinsicWidth() / f3) * 0.875f * d) + r), (int) (((this.Q0.getIntrinsicHeight() / f3) * 0.875f * d) + s));
            this.Q0.setAlpha((int) (d * 255.0f));
            this.Q0.draw(canvas2);
            canvas2.restore();
        }
        if (!this.q0 || this.M0 == null) {
            return;
        }
        float M8 = am.M(28.0f) + this.M0.c;
        float M9 = jh6.a0 ? am.M(15.0f) : (getWidth() - M8) - am.M(15.0f);
        float M10 = am.M(28.0f);
        int x03 = jwb.x0(null, jwb.Di, false);
        Paint paint2 = this.K0;
        paint2.setColor(x03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.L0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.J0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.M0.c(M9 + am.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.Q;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.k0) {
            sb.append(", ");
            sb.append(jh6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.s0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.s0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        mi2 mi2Var = this.B0;
        if (mi2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(mi2Var.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.y == null && this.E == null && this.F == null && this.G == null) {
            return;
        }
        mi2 mi2Var = this.B0;
        if (mi2Var != null) {
            int M = jh6.a0 ? (i3 - i) - am.M(42.0f) : am.M(42.0f);
            int M2 = am.M(36.0f);
            mi2Var.layout(M, M2, mi2Var.getMeasuredWidth() + M, mi2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            v();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        mi2 mi2Var = this.B0;
        if (mi2Var != null) {
            mi2Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.N0 ? am.M(56.0f) : am.M(60.0f) + (this.M ? 1 : 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r6.i == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009f, code lost:
    
        if (r6.i == false) goto L51;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kc1 kc1Var;
        if (this.q0 && this.D0 != null && this.y != null) {
            boolean contains = this.L0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            e61 e61Var = this.J0;
            if (action == 0 || motionEvent.getAction() == 2) {
                e61Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (e61Var.i) {
                        this.D0.a(this.y);
                    }
                    e61Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    e61Var.c(false);
                    return true;
                }
            }
            if (!contains) {
            }
            return true;
        }
        if (this.x != null && this.E0 != null) {
            boolean contains2 = this.w0.contains(motionEvent.getX(), motionEvent.getY());
            int action2 = motionEvent.getAction();
            e61 e61Var2 = this.z0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                e61Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (e61Var2.i) {
                        this.E0.a(this, this.x);
                    }
                    e61Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    e61Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.y == null && this.E == null) || !this.v0.a(this, motionEvent)) && ((kc1Var = this.V) == null || !kc1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.I0 = z;
    }

    public void setOnSponsoredOptionsClick(qkc qkcVar) {
        this.E0 = qkcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.q0 == z) {
            return;
        }
        ysb ysbVar = this.M0;
        if (ysbVar == null) {
            ysbVar = new ysb(jh6.M0(2131752998, null), 14.0f, am.o());
            this.M0 = ysbVar;
        }
        if (z) {
            i = am.M(30.0f) + ((int) ysbVar.c);
        } else {
            i = 0;
        }
        if (jh6.a0) {
            i2 = i;
            i = 0;
        } else {
            i2 = 0;
        }
        setPadding(i2, 0, i, 0);
        this.q0 = z;
        this.J0.c(false);
    }

    public void setRectangularAvatar(boolean z) {
        this.O0 = z;
    }

    public void setSubLabel(CharSequence charSequence) {
        this.s = charSequence;
        y(0);
    }

    @Override // bwb
    public final void updateColors() {
        int i = this.R0;
        int i2 = hxb.b;
        if (i == i2) {
            if (this.Q == null || getMeasuredWidth() <= 0) {
                return;
            }
            v();
            return;
        }
        this.R0 = i2;
        try {
            y(0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void v() {
        TLRPC.Chat M0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        TLRPC.UserStatus userStatus;
        int i;
        int M;
        this.R = false;
        this.k0 = false;
        this.l0 = false;
        TLRPC.EncryptedChat encryptedChat = this.F;
        int i2 = this.N;
        if (encryptedChat != null) {
            this.R = true;
            this.H = fi3.E(encryptedChat.id);
            if (jh6.a0) {
                this.S = (getMeasuredWidth() - am.M(am.C + 2)) - jwb.Z0.getIntrinsicWidth();
                this.O = am.M(11.0f);
            } else {
                this.S = am.M(am.C);
                this.O = jwb.Z0.getIntrinsicWidth() + am.M(r2 + 4);
            }
            this.T = am.M(22.0f);
            z(false, null, null, false);
        } else {
            TLRPC.Chat chat = this.E;
            if (chat != null) {
                this.H = -chat.id;
                this.k0 = chat.verified;
                if (chat.monoforum && (M0 = li7.s1(i2).M0(Long.valueOf(this.E.linked_monoforum_id))) != null) {
                    this.k0 = M0.verified;
                }
                if (jh6.a0) {
                    this.O = am.M(11.0f);
                } else {
                    this.O = am.M(am.C);
                }
                z(this.k0, null, this.E, false);
            } else {
                TLRPC.User user = this.y;
                if (user != null) {
                    this.H = user.id;
                    if (jh6.a0) {
                        this.O = am.M(11.0f);
                    } else {
                        this.O = am.M(am.C);
                    }
                    this.T = am.M(21.0f);
                    TLRPC.User user2 = this.y;
                    boolean z = user2 != null && this.F == null && !this.L && li7.s1(i2).r2(user2.id);
                    this.l0 = z;
                    this.k0 = !z && this.y.verified;
                    if (!z && !this.L) {
                        li7.s1(i2);
                    }
                    z(this.k0, this.y, null, false);
                    if (this.l0) {
                        jwb.h1.a();
                    }
                } else if (this.G != null) {
                    this.H = 0L;
                    if (jh6.a0) {
                        this.O = am.M(11.0f);
                    } else {
                        this.O = am.M(am.C);
                    }
                    if (this.V == null) {
                        kc1 kc1Var = new kc1(this);
                        this.V = kc1Var;
                        kc1Var.h = new ok8(this, (byte) 27);
                    }
                }
            }
        }
        if (jh6.a0) {
            this.r0 = am.M(11.0f);
        } else {
            this.r0 = am.M(am.C);
        }
        if (this.x != null) {
            if (this.x0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(jh6.M0(2131745491, null)).append((CharSequence) " i");
                wo2 wo2Var = new wo2(R.drawable.ic_ab_other, 0);
                wo2Var.I = 0.55f;
                wo2Var.J = 0.55f;
                wo2Var.H = 0.7f;
                wo2Var.r = -am.M(2.0f);
                wo2Var.s = 0.0f;
                append.setSpan(wo2Var, append.length() - 1, append.length(), 33);
                this.x0 = new ysb(append, 12.0f, null);
            }
            if (this.y0 == null) {
                this.y0 = new Paint(1);
            }
        }
        CharSequence charSequence2 = this.h;
        CharSequence charSequence3 = charSequence2;
        if (charSequence2 == null) {
            charSequence3 = null;
        }
        TLRPC.Chat chat2 = this.E;
        ewb ewbVar = this.w;
        CharSequence charSequence4 = charSequence3;
        if (chat2 != null) {
            charSequence4 = charSequence3;
            if (chat2.monoforum) {
                TLRPC.Chat M02 = li7.s1(i2).M0(Long.valueOf(this.E.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (M02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(am.V(M02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131748074, null));
                    spannableStringBuilder.setSpan(new xi4(jh6.M0(2131748074, null), jwb.y6, ewbVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = am.F2(am.D2(this.E.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = am.F2(am.D2(chat2.title));
            }
        } else if (charSequence3 == null) {
            TLRPC.User user3 = this.y;
            charSequence4 = charSequence3;
            if (user3 != null) {
                charSequence4 = am.F2(am.D2(rjc.r(user3)));
            }
        }
        CharSequence M2 = am.M2(charSequence4);
        if (TextUtils.isEmpty(M2)) {
            TLRPC.User user4 = this.y;
            M2 = (user4 == null || TextUtils.isEmpty(user4.phone)) ? jh6.M0(2131749058, null) : gwb.k(new StringBuilder("+"), this.y.phone, qe8.g());
        }
        if (this.F0) {
            if (this.G0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.G0 = textPaint2;
                textPaint2.setTypeface(am.o());
            }
            this.G0.setTextSize(am.M(this.N0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.F;
            TextPaint textPaint3 = this.G0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(jwb.w0(jwb.Z8, ewbVar));
            } else {
                textPaint3.setColor(jwb.w0(jwb.X8, ewbVar));
            }
            textPaint = this.G0;
        } else {
            textPaint = this.F != null ? jwb.D0 : jwb.C0;
        }
        TextPaint textPaint4 = textPaint;
        if (jh6.a0) {
            measuredWidth = (getMeasuredWidth() - this.O) - am.M(am.C);
            this.U = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.O) - am.M(14.0f);
            this.U = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.R) {
            i3 -= jwb.Z0.getIntrinsicWidth() + am.M(6.0f);
            this.U = i3;
        }
        if (this.x != null) {
            int M3 = am.M(20.66f) + ((int) this.x0.c);
            i3 = this.U - M3;
            this.U = i3;
            if (jh6.a0) {
                this.O += M3;
            }
        }
        if (this.G != null) {
            int measureText = (int) (jwb.K0.measureText(jh6.M0(2131748904, null)) + 1.0f);
            this.W = new StaticLayout(jh6.M0(2131748904, null), jwb.K0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (jh6.a0) {
                this.a0 = am.M(16.0f) + am.M(19.0f);
                this.O += measureText;
                this.r0 += measureText;
            } else {
                this.a0 = ((getMeasuredWidth() - measureText) - am.M(19.0f)) - am.M(16.0f);
            }
            i3 = zr8.D(32.0f, measureText, this.U);
            this.U = i3;
        }
        this.U = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.d0) {
            int V0 = li7.s1(i2).V0((TLRPC.Dialog) li7.s1(i2).T.f(this.H));
            if (V0 != 0) {
                this.e0 = V0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(V0);
                this.h0 = Math.max(am.M(12.0f), (int) Math.ceil(jwb.K0.measureText(valueOf)));
                this.i0 = new StaticLayout(valueOf, jwb.K0, this.h0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M4 = am.M(18.0f) + this.h0;
                this.U -= M4;
                paddingRight -= M4;
                if (jh6.a0) {
                    this.g0 = am.M(19.0f);
                    this.O += M4;
                    this.r0 += M4;
                } else {
                    this.g0 = (getMeasuredWidth() - this.h0) - am.M(19.0f);
                }
            } else {
                this.e0 = 0;
                this.i0 = null;
            }
        } else {
            this.e0 = 0;
            this.i0 = null;
        }
        int i4 = paddingRight;
        nm nmVar = this.t0;
        boolean d = nmVar.d();
        int i5 = nmVar.s;
        if (!d) {
            if (jh6.a0) {
                this.U -= i5;
            } else {
                this.O += i5;
            }
        }
        nm nmVar2 = this.u0;
        if (!nmVar2.d() && !jh6.a0) {
            this.U -= nmVar2.s;
        }
        if (this.l0) {
            int intrinsicWidth = jwb.h1.getIntrinsicWidth() + am.M(6.0f);
            this.U -= intrinsicWidth;
            if (jh6.a0) {
                this.O += intrinsicWidth;
            }
        }
        int i6 = this.U;
        if (i6 < 0) {
            this.U = 0;
            i6 = 0;
        }
        float M5 = i6 - am.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(M2, textPaint4, M5, truncateAt);
        if (ellipsize != null) {
            ellipsize = ay3.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.U;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.Q = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = jwb.P0;
        TLRPC.Chat chat3 = this.E;
        if (chat3 == null || this.s != null) {
            charSequence = this.s;
            if (charSequence == null) {
                TLRPC.User user5 = this.y;
                if (user5 == null) {
                    charSequence = null;
                } else if (li7.K2(user5)) {
                    charSequence = jh6.M0(2131743897, null);
                } else {
                    TLRPC.User user6 = this.y;
                    if (user6.bot) {
                        int i8 = user6.bot_active_users;
                        charSequence = i8 != 0 ? jh6.H(' ', "BotUsersShort", i8) : jh6.M0(2131753143, null);
                    } else {
                        long j = user6.id;
                        if (j == 489000) {
                            charSequence = jh6.M0(2131743190, null);
                        } else if (rjc.C(j)) {
                            charSequence = jh6.M0(2131745211, null);
                        } else {
                            boolean[] zArr = this.j0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.j0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = jh6.d0(i2, this.y, zArr, null);
                            if (this.j0[0]) {
                                textPaint5 = jwb.O0;
                            }
                            TLRPC.User user7 = this.y;
                            if (user7 != null && (user7.id == djc.h(i2).e() || ((userStatus = this.y.status) != null && userStatus.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = jwb.O0;
                                charSequence = jh6.M0(2131747484, null);
                            }
                        }
                    }
                }
            }
            if (this.L || rjc.B(this.y)) {
                this.P = am.M(20.0f);
                charSequence = null;
            }
        } else {
            if (ve2.Y(chat3)) {
                charSequence = jh6.M0(2131751949, null).toLowerCase();
            } else {
                boolean V = ve2.V(this.E);
                TLRPC.Chat chat4 = this.E;
                if (V) {
                    int i9 = chat4.participants_count;
                    charSequence = i9 != 0 ? jh6.H(',', "Subscribers", i9) : !ve2.t0(chat4) ? jh6.M0(2131752293, null).toLowerCase() : jh6.M0(2131752282, null).toLowerCase();
                } else {
                    int i10 = chat4.participants_count;
                    charSequence = i10 != 0 ? jh6.H(',', "Members", i10) : chat4.has_geo ? jh6.M0(2131748369, null) : ve2.p0(chat4) ? jh6.M0(2131748075, null) : !ve2.t0(this.E) ? jh6.M0(2131748368, null).toLowerCase() : jh6.M0(2131748365, null).toLowerCase();
                }
            }
            this.P = am.M(19.0f);
        }
        if (this.F0) {
            TextPaint textPaint6 = this.H0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.H0 = textPaint6;
            }
            textPaint6.setTextSize(am.M(this.N0 ? 13.0f : 15.0f));
            if (textPaint5 == jwb.P0) {
                this.H0.setColor(jwb.w0(jwb.A6, ewbVar));
            } else if (textPaint5 == jwb.O0) {
                this.H0.setColor(jwb.w0(jwb.p6, ewbVar));
            }
            textPaint5 = this.H0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.P = am.M(20.0f);
            this.s0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - am.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.s0 = staticLayout;
            this.P = am.M(9.0f);
            this.T -= am.M(10.0f);
        }
        if (jh6.a0) {
            M = (getMeasuredWidth() - am.M(57.0f)) - getPaddingRight();
        } else {
            M = am.M(this.N0 ? 14.0f : this.O0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.v0.F.set(M, am.M(this.N0 ? 6.0f : 7.0f), am.M(this.N0 ? 44.0f : this.O0 ? 42.0f : 46.0f) + M, am.M(this.N0 ? 44.0f : 46.0f) + am.M(this.N0 ? 6.0f : 7.0f));
        boolean z2 = jh6.a0;
        StaticLayout staticLayout2 = this.Q;
        if (z2) {
            if (staticLayout2.getLineCount() > 0 && this.Q.getLineLeft(0) == 0.0f) {
                double ceil = Math.ceil(this.Q.getLineWidth(0));
                double d2 = this.U;
                if (ceil < d2) {
                    this.O = (int) ((d2 - ceil) + this.O);
                }
            }
            StaticLayout staticLayout3 = this.s0;
            if (staticLayout3 != null && staticLayout3.getLineCount() > 0 && this.s0.getLineLeft(0) == 0.0f) {
                double ceil2 = Math.ceil(this.s0.getLineWidth(0));
                double d3 = i;
                if (ceil2 < d3) {
                    this.r0 = (int) ((d3 - ceil2) + this.r0);
                }
            }
        } else {
            if (staticLayout2.getLineCount() > 0 && this.Q.getLineRight(0) == this.U) {
                double ceil3 = Math.ceil(this.Q.getLineWidth(0));
                double d4 = this.U;
                if (ceil3 < d4) {
                    this.O = (int) (this.O - (d4 - ceil3));
                }
            }
            StaticLayout staticLayout4 = this.s0;
            if (staticLayout4 != null && staticLayout4.getLineCount() > 0 && this.s0.getLineRight(0) == i) {
                double ceil4 = Math.ceil(this.s0.getLineWidth(0));
                double d5 = i;
                if (ceil4 < d5) {
                    this.r0 = (int) (this.r0 - (d5 - ceil4));
                }
            }
        }
        this.O = getPaddingLeft() + this.O;
        this.r0 = getPaddingLeft() + this.r0;
        this.S = getPaddingLeft() + this.S;
        if (this.N0) {
            this.O = am.M(1.0f) + this.O;
            this.P = am.M(1.0f) + this.P;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.u0 == drawable || this.t0 == drawable || super.verifyDrawable(drawable);
    }

    public final void w(boolean z, boolean z2) {
        mi2 mi2Var = this.B0;
        if (mi2Var == null) {
            return;
        }
        mi2Var.a(z, z2);
    }

    public final void x(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.h = charSequence;
        boolean z3 = obj instanceof TLRPC.User;
        int i = this.N;
        TL_account.RequirementToContact requirementToContact = null;
        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
        requirementToContact = null;
        if (z3) {
            this.y = (TLRPC.User) obj;
            this.E = null;
            this.G = null;
            TL_account.RequirementToContact P2 = this.m0 ? li7.s1(i).P2(this.y.id) : null;
            this.o0 = P2 instanceof TL_account.requirementToContactPremium;
            this.p0 = fi3.j(P2);
            setOpenBotButton(this.C0 && this.y.bot_has_main_app);
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            this.E = chat;
            this.y = null;
            this.G = null;
            if (chat.send_paid_messages_stars != 0) {
                requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
            }
            this.o0 = false;
            this.p0 = fi3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof mx2) {
            mx2 mx2Var = (mx2) obj;
            this.G = mx2Var;
            this.E = null;
            this.y = null;
            if (this.m0 && mx2Var.m != null) {
                requirementToContact = li7.s1(i).P2(this.G.m.id);
            }
            this.o0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.p0 = fi3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.F = encryptedChat;
        this.s = charSequence2;
        this.d0 = z;
        this.L = z2;
        y(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(int i) {
        Drawable drawable;
        TLRPC.FileLocation fileLocation;
        int M;
        TLRPC.Dialog dialog;
        String j;
        boolean z;
        TLRPC.User user;
        TLRPC.FileLocation fileLocation2;
        Drawable drawable2;
        TLRPC.User user2 = this.y;
        ImageReceiver imageReceiver = this.n;
        int i2 = this.N;
        zc0 zc0Var = this.r;
        TLRPC.FileLocation fileLocation3 = null;
        if (user2 != null) {
            zc0Var.q(user2);
            if (rjc.B(this.y)) {
                zc0Var.f(12);
                imageReceiver.d0(null, null, zc0Var, null, null, 0);
            } else if (this.L) {
                zc0Var.f(1);
                imageReceiver.d0(null, null, zc0Var, null, null, 0);
            } else {
                TLRPC.User user3 = this.y;
                TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                if (userProfilePhoto != null) {
                    fileLocation3 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        fileLocation = fileLocation3;
                        imageReceiver.a0(vs5.m(i2, 1, user3), "50_50", vs5.m(djc.t0, 2, this.y), "50_50", drawable2, this.y, 0);
                        fileLocation3 = fileLocation;
                    }
                }
                drawable2 = zc0Var;
                fileLocation = fileLocation3;
                imageReceiver.a0(vs5.m(i2, 1, user3), "50_50", vs5.m(djc.t0, 2, this.y), "50_50", drawable2, this.y, 0);
                fileLocation3 = fileLocation;
            }
        } else {
            TLRPC.Chat chat = this.E;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    fileLocation3 = chatPhoto.photo_small;
                    Drawable drawable4 = chatPhoto.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        fileLocation = fileLocation3;
                        if (chat.monoforum) {
                            zc0Var.p(chat);
                            imageReceiver.a0(vs5.m(i2, 1, this.E), "50_50", vs5.m(djc.t0, 2, this.E), "50_50", drawable, this.E, 0);
                        } else {
                            zr4.p(i2, chat, zc0Var, imageReceiver);
                        }
                        fileLocation3 = fileLocation;
                    }
                }
                drawable = zc0Var;
                fileLocation = fileLocation3;
                if (chat.monoforum) {
                }
                fileLocation3 = fileLocation;
            } else {
                mx2 mx2Var = this.G;
                if (mx2Var != null) {
                    zc0Var.j(0L, mx2Var.i, mx2Var.j, null);
                    imageReceiver.d0(null, null, zc0Var, null, null, 0);
                } else {
                    zc0Var.j(0L, null, null, null);
                    imageReceiver.d0(null, null, zc0Var, null, null, 0);
                }
            }
        }
        if (ve2.Y(this.E)) {
            int M2 = am.M(46.0f);
            Rect rect = kt3.a;
            M = (M2 * 20) / 72;
        } else {
            TLRPC.Chat chat2 = this.E;
            if (chat2 == null || !chat2.monoforum) {
                M = am.M(this.O0 ? 10.0f : (chat2 == null || !chat2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.q0(M);
        if (i != 0) {
            int i3 = li7.w5;
            boolean z2 = !(((i & 2) == 0 || this.y == null) && ((i & 8) == 0 || this.E == null)) && ((fileLocation2 = this.K) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation2.volume_id == fileLocation3.volume_id && fileLocation2.local_id == fileLocation3.local_id));
            if (!z2 && (i & 4) != 0 && (user = this.y) != null) {
                TLRPC.UserStatus userStatus = user.status;
                if ((userStatus != null ? userStatus.expires : 0) != this.J) {
                    z2 = true;
                }
            }
            if (!z2 && (524288 & i) != 0) {
                TLRPC.User user4 = this.y;
                if (user4 == null) {
                    TLRPC.Chat chat3 = this.E;
                    if (chat3 != null) {
                        z = chat3.verified;
                    }
                } else {
                    z = user4.verified;
                }
                z(z, user4, this.E, true);
            }
            if ((!z2 && (i & 1) != 0 && this.y != null) || ((i & 16) != 0 && this.E != null)) {
                if (this.y != null) {
                    j = this.y.first_name + this.y.last_name;
                } else {
                    TLRPC.Chat chat4 = this.E;
                    j = chat4.monoforum ? zr4.j(i2, chat4, false) : chat4.title;
                }
                if (!j.equals(this.I)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.d0 || (i & 256) == 0 || (dialog = (TLRPC.Dialog) li7.s1(i2).T.f(this.H)) == null || li7.s1(i2).V0(dialog) == this.e0) ? z2 : true)) {
                return;
            }
        }
        TLRPC.User user5 = this.y;
        if (user5 != null) {
            TLRPC.UserStatus userStatus2 = user5.status;
            if (userStatus2 != null) {
                this.J = userStatus2.expires;
            } else {
                this.J = 0;
            }
            this.I = this.y.first_name + this.y.last_name;
        } else {
            TLRPC.Chat chat5 = this.E;
            if (chat5 != null) {
                this.I = chat5.monoforum ? zr4.j(i2, chat5, false) : chat5.title;
            }
        }
        this.K = fileLocation3;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            v();
        }
        postInvalidate();
    }

    public final void z(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        boolean z3 = jh6.a0;
        nm nmVar = this.u0;
        nmVar.a = z3;
        int i = this.N;
        ewb ewbVar = this.w;
        if (user == null || this.F != null || this.L || !li7.s1(i).r2(user.id)) {
            if (this.I0) {
                if (z) {
                    nmVar.g(new zo2(jwb.e1, jwb.i1, 0, 0), z2);
                    nmVar.k(null);
                } else if (user != null && !this.L && fi3.f(user.emoji_status) != 0) {
                    nmVar.j(fi3.f(user.emoji_status), z2);
                    nmVar.k(Integer.valueOf(jwb.w0(jwb.z9, ewbVar)));
                }
            }
            if (!this.I0 || chat == null || this.L || fi3.f(chat.emoji_status) == 0) {
                if (this.I0 && user != null && !this.L) {
                    li7.s1(i);
                    if (li7.F2(user)) {
                        nmVar.g(ss8.d().e, z2);
                        nmVar.k(Integer.valueOf(jwb.w0(jwb.z9, ewbVar)));
                    }
                }
                nmVar.g(null, z2);
                nmVar.k(Integer.valueOf(jwb.w0(jwb.z9, ewbVar)));
            } else {
                nmVar.j(fi3.f(chat.emoji_status), z2);
                nmVar.k(Integer.valueOf(jwb.w0(jwb.z9, ewbVar)));
            }
        } else {
            nmVar.g(null, z2);
            nmVar.k(Integer.valueOf(jwb.w0(jwb.z9, ewbVar)));
        }
        long c = user != null ? fi3.c(user) : chat != null ? fi3.c(chat) : 0L;
        nm nmVar2 = this.t0;
        if (c == 0 || this.L) {
            nmVar2.g(null, z2);
        } else {
            nmVar2.j(c, z2);
        }
        nmVar2.k(Integer.valueOf(jwb.w0(jwb.z9, ewbVar)));
    }
}
