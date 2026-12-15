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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class li2 extends fa2 {
    public qzc E0;
    public int F0;
    public float G0;

    @Override // fa2, lm1
    public final void I(Canvas canvas) {
        if (l0()) {
            k0();
            qzc qzcVar = this.E0;
            float f = (this.J / 2.0f) + this.z0;
            float paddingTop = this.A0 + getPaddingTop();
            qzcVar.p = f;
            qzcVar.q = paddingTop;
        }
        super.I(canvas);
    }

    @Override // lm1
    public final CharSequence R(db7 db7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) db7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return ki6.V(null, null, 2131742445, bn.cloneSpans(db7Var.v), q);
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

    @Override // fa2, lm1, qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != uv7.e4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (l0()) {
            this.s0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // lm1
    public final void e0(db7 db7Var, boolean z) {
        if (db7Var == null) {
            return;
        }
        db7 messageObject = getMessageObject();
        if (messageObject != db7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = db7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.F0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != db7Var && messageObject.m1 == db7Var.m1 && l0()) {
            db7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.e0(db7Var, z || z2);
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

    @Override // fa2, lm1, br5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public va7 getCurrentPosition() {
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

    @Override // fa2, lm1, br5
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
    public final q8 j0(db7 db7Var, boolean z) {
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
            qzc qzcVar = new qzc(this, getResourcesProvider());
            this.E0 = qzcVar;
            qzcVar.s0 = new ki2(this, b);
            qzcVar.u(this.x.j);
        }
        oj7 s1 = oj7.s1(getCurrentAccount());
        long n = si3.n(db7Var.k.peer_id);
        String M0 = wlc.C(n) ? ki6.M0(2131742442, null) : db7Var.k.peer_id == null ? null : si3.l(s1.b2(n));
        qzc qzcVar2 = this.E0;
        boolean Q3 = db7Var.Q3();
        TLRPC.Message message = db7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = qzcVar2.d;
        li2 li2Var = qzcVar2.a;
        gn gnVar = qzcVar2.K;
        tl tlVar = qzcVar2.u0;
        ArrayList arrayList = qzcVar2.c;
        if (z) {
            qzcVar2.o();
            qzcVar2.M = false;
            qzcVar2.N = 0L;
            qzcVar2.h0 = false;
            qzcVar2.s();
            pza pzaVar = qzcVar2.Z;
            if (pzaVar != null) {
                pzaVar.d();
                qzcVar2.Z = null;
            }
            qzcVar2.a0 = 1.0f;
            li2Var.invalidate();
            if (li2Var.getParent() instanceof View) {
                ((View) li2Var.getParent()).invalidate();
            }
            qzcVar2.t();
            qzcVar2.R = 0.0f;
            qzcVar2.S = 0L;
            qzcVar2.l.stop();
            qzcVar2.H = false;
        }
        qzcVar2.g0 = Q3;
        qzcVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (Q3 || z5) ? false : true;
        qzcVar2.i0 = z6;
        if (z6) {
            gnVar.e(true, 0.0f);
            qzcVar2.M = false;
            qzcVar2.N = 0L;
        } else if (z) {
            gnVar.e(true, 1.0f);
            z2 = false;
            qzcVar2.M = false;
            qzcVar2.N = 0L;
            qzcVar2.m0 = z2;
            boolean z7 = !Q3 && i2 == 2;
            z3 = !Q3 && i2 == 1;
            if (qzcVar2.h0 && Q3 && i2 == 0) {
                qzcVar2.l();
                qzcVar2.p();
                qzcVar2.t = 18.0f;
                qzcVar2.u.f();
                li2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    gnVar.e(true, 1.0f);
                    qzcVar2.M = false;
                    qzcVar2.N = 0L;
                }
            } else {
                if (!qzcVar2.h0) {
                    qzcVar2.P = SystemClock.elapsedRealtime();
                }
                gnVar.e(true, 0.0f);
                qzcVar2.M = false;
                z4 = z7;
                qzcVar2.N = 0L;
            }
            qzcVar2.w();
            qzcVar2.h0 = z3;
            qzcVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                ozc ozcVar = qzcVar2.d0;
                if (ozcVar != null && qzcVar2.e0 == 0 && !ozcVar.d() && !qzcVar2.d0.c()) {
                    qzcVar2.d0.a();
                    li2Var.invalidate();
                }
            } else {
                qzcVar2.n();
                ozc ozcVar2 = qzcVar2.d0;
                ozcVar2.v = 0L;
                if (ozcVar2.d() || qzcVar2.d0.c()) {
                    ozc ozcVar3 = qzcVar2.d0;
                    ozcVar3.b = -1L;
                    ozcVar3.c = -1L;
                }
                li2Var.invalidate();
            }
            int u0 = !z4 ? gyb.u0(gyb.k7, qzcVar2.b) : Q3 ? -15352320 : -11814402;
            boolean z8 = z4;
            qzcVar2.y0 = z8;
            i = qzcVar2.U;
            if (i != 0) {
                qzcVar2.V = u0;
                qzcVar2.U = u0;
                qzcVar2.T = u0;
            } else if (u0 != i) {
                qzcVar2.T = qzcVar2.V;
                qzcVar2.U = u0;
                qzcVar2.J.e(true, 0.0f);
                li2Var.invalidate();
            }
            String M02 = !z8 ? ki6.M0(2131742450, null) : Q3 ? ki6.M0(2131742448, null) : ki6.M0(2131742449, null);
            nzc nzcVar = qzcVar2.I;
            if (z3) {
                nzcVar.i(10, M02);
            } else {
                nzcVar.h(10, M02, true);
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
            qzcVar2.n0 = new xub(spannableStringBuilder, 16.0f, bm.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = y1d.f(y1d.d(str.toUpperCase(locale)));
            xub xubVar = new xub("", 9.3f, bm.q1("fonts/rmono.ttf"));
            xubVar.l(2);
            qzcVar2.o0 = xubVar;
            xubVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                xub xubVar2 = new xub("", 10.0f, Typeface.create(bm.q1("fonts/rmono.ttf"), 1));
                qzcVar2.p0 = xubVar2;
                xubVar2.p(TextUtils.ellipsize(bm.M2(M0.toUpperCase(locale)), qzcVar2.p0.a, ((int) qzcVar2.getWidth()) - bm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                qzcVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                xub xubVar3 = new xub("", 12.0f, null);
                xubVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                xubVar3.a();
                xubVar3.o(bm.M(184.0f));
                qzcVar2.q0 = xubVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !qzcVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    zwb zwbVar = new zwb();
                    zwbVar.a |= 256;
                    spannableStringBuilder2.setSpan(new axb(zwbVar, 0), 0, spannableStringBuilder2.length(), 33);
                    qzcVar2.q0.p(spannableStringBuilder2);
                    fza.c(li2Var, qzcVar2.q0.b, stack, arrayList);
                    qzcVar2.u(qzcVar2.e);
                } else {
                    xubVar3.p(ry3.m(tL_messageActionGramTransfer.comment, xubVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                qzcVar2.q0 = null;
            }
            this.F0 = db7Var.k.send_state;
            return this.E0;
        }
        z2 = false;
        qzcVar2.m0 = z2;
        if (Q3) {
        }
        if (Q3) {
        }
        if (qzcVar2.h0) {
            qzcVar2.l();
            qzcVar2.p();
            qzcVar2.t = 18.0f;
            qzcVar2.u.f();
            li2Var.invalidate();
        }
        if (z3) {
        }
        qzcVar2.w();
        qzcVar2.h0 = z3;
        qzcVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        qzcVar2.y0 = z82;
        i = qzcVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        nzc nzcVar2 = qzcVar2.I;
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
        qzcVar2.n0 = new xub(spannableStringBuilder, 16.0f, bm.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = y1d.f(y1d.d(str2.toUpperCase(locale2)));
        xub xubVar4 = new xub("", 9.3f, bm.q1("fonts/rmono.ttf"));
        xubVar4.l(2);
        qzcVar2.o0 = xubVar4;
        xubVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.F0 = db7Var.k.send_state;
        return this.E0;
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        return q8Var != null && q8Var == this.E0;
    }

    public final boolean m0(float f, float f2, oo1 oo1Var) {
        db7 messageObject = getMessageObject();
        if (l0() && !messageObject.Q3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                qzc qzcVar = this.E0;
                gb9 gb9Var = qzcVar.l;
                if (qzcVar.i0 && qzcVar.j0 == null) {
                    qzcVar.i0 = false;
                    qzcVar.k0 = oo1Var;
                    qzcVar.K.e(true, 0.0f);
                    qzcVar.M = false;
                    qzcVar.N = 0L;
                    qzcVar.l();
                    qzcVar.p();
                    qzcVar.t = 18.0f;
                    qzcVar.u.f();
                    gb9Var.P(true, 0.0f);
                    gb9Var.start();
                    qzcVar.H = true;
                    float f4 = qzcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    qzcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    qzcVar.j0.setInterpolator(f73.h);
                    qzcVar.j0.addUpdateListener(new yn1(qzcVar, f4, (byte) 8));
                    qzcVar.j0.addListener(new exc(qzcVar, (byte) 3));
                    qzcVar.j0.start();
                    qzcVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    cm7.a0(getCurrentAccount()).c2(db7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(getCurrentAccount()).b(this, uv7.e4);
    }

    @Override // fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(getCurrentAccount()).n(this, uv7.e4);
    }

    @Override // lm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        qzc qzcVar = this.E0;
        pzc pzcVar = qzcVar == null ? null : qzcVar.m;
        if (pzcVar != null) {
            pzcVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override // lm1, android.view.View
    public final void onMeasure(int i, int i2) {
        qzc qzcVar = this.E0;
        pzc pzcVar = qzcVar == null ? null : qzcVar.m;
        if (pzcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30);
            pzcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // lm1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        qzc qzcVar = this.E0;
        if (qzcVar != null) {
            qzcVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override // fa2, lm1
    public final void w(db7 db7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.w(db7Var, z, z2);
        qzc qzcVar = this.E0;
        if (qzcVar != null) {
            li2 li2Var = qzcVar.a;
            qzcVar.n = z;
            boolean z3 = true;
            if (z && qzcVar.m == null && !qzcVar.o && ft8.B(li2Var) && joa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                pzc pzcVar = new pzc(qzcVar, li2Var.getContext(), new mzc(qzcVar, (byte) 1));
                qzcVar.m = pzcVar;
                li2Var.addView(pzcVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            pzc pzcVar2 = qzcVar.m;
            if (pzcVar2 != null) {
                pzcVar2.setVisibility((!z || qzcVar.o) ? 8 : 0);
                pzc pzcVar3 = qzcVar.m;
                if (z && !qzcVar.o) {
                    z3 = false;
                }
                pzcVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            qzcVar.o();
            qzcVar.s();
        }
    }
}
