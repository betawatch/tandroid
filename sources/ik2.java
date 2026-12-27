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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ik2 extends ac2 {
    public fue H0;
    public int I0;
    public float J0;

    @Override // ac2, yn1
    public final void C(Canvas canvas) {
        if (l0()) {
            k0();
            fue fueVar = this.H0;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = this.D0 + getPaddingTop();
            fueVar.p = f;
            fueVar.q = paddingTop;
        }
        super.C(canvas);
    }

    @Override // yn1
    public final CharSequence L(hh7 hh7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((TLRPC.TL_messageActionGramTransfer) hh7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return oo6.V(null, null, 2131742334, ao.cloneSpans(hh7Var.v), s);
    }

    @Override // ac2, yn1
    public final int W() {
        return -1;
    }

    @Override // ac2, yn1
    public final boolean Y(MotionEvent motionEvent, boolean z) {
        if (!super.Y(motionEvent, z)) {
            return false;
        }
        if (this.H0.x == -1) {
            return true;
        }
        k();
        return true;
    }

    @Override // yn1
    public final void c0(hh7 hh7Var, boolean z) {
        if (hh7Var == null) {
            return;
        }
        hh7 messageObject = getMessageObject();
        if (messageObject != hh7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = hh7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.I0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != hh7Var && messageObject.m1 == hh7Var.m1 && l0()) {
            hh7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.c0(hh7Var, z || z2);
    }

    @Override // ac2, yn1, m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != q28.i4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (l0()) {
            this.v0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // ac2, yn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // yn1
    public int getCardExtraHeight() {
        if (l0()) {
            return an.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override // ac2, yn1, pw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ac2, yn1
    public zg7 getCurrentPosition() {
        return null;
    }

    @Override // yn1
    public wd2 getItemType() {
        return wd2.L;
    }

    @Override // ac2, yn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ac2, yn1, pw5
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
    @Override // ac2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8 j0(hh7 hh7Var, boolean z) {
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
            fue fueVar = new fue(this, getResourcesProvider());
            this.H0 = fueVar;
            fueVar.s0 = new hk2(this, b);
            fueVar.u(this.x.j);
        }
        wp7 w1 = wp7.w1(getCurrentAccount());
        long n = cm3.n(hh7Var.k.peer_id);
        String M0 = nee.C(n) ? oo6.M0(2131742331, null) : hh7Var.k.peer_id == null ? null : cm3.l(w1.f2(n));
        fue fueVar2 = this.H0;
        boolean a4 = hh7Var.a4();
        TLRPC.Message message = hh7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = fueVar2.d;
        ik2 ik2Var = fueVar2.a;
        go goVar = fueVar2.K;
        sm smVar = fueVar2.u0;
        ArrayList arrayList = fueVar2.c;
        if (z) {
            fueVar2.o();
            fueVar2.M = false;
            fueVar2.N = 0L;
            fueVar2.h0 = false;
            fueVar2.s();
            a8b a8bVar = fueVar2.Z;
            if (a8bVar != null) {
                a8bVar.d();
                fueVar2.Z = null;
            }
            fueVar2.a0 = 1.0f;
            ik2Var.invalidate();
            if (ik2Var.getParent() instanceof View) {
                ((View) ik2Var.getParent()).invalidate();
            }
            fueVar2.t();
            fueVar2.R = 0.0f;
            fueVar2.S = 0L;
            fueVar2.l.stop();
            fueVar2.H = false;
        }
        fueVar2.g0 = a4;
        fueVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (a4 || z5) ? false : true;
        fueVar2.i0 = z6;
        if (z6) {
            goVar.f(true, 0.0f);
            fueVar2.M = false;
            fueVar2.N = 0L;
        } else if (z) {
            goVar.f(true, 1.0f);
            z2 = false;
            fueVar2.M = false;
            fueVar2.N = 0L;
            fueVar2.m0 = z2;
            boolean z7 = !a4 && i2 == 2;
            z3 = !a4 && i2 == 1;
            if (fueVar2.h0 && a4 && i2 == 0) {
                fueVar2.l();
                fueVar2.p();
                fueVar2.t = 18.0f;
                fueVar2.u.f();
                ik2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    goVar.f(true, 1.0f);
                    fueVar2.M = false;
                    fueVar2.N = 0L;
                }
            } else {
                if (!fueVar2.h0) {
                    fueVar2.P = SystemClock.elapsedRealtime();
                }
                goVar.f(true, 0.0f);
                fueVar2.M = false;
                z4 = z7;
                fueVar2.N = 0L;
            }
            fueVar2.w();
            fueVar2.h0 = z3;
            fueVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                due dueVar = fueVar2.d0;
                if (dueVar != null && fueVar2.e0 == 0 && !dueVar.d() && !fueVar2.d0.c()) {
                    fueVar2.d0.a();
                    ik2Var.invalidate();
                }
            } else {
                fueVar2.n();
                due dueVar2 = fueVar2.d0;
                dueVar2.v = 0L;
                if (dueVar2.d() || fueVar2.d0.c()) {
                    due dueVar3 = fueVar2.d0;
                    dueVar3.b = -1L;
                    dueVar3.c = -1L;
                }
                ik2Var.invalidate();
            }
            int u0 = !z4 ? fqd.u0(fqd.k7, fueVar2.b) : a4 ? -15352320 : -11814402;
            boolean z8 = z4;
            fueVar2.y0 = z8;
            i = fueVar2.U;
            if (i != 0) {
                fueVar2.V = u0;
                fueVar2.U = u0;
                fueVar2.T = u0;
            } else if (u0 != i) {
                fueVar2.T = fueVar2.V;
                fueVar2.U = u0;
                fueVar2.J.f(true, 0.0f);
                ik2Var.invalidate();
            }
            String M02 = !z8 ? oo6.M0(2131742339, null) : a4 ? oo6.M0(2131742337, null) : oo6.M0(2131742338, null);
            cue cueVar = fueVar2.I;
            if (z3) {
                cueVar.i(10, M02);
            } else {
                cueVar.h(10, M02, true);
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
            fueVar2.n0 = new vmd(spannableStringBuilder, 16.0f, an.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = nwe.f(nwe.d(str.toUpperCase(locale)));
            vmd vmdVar = new vmd("", 9.3f, an.r1("fonts/rmono.ttf"));
            vmdVar.l(2);
            fueVar2.o0 = vmdVar;
            vmdVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                vmd vmdVar2 = new vmd("", 10.0f, Typeface.create(an.r1("fonts/rmono.ttf"), 1));
                fueVar2.p0 = vmdVar2;
                vmdVar2.p(TextUtils.ellipsize(an.O2(M0.toUpperCase(locale)), fueVar2.p0.a, ((int) fueVar2.getWidth()) - an.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                fueVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                vmd vmdVar3 = new vmd("", 12.0f, null);
                vmdVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                vmdVar3.a();
                vmdVar3.o(an.M(184.0f));
                fueVar2.q0 = vmdVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !fueVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    xod xodVar = new xod();
                    xodVar.a |= 256;
                    spannableStringBuilder2.setSpan(new yod(xodVar, 0), 0, spannableStringBuilder2.length(), 33);
                    fueVar2.q0.p(spannableStringBuilder2);
                    s7b.c(ik2Var, fueVar2.q0.b, stack, arrayList);
                    fueVar2.u(fueVar2.e);
                } else {
                    vmdVar3.p(o24.m(tL_messageActionGramTransfer.comment, vmdVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                fueVar2.q0 = null;
            }
            this.I0 = hh7Var.k.send_state;
            return this.H0;
        }
        z2 = false;
        fueVar2.m0 = z2;
        if (a4) {
        }
        if (a4) {
        }
        if (fueVar2.h0) {
            fueVar2.l();
            fueVar2.p();
            fueVar2.t = 18.0f;
            fueVar2.u.f();
            ik2Var.invalidate();
        }
        if (z3) {
        }
        fueVar2.w();
        fueVar2.h0 = z3;
        fueVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        fueVar2.y0 = z82;
        i = fueVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        cue cueVar2 = fueVar2.I;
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
        fueVar2.n0 = new vmd(spannableStringBuilder, 16.0f, an.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = nwe.f(nwe.d(str2.toUpperCase(locale2)));
        vmd vmdVar4 = new vmd("", 9.3f, an.r1("fonts/rmono.ttf"));
        vmdVar4.l(2);
        fueVar2.o0 = vmdVar4;
        vmdVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.I0 = hh7Var.k.send_state;
        return this.H0;
    }

    public final boolean l0() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var == this.H0;
    }

    public final boolean m0(float f, float f2, aq1 aq1Var) {
        hh7 messageObject = getMessageObject();
        if (l0() && !messageObject.a4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + an.M(140.0f) <= f2) {
                fue fueVar = this.H0;
                qi9 qi9Var = fueVar.l;
                if (fueVar.i0 && fueVar.j0 == null) {
                    fueVar.i0 = false;
                    fueVar.k0 = aq1Var;
                    fueVar.K.f(true, 0.0f);
                    fueVar.M = false;
                    fueVar.N = 0L;
                    fueVar.l();
                    fueVar.p();
                    fueVar.t = 18.0f;
                    fueVar.u.f();
                    qi9Var.P(true, 0.0f);
                    qi9Var.start();
                    fueVar.H = true;
                    float f4 = fueVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    fueVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    fueVar.j0.setInterpolator(c93.h);
                    fueVar.j0.addUpdateListener(new kp1(fueVar, f4, (byte) 9));
                    fueVar.j0.addListener(new ooe(fueVar, (byte) 6));
                    fueVar.j0.start();
                    fueVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    ms7.b0(getCurrentAccount()).d2(hh7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ac2, yn1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(getCurrentAccount()).b(this, q28.i4);
    }

    @Override // ac2, yn1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(getCurrentAccount()).n(this, q28.i4);
    }

    @Override // yn1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fue fueVar = this.H0;
        eue eueVar = fueVar == null ? null : fueVar.m;
        if (eueVar != null) {
            eueVar.layout(0, 0, an.M(42.0f), an.M(42.0f));
        }
    }

    @Override // yn1, android.view.View
    public final void onMeasure(int i, int i2) {
        fue fueVar = this.H0;
        eue eueVar = fueVar == null ? null : fueVar.m;
        if (eueVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(42.0f), TLObject.FLAG_30);
            eueVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // ac2, yn1
    public final void r(hh7 hh7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.r(hh7Var, z, z2);
        fue fueVar = this.H0;
        if (fueVar != null) {
            ik2 ik2Var = fueVar.a;
            fueVar.n = z;
            boolean z3 = true;
            if (z && fueVar.m == null && !fueVar.o && g09.B(ik2Var) && pwa.o() != 0 && (activityManager = (ActivityManager) ik2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                eue eueVar = new eue(fueVar, ik2Var.getContext(), new bue(fueVar, (byte) 1));
                fueVar.m = eueVar;
                ik2Var.addView(eueVar, new ViewGroup.LayoutParams(an.M(42.0f), an.M(42.0f)));
            }
            eue eueVar2 = fueVar.m;
            if (eueVar2 != null) {
                eueVar2.setVisibility((!z || fueVar.o) ? 8 : 0);
                eue eueVar3 = fueVar.m;
                if (z && !fueVar.o) {
                    z3 = false;
                }
                eueVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            fueVar.o();
            fueVar.s();
        }
    }

    @Override // yn1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        fue fueVar = this.H0;
        if (fueVar != null) {
            fueVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }
}
