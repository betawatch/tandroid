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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class qk2 extends hc2 {
    public cbd H0;
    public int I0;
    public float J0;

    @Override // hc2, do1
    public final void E(Canvas canvas) {
        if (k0()) {
            j0();
            cbd cbdVar = this.H0;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = this.D0 + getPaddingTop();
            cbdVar.p = f;
            cbdVar.q = paddingTop;
        }
        super.E(canvas);
    }

    @Override // do1
    public final CharSequence N(qh7 qh7Var) {
        if (!k0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((TLRPC.TL_messageActionGramTransfer) qh7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return uo6.V(null, null, 2131742334, co.cloneSpans(qh7Var.v), s);
    }

    @Override // hc2, do1
    public final int W() {
        return -1;
    }

    @Override // hc2, do1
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

    @Override // do1
    public final void c0(qh7 qh7Var, boolean z) {
        if (qh7Var == null) {
            return;
        }
        qh7 messageObject = getMessageObject();
        if (messageObject != qh7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = qh7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.I0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != qh7Var && messageObject.m1 == qh7Var.m1 && k0()) {
            qh7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.c0(qh7Var, z || z2);
    }

    @Override // hc2, do1, r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.i4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (k0()) {
            this.v0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // hc2, do1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // do1
    public int getCardExtraHeight() {
        if (k0()) {
            return cn.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override // hc2, do1, ww5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // hc2, do1
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override // do1
    public ee2 getItemType() {
        return ee2.L;
    }

    @Override // hc2, do1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // hc2, do1, ww5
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
    @Override // hc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8 i0(qh7 qh7Var, boolean z) {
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
            cbd cbdVar = new cbd(this, getResourcesProvider());
            this.H0 = cbdVar;
            cbdVar.s0 = new pk2(this, b);
            cbdVar.u(this.x.j);
        }
        cq7 w1 = cq7.w1(getCurrentAccount());
        long n = im3.n(qh7Var.k.peer_id);
        String M0 = lvc.C(n) ? uo6.M0(2131742331, null) : qh7Var.k.peer_id == null ? null : im3.l(w1.f2(n));
        cbd cbdVar2 = this.H0;
        boolean a4 = qh7Var.a4();
        TLRPC.Message message = qh7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = cbdVar2.d;
        qk2 qk2Var = cbdVar2.a;
        io ioVar = cbdVar2.K;
        um umVar = cbdVar2.u0;
        ArrayList arrayList = cbdVar2.c;
        if (z) {
            cbdVar2.o();
            cbdVar2.M = false;
            cbdVar2.N = 0L;
            cbdVar2.h0 = false;
            cbdVar2.s();
            h8b h8bVar = cbdVar2.Z;
            if (h8bVar != null) {
                h8bVar.d();
                cbdVar2.Z = null;
            }
            cbdVar2.a0 = 1.0f;
            qk2Var.invalidate();
            if (qk2Var.getParent() instanceof View) {
                ((View) qk2Var.getParent()).invalidate();
            }
            cbdVar2.t();
            cbdVar2.R = 0.0f;
            cbdVar2.S = 0L;
            cbdVar2.l.stop();
            cbdVar2.H = false;
        }
        cbdVar2.g0 = a4;
        cbdVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (a4 || z5) ? false : true;
        cbdVar2.i0 = z6;
        if (z6) {
            ioVar.f(true, 0.0f);
            cbdVar2.M = false;
            cbdVar2.N = 0L;
        } else if (z) {
            ioVar.f(true, 1.0f);
            z2 = false;
            cbdVar2.M = false;
            cbdVar2.N = 0L;
            cbdVar2.m0 = z2;
            boolean z7 = !a4 && i2 == 2;
            z3 = !a4 && i2 == 1;
            if (cbdVar2.h0 && a4 && i2 == 0) {
                cbdVar2.l();
                cbdVar2.p();
                cbdVar2.t = 18.0f;
                cbdVar2.u.f();
                qk2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    ioVar.f(true, 1.0f);
                    cbdVar2.M = false;
                    cbdVar2.N = 0L;
                }
            } else {
                if (!cbdVar2.h0) {
                    cbdVar2.P = SystemClock.elapsedRealtime();
                }
                ioVar.f(true, 0.0f);
                cbdVar2.M = false;
                z4 = z7;
                cbdVar2.N = 0L;
            }
            cbdVar2.w();
            cbdVar2.h0 = z3;
            cbdVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                abd abdVar = cbdVar2.d0;
                if (abdVar != null && cbdVar2.e0 == 0 && !abdVar.d() && !cbdVar2.d0.c()) {
                    cbdVar2.d0.a();
                    qk2Var.invalidate();
                }
            } else {
                cbdVar2.n();
                abd abdVar2 = cbdVar2.d0;
                abdVar2.v = 0L;
                if (abdVar2.d() || cbdVar2.d0.c()) {
                    abd abdVar3 = cbdVar2.d0;
                    abdVar3.b = -1L;
                    abdVar3.c = -1L;
                }
                qk2Var.invalidate();
            }
            int u0 = !z4 ? d7c.u0(d7c.k7, cbdVar2.b) : a4 ? -15352320 : -11814402;
            boolean z8 = z4;
            cbdVar2.y0 = z8;
            i = cbdVar2.U;
            if (i != 0) {
                cbdVar2.V = u0;
                cbdVar2.U = u0;
                cbdVar2.T = u0;
            } else if (u0 != i) {
                cbdVar2.T = cbdVar2.V;
                cbdVar2.U = u0;
                cbdVar2.J.f(true, 0.0f);
                qk2Var.invalidate();
            }
            String M02 = !z8 ? uo6.M0(2131742339, null) : a4 ? uo6.M0(2131742337, null) : uo6.M0(2131742338, null);
            zad zadVar = cbdVar2.I;
            if (z3) {
                zadVar.i(10, M02);
            } else {
                zadVar.h(10, M02, true);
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
                spannableStringBuilder.setSpan(CharacterStyle.wrap(umVar), 0, spanStart, 33);
            }
            if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(umVar), spanEnd, spannableStringBuilder.length(), 33);
            }
            cbdVar2.n0 = new t3c(spannableStringBuilder, 16.0f, cn.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = kdd.f(kdd.d(str.toUpperCase(locale)));
            t3c t3cVar = new t3c("", 9.3f, cn.r1("fonts/rmono.ttf"));
            t3cVar.l(2);
            cbdVar2.o0 = t3cVar;
            t3cVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                t3c t3cVar2 = new t3c("", 10.0f, Typeface.create(cn.r1("fonts/rmono.ttf"), 1));
                cbdVar2.p0 = t3cVar2;
                t3cVar2.p(TextUtils.ellipsize(cn.N2(M0.toUpperCase(locale)), cbdVar2.p0.a, ((int) cbdVar2.getWidth()) - cn.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                cbdVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                t3c t3cVar3 = new t3c("", 12.0f, null);
                t3cVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                t3cVar3.a();
                t3cVar3.o(cn.M(184.0f));
                cbdVar2.q0 = t3cVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !cbdVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    v5c v5cVar = new v5c();
                    v5cVar.a |= 256;
                    spannableStringBuilder2.setSpan(new w5c(v5cVar, 0), 0, spannableStringBuilder2.length(), 33);
                    cbdVar2.q0.p(spannableStringBuilder2);
                    z7b.c(qk2Var, cbdVar2.q0.b, stack, arrayList);
                    cbdVar2.u(cbdVar2.e);
                } else {
                    t3cVar3.p(s24.m(tL_messageActionGramTransfer.comment, t3cVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                cbdVar2.q0 = null;
            }
            this.I0 = qh7Var.k.send_state;
            return this.H0;
        }
        z2 = false;
        cbdVar2.m0 = z2;
        if (a4) {
        }
        if (a4) {
        }
        if (cbdVar2.h0) {
            cbdVar2.l();
            cbdVar2.p();
            cbdVar2.t = 18.0f;
            cbdVar2.u.f();
            qk2Var.invalidate();
        }
        if (z3) {
        }
        cbdVar2.w();
        cbdVar2.h0 = z3;
        cbdVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        cbdVar2.y0 = z82;
        i = cbdVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        zad zadVar2 = cbdVar2.I;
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
            spannableStringBuilder.setSpan(CharacterStyle.wrap(umVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        cbdVar2.n0 = new t3c(spannableStringBuilder, 16.0f, cn.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = kdd.f(kdd.d(str2.toUpperCase(locale2)));
        t3c t3cVar4 = new t3c("", 9.3f, cn.r1("fonts/rmono.ttf"));
        t3cVar4.l(2);
        cbdVar2.o0 = t3cVar4;
        t3cVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.I0 = qh7Var.k.send_state;
        return this.H0;
    }

    public final boolean k0() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var == this.H0;
    }

    public final boolean l0(float f, float f2, fq1 fq1Var) {
        qh7 messageObject = getMessageObject();
        if (k0() && !messageObject.a4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + cn.M(140.0f) <= f2) {
                cbd cbdVar = this.H0;
                vi9 vi9Var = cbdVar.l;
                if (cbdVar.i0 && cbdVar.j0 == null) {
                    cbdVar.i0 = false;
                    cbdVar.k0 = fq1Var;
                    cbdVar.K.f(true, 0.0f);
                    cbdVar.M = false;
                    cbdVar.N = 0L;
                    cbdVar.l();
                    cbdVar.p();
                    cbdVar.t = 18.0f;
                    cbdVar.u.f();
                    vi9Var.P(true, 0.0f);
                    vi9Var.start();
                    cbdVar.H = true;
                    float f4 = cbdVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    cbdVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    cbdVar.j0.setInterpolator(k93.h);
                    cbdVar.j0.addUpdateListener(new pp1(cbdVar, f4, (byte) 9));
                    cbdVar.j0.addListener(new e8d(cbdVar, (byte) 5));
                    cbdVar.j0.start();
                    cbdVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    qs7.a0(getCurrentAccount()).c2(qh7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hc2, do1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(getCurrentAccount()).b(this, v28.i4);
    }

    @Override // hc2, do1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(getCurrentAccount()).n(this, v28.i4);
    }

    @Override // do1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cbd cbdVar = this.H0;
        bbd bbdVar = cbdVar == null ? null : cbdVar.m;
        if (bbdVar != null) {
            bbdVar.layout(0, 0, cn.M(42.0f), cn.M(42.0f));
        }
    }

    @Override // do1, android.view.View
    public final void onMeasure(int i, int i2) {
        cbd cbdVar = this.H0;
        bbd bbdVar = cbdVar == null ? null : cbdVar.m;
        if (bbdVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), TLObject.FLAG_30);
            bbdVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // do1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        cbd cbdVar = this.H0;
        if (cbdVar != null) {
            cbdVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override // hc2, do1
    public final void t(qh7 qh7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.t(qh7Var, z, z2);
        cbd cbdVar = this.H0;
        if (cbdVar != null) {
            qk2 qk2Var = cbdVar.a;
            cbdVar.n = z;
            boolean z3 = true;
            if (z && cbdVar.m == null && !cbdVar.o && k09.B(qk2Var) && xwa.o() != 0 && (activityManager = (ActivityManager) qk2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                bbd bbdVar = new bbd(cbdVar, qk2Var.getContext(), new yad(cbdVar, (byte) 1));
                cbdVar.m = bbdVar;
                qk2Var.addView(bbdVar, new ViewGroup.LayoutParams(cn.M(42.0f), cn.M(42.0f)));
            }
            bbd bbdVar2 = cbdVar.m;
            if (bbdVar2 != null) {
                bbdVar2.setVisibility((!z || cbdVar.o) ? 8 : 0);
                bbd bbdVar3 = cbdVar.m;
                if (z && !cbdVar.o) {
                    z3 = false;
                }
                bbdVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            cbdVar.o();
            cbdVar.s();
        }
    }
}
