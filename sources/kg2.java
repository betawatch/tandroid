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
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class kg2 extends t82 {
    public dyf H0;
    public int I0;
    public float J0;

    @Override // t82, wl1
    public final void C(Canvas canvas) {
        if (k0()) {
            j0();
            dyf dyfVar = this.H0;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = this.D0 + getPaddingTop();
            dyfVar.p = f;
            dyfVar.q = paddingTop;
        }
        super.C(canvas);
    }

    @Override // wl1
    public final CharSequence M(z77 z77Var) {
        if (!k0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((xbc) z77Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return rf6.V(null, null, 2131742297, pn.cloneSpans(z77Var.v), s);
    }

    @Override // t82, wl1
    public final int X() {
        return -1;
    }

    @Override // t82, wl1
    public final boolean Y(MotionEvent motionEvent, boolean z) {
        if (!super.Y(motionEvent, z)) {
            return false;
        }
        if (this.H0.x == -1) {
            return true;
        }
        n();
        return true;
    }

    @Override // wl1
    public final void c0(z77 z77Var, boolean z) {
        if (z77Var == null) {
            return;
        }
        z77 messageObject = getMessageObject();
        if (messageObject != z77Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        fac facVar = z77Var.k;
        boolean z2 = (facVar == null || !(facVar.action instanceof xbc) || this.I0 == facVar.send_state) ? false : true;
        if (messageObject != null && messageObject != z77Var && messageObject.m1 == z77Var.m1 && k0()) {
            z77Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.c0(z77Var, z || z2);
    }

    @Override // t82, wl1, ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.i4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (k0()) {
            this.v0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // t82, wl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // wl1
    public int getCardExtraHeight() {
        if (k0()) {
            return pm.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override // t82, wl1, yn5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // t82, wl1
    public r77 getCurrentPosition() {
        return null;
    }

    @Override // wl1
    public na2 getItemType() {
        return na2.L;
    }

    @Override // t82, wl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // t82, wl1, yn5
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
    @Override // t82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8 i0(z77 z77Var, boolean z) {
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
            dyf dyfVar = new dyf(this, getResourcesProvider());
            this.H0 = dyfVar;
            dyfVar.s0 = new jg2(this, b);
            dyfVar.u(this.x.j);
        }
        gg7 w1 = gg7.w1(getCurrentAccount());
        long n = nth.n(z77Var.k.peer_id);
        String M0 = iif.C(n) ? rf6.M0(2131742294, null) : z77Var.k.peer_id == null ? null : nth.l(w1.f2(n));
        dyf dyfVar2 = this.H0;
        boolean c4 = z77Var.c4();
        fac facVar = z77Var.k;
        xbc xbcVar = (xbc) facVar.action;
        int i2 = facVar.send_state;
        boolean z5 = facVar.premiumEffectWasPlayed;
        Stack stack = dyfVar2.d;
        kg2 kg2Var = dyfVar2.a;
        un unVar = dyfVar2.K;
        hm hmVar = dyfVar2.u0;
        ArrayList arrayList = dyfVar2.c;
        if (z) {
            dyfVar2.o();
            dyfVar2.M = false;
            dyfVar2.N = 0L;
            dyfVar2.h0 = false;
            dyfVar2.s();
            ata ataVar = dyfVar2.Z;
            if (ataVar != null) {
                ataVar.d();
                dyfVar2.Z = null;
            }
            dyfVar2.a0 = 1.0f;
            kg2Var.invalidate();
            if (kg2Var.getParent() instanceof View) {
                ((View) kg2Var.getParent()).invalidate();
            }
            dyfVar2.t();
            dyfVar2.R = 0.0f;
            dyfVar2.S = 0L;
            dyfVar2.l.stop();
            dyfVar2.H = false;
        }
        dyfVar2.g0 = c4;
        dyfVar2.l0 = xbcVar;
        boolean z6 = (c4 || z5) ? false : true;
        dyfVar2.i0 = z6;
        if (z6) {
            unVar.f(true, 0.0f);
            dyfVar2.M = false;
            dyfVar2.N = 0L;
        } else if (z) {
            unVar.f(true, 1.0f);
            z2 = false;
            dyfVar2.M = false;
            dyfVar2.N = 0L;
            dyfVar2.m0 = z2;
            boolean z7 = !c4 && i2 == 2;
            z3 = !c4 && i2 == 1;
            if (dyfVar2.h0 && c4 && i2 == 0) {
                dyfVar2.l();
                dyfVar2.p();
                dyfVar2.t = 18.0f;
                dyfVar2.u.f();
                kg2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    unVar.f(true, 1.0f);
                    dyfVar2.M = false;
                    dyfVar2.N = 0L;
                }
            } else {
                if (!dyfVar2.h0) {
                    dyfVar2.P = SystemClock.elapsedRealtime();
                }
                unVar.f(true, 0.0f);
                dyfVar2.M = false;
                z4 = z7;
                dyfVar2.N = 0L;
            }
            dyfVar2.w();
            dyfVar2.h0 = z3;
            dyfVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                byf byfVar = dyfVar2.d0;
                if (byfVar != null && dyfVar2.e0 == 0 && !byfVar.d() && !dyfVar2.d0.c()) {
                    dyfVar2.d0.a();
                    kg2Var.invalidate();
                }
            } else {
                dyfVar2.n();
                byf byfVar2 = dyfVar2.d0;
                byfVar2.v = 0L;
                if (byfVar2.d() || dyfVar2.d0.c()) {
                    byf byfVar3 = dyfVar2.d0;
                    byfVar3.b = -1L;
                    byfVar3.c = -1L;
                }
                kg2Var.invalidate();
            }
            int u0 = !z4 ? ave.u0(ave.k7, dyfVar2.b) : c4 ? -15352320 : -11814402;
            boolean z8 = z4;
            dyfVar2.y0 = z8;
            i = dyfVar2.U;
            if (i != 0) {
                dyfVar2.V = u0;
                dyfVar2.U = u0;
                dyfVar2.T = u0;
            } else if (u0 != i) {
                dyfVar2.T = dyfVar2.V;
                dyfVar2.U = u0;
                dyfVar2.J.f(true, 0.0f);
                kg2Var.invalidate();
            }
            String M02 = !z8 ? rf6.M0(2131742302, null) : c4 ? rf6.M0(2131742300, null) : rf6.M0(2131742301, null);
            ayf ayfVar = dyfVar2.I;
            if (z3) {
                ayfVar.i(10, M02);
            } else {
                ayfVar.h(10, M02, true);
            }
            SpannableStringBuilder w = c.w(c.u(Math.abs(xbcVar.amount), false), 0.75f);
            for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) w.getSpans(0, w.length(), RelativeSizeSpan.class)) {
                w.removeSpan(relativeSizeSpan);
            }
            w.insert(0, (CharSequence) (!c4 ? "–" : "+"));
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
                spannableStringBuilder.setSpan(CharacterStyle.wrap(hmVar), 0, spanStart, 33);
            }
            if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(hmVar), spanEnd, spannableStringBuilder.length(), 33);
            }
            dyfVar2.n0 = new ore(spannableStringBuilder, 16.0f, pm.o());
            String str = xbcVar.peer_address;
            Locale locale = Locale.US;
            String f = i0g.f(i0g.d(str.toUpperCase(locale)));
            ore oreVar = new ore("", 9.3f, pm.r1("fonts/rmono.ttf"));
            oreVar.l(2);
            dyfVar2.o0 = oreVar;
            oreVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                ore oreVar2 = new ore("", 10.0f, Typeface.create(pm.r1("fonts/rmono.ttf"), 1));
                dyfVar2.p0 = oreVar2;
                oreVar2.p(TextUtils.ellipsize(pm.O2(M0.toUpperCase(locale)), dyfVar2.p0.a, ((int) dyfVar2.getWidth()) - pm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                dyfVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(xbcVar.comment)) {
                ore oreVar3 = new ore("", 12.0f, null);
                oreVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                oreVar3.a();
                oreVar3.o(pm.M(184.0f));
                dyfVar2.q0 = oreVar3;
                if ((xbcVar.comment_encrypted || xbcVar.comment_encrypted_preparing) && !dyfVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    qte qteVar = new qte();
                    qteVar.a |= 256;
                    spannableStringBuilder2.setSpan(new rte(qteVar, 0), 0, spannableStringBuilder2.length(), 33);
                    dyfVar2.q0.p(spannableStringBuilder2);
                    ssa.c(kg2Var, dyfVar2.q0.b, stack, arrayList);
                    dyfVar2.u(dyfVar2.e);
                } else {
                    oreVar3.p(wx3.m(xbcVar.comment, oreVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                dyfVar2.q0 = null;
            }
            this.I0 = z77Var.k.send_state;
            return this.H0;
        }
        z2 = false;
        dyfVar2.m0 = z2;
        if (c4) {
        }
        if (c4) {
        }
        if (dyfVar2.h0) {
            dyfVar2.l();
            dyfVar2.p();
            dyfVar2.t = 18.0f;
            dyfVar2.u.f();
            kg2Var.invalidate();
        }
        if (z3) {
        }
        dyfVar2.w();
        dyfVar2.h0 = z3;
        dyfVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        dyfVar2.y0 = z82;
        i = dyfVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        ayf ayfVar2 = dyfVar2.I;
        if (z3) {
        }
        SpannableStringBuilder w2 = c.w(c.u(Math.abs(xbcVar.amount), false), 0.75f);
        while (r15 < r12) {
        }
        w2.insert(0, (CharSequence) (!c4 ? "–" : "+"));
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
            spannableStringBuilder.setSpan(CharacterStyle.wrap(hmVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        dyfVar2.n0 = new ore(spannableStringBuilder, 16.0f, pm.o());
        String str2 = xbcVar.peer_address;
        Locale locale2 = Locale.US;
        String f2 = i0g.f(i0g.d(str2.toUpperCase(locale2)));
        ore oreVar4 = new ore("", 9.3f, pm.r1("fonts/rmono.ttf"));
        oreVar4.l(2);
        dyfVar2.o0 = oreVar4;
        oreVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(xbcVar.comment)) {
        }
        this.I0 = z77Var.k.send_state;
        return this.H0;
    }

    public final boolean k0() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var == this.H0;
    }

    public final boolean l0(float f, float f2, zn1 zn1Var) {
        z77 messageObject = getMessageObject();
        if (k0() && !messageObject.c4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + pm.M(140.0f) <= f2) {
                dyf dyfVar = this.H0;
                a79 a79Var = dyfVar.l;
                if (dyfVar.i0 && dyfVar.j0 == null) {
                    dyfVar.i0 = false;
                    dyfVar.k0 = zn1Var;
                    dyfVar.K.f(true, 0.0f);
                    dyfVar.M = false;
                    dyfVar.N = 0L;
                    dyfVar.l();
                    dyfVar.p();
                    dyfVar.t = 18.0f;
                    dyfVar.u.f();
                    a79Var.P(true, 0.0f);
                    a79Var.start();
                    dyfVar.H = true;
                    float f4 = dyfVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dyfVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    dyfVar.j0.setInterpolator(t43.h);
                    dyfVar.j0.addUpdateListener(new gn1(dyfVar, f4, (byte) 9));
                    dyfVar.j0.addListener(new jsf(dyfVar, (byte) 8));
                    dyfVar.j0.start();
                    dyfVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    wi7.c0(getCurrentAccount()).e2(z77.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // t82, wl1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(getCurrentAccount()).b(this, ws7.i4);
    }

    @Override // t82, wl1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(getCurrentAccount()).n(this, ws7.i4);
    }

    @Override // wl1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        dyf dyfVar = this.H0;
        cyf cyfVar = dyfVar == null ? null : dyfVar.m;
        if (cyfVar != null) {
            cyfVar.layout(0, 0, pm.M(42.0f), pm.M(42.0f));
        }
    }

    @Override // wl1, android.view.View
    public final void onMeasure(int i, int i2) {
        dyf dyfVar = this.H0;
        cyf cyfVar = dyfVar == null ? null : dyfVar.m;
        if (cyfVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), TLObject.FLAG_30);
            cyfVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // wl1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        dyf dyfVar = this.H0;
        if (dyfVar != null) {
            dyfVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override // t82, wl1
    public final void t(z77 z77Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.t(z77Var, z, z2);
        dyf dyfVar = this.H0;
        if (dyfVar != null) {
            kg2 kg2Var = dyfVar.a;
            dyfVar.n = z;
            boolean z3 = true;
            if (z && dyfVar.m == null && !dyfVar.o && qp8.B(kg2Var) && oia.o() != 0 && (activityManager = (ActivityManager) kg2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                cyf cyfVar = new cyf(dyfVar, kg2Var.getContext(), new zxf(dyfVar, (byte) 1));
                dyfVar.m = cyfVar;
                kg2Var.addView(cyfVar, new ViewGroup.LayoutParams(pm.M(42.0f), pm.M(42.0f)));
            }
            cyf cyfVar2 = dyfVar.m;
            if (cyfVar2 != null) {
                cyfVar2.setVisibility((!z || dyfVar.o) ? 8 : 0);
                cyf cyfVar3 = dyfVar.m;
                if (z && !dyfVar.o) {
                    z3 = false;
                }
                cyfVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            dyfVar.o();
            dyfVar.s();
        }
    }
}
