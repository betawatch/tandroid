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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l09 extends gg0 implements as7, ptb {
    public final t51 A0;
    public final RectF B0;
    public final di2 C0;
    public boolean D0;
    public TLRPC.User E;
    public qic E0;
    public TLRPC.Chat F;
    public jic F0;
    public TLRPC.EncryptedChat G;
    public boolean G0;
    public fx2 H;
    public TextPaint H0;
    public long I;
    public TextPaint I0;
    public String J;
    public boolean J0;
    public int K;
    public final t51 K0;
    public TLRPC.FileLocation L;
    public final Paint L0;
    public boolean M;
    public final RectF M0;
    public boolean N;
    public nqb N0;
    public final int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public gq8 Q0;
    public StaticLayout R;
    public Drawable R0;
    public boolean S;
    public int S0;
    public int T;
    public int U;
    public int V;
    public zb1 W;
    public StaticLayout a0;
    public int b0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f;
    public int f0;
    public final int g0;
    public ed8 h;
    public int h0;
    public int i0;
    public StaticLayout j0;
    public boolean[] k0;
    public boolean l0;
    public boolean m0;
    public CharSequence n;
    public boolean n0;
    public final tm o0;
    public boolean p0;
    public long q0;
    public final ImageReceiver r;
    public boolean r0;
    public final oc0 s;
    public int s0;
    public StaticLayout t0;
    public final bm u0;
    public final bm v0;
    public CharSequence w;
    public final kcb w0;
    public final stb x;
    public final RectF x0;
    public TLRPC.TL_sponsoredPeer y;
    public nqb y0;
    public Paint z0;

    public l09(Context context, stb stbVar) {
        super(context);
        this.O = ygc.t0;
        this.g0 = ol.M(19.0f);
        this.o0 = new tm(this, 0L, 350L, j63.h);
        this.w0 = new kcb(null, false);
        this.x0 = new RectF();
        this.A0 = new t51(this);
        this.B0 = new RectF();
        this.J0 = true;
        this.K0 = new t51(this);
        this.L0 = new Paint(1);
        this.M0 = new RectF();
        this.S0 = vub.b;
        this.x = stbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(ol.M(23.0f));
        this.s = new oc0((stb) null);
        di2 di2Var = new di2(21, stbVar, context);
        this.C0 = di2Var;
        di2Var.b(-1, xtb.d6, xtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var);
        bm bmVar = new bm(ol.M(20.0f), this);
        this.u0 = bmVar;
        bmVar.setCallback(this);
        bm bmVar2 = new bm(ol.M(20.0f), this);
        this.v0 = bmVar2;
        bmVar2.setCallback(this);
    }

    public final void A(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        boolean z3 = pf6.a0;
        bm bmVar = this.v0;
        bmVar.a = z3;
        int i = this.O;
        stb stbVar = this.x;
        if (user == null || this.G != null || this.M || !zg7.s1(i).r2(user.id)) {
            if (this.J0) {
                if (z) {
                    bmVar.g(new po2(xtb.e1, xtb.i1, 0, 0), z2);
                    bmVar.k(null);
                } else if (user != null && !this.M && uh3.f(user.emoji_status) != 0) {
                    bmVar.j(uh3.f(user.emoji_status), z2);
                    bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
                }
            }
            if (!this.J0 || chat == null || this.M || uh3.f(chat.emoji_status) == 0) {
                if (this.J0 && user != null && !this.M) {
                    zg7.s1(i);
                    if (zg7.E2(user)) {
                        bmVar.g(hq8.d().e, z2);
                        bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
                    }
                }
                bmVar.g(null, z2);
                bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
            } else {
                bmVar.j(uh3.f(chat.emoji_status), z2);
                bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
            }
        } else {
            bmVar.g(null, z2);
            bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
        }
        long c = user != null ? uh3.c(user) : chat != null ? uh3.c(chat) : 0L;
        bm bmVar2 = this.u0;
        if (c == 0 || this.M) {
            bmVar2.g(null, z2);
        } else {
            bmVar2.j(c, z2);
        }
        bmVar2.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.z9));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.Z8));
        hashSet.add(Integer.valueOf(xtb.X8));
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.p6));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            invalidate();
            return;
        }
        if (i == es7.j3) {
            TLRPC.User user = this.E;
            TL_account.RequirementToContact requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            requirementToContact = null;
            int i3 = this.O;
            if (user == null) {
                TLRPC.Chat chat = this.F;
                if (chat == null) {
                    fx2 fx2Var = this.H;
                    if (fx2Var == null) {
                        return;
                    }
                    if (this.n0 && fx2Var.m != null) {
                        requirementToContact = zg7.s1(i3).O2(this.H.m.id);
                    }
                } else if (chat.send_paid_messages_stars != 0) {
                    TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                    requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
                    requirementToContact = requirementtocontactpaidmessages;
                }
            } else if (this.n0) {
                requirementToContact = zg7.s1(i3).O2(this.E.id);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.p0 == z && this.q0 == uh3.j(requirementToContact)) {
                return;
            }
            this.p0 = z;
            this.q0 = uh3.j(requirementToContact);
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
        es7.e().b(this, es7.l4);
        if (this.n0) {
            es7.e().b(this, es7.j3);
        }
        this.v0.a();
        this.u0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        es7.e().n(this, es7.l4);
        if (this.n0) {
            es7.e().n(this, es7.j3);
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
        gq8 gq8Var;
        int ceil;
        if (this.E == null && this.F == null && this.G == null && this.H == null) {
            return;
        }
        boolean z = this.N;
        stb stbVar = this.x;
        if (z) {
            Paint e = (!this.G0 || stbVar == null) ? null : stbVar.e("paintDivider");
            if (e == null) {
                e = xtb.j0;
            }
            Paint paint = e;
            if (pf6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - ol.M(ol.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(ol.M(ol.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.S) {
            gg0.s(this.T, this.U, xtb.Z0);
            xtb.Z0.draw(canvas2);
        }
        StaticLayout staticLayout = this.R;
        if (staticLayout != null) {
            boolean z2 = pf6.a0;
            bm bmVar = this.u0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.P + ol.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.P - ol.M(3.0f)) - bmVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - ol.M(3.0f)) - bmVar.s);
                gg0.t(bmVar, ceil, ((this.R.getHeight() - bmVar.s) / 2.0f) + this.Q);
                bmVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.P, this.Q);
                this.R.draw(canvas2);
                canvas2.restore();
                boolean z3 = pf6.a0;
                bm bmVar2 = this.v0;
                gg0.t(bmVar2, !z3 ? this.R.getLineLeft(0) == 0.0f ? (this.P - ol.M(3.0f)) - bmVar2.s : (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - ol.M(3.0f)) - bmVar2.s) : (int) (this.R.getLineRight(0) + this.P + ol.M(f)), ((this.R.getHeight() - bmVar2.s) / 2.0f) + this.Q);
                bmVar2.draw(canvas2);
                if (this.m0) {
                    iz9 iz9Var = xtb.h1;
                    int M = pf6.a0 ? this.R.getLineLeft(0) == 0.0f ? (this.P - ol.M(f)) - iz9Var.getIntrinsicWidth() : (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - ol.M(f)) - iz9Var.getIntrinsicWidth()) : (int) (this.R.getLineRight(0) + this.P + ol.M(f));
                    float f6 = this.Q;
                    int height = this.R.getHeight();
                    iz9Var.getClass();
                    gg0.t(iz9Var, M, ((height - ol.M(16.0f)) / 2.0f) + f6);
                    iz9Var.draw(canvas2);
                }
            }
            f = 6.0f;
            gg0.t(bmVar, ceil, ((this.R.getHeight() - bmVar.s) / 2.0f) + this.Q);
            bmVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.P, this.Q);
            this.R.draw(canvas2);
            canvas2.restore();
            boolean z32 = pf6.a0;
            bm bmVar22 = this.v0;
            gg0.t(bmVar22, !z32 ? this.R.getLineLeft(0) == 0.0f ? (this.P - ol.M(3.0f)) - bmVar22.s : (int) ((((this.P + this.V) - Math.ceil(this.R.getLineWidth(0))) - ol.M(3.0f)) - bmVar22.s) : (int) (this.R.getLineRight(0) + this.P + ol.M(f)), ((this.R.getHeight() - bmVar22.s) / 2.0f) + this.Q);
            bmVar22.draw(canvas2);
            if (this.m0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.y == null || this.y0 == null || this.z0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int v0 = xtb.v0(xtb.Fi, stbVar);
            this.z0.setColor(xtb.p1(0.1f, v0));
            int M2 = ol.M(12.66f) + ((int) this.y0.j());
            int M3 = ol.M(17.33f);
            float M4 = pf6.a0 ? ol.M(12.0f) : ny6.x(12.0f, getWidth(), M2);
            int i = this.Q;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.x0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-ol.M(f), -ol.M(f));
            canvas2.save();
            float a = this.A0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.Q);
            RectF rectF2 = ol.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.z0);
            this.y0.c(ol.M(6.33f), f8, 1.0f, v0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.t0 != null) {
            canvas2.save();
            canvas2.translate(this.s0 + this.c0, ol.M(this.O0 ? 35.0f : 33.0f) + this.d0);
            this.t0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.j0;
        int i2 = this.g0;
        if (staticLayout2 != null) {
            int M5 = this.h0 - ol.M(5.5f);
            float M6 = ol.M(11.0f) + M5 + this.i0;
            float M7 = ol.M(23.0f) + i2;
            RectF rectF3 = this.B0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = ol.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, zg7.s1(this.O).p2(this.I, 0L, null) ? xtb.x0 : xtb.v0);
            canvas2.save();
            canvas2.translate(this.h0, ol.M(4.0f) + i2);
            this.j0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.a0 != null) {
            zb1 zb1Var = this.W;
            int w0 = xtb.w0(null, xtb.U8, false);
            int w02 = xtb.w0(null, xtb.W8, false);
            zb1Var.g.setColor(w0);
            eg0 eg0Var = zb1Var.e;
            if (eg0Var != null) {
                xtb.F1(eg0Var, w02, true);
            }
            RectF rectF4 = ol.P;
            rectF4.set(this.b0, i2, this.a0.getWidth() + r4, ol.M(f4) + i2);
            rectF4.inset(-ol.M(f2), -ol.M(f5));
            zb1 zb1Var2 = this.W;
            zb1Var2.i = false;
            zb1Var2.c = 0;
            zb1Var2.a(rectF4);
            zb1 zb1Var3 = this.W;
            zb1Var3.n = true;
            zb1Var3.c(canvas2, zb1Var3.g);
            eg0 eg0Var2 = zb1Var3.e;
            if (eg0Var2 != null) {
                eg0Var2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.b0, ol.M(f5) + i2);
            this.a0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.f;
        ImageReceiver imageReceiver = this.r;
        if (!z4) {
            TLRPC.Chat chat = this.F;
            kcb kcbVar = this.w0;
            if (chat == null || !chat.monoforum) {
                TLRPC.User user = this.E;
                if (user != null) {
                    ncb.h(user.id, canvas2, imageReceiver, kcbVar);
                } else if (chat != null) {
                    if (ne2.Y(chat)) {
                        Drawable drawable = xtb.R0;
                        RectF rectF5 = kcbVar.F;
                        RectF rectF6 = kcbVar.F;
                        ct3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    ncb.h(-this.F.id, canvas2, imageReceiver, kcbVar);
                } else {
                    imageReceiver.k0(kcbVar.F);
                    imageReceiver.h(canvas2, null);
                }
            } else {
                ed8 ed8Var = this.h;
                if (ed8Var == null) {
                    ed8Var = new ed8();
                    this.h = ed8Var;
                }
                RectF rectF7 = kcbVar.F;
                RectF rectF8 = kcbVar.F;
                ed8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.h);
                imageReceiver.k0(rectF8);
                imageReceiver.h(canvas2, null);
                canvas2.restore();
            }
        }
        float d = this.o0.d(this.p0);
        if (d > 0.0f) {
            float s = imageReceiver.s() + ol.M(14.0f);
            float r = imageReceiver.r() + ol.M(f2);
            canvas2.save();
            xtb.s0.setColor(xtb.v0(xtb.d6, stbVar));
            canvas2.drawCircle(r, s, ol.M(11.33f) * d, xtb.s0);
            gq8 gq8Var2 = this.Q0;
            if (gq8Var2 == null) {
                gq8Var = new gq8(xtb.Ck, xtb.Dk, -1, -1, this.x);
                this.Q0 = gq8Var;
            } else {
                gq8Var = gq8Var2;
            }
            gq8Var.d((int) (r - ol.M(10.0f)), 0.0f, (int) (s - ol.M(10.0f)), (int) (ol.M(10.0f) + r), 0.0f, (int) (ol.M(10.0f) + s));
            canvas2.drawCircle(r, s, ol.M(10.0f) * d, this.Q0.f);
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
        float M8 = ol.M(28.0f) + this.N0.c;
        float M9 = pf6.a0 ? ol.M(15.0f) : (getWidth() - M8) - ol.M(15.0f);
        float M10 = ol.M(28.0f);
        int w03 = xtb.w0(null, xtb.Fi, false);
        Paint paint2 = this.L0;
        paint2.setColor(w03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.M0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.K0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.N0.c(M9 + ol.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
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
            sb.append(pf6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.t0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.t0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        di2 di2Var = this.C0;
        if (di2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(di2Var.a.q);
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
        di2 di2Var = this.C0;
        if (di2Var != null) {
            int M = pf6.a0 ? (i3 - i) - ol.M(42.0f) : ol.M(42.0f);
            int M2 = ol.M(36.0f);
            di2Var.layout(M, M2, di2Var.getMeasuredWidth() + M, di2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            v();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        di2 di2Var = this.C0;
        if (di2Var != null) {
            di2Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.O0 ? ol.M(56.0f) : ol.M(60.0f) + (this.N ? 1 : 0));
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
        zb1 zb1Var;
        if (this.r0 && this.E0 != null && this.E != null) {
            boolean contains = this.M0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            t51 t51Var = this.K0;
            if (action == 0 || motionEvent.getAction() == 2) {
                t51Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (t51Var.i) {
                        this.E0.a(this.E);
                    }
                    t51Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    t51Var.c(false);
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
            t51 t51Var2 = this.A0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                t51Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (t51Var2.i) {
                        this.F0.a(this, this.y);
                    }
                    t51Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    t51Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.E == null && this.F == null) || !this.w0.a(this, motionEvent)) && ((zb1Var = this.W) == null || !zb1Var.b(motionEvent))) {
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

    public void setOnSponsoredOptionsClick(jic jicVar) {
        this.F0 = jicVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.r0 == z) {
            return;
        }
        nqb nqbVar = this.N0;
        if (nqbVar == null) {
            nqbVar = new nqb(pf6.M0(2131752996, null), 14.0f, ol.o());
            this.N0 = nqbVar;
        }
        if (z) {
            i = ol.M(30.0f) + ((int) nqbVar.c);
        } else {
            i = 0;
        }
        if (pf6.a0) {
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

    @Override // ptb
    public final void updateColors() {
        int i = this.S0;
        int i2 = vub.b;
        if (i == i2) {
            if (this.R == null || getMeasuredWidth() <= 0) {
                return;
            }
            v();
            return;
        }
        this.S0 = i2;
        try {
            z(0);
        } catch (Exception e) {
            ve4.g(e, true);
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
        this.S = false;
        this.l0 = false;
        this.m0 = false;
        TLRPC.EncryptedChat encryptedChat = this.G;
        int i2 = this.O;
        if (encryptedChat != null) {
            this.S = true;
            this.I = uh3.E(encryptedChat.id);
            if (pf6.a0) {
                this.T = (getMeasuredWidth() - ol.M(ol.C + 2)) - xtb.Z0.getIntrinsicWidth();
                this.P = ol.M(11.0f);
            } else {
                this.T = ol.M(ol.C);
                this.P = xtb.Z0.getIntrinsicWidth() + ol.M(r2 + 4);
            }
            this.U = ol.M(22.0f);
            A(false, null, null, false);
        } else {
            TLRPC.Chat chat = this.F;
            if (chat != null) {
                this.I = -chat.id;
                this.l0 = chat.verified;
                if (chat.monoforum && (M0 = zg7.s1(i2).M0(Long.valueOf(this.F.linked_monoforum_id))) != null) {
                    this.l0 = M0.verified;
                }
                if (pf6.a0) {
                    this.P = ol.M(11.0f);
                } else {
                    this.P = ol.M(ol.C);
                }
                A(this.l0, null, this.F, false);
            } else {
                TLRPC.User user = this.E;
                if (user != null) {
                    this.I = user.id;
                    if (pf6.a0) {
                        this.P = ol.M(11.0f);
                    } else {
                        this.P = ol.M(ol.C);
                    }
                    this.U = ol.M(21.0f);
                    TLRPC.User user2 = this.E;
                    boolean z = user2 != null && this.G == null && !this.M && zg7.s1(i2).r2(user2.id);
                    this.m0 = z;
                    this.l0 = !z && this.E.verified;
                    if (!z && !this.M) {
                        zg7.s1(i2);
                    }
                    A(this.l0, this.E, null, false);
                    if (this.m0) {
                        xtb.h1.a();
                    }
                } else if (this.H != null) {
                    this.I = 0L;
                    if (pf6.a0) {
                        this.P = ol.M(11.0f);
                    } else {
                        this.P = ol.M(ol.C);
                    }
                    if (this.W == null) {
                        zb1 zb1Var = new zb1(this);
                        this.W = zb1Var;
                        zb1Var.h = new rj8(this, (byte) 19);
                    }
                }
            }
        }
        if (pf6.a0) {
            this.s0 = ol.M(11.0f);
        } else {
            this.s0 = ol.M(ol.C);
        }
        if (this.y != null) {
            if (this.y0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(pf6.M0(2131745550, null)).append((CharSequence) " i");
                mo2 mo2Var = new mo2(R.drawable.ic_ab_other, 0);
                mo2Var.I = 0.55f;
                mo2Var.J = 0.55f;
                mo2Var.H = 0.7f;
                mo2Var.r = -ol.M(2.0f);
                mo2Var.s = 0.0f;
                append.setSpan(mo2Var, append.length() - 1, append.length(), 33);
                this.y0 = new nqb(append, 12.0f, null);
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
        stb stbVar = this.x;
        CharSequence charSequence4 = charSequence3;
        if (chat2 != null) {
            charSequence4 = charSequence3;
            if (chat2.monoforum) {
                TLRPC.Chat M02 = zg7.s1(i2).M0(Long.valueOf(this.F.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (M02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ol.V(M02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) pf6.M0(2131748090, null));
                    spannableStringBuilder.setSpan(new gi4(pf6.M0(2131748090, null), xtb.y6, stbVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = ol.D2(ol.B2(this.F.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = ol.D2(ol.B2(chat2.title));
            }
        } else if (charSequence3 == null) {
            TLRPC.User user3 = this.E;
            charSequence4 = charSequence3;
            if (user3 != null) {
                charSequence4 = ol.D2(ol.B2(mhc.r(user3)));
            }
        }
        CharSequence K2 = ol.K2(charSequence4);
        if (TextUtils.isEmpty(K2)) {
            TLRPC.User user4 = this.E;
            K2 = (user4 == null || TextUtils.isEmpty(user4.phone)) ? pf6.M0(2131749074, null) : utb.k(new StringBuilder("+"), this.E.phone, fc8.g());
        }
        if (this.G0) {
            if (this.H0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.H0 = textPaint2;
                textPaint2.setTypeface(ol.o());
            }
            this.H0.setTextSize(ol.M(this.O0 ? 15.0f : 16.0f));
            TLRPC.EncryptedChat encryptedChat2 = this.G;
            TextPaint textPaint3 = this.H0;
            if (encryptedChat2 != null) {
                textPaint3.setColor(xtb.v0(xtb.Z8, stbVar));
            } else {
                textPaint3.setColor(xtb.v0(xtb.X8, stbVar));
            }
            textPaint = this.H0;
        } else {
            textPaint = this.G != null ? xtb.D0 : xtb.C0;
        }
        TextPaint textPaint4 = textPaint;
        if (pf6.a0) {
            measuredWidth = (getMeasuredWidth() - this.P) - ol.M(ol.C);
            this.V = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.P) - ol.M(14.0f);
            this.V = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.S) {
            i3 -= xtb.Z0.getIntrinsicWidth() + ol.M(6.0f);
            this.V = i3;
        }
        if (this.y != null) {
            int M2 = ol.M(20.66f) + ((int) this.y0.c);
            i3 = this.V - M2;
            this.V = i3;
            if (pf6.a0) {
                this.P += M2;
            }
        }
        if (this.H != null) {
            int measureText = (int) (xtb.K0.measureText(pf6.M0(2131748920, null)) + 1.0f);
            this.a0 = new StaticLayout(pf6.M0(2131748920, null), xtb.K0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (pf6.a0) {
                this.b0 = ol.M(16.0f) + ol.M(19.0f);
                this.P += measureText;
                this.s0 += measureText;
            } else {
                this.b0 = ((getMeasuredWidth() - measureText) - ol.M(19.0f)) - ol.M(16.0f);
            }
            i3 = op8.B(32.0f, measureText, this.V);
            this.V = i3;
        }
        this.V = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.e0) {
            int V0 = zg7.s1(i2).V0((TLRPC.Dialog) zg7.s1(i2).R.f(this.I));
            if (V0 != 0) {
                this.f0 = V0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(V0);
                this.i0 = Math.max(ol.M(12.0f), (int) Math.ceil(xtb.K0.measureText(valueOf)));
                this.j0 = new StaticLayout(valueOf, xtb.K0, this.i0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M3 = ol.M(18.0f) + this.i0;
                this.V -= M3;
                paddingRight -= M3;
                if (pf6.a0) {
                    this.h0 = ol.M(19.0f);
                    this.P += M3;
                    this.s0 += M3;
                } else {
                    this.h0 = (getMeasuredWidth() - this.i0) - ol.M(19.0f);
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
        bm bmVar = this.u0;
        boolean d = bmVar.d();
        int i5 = bmVar.s;
        if (!d) {
            if (pf6.a0) {
                this.V -= i5;
            } else {
                this.P += i5;
            }
        }
        bm bmVar2 = this.v0;
        if (!bmVar2.d() && !pf6.a0) {
            this.V -= bmVar2.s;
        }
        if (this.m0) {
            int intrinsicWidth = xtb.h1.getIntrinsicWidth() + ol.M(6.0f);
            this.V -= intrinsicWidth;
            if (pf6.a0) {
                this.P += intrinsicWidth;
            }
        }
        int i6 = this.V;
        if (i6 < 0) {
            this.V = 0;
            i6 = 0;
        }
        float M4 = i6 - ol.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(K2, textPaint4, M4, truncateAt);
        if (ellipsize != null) {
            ellipsize = sx3.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.V;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = xtb.P0;
        TLRPC.Chat chat3 = this.F;
        if (chat3 == null || this.w != null) {
            charSequence = this.w;
            if (charSequence == null) {
                TLRPC.User user5 = this.E;
                if (user5 == null) {
                    charSequence = null;
                } else if (zg7.J2(user5)) {
                    charSequence = pf6.M0(2131743964, null);
                } else {
                    TLRPC.User user6 = this.E;
                    if (user6.bot) {
                        int i8 = user6.bot_active_users;
                        charSequence = i8 != 0 ? pf6.H(' ', "BotUsersShort", i8) : pf6.M0(2131753141, null);
                    } else {
                        long j = user6.id;
                        if (j == 489000) {
                            charSequence = pf6.M0(2131743257, null);
                        } else if (mhc.C(j)) {
                            charSequence = pf6.M0(2131745276, null);
                        } else {
                            boolean[] zArr = this.k0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.k0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = pf6.d0(i2, this.E, zArr, null);
                            if (this.k0[0]) {
                                textPaint5 = xtb.O0;
                            }
                            TLRPC.User user7 = this.E;
                            if (user7 != null && (user7.id == ygc.h(i2).e() || ((userStatus = this.E.status) != null && userStatus.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = xtb.O0;
                                charSequence = pf6.M0(2131747540, null);
                            }
                        }
                    }
                }
            }
            if (this.M || mhc.B(this.E)) {
                this.Q = ol.M(20.0f);
                charSequence = null;
            }
        } else {
            if (ne2.Y(chat3)) {
                charSequence = pf6.M0(2131751947, null).toLowerCase();
            } else {
                boolean V = ne2.V(this.F);
                TLRPC.Chat chat4 = this.F;
                if (V) {
                    int i9 = chat4.participants_count;
                    charSequence = i9 != 0 ? pf6.H(',', "Subscribers", i9) : !ne2.t0(chat4) ? pf6.M0(2131752291, null).toLowerCase() : pf6.M0(2131752280, null).toLowerCase();
                } else {
                    int i10 = chat4.participants_count;
                    charSequence = i10 != 0 ? pf6.H(',', "Members", i10) : chat4.has_geo ? pf6.M0(2131748385, null) : ne2.p0(chat4) ? pf6.M0(2131748091, null) : !ne2.t0(this.F) ? pf6.M0(2131748384, null).toLowerCase() : pf6.M0(2131748381, null).toLowerCase();
                }
            }
            this.Q = ol.M(19.0f);
        }
        if (this.G0) {
            TextPaint textPaint6 = this.I0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.I0 = textPaint6;
            }
            textPaint6.setTextSize(ol.M(this.O0 ? 13.0f : 15.0f));
            if (textPaint5 == xtb.P0) {
                this.I0.setColor(xtb.v0(xtb.A6, stbVar));
            } else if (textPaint5 == xtb.O0) {
                this.I0.setColor(xtb.v0(xtb.p6, stbVar));
            }
            textPaint5 = this.I0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.Q = ol.M(20.0f);
            this.t0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - ol.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.t0 = staticLayout;
            this.Q = ol.M(9.0f);
            this.U -= ol.M(10.0f);
        }
        if (pf6.a0) {
            M = (getMeasuredWidth() - ol.M(57.0f)) - getPaddingRight();
        } else {
            M = ol.M(this.O0 ? 14.0f : this.P0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.w0.F.set(M, ol.M(this.O0 ? 6.0f : 7.0f), ol.M(this.O0 ? 44.0f : this.P0 ? 42.0f : 46.0f) + M, ol.M(this.O0 ? 44.0f : 46.0f) + ol.M(this.O0 ? 6.0f : 7.0f));
        boolean z2 = pf6.a0;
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
            this.P = ol.M(1.0f) + this.P;
            this.Q = ol.M(1.0f) + this.Q;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.v0 == drawable || this.u0 == drawable || super.verifyDrawable(drawable);
    }

    public final void x(boolean z, boolean z2) {
        di2 di2Var = this.C0;
        if (di2Var == null) {
            return;
        }
        di2Var.a(z, z2);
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
            TL_account.RequirementToContact O2 = this.n0 ? zg7.s1(i).O2(this.E.id) : null;
            this.p0 = O2 instanceof TL_account.requirementToContactPremium;
            this.q0 = uh3.j(O2);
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
            this.q0 = uh3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof fx2) {
            fx2 fx2Var = (fx2) obj;
            this.H = fx2Var;
            this.F = null;
            this.E = null;
            if (this.n0 && fx2Var.m != null) {
                requirementToContact = zg7.s1(i).O2(this.H.m.id);
            }
            this.p0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.q0 = uh3.j(requirementToContact);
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
        oc0 oc0Var = this.s;
        TLRPC.FileLocation fileLocation3 = null;
        if (user2 != null) {
            oc0Var.q(user2);
            if (mhc.B(this.E)) {
                oc0Var.f(12);
                imageReceiver.d0(null, null, oc0Var, null, null, 0);
            } else if (this.M) {
                oc0Var.f(1);
                imageReceiver.d0(null, null, oc0Var, null, null, 0);
            } else {
                TLRPC.User user3 = this.E;
                TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                if (userProfilePhoto != null) {
                    fileLocation3 = userProfilePhoto.photo_small;
                    Drawable drawable3 = userProfilePhoto.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        fileLocation = fileLocation3;
                        imageReceiver.a0(dr5.m(i2, 1, user3), "50_50", dr5.m(ygc.t0, 2, this.E), "50_50", drawable2, this.E, 0);
                        fileLocation3 = fileLocation;
                    }
                }
                drawable2 = oc0Var;
                fileLocation = fileLocation3;
                imageReceiver.a0(dr5.m(i2, 1, user3), "50_50", dr5.m(ygc.t0, 2, this.E), "50_50", drawable2, this.E, 0);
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
                            oc0Var.p(chat);
                            imageReceiver.a0(dr5.m(i2, 1, this.F), "50_50", dr5.m(ygc.t0, 2, this.F), "50_50", drawable, this.F, 0);
                        } else {
                            kr4.p(i2, chat, oc0Var, imageReceiver);
                        }
                        fileLocation3 = fileLocation;
                    }
                }
                drawable = oc0Var;
                fileLocation = fileLocation3;
                if (chat.monoforum) {
                }
                fileLocation3 = fileLocation;
            } else {
                fx2 fx2Var = this.H;
                if (fx2Var != null) {
                    oc0Var.j(0L, fx2Var.i, fx2Var.j, null);
                    imageReceiver.d0(null, null, oc0Var, null, null, 0);
                } else {
                    oc0Var.j(0L, null, null, null);
                    imageReceiver.d0(null, null, oc0Var, null, null, 0);
                }
            }
        }
        if (ne2.Y(this.F)) {
            int M2 = ol.M(46.0f);
            Rect rect = ct3.a;
            M = (M2 * 20) / 72;
        } else {
            TLRPC.Chat chat2 = this.F;
            if (chat2 == null || !chat2.monoforum) {
                M = ol.M(this.P0 ? 10.0f : (chat2 == null || !chat2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.q0(M);
        if (i != 0) {
            int i3 = zg7.s5;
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
                    j = chat4.monoforum ? kr4.j(i2, chat4, false) : chat4.title;
                }
                if (!j.equals(this.J)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.e0 || (i & 256) == 0 || (dialog = (TLRPC.Dialog) zg7.s1(i2).R.f(this.I)) == null || zg7.s1(i2).V0(dialog) == this.f0) ? z2 : true)) {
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
                this.J = chat5.monoforum ? kr4.j(i2, chat5, false) : chat5.title;
            }
        }
        this.L = fileLocation3;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            v();
        }
        postInvalidate();
    }
}
