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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class sk2 extends jc2 {
    public mcd H0;
    public int I0;
    public float J0;

    @Override // jc2, fo1
    public final void E(Canvas canvas) {
        if (k0()) {
            j0();
            mcd mcdVar = this.H0;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = this.D0 + getPaddingTop();
            mcdVar.p = f;
            mcdVar.q = paddingTop;
        }
        super.E(canvas);
    }

    @Override // fo1
    public final CharSequence N(fi7 fi7Var) {
        if (!k0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((TLRPC.TL_messageActionGramTransfer) fi7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return xo6.V(null, null, 2131742331, co.cloneSpans(fi7Var.v), s);
    }

    @Override // jc2, fo1
    public final int W() {
        return -1;
    }

    @Override // jc2, fo1
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!super.X(motionEvent, z)) {
            return false;
        }
        if (this.H0.x == -1) {
            return true;
        }
        k();
        return true;
    }

    @Override // fo1
    public final void c0(fi7 fi7Var, boolean z) {
        if (fi7Var == null) {
            return;
        }
        fi7 messageObject = getMessageObject();
        if (messageObject != fi7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = fi7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.I0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != fi7Var && messageObject.m1 == fi7Var.m1 && k0()) {
            fi7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.c0(fi7Var, z || z2);
    }

    @Override // jc2, fo1, f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != j38.i4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (k0()) {
            this.v0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // jc2, fo1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fo1
    public int getCardExtraHeight() {
        if (k0()) {
            return cn.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override // jc2, fo1, ax5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // jc2, fo1
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override // fo1
    public fe2 getItemType() {
        return fe2.L;
    }

    @Override // jc2, fo1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // jc2, fo1, ax5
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
    @Override // jc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8 i0(fi7 fi7Var, boolean z) {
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
            mcd mcdVar = new mcd(this, getResourcesProvider());
            this.H0 = mcdVar;
            mcdVar.s0 = new rk2(this, b);
            mcdVar.u(this.x.j);
        }
        pq7 v1 = pq7.v1(getCurrentAccount());
        long n = km3.n(fi7Var.k.peer_id);
        String M0 = uwc.C(n) ? xo6.M0(2131742328, null) : fi7Var.k.peer_id == null ? null : km3.l(v1.e2(n));
        mcd mcdVar2 = this.H0;
        boolean a4 = fi7Var.a4();
        TLRPC.Message message = fi7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = mcdVar2.d;
        sk2 sk2Var = mcdVar2.a;
        io ioVar = mcdVar2.K;
        um umVar = mcdVar2.u0;
        ArrayList arrayList = mcdVar2.c;
        if (z) {
            mcdVar2.o();
            mcdVar2.M = false;
            mcdVar2.N = 0L;
            mcdVar2.h0 = false;
            mcdVar2.s();
            g9b g9bVar = mcdVar2.Z;
            if (g9bVar != null) {
                g9bVar.d();
                mcdVar2.Z = null;
            }
            mcdVar2.a0 = 1.0f;
            sk2Var.invalidate();
            if (sk2Var.getParent() instanceof View) {
                ((View) sk2Var.getParent()).invalidate();
            }
            mcdVar2.t();
            mcdVar2.R = 0.0f;
            mcdVar2.S = 0L;
            mcdVar2.l.stop();
            mcdVar2.H = false;
        }
        mcdVar2.g0 = a4;
        mcdVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (a4 || z5) ? false : true;
        mcdVar2.i0 = z6;
        if (z6) {
            ioVar.f(true, 0.0f);
            mcdVar2.M = false;
            mcdVar2.N = 0L;
        } else if (z) {
            ioVar.f(true, 1.0f);
            z2 = false;
            mcdVar2.M = false;
            mcdVar2.N = 0L;
            mcdVar2.m0 = z2;
            boolean z7 = !a4 && i2 == 2;
            z3 = !a4 && i2 == 1;
            if (mcdVar2.h0 && a4 && i2 == 0) {
                mcdVar2.l();
                mcdVar2.p();
                mcdVar2.t = 18.0f;
                mcdVar2.u.f();
                sk2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    ioVar.f(true, 1.0f);
                    mcdVar2.M = false;
                    mcdVar2.N = 0L;
                }
            } else {
                if (!mcdVar2.h0) {
                    mcdVar2.P = SystemClock.elapsedRealtime();
                }
                ioVar.f(true, 0.0f);
                mcdVar2.M = false;
                z4 = z7;
                mcdVar2.N = 0L;
            }
            mcdVar2.w();
            mcdVar2.h0 = z3;
            mcdVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                kcd kcdVar = mcdVar2.d0;
                if (kcdVar != null && mcdVar2.e0 == 0 && !kcdVar.d() && !mcdVar2.d0.c()) {
                    mcdVar2.d0.a();
                    sk2Var.invalidate();
                }
            } else {
                mcdVar2.n();
                kcd kcdVar2 = mcdVar2.d0;
                kcdVar2.v = 0L;
                if (kcdVar2.d() || mcdVar2.d0.c()) {
                    kcd kcdVar3 = mcdVar2.d0;
                    kcdVar3.b = -1L;
                    kcdVar3.c = -1L;
                }
                sk2Var.invalidate();
            }
            int u0 = !z4 ? l8c.u0(l8c.k7, mcdVar2.b) : a4 ? -15352320 : -11814402;
            boolean z8 = z4;
            mcdVar2.y0 = z8;
            i = mcdVar2.U;
            if (i != 0) {
                mcdVar2.V = u0;
                mcdVar2.U = u0;
                mcdVar2.T = u0;
            } else if (u0 != i) {
                mcdVar2.T = mcdVar2.V;
                mcdVar2.U = u0;
                mcdVar2.J.f(true, 0.0f);
                sk2Var.invalidate();
            }
            String M02 = !z8 ? xo6.M0(2131742336, null) : a4 ? xo6.M0(2131742334, null) : xo6.M0(2131742335, null);
            jcd jcdVar = mcdVar2.I;
            if (z3) {
                jcdVar.i(10, M02);
            } else {
                jcdVar.h(10, M02, true);
            }
            SpannableStringBuilder w = c.w(c.u(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
            for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) w.getSpans(0, w.length(), RelativeSizeSpan.class)) {
                w.removeSpan(relativeSizeSpan);
            }
            w.insert(0, (CharSequence) (!a4 ? "–" : "+"));
            indexOf = w.toString().indexOf(46);
            if (indexOf >= 0) {
                w.setSpan(new RelativeSizeSpan(0.75f), indexOf, w.length(), 33);
            }
            Object obj = new Object();
            w.setSpan(obj, 0, w.length(), 33);
            spannableStringBuilder = new SpannableStringBuilder(c.r("Grams", w, 2131749146));
            spanStart = spannableStringBuilder.getSpanStart(obj);
            spanEnd = spannableStringBuilder.getSpanEnd(obj);
            spannableStringBuilder.removeSpan(obj);
            if (spanStart > 0) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(umVar), 0, spanStart, 33);
            }
            if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(umVar), spanEnd, spannableStringBuilder.length(), 33);
            }
            mcdVar2.n0 = new z4c(spannableStringBuilder, 16.0f, cn.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = ved.f(ved.d(str.toUpperCase(locale)));
            z4c z4cVar = new z4c("", 9.3f, cn.r1("fonts/rmono.ttf"));
            z4cVar.l(2);
            mcdVar2.o0 = z4cVar;
            z4cVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                z4c z4cVar2 = new z4c("", 10.0f, Typeface.create(cn.r1("fonts/rmono.ttf"), 1));
                mcdVar2.p0 = z4cVar2;
                z4cVar2.p(TextUtils.ellipsize(cn.N2(M0.toUpperCase(locale)), mcdVar2.p0.a, ((int) mcdVar2.getWidth()) - cn.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                mcdVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                z4c z4cVar3 = new z4c("", 12.0f, null);
                z4cVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                z4cVar3.a();
                z4cVar3.o(cn.M(184.0f));
                mcdVar2.q0 = z4cVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !mcdVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    c7c c7cVar = new c7c();
                    c7cVar.a |= 256;
                    spannableStringBuilder2.setSpan(new d7c(c7cVar, 0), 0, spannableStringBuilder2.length(), 33);
                    mcdVar2.q0.p(spannableStringBuilder2);
                    y8b.c(sk2Var, mcdVar2.q0.b, stack, arrayList);
                    mcdVar2.u(mcdVar2.e);
                } else {
                    z4cVar3.p(u24.m(tL_messageActionGramTransfer.comment, z4cVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                mcdVar2.q0 = null;
            }
            this.I0 = fi7Var.k.send_state;
            return this.H0;
        }
        z2 = false;
        mcdVar2.m0 = z2;
        if (a4) {
        }
        if (a4) {
        }
        if (mcdVar2.h0) {
            mcdVar2.l();
            mcdVar2.p();
            mcdVar2.t = 18.0f;
            mcdVar2.u.f();
            sk2Var.invalidate();
        }
        if (z3) {
        }
        mcdVar2.w();
        mcdVar2.h0 = z3;
        mcdVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        mcdVar2.y0 = z82;
        i = mcdVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        jcd jcdVar2 = mcdVar2.I;
        if (z3) {
        }
        SpannableStringBuilder w2 = c.w(c.u(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
        while (r15 < r12) {
        }
        w2.insert(0, (CharSequence) (!a4 ? "–" : "+"));
        indexOf = w2.toString().indexOf(46);
        if (indexOf >= 0) {
        }
        Object obj2 = new Object();
        w2.setSpan(obj2, 0, w2.length(), 33);
        spannableStringBuilder = new SpannableStringBuilder(c.r("Grams", w2, 2131749146));
        spanStart = spannableStringBuilder.getSpanStart(obj2);
        spanEnd = spannableStringBuilder.getSpanEnd(obj2);
        spannableStringBuilder.removeSpan(obj2);
        if (spanStart > 0) {
        }
        if (spanEnd >= 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(umVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        mcdVar2.n0 = new z4c(spannableStringBuilder, 16.0f, cn.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = ved.f(ved.d(str2.toUpperCase(locale2)));
        z4c z4cVar4 = new z4c("", 9.3f, cn.r1("fonts/rmono.ttf"));
        z4cVar4.l(2);
        mcdVar2.o0 = z4cVar4;
        z4cVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.I0 = fi7Var.k.send_state;
        return this.H0;
    }

    public final boolean k0() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var == this.H0;
    }

    public final boolean l0(float f, float f2, hq1 hq1Var) {
        fi7 messageObject = getMessageObject();
        if (k0() && !messageObject.a4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + cn.M(140.0f) <= f2) {
                mcd mcdVar = this.H0;
                vj9 vj9Var = mcdVar.l;
                if (mcdVar.i0 && mcdVar.j0 == null) {
                    mcdVar.i0 = false;
                    mcdVar.k0 = hq1Var;
                    mcdVar.K.f(true, 0.0f);
                    mcdVar.M = false;
                    mcdVar.N = 0L;
                    mcdVar.l();
                    mcdVar.p();
                    mcdVar.t = 18.0f;
                    mcdVar.u.f();
                    vj9Var.P(true, 0.0f);
                    vj9Var.start();
                    mcdVar.H = true;
                    float f4 = mcdVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    mcdVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    mcdVar.j0.setInterpolator(m93.h);
                    mcdVar.j0.addUpdateListener(new rp1(mcdVar, f4, (byte) 9));
                    mcdVar.j0.addListener(new q9d(mcdVar, (byte) 5));
                    mcdVar.j0.start();
                    mcdVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    et7.a0(getCurrentAccount()).c2(fi7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // jc2, fo1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(getCurrentAccount()).b(this, j38.i4);
    }

    @Override // jc2, fo1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(getCurrentAccount()).n(this, j38.i4);
    }

    @Override // fo1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mcd mcdVar = this.H0;
        lcd lcdVar = mcdVar == null ? null : mcdVar.m;
        if (lcdVar != null) {
            lcdVar.layout(0, 0, cn.M(42.0f), cn.M(42.0f));
        }
    }

    @Override // fo1, android.view.View
    public final void onMeasure(int i, int i2) {
        mcd mcdVar = this.H0;
        lcd lcdVar = mcdVar == null ? null : mcdVar.m;
        if (lcdVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), TLObject.FLAG_30);
            lcdVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // fo1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        mcd mcdVar = this.H0;
        if (mcdVar != null) {
            mcdVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override // jc2, fo1
    public final void t(fi7 fi7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.t(fi7Var, z, z2);
        mcd mcdVar = this.H0;
        if (mcdVar != null) {
            sk2 sk2Var = mcdVar.a;
            mcdVar.n = z;
            boolean z3 = true;
            if (z && mcdVar.m == null && !mcdVar.o && j19.B(sk2Var) && yxa.o() != 0 && (activityManager = (ActivityManager) sk2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                lcd lcdVar = new lcd(mcdVar, sk2Var.getContext(), new icd(mcdVar, (byte) 1));
                mcdVar.m = lcdVar;
                sk2Var.addView(lcdVar, new ViewGroup.LayoutParams(cn.M(42.0f), cn.M(42.0f)));
            }
            lcd lcdVar2 = mcdVar.m;
            if (lcdVar2 != null) {
                lcdVar2.setVisibility((!z || mcdVar.o) ? 8 : 0);
                lcd lcdVar3 = mcdVar.m;
                if (z && !mcdVar.o) {
                    z3 = false;
                }
                lcdVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            mcdVar.o();
            mcdVar.s();
        }
    }
}
