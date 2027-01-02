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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class pf2 extends c82 {
    public byf H0;
    public int I0;
    public float J0;

    @Override // c82, pl1
    public final void C(Canvas canvas) {
        if (k0()) {
            j0();
            byf byfVar = this.H0;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = this.D0 + getPaddingTop();
            byfVar.p = f;
            byfVar.q = paddingTop;
        }
        super.C(canvas);
    }

    @Override // pl1
    public final CharSequence M(n57 n57Var) {
        if (!k0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((rac) n57Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return md6.V(null, null, 2131742235, pn.cloneSpans(n57Var.v), s);
    }

    @Override // c82, pl1
    public final int V() {
        return -1;
    }

    @Override // c82, pl1
    public final boolean W(MotionEvent motionEvent, boolean z) {
        if (!super.W(motionEvent, z)) {
            return false;
        }
        if (this.H0.x == -1) {
            return true;
        }
        m();
        return true;
    }

    @Override // pl1
    public final void a0(n57 n57Var, boolean z) {
        if (n57Var == null) {
            return;
        }
        n57 messageObject = getMessageObject();
        if (messageObject != n57Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        a9c a9cVar = n57Var.k;
        boolean z2 = (a9cVar == null || !(a9cVar.action instanceof rac) || this.I0 == a9cVar.send_state) ? false : true;
        if (messageObject != null && messageObject != n57Var && messageObject.m1 == n57Var.m1 && k0()) {
            n57Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.a0(n57Var, z || z2);
    }

    @Override // c82, pl1, fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.i4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (k0()) {
            this.v0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // c82, pl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // pl1
    public int getCardExtraHeight() {
        if (k0()) {
            return pm.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override // c82, pl1, am5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // c82, pl1
    public f57 getCurrentPosition() {
        return null;
    }

    @Override // pl1
    public s92 getItemType() {
        return s92.L;
    }

    @Override // c82, pl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // c82, pl1, am5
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
    @Override // c82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8 i0(n57 n57Var, boolean z) {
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
            byf byfVar = new byf(this, getResourcesProvider());
            this.H0 = byfVar;
            byfVar.s0 = new of2(this, b);
            byfVar.u(this.x.j);
        }
        rd7 w1 = rd7.w1(getCurrentAccount());
        long n = pth.n(n57Var.k.peer_id);
        String M0 = hif.C(n) ? md6.M0(2131742232, null) : n57Var.k.peer_id == null ? null : pth.l(w1.f2(n));
        byf byfVar2 = this.H0;
        boolean c4 = n57Var.c4();
        a9c a9cVar = n57Var.k;
        rac racVar = (rac) a9cVar.action;
        int i2 = a9cVar.send_state;
        boolean z5 = a9cVar.premiumEffectWasPlayed;
        Stack stack = byfVar2.d;
        pf2 pf2Var = byfVar2.a;
        un unVar = byfVar2.K;
        hm hmVar = byfVar2.u0;
        ArrayList arrayList = byfVar2.c;
        if (z) {
            byfVar2.o();
            byfVar2.M = false;
            byfVar2.N = 0L;
            byfVar2.h0 = false;
            byfVar2.s();
            eoa eoaVar = byfVar2.Z;
            if (eoaVar != null) {
                eoaVar.d();
                byfVar2.Z = null;
            }
            byfVar2.a0 = 1.0f;
            pf2Var.invalidate();
            if (pf2Var.getParent() instanceof View) {
                ((View) pf2Var.getParent()).invalidate();
            }
            byfVar2.t();
            byfVar2.R = 0.0f;
            byfVar2.S = 0L;
            byfVar2.l.stop();
            byfVar2.H = false;
        }
        byfVar2.g0 = c4;
        byfVar2.l0 = racVar;
        boolean z6 = (c4 || z5) ? false : true;
        byfVar2.i0 = z6;
        if (z6) {
            unVar.f(true, 0.0f);
            byfVar2.M = false;
            byfVar2.N = 0L;
        } else if (z) {
            unVar.f(true, 1.0f);
            z2 = false;
            byfVar2.M = false;
            byfVar2.N = 0L;
            byfVar2.m0 = z2;
            boolean z7 = !c4 && i2 == 2;
            z3 = !c4 && i2 == 1;
            if (byfVar2.h0 && c4 && i2 == 0) {
                byfVar2.l();
                byfVar2.p();
                byfVar2.t = 18.0f;
                byfVar2.u.f();
                pf2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    unVar.f(true, 1.0f);
                    byfVar2.M = false;
                    byfVar2.N = 0L;
                }
            } else {
                if (!byfVar2.h0) {
                    byfVar2.P = SystemClock.elapsedRealtime();
                }
                unVar.f(true, 0.0f);
                byfVar2.M = false;
                z4 = z7;
                byfVar2.N = 0L;
            }
            byfVar2.w();
            byfVar2.h0 = z3;
            byfVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                zxf zxfVar = byfVar2.d0;
                if (zxfVar != null && byfVar2.e0 == 0 && !zxfVar.d() && !byfVar2.d0.c()) {
                    byfVar2.d0.a();
                    pf2Var.invalidate();
                }
            } else {
                byfVar2.n();
                zxf zxfVar2 = byfVar2.d0;
                zxfVar2.v = 0L;
                if (zxfVar2.d() || byfVar2.d0.c()) {
                    zxf zxfVar3 = byfVar2.d0;
                    zxfVar3.b = -1L;
                    zxfVar3.c = -1L;
                }
                pf2Var.invalidate();
            }
            int u0 = !z4 ? eve.u0(eve.k7, byfVar2.b) : c4 ? -15352320 : -11814402;
            boolean z8 = z4;
            byfVar2.y0 = z8;
            i = byfVar2.U;
            if (i != 0) {
                byfVar2.V = u0;
                byfVar2.U = u0;
                byfVar2.T = u0;
            } else if (u0 != i) {
                byfVar2.T = byfVar2.V;
                byfVar2.U = u0;
                byfVar2.J.f(true, 0.0f);
                pf2Var.invalidate();
            }
            String M02 = !z8 ? md6.M0(2131742240, null) : c4 ? md6.M0(2131742238, null) : md6.M0(2131742239, null);
            yxf yxfVar = byfVar2.I;
            if (z3) {
                yxfVar.i(10, M02);
            } else {
                yxfVar.h(10, M02, true);
            }
            SpannableStringBuilder w = c.w(c.u(Math.abs(racVar.amount), false), 0.75f);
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
            byfVar2.n0 = new tre(spannableStringBuilder, 16.0f, pm.o());
            String str = racVar.peer_address;
            Locale locale = Locale.US;
            String f = e0g.f(e0g.d(str.toUpperCase(locale)));
            tre treVar = new tre("", 9.3f, pm.r1("fonts/rmono.ttf"));
            treVar.l(2);
            byfVar2.o0 = treVar;
            treVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                tre treVar2 = new tre("", 10.0f, Typeface.create(pm.r1("fonts/rmono.ttf"), 1));
                byfVar2.p0 = treVar2;
                treVar2.p(TextUtils.ellipsize(pm.O2(M0.toUpperCase(locale)), byfVar2.p0.a, ((int) byfVar2.getWidth()) - pm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                byfVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(racVar.comment)) {
                tre treVar3 = new tre("", 12.0f, null);
                treVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                treVar3.a();
                treVar3.o(pm.M(184.0f));
                byfVar2.q0 = treVar3;
                if ((racVar.comment_encrypted || racVar.comment_encrypted_preparing) && !byfVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    ute uteVar = new ute();
                    uteVar.a |= 256;
                    spannableStringBuilder2.setSpan(new vte(uteVar, 0), 0, spannableStringBuilder2.length(), 33);
                    byfVar2.q0.p(spannableStringBuilder2);
                    wna.c(pf2Var, byfVar2.q0.b, stack, arrayList);
                    byfVar2.u(byfVar2.e);
                } else {
                    treVar3.p(lw3.m(racVar.comment, treVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                byfVar2.q0 = null;
            }
            this.I0 = n57Var.k.send_state;
            return this.H0;
        }
        z2 = false;
        byfVar2.m0 = z2;
        if (c4) {
        }
        if (c4) {
        }
        if (byfVar2.h0) {
            byfVar2.l();
            byfVar2.p();
            byfVar2.t = 18.0f;
            byfVar2.u.f();
            pf2Var.invalidate();
        }
        if (z3) {
        }
        byfVar2.w();
        byfVar2.h0 = z3;
        byfVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        byfVar2.y0 = z82;
        i = byfVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        yxf yxfVar2 = byfVar2.I;
        if (z3) {
        }
        SpannableStringBuilder w2 = c.w(c.u(Math.abs(racVar.amount), false), 0.75f);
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
        byfVar2.n0 = new tre(spannableStringBuilder, 16.0f, pm.o());
        String str2 = racVar.peer_address;
        Locale locale2 = Locale.US;
        String f2 = e0g.f(e0g.d(str2.toUpperCase(locale2)));
        tre treVar4 = new tre("", 9.3f, pm.r1("fonts/rmono.ttf"));
        treVar4.l(2);
        byfVar2.o0 = treVar4;
        treVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(racVar.comment)) {
        }
        this.I0 = n57Var.k.send_state;
        return this.H0;
    }

    public final boolean k0() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var == this.H0;
    }

    public final boolean l0(float f, float f2, sn1 sn1Var) {
        n57 messageObject = getMessageObject();
        if (k0() && !messageObject.c4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + pm.M(140.0f) <= f2) {
                byf byfVar = this.H0;
                n39 n39Var = byfVar.l;
                if (byfVar.i0 && byfVar.j0 == null) {
                    byfVar.i0 = false;
                    byfVar.k0 = sn1Var;
                    byfVar.K.f(true, 0.0f);
                    byfVar.M = false;
                    byfVar.N = 0L;
                    byfVar.l();
                    byfVar.p();
                    byfVar.t = 18.0f;
                    byfVar.u.f();
                    n39Var.P(true, 0.0f);
                    n39Var.start();
                    byfVar.H = true;
                    float f4 = byfVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    byfVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    byfVar.j0.setInterpolator(q33.h);
                    byfVar.j0.addUpdateListener(new zm1(byfVar, f4, (byte) 9));
                    byfVar.j0.addListener(new hsf(byfVar, (byte) 8));
                    byfVar.j0.start();
                    byfVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    hg7.c0(getCurrentAccount()).e2(n57.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // c82, pl1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(getCurrentAccount()).b(this, jq7.i4);
    }

    @Override // c82, pl1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(getCurrentAccount()).n(this, jq7.i4);
    }

    @Override // pl1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byf byfVar = this.H0;
        ayf ayfVar = byfVar == null ? null : byfVar.m;
        if (ayfVar != null) {
            ayfVar.layout(0, 0, pm.M(42.0f), pm.M(42.0f));
        }
    }

    @Override // pl1, android.view.View
    public final void onMeasure(int i, int i2) {
        byf byfVar = this.H0;
        ayf ayfVar = byfVar == null ? null : byfVar.m;
        if (ayfVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), TLObject.FLAG_30);
            ayfVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // pl1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        byf byfVar = this.H0;
        if (byfVar != null) {
            byfVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override // c82, pl1
    public final void t(n57 n57Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.t(n57Var, z, z2);
        byf byfVar = this.H0;
        if (byfVar != null) {
            pf2 pf2Var = byfVar.a;
            byfVar.n = z;
            boolean z3 = true;
            if (z && byfVar.m == null && !byfVar.o && qm8.B(pf2Var) && yda.o() != 0 && (activityManager = (ActivityManager) pf2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                ayf ayfVar = new ayf(byfVar, pf2Var.getContext(), new xxf(byfVar, (byte) 1));
                byfVar.m = ayfVar;
                pf2Var.addView(ayfVar, new ViewGroup.LayoutParams(pm.M(42.0f), pm.M(42.0f)));
            }
            ayf ayfVar2 = byfVar.m;
            if (ayfVar2 != null) {
                ayfVar2.setVisibility((!z || byfVar.o) ? 8 : 0);
                ayf ayfVar3 = byfVar.m;
                if (z && !byfVar.o) {
                    z3 = false;
                }
                ayfVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            byfVar.o();
            byfVar.s();
        }
    }
}
