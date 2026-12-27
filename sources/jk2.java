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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jk2 extends bc2 {
    public tve H0;
    public int I0;
    public float J0;

    @Override // bc2, zn1
    public final void C(Canvas canvas) {
        if (l0()) {
            k0();
            tve tveVar = this.H0;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = this.D0 + getPaddingTop();
            tveVar.p = f;
            tveVar.q = paddingTop;
        }
        super.C(canvas);
    }

    @Override // zn1
    public final CharSequence L(vh7 vh7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((TLRPC.TL_messageActionGramTransfer) vh7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return qo6.V(null, null, 2131742334, ao.cloneSpans(vh7Var.v), s);
    }

    @Override // bc2, zn1
    public final int W() {
        return -1;
    }

    @Override // bc2, zn1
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

    @Override // zn1
    public final void c0(vh7 vh7Var, boolean z) {
        if (vh7Var == null) {
            return;
        }
        vh7 messageObject = getMessageObject();
        if (messageObject != vh7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = vh7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.I0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != vh7Var && messageObject.m1 == vh7Var.m1 && l0()) {
            vh7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.c0(vh7Var, z || z2);
    }

    @Override // bc2, zn1, a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.i4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (l0()) {
            this.v0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // bc2, zn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // zn1
    public int getCardExtraHeight() {
        if (l0()) {
            return an.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override // bc2, zn1, rw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // bc2, zn1
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override // zn1
    public xd2 getItemType() {
        return xd2.L;
    }

    @Override // bc2, zn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // bc2, zn1, rw5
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
    @Override // bc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8 j0(vh7 vh7Var, boolean z) {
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
            tve tveVar = new tve(this, getResourcesProvider());
            this.H0 = tveVar;
            tveVar.s0 = new ik2(this, b);
            tveVar.u(this.x.j);
        }
        kq7 w1 = kq7.w1(getCurrentAccount());
        long n = dm3.n(vh7Var.k.peer_id);
        String M0 = zfe.C(n) ? qo6.M0(2131742331, null) : vh7Var.k.peer_id == null ? null : dm3.l(w1.f2(n));
        tve tveVar2 = this.H0;
        boolean a4 = vh7Var.a4();
        TLRPC.Message message = vh7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = tveVar2.d;
        jk2 jk2Var = tveVar2.a;
        go goVar = tveVar2.K;
        sm smVar = tveVar2.u0;
        ArrayList arrayList = tveVar2.c;
        if (z) {
            tveVar2.o();
            tveVar2.M = false;
            tveVar2.N = 0L;
            tveVar2.h0 = false;
            tveVar2.s();
            z8b z8bVar = tveVar2.Z;
            if (z8bVar != null) {
                z8bVar.d();
                tveVar2.Z = null;
            }
            tveVar2.a0 = 1.0f;
            jk2Var.invalidate();
            if (jk2Var.getParent() instanceof View) {
                ((View) jk2Var.getParent()).invalidate();
            }
            tveVar2.t();
            tveVar2.R = 0.0f;
            tveVar2.S = 0L;
            tveVar2.l.stop();
            tveVar2.H = false;
        }
        tveVar2.g0 = a4;
        tveVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (a4 || z5) ? false : true;
        tveVar2.i0 = z6;
        if (z6) {
            goVar.f(true, 0.0f);
            tveVar2.M = false;
            tveVar2.N = 0L;
        } else if (z) {
            goVar.f(true, 1.0f);
            z2 = false;
            tveVar2.M = false;
            tveVar2.N = 0L;
            tveVar2.m0 = z2;
            boolean z7 = !a4 && i2 == 2;
            z3 = !a4 && i2 == 1;
            if (tveVar2.h0 && a4 && i2 == 0) {
                tveVar2.l();
                tveVar2.p();
                tveVar2.t = 18.0f;
                tveVar2.u.f();
                jk2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    goVar.f(true, 1.0f);
                    tveVar2.M = false;
                    tveVar2.N = 0L;
                }
            } else {
                if (!tveVar2.h0) {
                    tveVar2.P = SystemClock.elapsedRealtime();
                }
                goVar.f(true, 0.0f);
                tveVar2.M = false;
                z4 = z7;
                tveVar2.N = 0L;
            }
            tveVar2.w();
            tveVar2.h0 = z3;
            tveVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                rve rveVar = tveVar2.d0;
                if (rveVar != null && tveVar2.e0 == 0 && !rveVar.d() && !tveVar2.d0.c()) {
                    tveVar2.d0.a();
                    jk2Var.invalidate();
                }
            } else {
                tveVar2.n();
                rve rveVar2 = tveVar2.d0;
                rveVar2.v = 0L;
                if (rveVar2.d() || tveVar2.d0.c()) {
                    rve rveVar3 = tveVar2.d0;
                    rveVar3.b = -1L;
                    rveVar3.c = -1L;
                }
                jk2Var.invalidate();
            }
            int u0 = !z4 ? ord.u0(ord.k7, tveVar2.b) : a4 ? -15352320 : -11814402;
            boolean z8 = z4;
            tveVar2.y0 = z8;
            i = tveVar2.U;
            if (i != 0) {
                tveVar2.V = u0;
                tveVar2.U = u0;
                tveVar2.T = u0;
            } else if (u0 != i) {
                tveVar2.T = tveVar2.V;
                tveVar2.U = u0;
                tveVar2.J.f(true, 0.0f);
                jk2Var.invalidate();
            }
            String M02 = !z8 ? qo6.M0(2131742339, null) : a4 ? qo6.M0(2131742337, null) : qo6.M0(2131742338, null);
            qve qveVar = tveVar2.I;
            if (z3) {
                qveVar.i(10, M02);
            } else {
                qveVar.h(10, M02, true);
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
            spannableStringBuilder = new SpannableStringBuilder(c.r("Grams", w, 2131749149));
            spanStart = spannableStringBuilder.getSpanStart(obj);
            spanEnd = spannableStringBuilder.getSpanEnd(obj);
            spannableStringBuilder.removeSpan(obj);
            if (spanStart > 0) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(smVar), 0, spanStart, 33);
            }
            if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(smVar), spanEnd, spannableStringBuilder.length(), 33);
            }
            tveVar2.n0 = new eod(spannableStringBuilder, 16.0f, an.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = cye.f(cye.d(str.toUpperCase(locale)));
            eod eodVar = new eod("", 9.3f, an.r1("fonts/rmono.ttf"));
            eodVar.l(2);
            tveVar2.o0 = eodVar;
            eodVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                eod eodVar2 = new eod("", 10.0f, Typeface.create(an.r1("fonts/rmono.ttf"), 1));
                tveVar2.p0 = eodVar2;
                eodVar2.p(TextUtils.ellipsize(an.O2(M0.toUpperCase(locale)), tveVar2.p0.a, ((int) tveVar2.getWidth()) - an.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                tveVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                eod eodVar3 = new eod("", 12.0f, null);
                eodVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                eodVar3.a();
                eodVar3.o(an.M(184.0f));
                tveVar2.q0 = eodVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !tveVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    gqd gqdVar = new gqd();
                    gqdVar.a |= 256;
                    spannableStringBuilder2.setSpan(new hqd(gqdVar, 0), 0, spannableStringBuilder2.length(), 33);
                    tveVar2.q0.p(spannableStringBuilder2);
                    r8b.c(jk2Var, tveVar2.q0.b, stack, arrayList);
                    tveVar2.u(tveVar2.e);
                } else {
                    eodVar3.p(p24.m(tL_messageActionGramTransfer.comment, eodVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                tveVar2.q0 = null;
            }
            this.I0 = vh7Var.k.send_state;
            return this.H0;
        }
        z2 = false;
        tveVar2.m0 = z2;
        if (a4) {
        }
        if (a4) {
        }
        if (tveVar2.h0) {
            tveVar2.l();
            tveVar2.p();
            tveVar2.t = 18.0f;
            tveVar2.u.f();
            jk2Var.invalidate();
        }
        if (z3) {
        }
        tveVar2.w();
        tveVar2.h0 = z3;
        tveVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        tveVar2.y0 = z82;
        i = tveVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        qve qveVar2 = tveVar2.I;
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
        spannableStringBuilder = new SpannableStringBuilder(c.r("Grams", w2, 2131749149));
        spanStart = spannableStringBuilder.getSpanStart(obj2);
        spanEnd = spannableStringBuilder.getSpanEnd(obj2);
        spannableStringBuilder.removeSpan(obj2);
        if (spanStart > 0) {
        }
        if (spanEnd >= 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(smVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        tveVar2.n0 = new eod(spannableStringBuilder, 16.0f, an.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = cye.f(cye.d(str2.toUpperCase(locale2)));
        eod eodVar4 = new eod("", 9.3f, an.r1("fonts/rmono.ttf"));
        eodVar4.l(2);
        tveVar2.o0 = eodVar4;
        eodVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.I0 = vh7Var.k.send_state;
        return this.H0;
    }

    public final boolean l0() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var == this.H0;
    }

    public final boolean m0(float f, float f2, bq1 bq1Var) {
        vh7 messageObject = getMessageObject();
        if (l0() && !messageObject.a4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + an.M(140.0f) <= f2) {
                tve tveVar = this.H0;
                qj9 qj9Var = tveVar.l;
                if (tveVar.i0 && tveVar.j0 == null) {
                    tveVar.i0 = false;
                    tveVar.k0 = bq1Var;
                    tveVar.K.f(true, 0.0f);
                    tveVar.M = false;
                    tveVar.N = 0L;
                    tveVar.l();
                    tveVar.p();
                    tveVar.t = 18.0f;
                    tveVar.u.f();
                    qj9Var.P(true, 0.0f);
                    qj9Var.start();
                    tveVar.H = true;
                    float f4 = tveVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    tveVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    tveVar.j0.setInterpolator(d93.h);
                    tveVar.j0.addUpdateListener(new lp1(tveVar, f4, (byte) 9));
                    tveVar.j0.addListener(new dqe(tveVar, (byte) 6));
                    tveVar.j0.start();
                    tveVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    at7.b0(getCurrentAccount()).d2(vh7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // bc2, zn1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(getCurrentAccount()).b(this, e38.i4);
    }

    @Override // bc2, zn1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(getCurrentAccount()).n(this, e38.i4);
    }

    @Override // zn1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tve tveVar = this.H0;
        sve sveVar = tveVar == null ? null : tveVar.m;
        if (sveVar != null) {
            sveVar.layout(0, 0, an.M(42.0f), an.M(42.0f));
        }
    }

    @Override // zn1, android.view.View
    public final void onMeasure(int i, int i2) {
        tve tveVar = this.H0;
        sve sveVar = tveVar == null ? null : tveVar.m;
        if (sveVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(42.0f), TLObject.FLAG_30);
            sveVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // bc2, zn1
    public final void r(vh7 vh7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.r(vh7Var, z, z2);
        tve tveVar = this.H0;
        if (tveVar != null) {
            jk2 jk2Var = tveVar.a;
            tveVar.n = z;
            boolean z3 = true;
            if (z && tveVar.m == null && !tveVar.o && g19.B(jk2Var) && pxa.o() != 0 && (activityManager = (ActivityManager) jk2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                sve sveVar = new sve(tveVar, jk2Var.getContext(), new pve(tveVar, (byte) 1));
                tveVar.m = sveVar;
                jk2Var.addView(sveVar, new ViewGroup.LayoutParams(an.M(42.0f), an.M(42.0f)));
            }
            sve sveVar2 = tveVar.m;
            if (sveVar2 != null) {
                sveVar2.setVisibility((!z || tveVar.o) ? 8 : 0);
                sve sveVar3 = tveVar.m;
                if (z && !tveVar.o) {
                    z3 = false;
                }
                sveVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            tveVar.o();
            tveVar.s();
        }
    }

    @Override // zn1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        tve tveVar = this.H0;
        if (tveVar != null) {
            tveVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }
}
