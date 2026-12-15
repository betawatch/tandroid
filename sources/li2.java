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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class li2 extends fa2 {
    public dzc E0;
    public int F0;
    public float G0;

    @Override // fa2, lm1
    public final void I(Canvas canvas) {
        if (l0()) {
            k0();
            dzc dzcVar = this.E0;
            float f = (this.J / 2.0f) + this.z0;
            float paddingTop = this.A0 + getPaddingTop();
            dzcVar.p = f;
            dzcVar.q = paddingTop;
        }
        super.I(canvas);
    }

    @Override // lm1
    public final CharSequence R(xa7 xa7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) xa7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return fi6.V(null, null, 2131742445, bn.cloneSpans(xa7Var.v), q);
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

    @Override // fa2, lm1, kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ov7.e4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (l0()) {
            this.s0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // lm1
    public final void e0(xa7 xa7Var, boolean z) {
        if (xa7Var == null) {
            return;
        }
        xa7 messageObject = getMessageObject();
        if (messageObject != xa7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = xa7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.F0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != xa7Var && messageObject.m1 == xa7Var.m1 && l0()) {
            xa7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.e0(xa7Var, z || z2);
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

    @Override // fa2, lm1, wq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public pa7 getCurrentPosition() {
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

    @Override // fa2, lm1, wq5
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
    public final q8 j0(xa7 xa7Var, boolean z) {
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
            dzc dzcVar = new dzc(this, getResourcesProvider());
            this.E0 = dzcVar;
            dzcVar.s0 = new ki2(this, b);
            dzcVar.u(this.x.j);
        }
        ij7 s1 = ij7.s1(getCurrentAccount());
        long n = ri3.n(xa7Var.k.peer_id);
        String M0 = klc.C(n) ? fi6.M0(2131742442, null) : xa7Var.k.peer_id == null ? null : ri3.l(s1.b2(n));
        dzc dzcVar2 = this.E0;
        boolean Q3 = xa7Var.Q3();
        TLRPC.Message message = xa7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = dzcVar2.d;
        li2 li2Var = dzcVar2.a;
        gn gnVar = dzcVar2.K;
        tl tlVar = dzcVar2.u0;
        ArrayList arrayList = dzcVar2.c;
        if (z) {
            dzcVar2.o();
            dzcVar2.M = false;
            dzcVar2.N = 0L;
            dzcVar2.h0 = false;
            dzcVar2.s();
            jza jzaVar = dzcVar2.Z;
            if (jzaVar != null) {
                jzaVar.d();
                dzcVar2.Z = null;
            }
            dzcVar2.a0 = 1.0f;
            li2Var.invalidate();
            if (li2Var.getParent() instanceof View) {
                ((View) li2Var.getParent()).invalidate();
            }
            dzcVar2.t();
            dzcVar2.R = 0.0f;
            dzcVar2.S = 0L;
            dzcVar2.l.stop();
            dzcVar2.H = false;
        }
        dzcVar2.g0 = Q3;
        dzcVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (Q3 || z5) ? false : true;
        dzcVar2.i0 = z6;
        if (z6) {
            gnVar.e(true, 0.0f);
            dzcVar2.M = false;
            dzcVar2.N = 0L;
        } else if (z) {
            gnVar.e(true, 1.0f);
            z2 = false;
            dzcVar2.M = false;
            dzcVar2.N = 0L;
            dzcVar2.m0 = z2;
            boolean z7 = !Q3 && i2 == 2;
            z3 = !Q3 && i2 == 1;
            if (dzcVar2.h0 && Q3 && i2 == 0) {
                dzcVar2.l();
                dzcVar2.p();
                dzcVar2.t = 18.0f;
                dzcVar2.u.f();
                li2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    gnVar.e(true, 1.0f);
                    dzcVar2.M = false;
                    dzcVar2.N = 0L;
                }
            } else {
                if (!dzcVar2.h0) {
                    dzcVar2.P = SystemClock.elapsedRealtime();
                }
                gnVar.e(true, 0.0f);
                dzcVar2.M = false;
                z4 = z7;
                dzcVar2.N = 0L;
            }
            dzcVar2.w();
            dzcVar2.h0 = z3;
            dzcVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                bzc bzcVar = dzcVar2.d0;
                if (bzcVar != null && dzcVar2.e0 == 0 && !bzcVar.d() && !dzcVar2.d0.c()) {
                    dzcVar2.d0.a();
                    li2Var.invalidate();
                }
            } else {
                dzcVar2.n();
                bzc bzcVar2 = dzcVar2.d0;
                bzcVar2.v = 0L;
                if (bzcVar2.d() || dzcVar2.d0.c()) {
                    bzc bzcVar3 = dzcVar2.d0;
                    bzcVar3.b = -1L;
                    bzcVar3.c = -1L;
                }
                li2Var.invalidate();
            }
            int u0 = !z4 ? vxb.u0(vxb.k7, dzcVar2.b) : Q3 ? -15352320 : -11814402;
            boolean z8 = z4;
            dzcVar2.y0 = z8;
            i = dzcVar2.U;
            if (i != 0) {
                dzcVar2.V = u0;
                dzcVar2.U = u0;
                dzcVar2.T = u0;
            } else if (u0 != i) {
                dzcVar2.T = dzcVar2.V;
                dzcVar2.U = u0;
                dzcVar2.J.e(true, 0.0f);
                li2Var.invalidate();
            }
            String M02 = !z8 ? fi6.M0(2131742450, null) : Q3 ? fi6.M0(2131742448, null) : fi6.M0(2131742449, null);
            azc azcVar = dzcVar2.I;
            if (z3) {
                azcVar.i(10, M02);
            } else {
                azcVar.h(10, M02, true);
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
            dzcVar2.n0 = new mub(spannableStringBuilder, 16.0f, bm.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = l1d.f(l1d.d(str.toUpperCase(locale)));
            mub mubVar = new mub("", 9.3f, bm.q1("fonts/rmono.ttf"));
            mubVar.l(2);
            dzcVar2.o0 = mubVar;
            mubVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                mub mubVar2 = new mub("", 10.0f, Typeface.create(bm.q1("fonts/rmono.ttf"), 1));
                dzcVar2.p0 = mubVar2;
                mubVar2.p(TextUtils.ellipsize(bm.M2(M0.toUpperCase(locale)), dzcVar2.p0.a, ((int) dzcVar2.getWidth()) - bm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                dzcVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                mub mubVar3 = new mub("", 12.0f, null);
                mubVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                mubVar3.a();
                mubVar3.o(bm.M(184.0f));
                dzcVar2.q0 = mubVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !dzcVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    owb owbVar = new owb();
                    owbVar.a |= 256;
                    spannableStringBuilder2.setSpan(new pwb(owbVar, 0), 0, spannableStringBuilder2.length(), 33);
                    dzcVar2.q0.p(spannableStringBuilder2);
                    zya.c(li2Var, dzcVar2.q0.b, stack, arrayList);
                    dzcVar2.u(dzcVar2.e);
                } else {
                    mubVar3.p(oy3.m(tL_messageActionGramTransfer.comment, mubVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                dzcVar2.q0 = null;
            }
            this.F0 = xa7Var.k.send_state;
            return this.E0;
        }
        z2 = false;
        dzcVar2.m0 = z2;
        if (Q3) {
        }
        if (Q3) {
        }
        if (dzcVar2.h0) {
            dzcVar2.l();
            dzcVar2.p();
            dzcVar2.t = 18.0f;
            dzcVar2.u.f();
            li2Var.invalidate();
        }
        if (z3) {
        }
        dzcVar2.w();
        dzcVar2.h0 = z3;
        dzcVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        dzcVar2.y0 = z82;
        i = dzcVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        azc azcVar2 = dzcVar2.I;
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
        dzcVar2.n0 = new mub(spannableStringBuilder, 16.0f, bm.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = l1d.f(l1d.d(str2.toUpperCase(locale2)));
        mub mubVar4 = new mub("", 9.3f, bm.q1("fonts/rmono.ttf"));
        mubVar4.l(2);
        dzcVar2.o0 = mubVar4;
        mubVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.F0 = xa7Var.k.send_state;
        return this.E0;
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        return q8Var != null && q8Var == this.E0;
    }

    public final boolean m0(float f, float f2, oo1 oo1Var) {
        xa7 messageObject = getMessageObject();
        if (l0() && !messageObject.Q3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                dzc dzcVar = this.E0;
                ab9 ab9Var = dzcVar.l;
                if (dzcVar.i0 && dzcVar.j0 == null) {
                    dzcVar.i0 = false;
                    dzcVar.k0 = oo1Var;
                    dzcVar.K.e(true, 0.0f);
                    dzcVar.M = false;
                    dzcVar.N = 0L;
                    dzcVar.l();
                    dzcVar.p();
                    dzcVar.t = 18.0f;
                    dzcVar.u.f();
                    ab9Var.P(true, 0.0f);
                    ab9Var.start();
                    dzcVar.H = true;
                    float f4 = dzcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dzcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    dzcVar.j0.setInterpolator(f73.h);
                    dzcVar.j0.addUpdateListener(new yn1(dzcVar, f4, (byte) 8));
                    dzcVar.j0.addListener(new rwc(dzcVar, (byte) 3));
                    dzcVar.j0.start();
                    dzcVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    wl7.a0(getCurrentAccount()).b2(xa7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(getCurrentAccount()).b(this, ov7.e4);
    }

    @Override // fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(getCurrentAccount()).n(this, ov7.e4);
    }

    @Override // lm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        dzc dzcVar = this.E0;
        czc czcVar = dzcVar == null ? null : dzcVar.m;
        if (czcVar != null) {
            czcVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override // lm1, android.view.View
    public final void onMeasure(int i, int i2) {
        dzc dzcVar = this.E0;
        czc czcVar = dzcVar == null ? null : dzcVar.m;
        if (czcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30);
            czcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // lm1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        dzc dzcVar = this.E0;
        if (dzcVar != null) {
            dzcVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override // fa2, lm1
    public final void v(xa7 xa7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.v(xa7Var, z, z2);
        dzc dzcVar = this.E0;
        if (dzcVar != null) {
            li2 li2Var = dzcVar.a;
            dzcVar.n = z;
            boolean z3 = true;
            if (z && dzcVar.m == null && !dzcVar.o && zs8.B(li2Var) && doa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                czc czcVar = new czc(dzcVar, li2Var.getContext(), new zyc(dzcVar, (byte) 1));
                dzcVar.m = czcVar;
                li2Var.addView(czcVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            czc czcVar2 = dzcVar.m;
            if (czcVar2 != null) {
                czcVar2.setVisibility((!z || dzcVar.o) ? 8 : 0);
                czc czcVar3 = dzcVar.m;
                if (z && !dzcVar.o) {
                    z3 = false;
                }
                czcVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            dzcVar.o();
            dzcVar.s();
        }
    }
}
