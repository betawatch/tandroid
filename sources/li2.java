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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class li2 extends fa2 {
    public ozc E0;
    public int F0;
    public float G0;

    @Override // fa2, lm1
    public final void I(Canvas canvas) {
        if (l0()) {
            k0();
            ozc ozcVar = this.E0;
            float f = (this.J / 2.0f) + this.z0;
            float paddingTop = this.A0 + getPaddingTop();
            ozcVar.p = f;
            ozcVar.q = paddingTop;
        }
        super.I(canvas);
    }

    @Override // lm1
    public final CharSequence R(bb7 bb7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) bb7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return ii6.V(null, null, 2131742445, bn.cloneSpans(bb7Var.v), q);
    }

    @Override // fa2, lm1
    public final int Z() {
        return -1;
    }

    @Override // fa2, lm1
    public final boolean a0(MotionEvent motionEvent, boolean z) {
        if (!super.a0(motionEvent, z)) {
            return false;
        }
        if (this.E0.x == -1) {
            return true;
        }
        n();
        return true;
    }

    @Override // fa2, lm1, ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != sv7.e4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (l0()) {
            this.s0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // lm1
    public final void e0(bb7 bb7Var, boolean z) {
        if (bb7Var == null) {
            return;
        }
        bb7 messageObject = getMessageObject();
        if (messageObject != bb7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = bb7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.F0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != bb7Var && messageObject.m1 == bb7Var.m1 && l0()) {
            bb7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.e0(bb7Var, z || z2);
    }

    @Override // fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // lm1
    public int getCardExtraHeight() {
        if (l0()) {
            return bm.M(8.0f) + ((int) this.E0.getHeight());
        }
        return 0;
    }

    @Override // fa2, lm1, zq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public ta7 getCurrentPosition() {
        return null;
    }

    @Override // lm1
    public bc2 getItemType() {
        return bc2.I;
    }

    @Override // fa2, lm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // fa2, lm1, zq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public float getWalletSlidingOffset() {
        return this.G0;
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
    @Override // fa2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8 j0(bb7 bb7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int indexOf;
        SpannableStringBuilder spannableStringBuilder;
        int spanStart;
        int spanEnd;
        byte b = 0;
        if (this.E0 == null) {
            ozc ozcVar = new ozc(this, getResourcesProvider());
            this.E0 = ozcVar;
            ozcVar.s0 = new ki2(this, b);
            ozcVar.u(this.x.j);
        }
        mj7 s1 = mj7.s1(getCurrentAccount());
        long n = si3.n(bb7Var.k.peer_id);
        String M0 = tlc.C(n) ? ii6.M0(2131742442, null) : bb7Var.k.peer_id == null ? null : si3.l(s1.b2(n));
        ozc ozcVar2 = this.E0;
        boolean Q3 = bb7Var.Q3();
        TLRPC.Message message = bb7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = ozcVar2.d;
        li2 li2Var = ozcVar2.a;
        gn gnVar = ozcVar2.K;
        tl tlVar = ozcVar2.u0;
        ArrayList arrayList = ozcVar2.c;
        if (z) {
            ozcVar2.o();
            ozcVar2.M = false;
            ozcVar2.N = 0L;
            ozcVar2.h0 = false;
            ozcVar2.s();
            nza nzaVar = ozcVar2.Z;
            if (nzaVar != null) {
                nzaVar.d();
                ozcVar2.Z = null;
            }
            ozcVar2.a0 = 1.0f;
            li2Var.invalidate();
            if (li2Var.getParent() instanceof View) {
                ((View) li2Var.getParent()).invalidate();
            }
            ozcVar2.t();
            ozcVar2.R = 0.0f;
            ozcVar2.S = 0L;
            ozcVar2.l.stop();
            ozcVar2.H = false;
        }
        ozcVar2.g0 = Q3;
        ozcVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (Q3 || z5) ? false : true;
        ozcVar2.i0 = z6;
        if (z6) {
            gnVar.e(true, 0.0f);
            ozcVar2.M = false;
            ozcVar2.N = 0L;
        } else if (z) {
            gnVar.e(true, 1.0f);
            z2 = false;
            ozcVar2.M = false;
            ozcVar2.N = 0L;
            ozcVar2.m0 = z2;
            boolean z7 = !Q3 && i2 == 2;
            z3 = !Q3 && i2 == 1;
            if (ozcVar2.h0 && Q3 && i2 == 0) {
                ozcVar2.l();
                ozcVar2.p();
                ozcVar2.t = 18.0f;
                ozcVar2.u.f();
                li2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    gnVar.e(true, 1.0f);
                    ozcVar2.M = false;
                    ozcVar2.N = 0L;
                }
            } else {
                if (!ozcVar2.h0) {
                    ozcVar2.P = SystemClock.elapsedRealtime();
                }
                gnVar.e(true, 0.0f);
                ozcVar2.M = false;
                z4 = z7;
                ozcVar2.N = 0L;
            }
            ozcVar2.w();
            ozcVar2.h0 = z3;
            ozcVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                mzc mzcVar = ozcVar2.d0;
                if (mzcVar != null && ozcVar2.e0 == 0 && !mzcVar.d() && !ozcVar2.d0.c()) {
                    ozcVar2.d0.a();
                    li2Var.invalidate();
                }
            } else {
                ozcVar2.n();
                mzc mzcVar2 = ozcVar2.d0;
                mzcVar2.v = 0L;
                if (mzcVar2.d() || ozcVar2.d0.c()) {
                    mzc mzcVar3 = ozcVar2.d0;
                    mzcVar3.b = -1L;
                    mzcVar3.c = -1L;
                }
                li2Var.invalidate();
            }
            int u0 = !z4 ? eyb.u0(eyb.k7, ozcVar2.b) : Q3 ? -15352320 : -11814402;
            boolean z8 = z4;
            ozcVar2.y0 = z8;
            i = ozcVar2.U;
            if (i != 0) {
                ozcVar2.V = u0;
                ozcVar2.U = u0;
                ozcVar2.T = u0;
            } else if (u0 != i) {
                ozcVar2.T = ozcVar2.V;
                ozcVar2.U = u0;
                ozcVar2.J.e(true, 0.0f);
                li2Var.invalidate();
            }
            String M02 = !z8 ? ii6.M0(2131742450, null) : Q3 ? ii6.M0(2131742448, null) : ii6.M0(2131742449, null);
            lzc lzcVar = ozcVar2.I;
            if (z3) {
                lzcVar.i(10, M02);
            } else {
                lzcVar.h(10, M02, true);
            }
            SpannableStringBuilder u = c.u(c.s(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
            for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) u.getSpans(0, u.length(), RelativeSizeSpan.class)) {
                u.removeSpan(relativeSizeSpan);
            }
            u.insert(0, (CharSequence) (!Q3 ? "–" : "+"));
            indexOf = u.toString().indexOf(46);
            if (indexOf >= 0) {
                u.setSpan(new RelativeSizeSpan(0.75f), indexOf, u.length(), 33);
            }
            Object obj = new Object();
            u.setSpan(obj, 0, u.length(), 33);
            spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749228));
            spanStart = spannableStringBuilder.getSpanStart(obj);
            spanEnd = spannableStringBuilder.getSpanEnd(obj);
            spannableStringBuilder.removeSpan(obj);
            if (spanStart > 0) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), 0, spanStart, 33);
            }
            if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), spanEnd, spannableStringBuilder.length(), 33);
            }
            ozcVar2.n0 = new vub(spannableStringBuilder, 16.0f, bm.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = w1d.f(w1d.d(str.toUpperCase(locale)));
            vub vubVar = new vub("", 9.3f, bm.q1("fonts/rmono.ttf"));
            vubVar.l(2);
            ozcVar2.o0 = vubVar;
            vubVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                vub vubVar2 = new vub("", 10.0f, Typeface.create(bm.q1("fonts/rmono.ttf"), 1));
                ozcVar2.p0 = vubVar2;
                vubVar2.p(TextUtils.ellipsize(bm.M2(M0.toUpperCase(locale)), ozcVar2.p0.a, ((int) ozcVar2.getWidth()) - bm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                ozcVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                vub vubVar3 = new vub("", 12.0f, null);
                vubVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                vubVar3.a();
                vubVar3.o(bm.M(184.0f));
                ozcVar2.q0 = vubVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !ozcVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    xwb xwbVar = new xwb();
                    xwbVar.a |= 256;
                    spannableStringBuilder2.setSpan(new ywb(xwbVar, 0), 0, spannableStringBuilder2.length(), 33);
                    ozcVar2.q0.p(spannableStringBuilder2);
                    dza.c(li2Var, ozcVar2.q0.b, stack, arrayList);
                    ozcVar2.u(ozcVar2.e);
                } else {
                    vubVar3.p(ry3.m(tL_messageActionGramTransfer.comment, vubVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                ozcVar2.q0 = null;
            }
            this.F0 = bb7Var.k.send_state;
            return this.E0;
        }
        z2 = false;
        ozcVar2.m0 = z2;
        if (Q3) {
        }
        if (Q3) {
        }
        if (ozcVar2.h0) {
            ozcVar2.l();
            ozcVar2.p();
            ozcVar2.t = 18.0f;
            ozcVar2.u.f();
            li2Var.invalidate();
        }
        if (z3) {
        }
        ozcVar2.w();
        ozcVar2.h0 = z3;
        ozcVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        ozcVar2.y0 = z82;
        i = ozcVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        lzc lzcVar2 = ozcVar2.I;
        if (z3) {
        }
        SpannableStringBuilder u2 = c.u(c.s(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
        while (r15 < r12) {
        }
        u2.insert(0, (CharSequence) (!Q3 ? "–" : "+"));
        indexOf = u2.toString().indexOf(46);
        if (indexOf >= 0) {
        }
        Object obj2 = new Object();
        u2.setSpan(obj2, 0, u2.length(), 33);
        spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u2, 2131749228));
        spanStart = spannableStringBuilder.getSpanStart(obj2);
        spanEnd = spannableStringBuilder.getSpanEnd(obj2);
        spannableStringBuilder.removeSpan(obj2);
        if (spanStart > 0) {
        }
        if (spanEnd >= 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        ozcVar2.n0 = new vub(spannableStringBuilder, 16.0f, bm.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = w1d.f(w1d.d(str2.toUpperCase(locale2)));
        vub vubVar4 = new vub("", 9.3f, bm.q1("fonts/rmono.ttf"));
        vubVar4.l(2);
        ozcVar2.o0 = vubVar4;
        vubVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.F0 = bb7Var.k.send_state;
        return this.E0;
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        return q8Var != null && q8Var == this.E0;
    }

    public final boolean m0(float f, float f2, oo1 oo1Var) {
        bb7 messageObject = getMessageObject();
        if (l0() && !messageObject.Q3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                ozc ozcVar = this.E0;
                eb9 eb9Var = ozcVar.l;
                if (ozcVar.i0 && ozcVar.j0 == null) {
                    ozcVar.i0 = false;
                    ozcVar.k0 = oo1Var;
                    ozcVar.K.e(true, 0.0f);
                    ozcVar.M = false;
                    ozcVar.N = 0L;
                    ozcVar.l();
                    ozcVar.p();
                    ozcVar.t = 18.0f;
                    ozcVar.u.f();
                    eb9Var.P(true, 0.0f);
                    eb9Var.start();
                    ozcVar.H = true;
                    float f4 = ozcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ozcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    ozcVar.j0.setInterpolator(f73.h);
                    ozcVar.j0.addUpdateListener(new yn1(ozcVar, f4, (byte) 8));
                    ozcVar.j0.addListener(new cxc(ozcVar, (byte) 3));
                    ozcVar.j0.start();
                    ozcVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    am7.a0(getCurrentAccount()).c2(bb7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(getCurrentAccount()).b(this, sv7.e4);
    }

    @Override // fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(getCurrentAccount()).n(this, sv7.e4);
    }

    @Override // lm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ozc ozcVar = this.E0;
        nzc nzcVar = ozcVar == null ? null : ozcVar.m;
        if (nzcVar != null) {
            nzcVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override // lm1, android.view.View
    public final void onMeasure(int i, int i2) {
        ozc ozcVar = this.E0;
        nzc nzcVar = ozcVar == null ? null : ozcVar.m;
        if (nzcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30);
            nzcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // lm1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        ozc ozcVar = this.E0;
        if (ozcVar != null) {
            ozcVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override // fa2, lm1
    public final void w(bb7 bb7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.w(bb7Var, z, z2);
        ozc ozcVar = this.E0;
        if (ozcVar != null) {
            li2 li2Var = ozcVar.a;
            ozcVar.n = z;
            boolean z3 = true;
            if (z && ozcVar.m == null && !ozcVar.o && dt8.B(li2Var) && hoa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                nzc nzcVar = new nzc(ozcVar, li2Var.getContext(), new kzc(ozcVar, (byte) 1));
                ozcVar.m = nzcVar;
                li2Var.addView(nzcVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            nzc nzcVar2 = ozcVar.m;
            if (nzcVar2 != null) {
                nzcVar2.setVisibility((!z || ozcVar.o) ? 8 : 0);
                nzc nzcVar3 = ozcVar.m;
                if (z && !ozcVar.o) {
                    z3 = false;
                }
                nzcVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            ozcVar.o();
            ozcVar.s();
        }
    }
}
