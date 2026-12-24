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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class li2 extends ea2 {
    public x2d E0;
    public int F0;
    public float G0;

    @Override // ea2, im1
    public final void H(Canvas canvas) {
        if (l0()) {
            k0();
            x2d x2dVar = this.E0;
            float f = (this.J / 2.0f) + this.z0;
            float paddingTop = this.A0 + getPaddingTop();
            x2dVar.p = f;
            x2dVar.q = paddingTop;
        }
        super.H(canvas);
    }

    @Override // im1
    public final CharSequence Q(fc7 fc7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((TLRPC.TL_messageActionGramTransfer) fc7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return wi6.V(null, null, 2131742362, bn.cloneSpans(fc7Var.v), s);
    }

    @Override // ea2, im1
    public final int Y() {
        return -1;
    }

    @Override // ea2, im1
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        if (!super.Z(motionEvent, z)) {
            return false;
        }
        if (this.E0.x == -1) {
            return true;
        }
        n();
        return true;
    }

    @Override // im1
    public final void d0(fc7 fc7Var, boolean z) {
        if (fc7Var == null) {
            return;
        }
        fc7 messageObject = getMessageObject();
        if (messageObject != fc7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = fc7Var.k;
        boolean z2 = (message == null || !(message.action instanceof TLRPC.TL_messageActionGramTransfer) || this.F0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != fc7Var && messageObject.m1 == fc7Var.m1 && l0()) {
            fc7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.d0(fc7Var, z || z2);
    }

    @Override // ea2, im1, tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.h4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (l0()) {
            this.s0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // ea2, im1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // im1
    public int getCardExtraHeight() {
        if (l0()) {
            return bm.M(8.0f) + ((int) this.E0.getHeight());
        }
        return 0;
    }

    @Override // ea2, im1, mr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ea2, im1
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override // im1
    public ac2 getItemType() {
        return ac2.I;
    }

    @Override // ea2, im1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ea2, im1, mr5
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
    @Override // ea2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8 j0(fc7 fc7Var, boolean z) {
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
            x2d x2dVar = new x2d(this, getResourcesProvider());
            this.E0 = x2dVar;
            x2dVar.s0 = new ki2(this, b);
            x2dVar.u(this.x.j);
        }
        pk7 u1 = pk7.u1(getCurrentAccount());
        long n = qi3.n(fc7Var.k.peer_id);
        String M0 = moc.C(n) ? wi6.M0(2131742359, null) : fc7Var.k.peer_id == null ? null : qi3.l(u1.d2(n));
        x2d x2dVar2 = this.E0;
        boolean Y3 = fc7Var.Y3();
        TLRPC.Message message = fc7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = x2dVar2.d;
        li2 li2Var = x2dVar2.a;
        gn gnVar = x2dVar2.K;
        tl tlVar = x2dVar2.u0;
        ArrayList arrayList = x2dVar2.c;
        if (z) {
            x2dVar2.o();
            x2dVar2.M = false;
            x2dVar2.N = 0L;
            x2dVar2.h0 = false;
            x2dVar2.s();
            l1b l1bVar = x2dVar2.Z;
            if (l1bVar != null) {
                l1bVar.d();
                x2dVar2.Z = null;
            }
            x2dVar2.a0 = 1.0f;
            li2Var.invalidate();
            if (li2Var.getParent() instanceof View) {
                ((View) li2Var.getParent()).invalidate();
            }
            x2dVar2.t();
            x2dVar2.R = 0.0f;
            x2dVar2.S = 0L;
            x2dVar2.l.stop();
            x2dVar2.H = false;
        }
        x2dVar2.g0 = Y3;
        x2dVar2.l0 = tL_messageActionGramTransfer;
        boolean z6 = (Y3 || z5) ? false : true;
        x2dVar2.i0 = z6;
        if (z6) {
            gnVar.f(true, 0.0f);
            x2dVar2.M = false;
            x2dVar2.N = 0L;
        } else if (z) {
            gnVar.f(true, 1.0f);
            z2 = false;
            x2dVar2.M = false;
            x2dVar2.N = 0L;
            x2dVar2.m0 = z2;
            boolean z7 = !Y3 && i2 == 2;
            z3 = !Y3 && i2 == 1;
            if (x2dVar2.h0 && Y3 && i2 == 0) {
                x2dVar2.l();
                x2dVar2.p();
                x2dVar2.t = 18.0f;
                x2dVar2.u.f();
                li2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    gnVar.f(true, 1.0f);
                    x2dVar2.M = false;
                    x2dVar2.N = 0L;
                }
            } else {
                if (!x2dVar2.h0) {
                    x2dVar2.P = SystemClock.elapsedRealtime();
                }
                gnVar.f(true, 0.0f);
                x2dVar2.M = false;
                z4 = z7;
                x2dVar2.N = 0L;
            }
            x2dVar2.w();
            x2dVar2.h0 = z3;
            x2dVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                v2d v2dVar = x2dVar2.d0;
                if (v2dVar != null && x2dVar2.e0 == 0 && !v2dVar.d() && !x2dVar2.d0.c()) {
                    x2dVar2.d0.a();
                    li2Var.invalidate();
                }
            } else {
                x2dVar2.n();
                v2d v2dVar2 = x2dVar2.d0;
                v2dVar2.v = 0L;
                if (v2dVar2.d() || x2dVar2.d0.c()) {
                    v2d v2dVar3 = x2dVar2.d0;
                    v2dVar3.b = -1L;
                    v2dVar3.c = -1L;
                }
                li2Var.invalidate();
            }
            int u0 = !z4 ? p0c.u0(p0c.k7, x2dVar2.b) : Y3 ? -15352320 : -11814402;
            boolean z8 = z4;
            x2dVar2.y0 = z8;
            i = x2dVar2.U;
            if (i != 0) {
                x2dVar2.V = u0;
                x2dVar2.U = u0;
                x2dVar2.T = u0;
            } else if (u0 != i) {
                x2dVar2.T = x2dVar2.V;
                x2dVar2.U = u0;
                x2dVar2.J.f(true, 0.0f);
                li2Var.invalidate();
            }
            String M02 = !z8 ? wi6.M0(2131742367, null) : Y3 ? wi6.M0(2131742365, null) : wi6.M0(2131742366, null);
            u2d u2dVar = x2dVar2.I;
            if (z3) {
                u2dVar.i(10, M02);
            } else {
                u2dVar.h(10, M02, true);
            }
            SpannableStringBuilder w = c.w(c.u(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
            for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) w.getSpans(0, w.length(), RelativeSizeSpan.class)) {
                w.removeSpan(relativeSizeSpan);
            }
            w.insert(0, (CharSequence) (!Y3 ? "–" : "+"));
            indexOf = w.toString().indexOf(46);
            if (indexOf >= 0) {
                w.setSpan(new RelativeSizeSpan(0.75f), indexOf, w.length(), 33);
            }
            Object obj = new Object();
            w.setSpan(obj, 0, w.length(), 33);
            spannableStringBuilder = new SpannableStringBuilder(c.r("Grams", w, 2131749179));
            spanStart = spannableStringBuilder.getSpanStart(obj);
            spanEnd = spannableStringBuilder.getSpanEnd(obj);
            spannableStringBuilder.removeSpan(obj);
            if (spanStart > 0) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), 0, spanStart, 33);
            }
            if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), spanEnd, spannableStringBuilder.length(), 33);
            }
            x2dVar2.n0 = new dxb(spannableStringBuilder, 16.0f, bm.o());
            String str = tL_messageActionGramTransfer.peer_address;
            Locale locale = Locale.US;
            String f = f5d.f(f5d.d(str.toUpperCase(locale)));
            dxb dxbVar = new dxb("", 9.3f, bm.r1("fonts/rmono.ttf"));
            dxbVar.l(2);
            x2dVar2.o0 = dxbVar;
            dxbVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                dxb dxbVar2 = new dxb("", 10.0f, Typeface.create(bm.r1("fonts/rmono.ttf"), 1));
                x2dVar2.p0 = dxbVar2;
                dxbVar2.p(TextUtils.ellipsize(bm.N2(M0.toUpperCase(locale)), x2dVar2.p0.a, ((int) x2dVar2.getWidth()) - bm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                x2dVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
                dxb dxbVar3 = new dxb("", 12.0f, null);
                dxbVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                dxbVar3.a();
                dxbVar3.o(bm.M(184.0f));
                x2dVar2.q0 = dxbVar3;
                if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !x2dVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    gzb gzbVar = new gzb();
                    gzbVar.a |= 256;
                    spannableStringBuilder2.setSpan(new hzb(gzbVar, 0), 0, spannableStringBuilder2.length(), 33);
                    x2dVar2.q0.p(spannableStringBuilder2);
                    d1b.c(li2Var, x2dVar2.q0.b, stack, arrayList);
                    x2dVar2.u(x2dVar2.e);
                } else {
                    dxbVar3.p(sy3.m(tL_messageActionGramTransfer.comment, dxbVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                x2dVar2.q0 = null;
            }
            this.F0 = fc7Var.k.send_state;
            return this.E0;
        }
        z2 = false;
        x2dVar2.m0 = z2;
        if (Y3) {
        }
        if (Y3) {
        }
        if (x2dVar2.h0) {
            x2dVar2.l();
            x2dVar2.p();
            x2dVar2.t = 18.0f;
            x2dVar2.u.f();
            li2Var.invalidate();
        }
        if (z3) {
        }
        x2dVar2.w();
        x2dVar2.h0 = z3;
        x2dVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        x2dVar2.y0 = z82;
        i = x2dVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        u2d u2dVar2 = x2dVar2.I;
        if (z3) {
        }
        SpannableStringBuilder w2 = c.w(c.u(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
        while (r15 < r12) {
        }
        w2.insert(0, (CharSequence) (!Y3 ? "–" : "+"));
        indexOf = w2.toString().indexOf(46);
        if (indexOf >= 0) {
        }
        Object obj2 = new Object();
        w2.setSpan(obj2, 0, w2.length(), 33);
        spannableStringBuilder = new SpannableStringBuilder(c.r("Grams", w2, 2131749179));
        spanStart = spannableStringBuilder.getSpanStart(obj2);
        spanEnd = spannableStringBuilder.getSpanEnd(obj2);
        spannableStringBuilder.removeSpan(obj2);
        if (spanStart > 0) {
        }
        if (spanEnd >= 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        x2dVar2.n0 = new dxb(spannableStringBuilder, 16.0f, bm.o());
        String str2 = tL_messageActionGramTransfer.peer_address;
        Locale locale2 = Locale.US;
        String f2 = f5d.f(f5d.d(str2.toUpperCase(locale2)));
        dxb dxbVar4 = new dxb("", 9.3f, bm.r1("fonts/rmono.ttf"));
        dxbVar4.l(2);
        x2dVar2.o0 = dxbVar4;
        dxbVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
        }
        this.F0 = fc7Var.k.send_state;
        return this.E0;
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        return q8Var != null && q8Var == this.E0;
    }

    public final boolean m0(float f, float f2, ko1 ko1Var) {
        fc7 messageObject = getMessageObject();
        if (l0() && !messageObject.Y3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                x2d x2dVar = this.E0;
                cd9 cd9Var = x2dVar.l;
                if (x2dVar.i0 && x2dVar.j0 == null) {
                    x2dVar.i0 = false;
                    x2dVar.k0 = ko1Var;
                    x2dVar.K.f(true, 0.0f);
                    x2dVar.M = false;
                    x2dVar.N = 0L;
                    x2dVar.l();
                    x2dVar.p();
                    x2dVar.t = 18.0f;
                    x2dVar.u.f();
                    cd9Var.P(true, 0.0f);
                    cd9Var.start();
                    x2dVar.H = true;
                    float f4 = x2dVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    x2dVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    x2dVar.j0.setInterpolator(a73.h);
                    x2dVar.j0.addUpdateListener(new un1(x2dVar, f4, (byte) 8));
                    x2dVar.j0.addListener(new l0d(x2dVar, (byte) 3));
                    x2dVar.j0.start();
                    x2dVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    en7.a0(getCurrentAccount()).c2(fc7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ea2, im1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(getCurrentAccount()).b(this, xw7.h4);
    }

    @Override // ea2, im1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(getCurrentAccount()).n(this, xw7.h4);
    }

    @Override // im1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x2d x2dVar = this.E0;
        w2d w2dVar = x2dVar == null ? null : x2dVar.m;
        if (w2dVar != null) {
            w2dVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override // im1, android.view.View
    public final void onMeasure(int i, int i2) {
        x2d x2dVar = this.E0;
        w2d w2dVar = x2dVar == null ? null : x2dVar.m;
        if (w2dVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30);
            w2dVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // im1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        x2d x2dVar = this.E0;
        if (x2dVar != null) {
            x2dVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override // ea2, im1
    public final void u(fc7 fc7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.u(fc7Var, z, z2);
        x2d x2dVar = this.E0;
        if (x2dVar != null) {
            li2 li2Var = x2dVar.a;
            x2dVar.n = z;
            boolean z3 = true;
            if (z && x2dVar.m == null && !x2dVar.o && vu8.B(li2Var) && hqa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                w2d w2dVar = new w2d(x2dVar, li2Var.getContext(), new t2d(x2dVar, (byte) 1));
                x2dVar.m = w2dVar;
                li2Var.addView(w2dVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            w2d w2dVar2 = x2dVar.m;
            if (w2dVar2 != null) {
                w2dVar2.setVisibility((!z || x2dVar.o) ? 8 : 0);
                w2d w2dVar3 = x2dVar.m;
                if (z && !x2dVar.o) {
                    z3 = false;
                }
                w2dVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            x2dVar.o();
            x2dVar.s();
        }
    }
}
