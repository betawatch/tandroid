// default package

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Stack;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class oj2 extends ib2 {
    public aad H0;
    public int I0;
    public float J0;

    @Override // ib2, hn1
    public final void G(Canvas canvas) {
        if (l0()) {
            k0();
            aad aadVar = this.H0;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = this.D0 + getPaddingTop();
            aadVar.p = f;
            aadVar.q = paddingTop;
        }
        super.G(canvas);
    }

    @Override // hn1
    public final CharSequence P(ug7 ug7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) ug7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return on6.V(null, null, 2131742407, cn.cloneSpans(ug7Var.v), q);
    }

    @Override // ib2, hn1
    public final int Y() {
        return -1;
    }

    @Override // ib2, hn1
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        if (!super.Z(motionEvent, z)) {
            return false;
        }
        if (this.H0.x == -1) {
            return true;
        }
        o();
        return true;
    }

    @Override // hn1
    public final void d0(ug7 ug7Var, boolean z) {
        if (ug7Var == null) {
            return;
        }
        ug7 messageObject = getMessageObject();
        if (messageObject != ug7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = ug7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.I0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != ug7Var && messageObject.m1 == ug7Var.m1 && l0()) {
            ug7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.d0(ug7Var, z || z2);
    }

    @Override // ib2, hn1, r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.e4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (l0()) {
            this.v0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // ib2, hn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // hn1
    public int getCardExtraHeight() {
        if (l0()) {
            return cm.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override // ib2, hn1, tv5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ib2, hn1
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override // hn1
    public ed2 getItemType() {
        return ed2.L;
    }

    @Override // ib2, hn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ib2, hn1, tv5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public float getWalletSlidingOffset() {
        return this.J0;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020d A[LOOP:0: B:64:0x020b->B:65:0x020d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0304  */
    @Override // ib2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8 j0(ug7 ug7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int indexOf;
        SpannableStringBuilder spannableStringBuilder;
        int spanStart;
        int spanEnd;
        byte b = 0;
        if (this.H0 == null) {
            aad aadVar = new aad(this, getResourcesProvider());
            this.H0 = aadVar;
            aadVar.s0 = new nj2(this, b);
            aadVar.u(this.x.j);
        }
        ep7 s1 = ep7.s1(getCurrentAccount());
        long n = gl3.n(ug7Var.k.peer_id);
        String M0 = muc.C(n) ? on6.M0(2131742404, null) : ug7Var.k.peer_id == null ? null : gl3.l(s1.b2(n));
        aad aadVar2 = this.H0;
        boolean T3 = ug7Var.T3();
        TLRPC.Message message = ug7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = aadVar2.d;
        oj2 oj2Var = aadVar2.a;
        hn hnVar = aadVar2.K;
        ul ulVar = aadVar2.u0;
        ArrayList arrayList = aadVar2.c;
        if (z) {
            aadVar2.o();
            aadVar2.M = false;
            aadVar2.N = 0L;
            aadVar2.h0 = false;
            aadVar2.s();
            j7b j7bVar = aadVar2.Z;
            if (j7bVar != null) {
                j7bVar.d();
                aadVar2.Z = null;
            }
            aadVar2.a0 = 1.0f;
            oj2Var.invalidate();
            if (oj2Var.getParent() instanceof View) {
                ((View) oj2Var.getParent()).invalidate();
            }
            aadVar2.t();
            aadVar2.R = 0.0f;
            aadVar2.S = 0L;
            aadVar2.l.stop();
            aadVar2.H = false;
        }
        aadVar2.g0 = T3;
        aadVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (T3 || z5) ? false : true;
        aadVar2.i0 = z6;
        if (z6) {
            hnVar.e(true, 0.0f);
            aadVar2.M = false;
            aadVar2.N = 0L;
        } else if (z) {
            hnVar.e(true, 1.0f);
            z2 = false;
            aadVar2.M = false;
            aadVar2.N = 0L;
            aadVar2.m0 = z2;
            boolean z7 = !T3 && i2 == 2;
            z3 = !T3 && i2 == 1;
            if (aadVar2.h0 && T3 && i2 == 0) {
                aadVar2.l();
                aadVar2.p();
                aadVar2.t = 18.0f;
                aadVar2.u.f();
                oj2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    hnVar.e(true, 1.0f);
                    aadVar2.M = false;
                    aadVar2.N = 0L;
                }
            } else {
                if (!aadVar2.h0) {
                    aadVar2.P = SystemClock.elapsedRealtime();
                }
                hnVar.e(true, 0.0f);
                aadVar2.M = false;
                z4 = z7;
                aadVar2.N = 0L;
            }
            aadVar2.w();
            aadVar2.h0 = z3;
            aadVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                y9d y9dVar = aadVar2.d0;
                if (y9dVar != null && aadVar2.e0 == 0 && !y9dVar.d() && !aadVar2.d0.c()) {
                    aadVar2.d0.a();
                    oj2Var.invalidate();
                }
            } else {
                aadVar2.n();
                y9d y9dVar2 = aadVar2.d0;
                y9dVar2.v = 0L;
                if (y9dVar2.d() || aadVar2.d0.c()) {
                    y9d y9dVar3 = aadVar2.d0;
                    y9dVar3.b = -1L;
                    y9dVar3.c = -1L;
                }
                oj2Var.invalidate();
            }
            int u0 = !z4 ? j6c.u0(j6c.k7, aadVar2.b) : T3 ? -15352320 : -11814402;
            boolean z8 = z4;
            aadVar2.y0 = z8;
            i = aadVar2.U;
            if (i != 0) {
                aadVar2.V = u0;
                aadVar2.U = u0;
                aadVar2.T = u0;
            } else if (u0 != i) {
                aadVar2.T = aadVar2.V;
                aadVar2.U = u0;
                aadVar2.J.e(true, 0.0f);
                oj2Var.invalidate();
            }
            String M02 = !z8 ? on6.M0(2131742412, null) : T3 ? on6.M0(2131742410, null) : on6.M0(2131742411, null);
            x9d x9dVar = aadVar2.I;
            if (z3) {
                x9dVar.i(10, M02);
            } else {
                x9dVar.h(10, M02, true);
            }
            SpannableStringBuilder u = c.u(c.s(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
            for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) u.getSpans(0, u.length(), RelativeSizeSpan.class)) {
                u.removeSpan(relativeSizeSpan);
            }
            u.insert(0, (CharSequence) (!T3 ? "–" : "+"));
            indexOf = u.toString().indexOf(46);
            if (indexOf >= 0) {
                u.setSpan(new RelativeSizeSpan(0.75f), indexOf, u.length(), 33);
            }
            Object obj = new Object();
            u.setSpan(obj, 0, u.length(), 33);
            spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749192));
            spanStart = spannableStringBuilder.getSpanStart(obj);
            spanEnd = spannableStringBuilder.getSpanEnd(obj);
            spannableStringBuilder.removeSpan(obj);
            if (spanStart > 0) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(ulVar), 0, spanStart, 33);
            }
            if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(ulVar), spanEnd, spannableStringBuilder.length(), 33);
            }
            aadVar2.n0 = new y2c(spannableStringBuilder, 16.0f, cm.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = hcd.f(hcd.d(str.toUpperCase(locale)));
            y2c y2cVar = new y2c("", 9.3f, cm.q1("fonts/rmono.ttf"));
            y2cVar.l(2);
            aadVar2.o0 = y2cVar;
            y2cVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                y2c y2cVar2 = new y2c("", 10.0f, Typeface.create(cm.q1("fonts/rmono.ttf"), 1));
                aadVar2.p0 = y2cVar2;
                y2cVar2.p(TextUtils.ellipsize(cm.M2(M0.toUpperCase(locale)), aadVar2.p0.a, ((int) aadVar2.getWidth()) - cm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                aadVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                y2c y2cVar3 = new y2c("", 12.0f, null);
                y2cVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                y2cVar3.a();
                y2cVar3.o(cm.M(184.0f));
                aadVar2.q0 = y2cVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !aadVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    a5c a5cVar = new a5c();
                    a5cVar.a |= 256;
                    spannableStringBuilder2.setSpan(new b5c(a5cVar, 0), 0, spannableStringBuilder2.length(), 33);
                    aadVar2.q0.p(spannableStringBuilder2);
                    b7b.c(oj2Var, aadVar2.q0.b, stack, arrayList);
                    aadVar2.u(aadVar2.e);
                } else {
                    y2cVar3.p(m14.m(tL_messageActionGramTransfer.comment, y2cVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                aadVar2.q0 = null;
            }
            this.I0 = ug7Var.k.send_state;
            return this.H0;
        }
        z2 = false;
        aadVar2.m0 = z2;
        if (T3) {
        }
        if (T3) {
        }
        if (aadVar2.h0) {
            aadVar2.l();
            aadVar2.p();
            aadVar2.t = 18.0f;
            aadVar2.u.f();
            oj2Var.invalidate();
        }
        if (z3) {
        }
        aadVar2.w();
        aadVar2.h0 = z3;
        aadVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        aadVar2.y0 = z82;
        i = aadVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        x9d x9dVar2 = aadVar2.I;
        if (z3) {
        }
        SpannableStringBuilder u2 = c.u(c.s(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
        while (r15 < r12) {
        }
        u2.insert(0, (CharSequence) (!T3 ? "–" : "+"));
        indexOf = u2.toString().indexOf(46);
        if (indexOf >= 0) {
        }
        Object obj2 = new Object();
        u2.setSpan(obj2, 0, u2.length(), 33);
        spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u2, 2131749192));
        spanStart = spannableStringBuilder.getSpanStart(obj2);
        spanEnd = spannableStringBuilder.getSpanEnd(obj2);
        spannableStringBuilder.removeSpan(obj2);
        if (spanStart > 0) {
        }
        if (spanEnd >= 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(ulVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        aadVar2.n0 = new y2c(spannableStringBuilder, 16.0f, cm.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = hcd.f(hcd.d(str2.toUpperCase(locale2)));
        y2c y2cVar4 = new y2c("", 9.3f, cm.q1("fonts/rmono.ttf"));
        y2cVar4.l(2);
        aadVar2.o0 = y2cVar4;
        y2cVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.I0 = ug7Var.k.send_state;
        return this.H0;
    }

    public final boolean l0() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var == this.H0;
    }

    public final boolean m0(float f, float f2, jp1 jp1Var) {
        ug7 messageObject = getMessageObject();
        if (l0() && !messageObject.T3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + cm.M(140.0f) <= f2) {
                aad aadVar = this.H0;
                bi9 bi9Var = aadVar.l;
                if (aadVar.i0 && aadVar.j0 == null) {
                    aadVar.i0 = false;
                    aadVar.k0 = jp1Var;
                    aadVar.K.e(true, 0.0f);
                    aadVar.M = false;
                    aadVar.N = 0L;
                    aadVar.l();
                    aadVar.p();
                    aadVar.t = 18.0f;
                    aadVar.u.f();
                    bi9Var.P(true, 0.0f);
                    bi9Var.start();
                    aadVar.H = true;
                    float f4 = aadVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    aadVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    aadVar.j0.setInterpolator(i83.h);
                    aadVar.j0.addUpdateListener(new to1(aadVar, f4, (byte) 9));
                    aadVar.j0.addListener(new n7d(aadVar, (byte) 3));
                    aadVar.j0.start();
                    aadVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    sr7.a0(getCurrentAccount()).c2(ug7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ib2, hn1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(getCurrentAccount()).b(this, v18.e4);
    }

    @Override // ib2, hn1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(getCurrentAccount()).n(this, v18.e4);
    }

    @Override // hn1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        aad aadVar = this.H0;
        z9d z9dVar = aadVar == null ? null : aadVar.m;
        if (z9dVar != null) {
            z9dVar.layout(0, 0, cm.M(42.0f), cm.M(42.0f));
        }
    }

    @Override // hn1, android.view.View
    public final void onMeasure(int i, int i2) {
        aad aadVar = this.H0;
        z9d z9dVar = aadVar == null ? null : aadVar.m;
        if (z9dVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(42.0f), TLObject.FLAG_30);
            z9dVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // hn1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        aad aadVar = this.H0;
        if (aadVar != null) {
            aadVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override // ib2, hn1
    public final void v(ug7 ug7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.v(ug7Var, z, z2);
        aad aadVar = this.H0;
        if (aadVar != null) {
            oj2 oj2Var = aadVar.a;
            aadVar.n = z;
            boolean z3 = true;
            if (z && aadVar.m == null && !aadVar.o && wz8.B(oj2Var) && hwa.o() != 0 && (activityManager = (ActivityManager) oj2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                z9d z9dVar = new z9d(aadVar, oj2Var.getContext(), new w9d(aadVar, (byte) 1));
                aadVar.m = z9dVar;
                oj2Var.addView(z9dVar, new ViewGroup.LayoutParams(cm.M(42.0f), cm.M(42.0f)));
            }
            z9d z9dVar2 = aadVar.m;
            if (z9dVar2 != null) {
                z9dVar2.setVisibility((!z || aadVar.o) ? 8 : 0);
                z9d z9dVar3 = aadVar.m;
                if (z && !aadVar.o) {
                    z3 = false;
                }
                z9dVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            aadVar.o();
            aadVar.s();
        }
    }
}
