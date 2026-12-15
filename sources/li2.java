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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class li2 extends fa2 {
    public mzc E0;
    public int F0;
    public float G0;

    @Override // fa2, lm1
    public final void I(Canvas canvas) {
        if (l0()) {
            k0();
            mzc mzcVar = this.E0;
            float f = (this.J / 2.0f) + this.z0;
            float paddingTop = this.A0 + getPaddingTop();
            mzcVar.p = f;
            mzcVar.q = paddingTop;
        }
        super.I(canvas);
    }

    @Override // lm1
    public final CharSequence R(ab7 ab7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) ab7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return hi6.V(null, null, 2131742445, bn.cloneSpans(ab7Var.v), q);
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

    @Override // fa2, lm1, nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rv7.e4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (l0()) {
            this.s0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // lm1
    public final void e0(ab7 ab7Var, boolean z) {
        if (ab7Var == null) {
            return;
        }
        ab7 messageObject = getMessageObject();
        if (messageObject != ab7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = ab7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.F0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != ab7Var && messageObject.m1 == ab7Var.m1 && l0()) {
            ab7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.e0(ab7Var, z || z2);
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

    @Override // fa2, lm1, yq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public sa7 getCurrentPosition() {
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

    @Override // fa2, lm1, yq5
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
    public final q8 j0(ab7 ab7Var, boolean z) {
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
            mzc mzcVar = new mzc(this, getResourcesProvider());
            this.E0 = mzcVar;
            mzcVar.s0 = new ki2(this, b);
            mzcVar.u(this.x.j);
        }
        lj7 s1 = lj7.s1(getCurrentAccount());
        long n = si3.n(ab7Var.k.peer_id);
        String M0 = rlc.C(n) ? hi6.M0(2131742442, null) : ab7Var.k.peer_id == null ? null : si3.l(s1.b2(n));
        mzc mzcVar2 = this.E0;
        boolean Q3 = ab7Var.Q3();
        TLRPC.Message message = ab7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = mzcVar2.d;
        li2 li2Var = mzcVar2.a;
        gn gnVar = mzcVar2.K;
        tl tlVar = mzcVar2.u0;
        ArrayList arrayList = mzcVar2.c;
        if (z) {
            mzcVar2.o();
            mzcVar2.M = false;
            mzcVar2.N = 0L;
            mzcVar2.h0 = false;
            mzcVar2.s();
            mza mzaVar = mzcVar2.Z;
            if (mzaVar != null) {
                mzaVar.d();
                mzcVar2.Z = null;
            }
            mzcVar2.a0 = 1.0f;
            li2Var.invalidate();
            if (li2Var.getParent() instanceof View) {
                ((View) li2Var.getParent()).invalidate();
            }
            mzcVar2.t();
            mzcVar2.R = 0.0f;
            mzcVar2.S = 0L;
            mzcVar2.l.stop();
            mzcVar2.H = false;
        }
        mzcVar2.g0 = Q3;
        mzcVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (Q3 || z5) ? false : true;
        mzcVar2.i0 = z6;
        if (z6) {
            gnVar.e(true, 0.0f);
            mzcVar2.M = false;
            mzcVar2.N = 0L;
        } else if (z) {
            gnVar.e(true, 1.0f);
            z2 = false;
            mzcVar2.M = false;
            mzcVar2.N = 0L;
            mzcVar2.m0 = z2;
            boolean z7 = !Q3 && i2 == 2;
            z3 = !Q3 && i2 == 1;
            if (mzcVar2.h0 && Q3 && i2 == 0) {
                mzcVar2.l();
                mzcVar2.p();
                mzcVar2.t = 18.0f;
                mzcVar2.u.f();
                li2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    gnVar.e(true, 1.0f);
                    mzcVar2.M = false;
                    mzcVar2.N = 0L;
                }
            } else {
                if (!mzcVar2.h0) {
                    mzcVar2.P = SystemClock.elapsedRealtime();
                }
                gnVar.e(true, 0.0f);
                mzcVar2.M = false;
                z4 = z7;
                mzcVar2.N = 0L;
            }
            mzcVar2.w();
            mzcVar2.h0 = z3;
            mzcVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                kzc kzcVar = mzcVar2.d0;
                if (kzcVar != null && mzcVar2.e0 == 0 && !kzcVar.d() && !mzcVar2.d0.c()) {
                    mzcVar2.d0.a();
                    li2Var.invalidate();
                }
            } else {
                mzcVar2.n();
                kzc kzcVar2 = mzcVar2.d0;
                kzcVar2.v = 0L;
                if (kzcVar2.d() || mzcVar2.d0.c()) {
                    kzc kzcVar3 = mzcVar2.d0;
                    kzcVar3.b = -1L;
                    kzcVar3.c = -1L;
                }
                li2Var.invalidate();
            }
            int u0 = !z4 ? cyb.u0(cyb.k7, mzcVar2.b) : Q3 ? -15352320 : -11814402;
            boolean z8 = z4;
            mzcVar2.y0 = z8;
            i = mzcVar2.U;
            if (i != 0) {
                mzcVar2.V = u0;
                mzcVar2.U = u0;
                mzcVar2.T = u0;
            } else if (u0 != i) {
                mzcVar2.T = mzcVar2.V;
                mzcVar2.U = u0;
                mzcVar2.J.e(true, 0.0f);
                li2Var.invalidate();
            }
            String M02 = !z8 ? hi6.M0(2131742450, null) : Q3 ? hi6.M0(2131742448, null) : hi6.M0(2131742449, null);
            jzc jzcVar = mzcVar2.I;
            if (z3) {
                jzcVar.i(10, M02);
            } else {
                jzcVar.h(10, M02, true);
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
            mzcVar2.n0 = new tub(spannableStringBuilder, 16.0f, bm.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = u1d.f(u1d.d(str.toUpperCase(locale)));
            tub tubVar = new tub("", 9.3f, bm.q1("fonts/rmono.ttf"));
            tubVar.l(2);
            mzcVar2.o0 = tubVar;
            tubVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                tub tubVar2 = new tub("", 10.0f, Typeface.create(bm.q1("fonts/rmono.ttf"), 1));
                mzcVar2.p0 = tubVar2;
                tubVar2.p(TextUtils.ellipsize(bm.M2(M0.toUpperCase(locale)), mzcVar2.p0.a, ((int) mzcVar2.getWidth()) - bm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                mzcVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                tub tubVar3 = new tub("", 12.0f, null);
                tubVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                tubVar3.a();
                tubVar3.o(bm.M(184.0f));
                mzcVar2.q0 = tubVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !mzcVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    vwb vwbVar = new vwb();
                    vwbVar.a |= 256;
                    spannableStringBuilder2.setSpan(new wwb(vwbVar, 0), 0, spannableStringBuilder2.length(), 33);
                    mzcVar2.q0.p(spannableStringBuilder2);
                    cza.c(li2Var, mzcVar2.q0.b, stack, arrayList);
                    mzcVar2.u(mzcVar2.e);
                } else {
                    tubVar3.p(qy3.m(tL_messageActionGramTransfer.comment, tubVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                mzcVar2.q0 = null;
            }
            this.F0 = ab7Var.k.send_state;
            return this.E0;
        }
        z2 = false;
        mzcVar2.m0 = z2;
        if (Q3) {
        }
        if (Q3) {
        }
        if (mzcVar2.h0) {
            mzcVar2.l();
            mzcVar2.p();
            mzcVar2.t = 18.0f;
            mzcVar2.u.f();
            li2Var.invalidate();
        }
        if (z3) {
        }
        mzcVar2.w();
        mzcVar2.h0 = z3;
        mzcVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        mzcVar2.y0 = z82;
        i = mzcVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        jzc jzcVar2 = mzcVar2.I;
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
        mzcVar2.n0 = new tub(spannableStringBuilder, 16.0f, bm.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = u1d.f(u1d.d(str2.toUpperCase(locale2)));
        tub tubVar4 = new tub("", 9.3f, bm.q1("fonts/rmono.ttf"));
        tubVar4.l(2);
        mzcVar2.o0 = tubVar4;
        tubVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.F0 = ab7Var.k.send_state;
        return this.E0;
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        return q8Var != null && q8Var == this.E0;
    }

    public final boolean m0(float f, float f2, oo1 oo1Var) {
        ab7 messageObject = getMessageObject();
        if (l0() && !messageObject.Q3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                mzc mzcVar = this.E0;
                db9 db9Var = mzcVar.l;
                if (mzcVar.i0 && mzcVar.j0 == null) {
                    mzcVar.i0 = false;
                    mzcVar.k0 = oo1Var;
                    mzcVar.K.e(true, 0.0f);
                    mzcVar.M = false;
                    mzcVar.N = 0L;
                    mzcVar.l();
                    mzcVar.p();
                    mzcVar.t = 18.0f;
                    mzcVar.u.f();
                    db9Var.P(true, 0.0f);
                    db9Var.start();
                    mzcVar.H = true;
                    float f4 = mzcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    mzcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    mzcVar.j0.setInterpolator(f73.h);
                    mzcVar.j0.addUpdateListener(new yn1(mzcVar, f4, (byte) 8));
                    mzcVar.j0.addListener(new zwc(mzcVar, (byte) 3));
                    mzcVar.j0.start();
                    mzcVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    zl7.a0(getCurrentAccount()).c2(ab7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(getCurrentAccount()).b(this, rv7.e4);
    }

    @Override // fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(getCurrentAccount()).n(this, rv7.e4);
    }

    @Override // lm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mzc mzcVar = this.E0;
        lzc lzcVar = mzcVar == null ? null : mzcVar.m;
        if (lzcVar != null) {
            lzcVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override // lm1, android.view.View
    public final void onMeasure(int i, int i2) {
        mzc mzcVar = this.E0;
        lzc lzcVar = mzcVar == null ? null : mzcVar.m;
        if (lzcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30);
            lzcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // lm1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        mzc mzcVar = this.E0;
        if (mzcVar != null) {
            mzcVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override // fa2, lm1
    public final void w(ab7 ab7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.w(ab7Var, z, z2);
        mzc mzcVar = this.E0;
        if (mzcVar != null) {
            li2 li2Var = mzcVar.a;
            mzcVar.n = z;
            boolean z3 = true;
            if (z && mzcVar.m == null && !mzcVar.o && ct8.B(li2Var) && goa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                lzc lzcVar = new lzc(mzcVar, li2Var.getContext(), new izc(mzcVar, (byte) 1));
                mzcVar.m = lzcVar;
                li2Var.addView(lzcVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            lzc lzcVar2 = mzcVar.m;
            if (lzcVar2 != null) {
                lzcVar2.setVisibility((!z || mzcVar.o) ? 8 : 0);
                lzc lzcVar3 = mzcVar.m;
                if (z && !mzcVar.o) {
                    z3 = false;
                }
                lzcVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            mzcVar.o();
            mzcVar.s();
        }
    }
}
