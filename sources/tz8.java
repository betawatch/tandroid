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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tz8 extends tf0 implements jr7, vsb {
    public final h51 A0;
    public final RectF B0;
    public final qh2 C0;
    public boolean D0;
    public TLRPC.User E;
    public shc E0;
    public TLRPC.Chat F;
    public lhc F0;
    public TLRPC.EncryptedChat G;
    public boolean G0;
    public mw2 H;
    public TextPaint H0;
    public long I;
    public TextPaint I0;
    public String J;
    public boolean J0;
    public int K;
    public final h51 K0;
    public TLRPC.FileLocation L;
    public final Paint L0;
    public boolean M;
    public final RectF M0;
    public boolean N;
    public spb N0;
    public final int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public qp8 Q0;
    public StaticLayout R;
    public Drawable R0;
    public boolean S;
    public int S0;
    public int T;
    public int U;
    public int V;
    public nb1 W;
    public StaticLayout a0;
    public int b0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f;
    public int f0;
    public final int g0;
    public nc8 h;
    public int h0;
    public int i0;
    public StaticLayout j0;
    public boolean[] k0;
    public boolean l0;
    public boolean m0;
    public CharSequence n;
    public boolean n0;
    public final lm o0;
    public boolean p0;
    public long q0;
    public final ImageReceiver r;
    public boolean r0;
    public final bc0 s;
    public int s0;
    public StaticLayout t0;
    public final tl u0;
    public final tl v0;
    public CharSequence w;
    public final qbb w0;
    public final ysb x;
    public final RectF x0;
    public TLRPC.TL_sponsoredPeer y;
    public spb y0;
    public Paint z0;

    public tz8(Context context, ysb ysbVar) {
        super(context);
        this.O = bgc.t0;
        this.g0 = gl.M(19.0f);
        this.o0 = new lm(this, 0L, 350L, q53.h);
        this.w0 = new qbb(null, false);
        this.x0 = new RectF();
        this.A0 = new h51(this);
        this.B0 = new RectF();
        this.J0 = true;
        this.K0 = new h51(this);
        this.L0 = new Paint(1);
        this.M0 = new RectF();
        this.S0 = aub.b;
        this.x = ysbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(gl.M(23.0f));
        this.s = new bc0((ysb) null);
        qh2 qh2Var = new qh2(21, ysbVar, context);
        this.C0 = qh2Var;
        qh2Var.b(-1, ctb.d6, ctb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var);
        tl tlVar = new tl(gl.M(20.0f), this);
        this.u0 = tlVar;
        tlVar.setCallback(this);
        tl tlVar2 = new tl(gl.M(20.0f), this);
        this.v0 = tlVar2;
        tlVar2.setCallback(this);
    }

    public final void A(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        boolean z3 = ve6.a0;
        tl tlVar = this.v0;
        tlVar.a = z3;
        int i = this.O;
        ysb ysbVar = this.x;
        if (user == null || this.G != null || this.M || !fg7.s1(i).r2(user.id)) {
            if (this.J0) {
                if (z) {
                    tlVar.g(new co2(ctb.e1, ctb.i1, 0, 0), z2);
                    tlVar.k(null);
                } else if (user != null && !this.M && bh3.f(user.emoji_status) != 0) {
                    tlVar.j(bh3.f(user.emoji_status), z2);
                    tlVar.k(Integer.valueOf(ctb.v0(ctb.z9, ysbVar)));
                }
            }
            if (!this.J0 || chat == null || this.M || bh3.f(chat.emoji_status) == 0) {
                if (this.J0 && user != null && !this.M) {
                    fg7.s1(i);
                    if (fg7.F2(user)) {
                        tlVar.g(rp8.d().e, z2);
                        tlVar.k(Integer.valueOf(ctb.v0(ctb.z9, ysbVar)));
                    }
                }
                tlVar.g(null, z2);
                tlVar.k(Integer.valueOf(ctb.v0(ctb.z9, ysbVar)));
            } else {
                tlVar.j(bh3.f(chat.emoji_status), z2);
                tlVar.k(Integer.valueOf(ctb.v0(ctb.z9, ysbVar)));
            }
        } else {
            tlVar.g(null, z2);
            tlVar.k(Integer.valueOf(ctb.v0(ctb.z9, ysbVar)));
        }
        long c = user != null ? bh3.c(user) : chat != null ? bh3.c(chat) : 0L;
        tl tlVar2 = this.u0;
        if (c == 0 || this.M) {
            tlVar2.g(null, z2);
        } else {
            tlVar2.j(c, z2);
        }
        tlVar2.k(Integer.valueOf(ctb.v0(ctb.z9, ysbVar)));
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.z9));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.Z8));
        hashSet.add(Integer.valueOf(ctb.X8));
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.p6));
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.l4) {
            invalidate();
            return;
        }
        if (i == nr7.j3) {
            TLRPC.User user = this.E;
            TL_account.RequirementToContact requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            int i3 = this.O;
            if (user == null) {
                TLRPC.Chat chat = this.F;
                if (chat == null) {
                    mw2 mw2Var = this.H;
                    if (mw2Var == null) {
                        return;
                    }
                    if (this.n0 && mw2Var.m != null) {
                        requirementToContact = fg7.s1(i3).P2(this.H.m.id);
                    }
                } else if (chat.send_paid_messages_stars != 0) {
                    TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                    requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
                    requirementToContact = requirementtocontactpaidmessages;
                }
            } else if (this.n0) {
                requirementToContact = fg7.s1(i3).P2(this.E.id);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.p0 == z && this.q0 == bh3.j(requirementToContact)) {
                return;
            }
            this.p0 = z;
            this.q0 = bh3.j(requirementToContact);
            invalidate();
        }
    }

    public TLRPC.Chat getChat() {
        return this.F;
    }

    public long getDialogId() {
        return this.I;
    }

    public TLRPC.User getUser() {
        return this.E;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.I();
        nr7.e().b(this, nr7.l4);
        if (this.n0) {
            nr7.e().b(this, nr7.j3);
        }
        this.v0.a();
        this.u0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        nr7.e().n(this, nr7.l4);
        if (this.n0) {
            nr7.e().n(this, nr7.j3);
        }
        this.v0.b();
        this.u0.b();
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
        qp8 qp8Var;
        int ceil;
        if (this.E == null && this.F == null && this.G == null && this.H == null) {
            return;
        }
        boolean z = this.N;
        ysb ysbVar = this.x;
        if (z) {
            Paint e = (!this.G0 || ysbVar == null) ? null : ysbVar.e("paintDivider");
            if (e == null) {
                e = ctb.j0;
            }
            Paint paint = e;
            if (ve6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - gl.M(gl.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(gl.M(gl.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.S) {
            tf0.s(this.T, this.U, ctb.Z0);
            ctb.Z0.draw(canvas2);
        }
        StaticLayout staticLayout = this.R;
        if (staticLayout != null) {
            boolean z2 = ve6.a0;
            tl tlVar = this.u0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.P + gl.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.P - gl.M(3.0f)) - tlVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - gl.M(3.0f)) - tlVar.s);
                tf0.t(tlVar, ceil, ((this.R.getHeight() - tlVar.s) / 2.0f) + this.Q);
                tlVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.P, this.Q);
                this.R.draw(canvas2);
                canvas2.restore();
                boolean z3 = ve6.a0;
                tl tlVar2 = this.v0;
                tf0.t(tlVar2, !z3 ? this.R.getLineLeft(0) == 0.0f ? (this.P - gl.M(3.0f)) - tlVar2.s : (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - gl.M(3.0f)) - tlVar2.s) : (int) (this.R.getLineRight(0) + this.P + gl.M(f)), ((this.R.getHeight() - tlVar2.s) / 2.0f) + this.Q);
                tlVar2.draw(canvas2);
                if (this.m0) {
                    ry9 ry9Var = ctb.h1;
                    int M = ve6.a0 ? this.R.getLineLeft(0) == 0.0f ? (this.P - gl.M(f)) - ry9Var.getIntrinsicWidth() : (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - gl.M(f)) - ry9Var.getIntrinsicWidth()) : (int) (this.R.getLineRight(0) + this.P + gl.M(f));
                    float f6 = this.Q;
                    int height = this.R.getHeight();
                    ry9Var.getClass();
                    tf0.t(ry9Var, M, ((height - gl.M(16.0f)) / 2.0f) + f6);
                    ry9Var.draw(canvas2);
                }
            }
            f = 6.0f;
            tf0.t(tlVar, ceil, ((this.R.getHeight() - tlVar.s) / 2.0f) + this.Q);
            tlVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.P, this.Q);
            this.R.draw(canvas2);
            canvas2.restore();
            boolean z32 = ve6.a0;
            tl tlVar22 = this.v0;
            tf0.t(tlVar22, !z32 ? this.R.getLineLeft(0) == 0.0f ? (this.P - gl.M(3.0f)) - tlVar22.s : (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - gl.M(3.0f)) - tlVar22.s) : (int) (this.R.getLineRight(0) + this.P + gl.M(f)), ((this.R.getHeight() - tlVar22.s) / 2.0f) + this.Q);
            tlVar22.draw(canvas2);
            if (this.m0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.y == null || this.y0 == null || this.z0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int v0 = ctb.v0(ctb.Fi, ysbVar);
            this.z0.setColor(ctb.p1(0.1f, v0));
            int M2 = gl.M(12.66f) + ((int) this.y0.j());
            int M3 = gl.M(17.33f);
            float M4 = ve6.a0 ? gl.M(12.0f) : sw6.y(12.0f, getWidth(), M2);
            int i = this.Q;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.x0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-gl.M(f), -gl.M(f));
            canvas2.save();
            float a = this.A0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.Q);
            RectF rectF2 = gl.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.z0);
            this.y0.c(gl.M(6.33f), f8, 1.0f, v0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.t0 != null) {
            canvas2.save();
            canvas2.translate(this.s0 + this.c0, gl.M(this.O0 ? 35.0f : 33.0f) + this.d0);
            this.t0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.j0;
        int i2 = this.g0;
        if (staticLayout2 != null) {
            int M5 = this.h0 - gl.M(5.5f);
            float M6 = gl.M(11.0f) + M5 + this.i0;
            float M7 = gl.M(23.0f) + i2;
            RectF rectF3 = this.B0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = gl.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, fg7.s1(this.O).p2(this.I, 0L, null) ? ctb.x0 : ctb.v0);
            canvas2.save();
            canvas2.translate(this.h0, gl.M(4.0f) + i2);
            this.j0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.a0 != null) {
            nb1 nb1Var = this.W;
            int w0 = ctb.w0(null, ctb.U8, false);
            int w02 = ctb.w0(null, ctb.W8, false);
            nb1Var.g.setColor(w0);
            rf0 rf0Var = nb1Var.e;
            if (rf0Var != null) {
                ctb.F1(rf0Var, w02, true);
            }
            RectF rectF4 = gl.P;
            rectF4.set(this.b0, i2, this.a0.getWidth() + r4, gl.M(f4) + i2);
            rectF4.inset(-gl.M(f2), -gl.M(f5));
            nb1 nb1Var2 = this.W;
            nb1Var2.i = false;
            nb1Var2.c = 0;
            nb1Var2.a(rectF4);
            nb1 nb1Var3 = this.W;
            nb1Var3.n = true;
            nb1Var3.c(canvas2, nb1Var3.g);
            rf0 rf0Var2 = nb1Var3.e;
            if (rf0Var2 != null) {
                rf0Var2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.b0, gl.M(f5) + i2);
            this.a0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.f;
        ImageReceiver imageReceiver = this.r;
        if (!z4) {
            TLRPC.Chat chat = this.F;
            qbb qbbVar = this.w0;
            if (chat == null || !chat.monoforum) {
                TLRPC.User user = this.E;
                if (user != null) {
                    tbb.h(user.id, canvas2, imageReceiver, qbbVar);
                } else if (chat != null) {
                    if (ae2.Y(chat)) {
                        Drawable drawable = ctb.R0;
                        RectF rectF5 = qbbVar.F;
                        RectF rectF6 = qbbVar.F;
                        js3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    tbb.h(-this.F.id, canvas2, imageReceiver, qbbVar);
                } else {
                    imageReceiver.k0(qbbVar.F);
                    imageReceiver.h(canvas2, null);
                }
            } else {
                nc8 nc8Var = this.h;
                if (nc8Var == null) {
                    nc8Var = new nc8();
                    this.h = nc8Var;
                }
                RectF rectF7 = qbbVar.F;
                RectF rectF8 = qbbVar.F;
                nc8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.h);
                imageReceiver.k0(rectF8);
                imageReceiver.h(canvas2, null);
                canvas2.restore();
            }
        }
        float d = this.o0.d(this.p0);
        if (d > 0.0f) {
            float s = imageReceiver.s() + gl.M(14.0f);
            float r = imageReceiver.r() + gl.M(f2);
            canvas2.save();
            ctb.s0.setColor(ctb.v0(ctb.d6, ysbVar));
            canvas2.drawCircle(r, s, gl.M(11.33f) * d, ctb.s0);
            qp8 qp8Var2 = this.Q0;
            if (qp8Var2 == null) {
                qp8Var = new qp8(ctb.Ck, ctb.Dk, -1, -1, this.x);
                this.Q0 = qp8Var;
            } else {
                qp8Var = qp8Var2;
            }
            qp8Var.d((int) (r - gl.M(10.0f)), 0.0f, (int) (s - gl.M(10.0f)), (int) (gl.M(10.0f) + r), 0.0f, (int) (gl.M(10.0f) + s));
            canvas2.drawCircle(r, s, gl.M(10.0f) * d, this.Q0.f);
            if (this.R0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.R0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.R0.setBounds((int) (r - (((r6.getIntrinsicWidth() / f3) * 0.875f) * d)), (int) (s - (((this.R0.getIntrinsicHeight() / f3) * 0.875f) * d)), (int) (((this.R0.getIntrinsicWidth() / f3) * 0.875f * d) + r), (int) (((this.R0.getIntrinsicHeight() / f3) * 0.875f * d) + s));
            this.R0.setAlpha((int) (d * 255.0f));
            this.R0.draw(canvas2);
            canvas2.restore();
        }
        if (!this.r0 || this.N0 == null) {
            return;
        }
        float M8 = gl.M(28.0f) + this.N0.c;
        float M9 = ve6.a0 ? gl.M(15.0f) : (getWidth() - M8) - gl.M(15.0f);
        float M10 = gl.M(28.0f);
        int w03 = ctb.w0(null, ctb.Fi, false);
        Paint paint2 = this.L0;
        paint2.setColor(w03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.M0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.K0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.N0.c(M9 + gl.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.R;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.l0) {
            sb.append(", ");
            sb.append(ve6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.t0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.t0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        qh2 qh2Var = this.C0;
        if (qh2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(qh2Var.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.E == null && this.F == null && this.G == null && this.H == null) {
            return;
        }
        qh2 qh2Var = this.C0;
        if (qh2Var != null) {
            int M = ve6.a0 ? (i3 - i) - gl.M(42.0f) : gl.M(42.0f);
            int M2 = gl.M(36.0f);
            qh2Var.layout(M, M2, qh2Var.getMeasuredWidth() + M, qh2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            w();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        qh2 qh2Var = this.C0;
        if (qh2Var != null) {
            qh2Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.O0 ? gl.M(56.0f) : gl.M(60.0f) + (this.N ? 1 : 0));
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
        nb1 nb1Var;
        if (this.r0 && this.E0 != null && this.E != null) {
            boolean contains = this.M0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            h51 h51Var = this.K0;
            if (action == 0 || motionEvent.getAction() == 2) {
                h51Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (h51Var.i) {
                        this.E0.a(this.E);
                    }
                    h51Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    h51Var.c(false);
                    return true;
                }
            }
            if (!contains) {
            }
            return true;
        }
        if (this.y != null && this.F0 != null) {
            boolean contains2 = this.x0.contains(motionEvent.getX(), motionEvent.getY());
            int action2 = motionEvent.getAction();
            h51 h51Var2 = this.A0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                h51Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (h51Var2.i) {
                        this.F0.a(this, this.y);
                    }
                    h51Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    h51Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.E == null && this.F == null) || !this.w0.a(this, motionEvent)) && ((nb1Var = this.W) == null || !nb1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.y = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.J0 = z;
    }

    public void setOnSponsoredOptionsClick(lhc lhcVar) {
        this.F0 = lhcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.r0 == z) {
            return;
        }
        spb spbVar = this.N0;
        if (spbVar == null) {
            spbVar = new spb(ve6.M0(2131752996, null), 14.0f, gl.o());
            this.N0 = spbVar;
        }
        if (z) {
            i = gl.M(30.0f) + ((int) spbVar.c);
        } else {
            i = 0;
        }
        if (ve6.a0) {
            i2 = i;
            i = 0;
        } else {
            i2 = 0;
        }
        setPadding(i2, 0, i, 0);
        this.r0 = z;
        this.K0.c(false);
    }

    public void setRectangularAvatar(boolean z) {
        this.P0 = z;
    }

    public void setSubLabel(CharSequence charSequence) {
        this.w = charSequence;
        z(0);
    }

    @Override // vsb
    public final void updateColors() {
        int i = this.S0;
        int i2 = aub.b;
        if (i == i2) {
            if (this.R == null || getMeasuredWidth() <= 0) {
                return;
            }
            w();
            return;
        }
        this.S0 = i2;
        try {
            z(0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.v0 == drawable || this.u0 == drawable || super.verifyDrawable(drawable);
    }

    public final void w() {
        TLRPC.Chat M0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        TLRPC.UserStatus userStatus;
        int i;
        int M;
        this.S = false;
        this.l0 = false;
        this.m0 = false;
        TLRPC.EncryptedChat encryptedChat = this.G;
        int i2 = this.O;
        if (encryptedChat != null) {
            this.S = true;
            this.I = bh3.E(encryptedChat.id);
            if (ve6.a0) {
                this.T = (getMeasuredWidth() - gl.M(gl.C + 2)) - ctb.Z0.getIntrinsicWidth();
                this.P = gl.M(11.0f);
            } else {
                this.T = gl.M(gl.C);
                this.P = ctb.Z0.getIntrinsicWidth() + gl.M(r2 + 4);
            }
            this.U = gl.M(22.0f);
            A(false, null, null, false);
        } else {
            TLRPC.Chat chat = this.F;
            if (chat != null) {
                this.I = -chat.id;
                this.l0 = chat.verified;
                if (chat.monoforum && (M0 = fg7.s1(i2).M0(Long.valueOf(this.F.linked_monoforum_id))) != null) {
                    this.l0 = M0.verified;
                }
                if (ve6.a0) {
                    this.P = gl.M(11.0f);
                } else {
                    this.P = gl.M(gl.C);
                }
                A(this.l0, null, this.F, false);
            } else {
                TLRPC.User user = this.E;
                if (user != null) {
                    this.I = user.id;
                    if (ve6.a0) {
                        this.P = gl.M(11.0f);
                    } else {
                        this.P = gl.M(gl.C);
                    }
                    this.U = gl.M(21.0f);
                    TLRPC.User user2 = this.E;
                    boolean z = user2 != null && this.G == null && !this.M && fg7.s1(i2).r2(user2.id);
                    this.m0 = z;
                    this.l0 = !z && this.E.verified;
                    if (!z && !this.M) {
                        fg7.s1(i2);
                    }
                    A(this.l0, this.E, null, false);
                    if (this.m0) {
                        ctb.h1.a();
                    }
                } else if (this.H != null) {
                    this.I = 0L;
                    if (ve6.a0) {
                        this.P = gl.M(11.0f);
                    } else {
                        this.P = gl.M(gl.C);
                    }
                    if (this.W == null) {
                        nb1 nb1Var = new nb1(this);
                        this.W = nb1Var;
                        nb1Var.h = new dl8(this, (byte) 18);
                    }
                }
            }
        }
        if (ve6.a0) {
            this.s0 = gl.M(11.0f);
        } else {
            this.s0 = gl.M(gl.C);
        }
        if (this.y != null) {
            if (this.y0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(ve6.M0(2131745555, null)).append((CharSequence) " i");
                zn2 zn2Var = new zn2(R.drawable.ic_ab_other, 0);
                zn2Var.I = 0.55f;
                zn2Var.J = 0.55f;
                zn2Var.H = 0.7f;
                zn2Var.r = -gl.M(2.0f);
                zn2Var.s = 0.0f;
                append.setSpan(zn2Var, append.length() - 1, append.length(), 33);
                this.y0 = new spb(append, 12.0f, null);
            }
            if (this.z0 == null) {
                this.z0 = new Paint(1);
            }
        }
        CharSequence charSequence2 = this.n;
        CharSequence charSequence3 = charSequence2;
        if (charSequence2 == null) {
            charSequence3 = null;
        }
        TLRPC.Chat chat2 = this.F;
        ysb ysbVar = this.x;
        CharSequence charSequence4 = charSequence3;
        if (chat2 != null) {
            charSequence4 = charSequence3;
            if (chat2.monoforum) {
                TLRPC.Chat M02 = fg7.s1(i2).M0(Long.valueOf(this.F.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (M02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.V(M02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) ve6.M0(2131748093, null));
                    spannableStringBuilder.setSpan(new lh4(ve6.M0(2131748093, null), ctb.y6, ysbVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = gl.D2(gl.B2(this.F.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = gl.D2(gl.B2(chat2.title));
            }
        } else if (charSequence3 == null) {
            TLRPC.User user3 = this.E;
            charSequence4 = charSequence3;
            if (user3 != null) {
                charSequence4 = gl.D2(gl.B2(ogc.r(user3)));
            }
        }
        CharSequence K2 = gl.K2(charSequence4);
        if (TextUtils.isEmpty(K2)) {
            TLRPC.User user4 = this.E;
            K2 = (user4 == null || TextUtils.isEmpty(user4.phone)) ? ve6.M0(2131749074, null) : nsb.l(new StringBuilder("+"), this.E.phone, ob8.f());
        }
        if (this.G0) {
            if (this.H0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.H0 = textPaint2;
                textPaint2.setTypeface(gl.o());
            }
            this.H0.setTextSize(gl.M(this.O0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.G;
            TextPaint textPaint3 = this.H0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(ctb.v0(ctb.Z8, ysbVar));
            } else {
                textPaint3.setColor(ctb.v0(ctb.X8, ysbVar));
            }
            textPaint = this.H0;
        } else {
            textPaint = this.G != null ? ctb.D0 : ctb.C0;
        }
        TextPaint textPaint4 = textPaint;
        if (ve6.a0) {
            measuredWidth = (getMeasuredWidth() - this.P) - gl.M(gl.C);
            this.V = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.P) - gl.M(14.0f);
            this.V = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.S) {
            i3 -= ctb.Z0.getIntrinsicWidth() + gl.M(6.0f);
            this.V = i3;
        }
        if (this.y != null) {
            int M2 = gl.M(20.66f) + ((int) this.y0.c);
            i3 = this.V - M2;
            this.V = i3;
            if (ve6.a0) {
                this.P += M2;
            }
        }
        if (this.H != null) {
            int measureText = (int) (ctb.K0.measureText(ve6.M0(2131748920, null)) + 1.0f);
            this.a0 = new StaticLayout(ve6.M0(2131748920, null), ctb.K0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (ve6.a0) {
                this.b0 = gl.M(16.0f) + gl.M(19.0f);
                this.P += measureText;
                this.s0 += measureText;
            } else {
                this.b0 = ((getMeasuredWidth() - measureText) - gl.M(19.0f)) - gl.M(16.0f);
            }
            i3 = yo8.B(32.0f, measureText, this.V);
            this.V = i3;
        }
        this.V = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.e0) {
            int V0 = fg7.s1(i2).V0((TLRPC.Dialog) fg7.s1(i2).R.f(this.I));
            if (V0 != 0) {
                this.f0 = V0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(V0);
                this.i0 = Math.max(gl.M(12.0f), (int) Math.ceil(ctb.K0.measureText(valueOf)));
                this.j0 = new StaticLayout(valueOf, ctb.K0, this.i0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M3 = gl.M(18.0f) + this.i0;
                this.V -= M3;
                paddingRight -= M3;
                if (ve6.a0) {
                    this.h0 = gl.M(19.0f);
                    this.P += M3;
                    this.s0 += M3;
                } else {
                    this.h0 = (getMeasuredWidth() - this.i0) - gl.M(19.0f);
                }
            } else {
                this.f0 = 0;
                this.j0 = null;
            }
        } else {
            this.f0 = 0;
            this.j0 = null;
        }
        int i4 = paddingRight;
        tl tlVar = this.u0;
        boolean d = tlVar.d();
        int i5 = tlVar.s;
        if (!d) {
            if (ve6.a0) {
                this.V -= i5;
            } else {
                this.P += i5;
            }
        }
        tl tlVar2 = this.v0;
        if (!tlVar2.d() && !ve6.a0) {
            this.V -= tlVar2.s;
        }
        if (this.m0) {
            int intrinsicWidth = ctb.h1.getIntrinsicWidth() + gl.M(6.0f);
            this.V -= intrinsicWidth;
            if (ve6.a0) {
                this.P += intrinsicWidth;
            }
        }
        int i6 = this.V;
        if (i6 < 0) {
            this.V = 0;
            i6 = 0;
        }
        float M4 = i6 - gl.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(K2, textPaint4, M4, truncateAt);
        if (ellipsize != null) {
            ellipsize = zw3.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.V;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = ctb.P0;
        TLRPC.Chat chat3 = this.F;
        if (chat3 == null || this.w != null) {
            charSequence = this.w;
            if (charSequence == null) {
                TLRPC.User user5 = this.E;
                if (user5 == null) {
                    charSequence = null;
                } else if (fg7.K2(user5)) {
                    charSequence = ve6.M0(2131743970, null);
                } else {
                    TLRPC.User user6 = this.E;
                    if (user6.bot) {
                        int i8 = user6.bot_active_users;
                        charSequence = i8 != 0 ? ve6.H(' ', "BotUsersShort", i8) : ve6.M0(2131753141, null);
                    } else {
                        long j = user6.id;
                        if (j == 489000) {
                            charSequence = ve6.M0(2131743263, null);
                        } else if (ogc.C(j)) {
                            charSequence = ve6.M0(2131745281, null);
                        } else {
                            boolean[] zArr = this.k0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.k0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = ve6.d0(i2, this.E, zArr, null);
                            if (this.k0[0]) {
                                textPaint5 = ctb.O0;
                            }
                            TLRPC.User user7 = this.E;
                            if (user7 != null && (user7.id == bgc.h(i2).e() || ((userStatus = this.E.status) != null && userStatus.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = ctb.O0;
                                charSequence = ve6.M0(2131747545, null);
                            }
                        }
                    }
                }
            }
            if (this.M || ogc.B(this.E)) {
                this.Q = gl.M(20.0f);
                charSequence = null;
            }
        } else {
            if (ae2.Y(chat3)) {
                charSequence = ve6.M0(2131751947, null).toLowerCase();
            } else {
                boolean V = ae2.V(this.F);
                TLRPC.Chat chat4 = this.F;
                if (V) {
                    int i9 = chat4.participants_count;
                    charSequence = i9 != 0 ? ve6.H(',', "Subscribers", i9) : !ae2.t0(chat4) ? ve6.M0(2131752291, null).toLowerCase() : ve6.M0(2131752280, null).toLowerCase();
                } else {
                    int i10 = chat4.participants_count;
                    charSequence = i10 != 0 ? ve6.H(',', "Members", i10) : chat4.has_geo ? ve6.M0(2131748388, null) : ae2.p0(chat4) ? ve6.M0(2131748094, null) : !ae2.t0(this.F) ? ve6.M0(2131748387, null).toLowerCase() : ve6.M0(2131748384, null).toLowerCase();
                }
            }
            this.Q = gl.M(19.0f);
        }
        if (this.G0) {
            TextPaint textPaint6 = this.I0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.I0 = textPaint6;
            }
            textPaint6.setTextSize(gl.M(this.O0 ? 13.0f : 15.0f));
            if (textPaint5 == ctb.P0) {
                this.I0.setColor(ctb.v0(ctb.A6, ysbVar));
            } else if (textPaint5 == ctb.O0) {
                this.I0.setColor(ctb.v0(ctb.p6, ysbVar));
            }
            textPaint5 = this.I0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.Q = gl.M(20.0f);
            this.t0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - gl.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.t0 = staticLayout;
            this.Q = gl.M(9.0f);
            this.U -= gl.M(10.0f);
        }
        if (ve6.a0) {
            M = (getMeasuredWidth() - gl.M(57.0f)) - getPaddingRight();
        } else {
            M = gl.M(this.O0 ? 14.0f : this.P0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.w0.F.set(M, gl.M(this.O0 ? 6.0f : 7.0f), gl.M(this.O0 ? 44.0f : this.P0 ? 42.0f : 46.0f) + M, gl.M(this.O0 ? 44.0f : 46.0f) + gl.M(this.O0 ? 6.0f : 7.0f));
        boolean z2 = ve6.a0;
        StaticLayout staticLayout2 = this.R;
        if (z2) {
            if (staticLayout2.getLineCount() > 0 && this.R.getLineLeft(0) == 0.0f) {
                double ceil = Math.ceil(this.R.getLineWidth(0));
                double d2 = this.V;
                if (ceil < d2) {
                    this.P = (int) ((d2 - ceil) + this.P);
                }
            }
            StaticLayout staticLayout3 = this.t0;
            if (staticLayout3 != null && staticLayout3.getLineCount() > 0 && this.t0.getLineLeft(0) == 0.0f) {
                double ceil2 = Math.ceil(this.t0.getLineWidth(0));
                double d3 = i;
                if (ceil2 < d3) {
                    this.s0 = (int) ((d3 - ceil2) + this.s0);
                }
            }
        } else {
            if (staticLayout2.getLineCount() > 0 && this.R.getLineRight(0) == this.V) {
                double ceil3 = Math.ceil(this.R.getLineWidth(0));
                double d4 = this.V;
                if (ceil3 < d4) {
                    this.P = (int) (this.P - (d4 - ceil3));
                }
            }
            StaticLayout staticLayout4 = this.t0;
            if (staticLayout4 != null && staticLayout4.getLineCount() > 0 && this.t0.getLineRight(0) == i) {
                double ceil4 = Math.ceil(this.t0.getLineWidth(0));
                double d5 = i;
                if (ceil4 < d5) {
                    this.s0 = (int) (this.s0 - (d5 - ceil4));
                }
            }
        }
        this.P = getPaddingLeft() + this.P;
        this.s0 = getPaddingLeft() + this.s0;
        this.T = getPaddingLeft() + this.T;
        if (this.O0) {
            this.P = gl.M(1.0f) + this.P;
            this.Q = gl.M(1.0f) + this.Q;
        }
    }

    public final void x(boolean z, boolean z2) {
        qh2 qh2Var = this.C0;
        if (qh2Var == null) {
            return;
        }
        qh2Var.a(z, z2);
    }

    public final void y(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.n = charSequence;
        boolean z3 = obj instanceof TLRPC.User;
        int i = this.O;
        TL_account.RequirementToContact requirementToContact = null;
        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
        requirementToContact = null;
        if (z3) {
            this.E = (TLRPC.User) obj;
            this.F = null;
            this.H = null;
            TL_account.RequirementToContact P2 = this.n0 ? fg7.s1(i).P2(this.E.id) : null;
            this.p0 = P2 instanceof TL_account.requirementToContactPremium;
            this.q0 = bh3.j(P2);
            setOpenBotButton(this.D0 && this.E.bot_has_main_app);
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            this.F = chat;
            this.E = null;
            this.H = null;
            if (chat.send_paid_messages_stars != 0) {
                requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
            }
            this.p0 = false;
            this.q0 = bh3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof mw2) {
            mw2 mw2Var = (mw2) obj;
            this.H = mw2Var;
            this.F = null;
            this.E = null;
            if (this.n0 && mw2Var.m != null) {
                requirementToContact = fg7.s1(i).P2(this.H.m.id);
            }
            this.p0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.q0 = bh3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.G = encryptedChat;
        this.w = charSequence2;
        this.e0 = z;
        this.M = z2;
        z(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(int i) {
        Drawable drawable;
        TLRPC.FileLocation fileLocation;
        int M;
        TLRPC.Dialog dialog;
        String j;
        boolean z;
        TLRPC.User user;
        TLRPC.FileLocation fileLocation2;
        Drawable drawable2;
        TLRPC.User user2 = this.E;
        ImageReceiver imageReceiver = this.r;
        int i2 = this.O;
        bc0 bc0Var = this.s;
        TLRPC.FileLocation fileLocation3 = null;
        if (user2 != null) {
            bc0Var.q(user2);
            if (ogc.B(this.E)) {
                bc0Var.f(12);
                imageReceiver.d0(null, null, bc0Var, null, null, 0);
            } else if (this.M) {
                bc0Var.f(1);
                imageReceiver.d0(null, null, bc0Var, null, null, 0);
            } else {
                TLRPC.User user3 = this.E;
                TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                if (userProfilePhoto != null) {
                    fileLocation3 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        fileLocation = fileLocation3;
                        imageReceiver.a0(jq5.m(i2, 1, user3), "50_50", jq5.m(bgc.t0, 2, this.E), "50_50", drawable2, this.E, 0);
                        fileLocation3 = fileLocation;
                    }
                }
                drawable2 = bc0Var;
                fileLocation = fileLocation3;
                imageReceiver.a0(jq5.m(i2, 1, user3), "50_50", jq5.m(bgc.t0, 2, this.E), "50_50", drawable2, this.E, 0);
                fileLocation3 = fileLocation;
            }
        } else {
            TLRPC.Chat chat = this.F;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    fileLocation3 = chatPhoto.photo_small;
                    Drawable drawable4 = chatPhoto.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        fileLocation = fileLocation3;
                        if (chat.monoforum) {
                            bc0Var.p(chat);
                            imageReceiver.a0(jq5.m(i2, 1, this.F), "50_50", jq5.m(bgc.t0, 2, this.F), "50_50", drawable, this.F, 0);
                        } else {
                            rq4.p(i2, chat, bc0Var, imageReceiver);
                        }
                        fileLocation3 = fileLocation;
                    }
                }
                drawable = bc0Var;
                fileLocation = fileLocation3;
                if (chat.monoforum) {
                }
                fileLocation3 = fileLocation;
            } else {
                mw2 mw2Var = this.H;
                if (mw2Var != null) {
                    bc0Var.j(0L, mw2Var.i, mw2Var.j, null);
                    imageReceiver.d0(null, null, bc0Var, null, null, 0);
                } else {
                    bc0Var.j(0L, null, null, null);
                    imageReceiver.d0(null, null, bc0Var, null, null, 0);
                }
            }
        }
        if (ae2.Y(this.F)) {
            int M2 = gl.M(46.0f);
            Rect rect = js3.a;
            M = (M2 * 20) / 72;
        } else {
            TLRPC.Chat chat2 = this.F;
            if (chat2 == null || !chat2.monoforum) {
                M = gl.M(this.P0 ? 10.0f : (chat2 == null || !chat2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.q0(M);
        if (i != 0) {
            int i3 = fg7.s5;
            boolean z2 = !(((i & 2) == 0 || this.E == null) && ((i & 8) == 0 || this.F == null)) && ((fileLocation2 = this.L) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation2.volume_id == fileLocation3.volume_id && fileLocation2.local_id == fileLocation3.local_id));
            if (!z2 && (i & 4) != 0 && (user = this.E) != null) {
                TLRPC.UserStatus userStatus = user.status;
                if ((userStatus != null ? userStatus.expires : 0) != this.K) {
                    z2 = true;
                }
            }
            if (!z2 && (524288 & i) != 0) {
                TLRPC.User user4 = this.E;
                if (user4 == null) {
                    TLRPC.Chat chat3 = this.F;
                    if (chat3 != null) {
                        z = chat3.verified;
                    }
                } else {
                    z = user4.verified;
                }
                A(z, user4, this.F, true);
            }
            if ((!z2 && (i & 1) != 0 && this.E != null) || ((i & 16) != 0 && this.F != null)) {
                if (this.E != null) {
                    j = this.E.first_name + this.E.last_name;
                } else {
                    TLRPC.Chat chat4 = this.F;
                    j = chat4.monoforum ? rq4.j(i2, chat4, false) : chat4.title;
                }
                if (!j.equals(this.J)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.e0 || (i & 256) == 0 || (dialog = (TLRPC.Dialog) fg7.s1(i2).R.f(this.I)) == null || fg7.s1(i2).V0(dialog) == this.f0) ? z2 : true)) {
                return;
            }
        }
        TLRPC.User user5 = this.E;
        if (user5 != null) {
            TLRPC.UserStatus userStatus2 = user5.status;
            if (userStatus2 != null) {
                this.K = userStatus2.expires;
            } else {
                this.K = 0;
            }
            this.J = this.E.first_name + this.E.last_name;
        } else {
            TLRPC.Chat chat5 = this.F;
            if (chat5 != null) {
                this.J = chat5.monoforum ? rq4.j(i2, chat5, false) : chat5.title;
            }
        }
        this.L = fileLocation3;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            w();
        }
        postInvalidate();
    }
}
