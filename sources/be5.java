// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class be5 extends FrameLayout implements qrb {
    public final rb0 E;
    public ed2 F;
    public TLRPC.GroupCallParticipant G;
    public TLRPC.User H;
    public TLRPC.Chat I;
    public final Paint J;
    public boolean K;
    public boolean L;
    public int M;
    public k5 N;
    public boolean O;
    public boolean P;
    public byte Q;
    public long R;
    public final wd5 S;
    public final wd5 T;
    public int U;
    public final wd5 V;
    public final wd5 W;
    public final ae5 a;
    public boolean a0;
    public final de0 b;
    public boolean b0;
    public final xpa c;
    public boolean c0;
    public final xpa[] d;
    public final Drawable d0;
    public final xpa e;
    public AnimatorSet e0;
    public final s59 f;
    public float f0;
    public int g0;
    public final p59 h;
    public final p59 n;
    public final ul r;
    public final ul s;
    public mi5 w;
    public Drawable x;
    public final xd5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [wd5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [wd5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [wd5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [wd5] */
    public be5(Context context) {
        super(context);
        this.d = new xpa[5];
        final byte b = 0;
        this.S = new Runnable(this) { // from class: wd5
            public final /* synthetic */ be5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                be5 be5Var = this.b;
                switch (b2) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        break;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = lq7.E1;
                        if (nextInt >= 32) {
                            int i3 = lq7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        p59Var2.K(i2);
                        p59Var2.N(i2 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i);
                        s59Var.d();
                        break;
                    case 2:
                        be5Var.a(true, true);
                        break;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        break;
                    default:
                        be5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.T = new Runnable(this) { // from class: wd5
            public final /* synthetic */ be5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                be5 be5Var = this.b;
                switch (b22) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        break;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = lq7.E1;
                        if (nextInt >= 32) {
                            int i3 = lq7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        p59Var2.K(i2);
                        p59Var2.N(i2 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i);
                        s59Var.d();
                        break;
                    case 2:
                        be5Var.a(true, true);
                        break;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        break;
                    default:
                        be5Var.a(true, true);
                        break;
                }
            }
        };
        this.U = xrb.ih;
        final byte b3 = 2;
        this.V = new Runnable(this) { // from class: wd5
            public final /* synthetic */ be5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                be5 be5Var = this.b;
                switch (b22) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        break;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = lq7.E1;
                        if (nextInt >= 32) {
                            int i3 = lq7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        p59Var2.K(i2);
                        p59Var2.N(i2 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i);
                        s59Var.d();
                        break;
                    case 2:
                        be5Var.a(true, true);
                        break;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        break;
                    default:
                        be5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.W = new Runnable(this) { // from class: wd5
            public final /* synthetic */ be5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                be5 be5Var = this.b;
                switch (b22) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        break;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = lq7.E1;
                        if (nextInt >= 32) {
                            int i3 = lq7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        p59Var2.K(i2);
                        p59Var2.N(i2 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i);
                        s59Var.d();
                        break;
                    case 2:
                        be5Var.a(true, true);
                        break;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        break;
                    default:
                        be5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: wd5
            public final /* synthetic */ be5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                be5 be5Var = this.b;
                switch (b22) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        break;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = lq7.E1;
                        if (nextInt >= 32) {
                            int i3 = lq7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        p59Var2.K(i2);
                        p59Var2.N(i2 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i);
                        s59Var.d();
                        break;
                    case 2:
                        be5Var.a(true, true);
                        break;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        break;
                    default:
                        be5Var.a(true, true);
                        break;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(xrb.w0(null, xrb.Xg, false));
        this.E = new rb0((trb) null);
        setClipChildren(false);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(hl.M(24.0f));
        boolean z = xd6.a0;
        addView(de0Var, rwe.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        xd5 xd5Var = new xd5(this, context);
        this.y = xd5Var;
        xd5Var.setSize(hl.M(26.0f));
        xd5Var.setProgressColor(-1);
        xd5Var.setNoProgress(false);
        boolean z2 = xd6.a0;
        addView(xd5Var, rwe.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        hl.U3(xd5Var, false, 1.0f, true, false);
        xpa xpaVar = new xpa(context);
        this.c = xpaVar;
        vsb.W(xpaVar, xrb.eh, null);
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(16);
        xpaVar.setDrawablePadding(hl.M(6.0f));
        xpaVar.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z3 = xd6.a0;
        addView(xpaVar, rwe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new ul(hl.M(20.0f), 9, xpaVar, false);
        this.s = new ul(hl.M(20.0f), 9, xpaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        vsb.x(this, drawable, xrb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            xpa[] xpaVarArr = this.d;
            if (i >= xpaVarArr.length) {
                break;
            }
            xpaVarArr[i] = new yd5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((xd6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                vsb.W(this.d[i], xrb.ih, null);
                View view = this.d[i];
                boolean z4 = xd6.a0;
                addView(view, rwe.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    vsb.W(this.d[i], xrb.gh, null);
                    this.d[i].k(xd6.M0(2131748623, null));
                } else if (i == 1) {
                    vsb.W(this.d[i], xrb.hh, null);
                    this.d[i].k(xd6.M0(2131744991, null));
                    this.d[i].setDrawablePadding(hl.M(2.0f));
                } else if (i == 2) {
                    vsb.W(this.d[i], xrb.jh, null);
                    this.d[i].k(xd6.M0(2131743001, null));
                } else if (i == 3) {
                    vsb.W(this.d[i], xrb.gh, null);
                    this.d[i].k(xd6.M0(2131742500, null));
                }
                View view2 = this.d[i];
                boolean z5 = xd6.a0;
                addView(view2, rwe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        xpa xpaVar2 = new xpa(context);
        this.e = xpaVar2;
        xpaVar2.setMaxLines(3);
        xpaVar2.setTextSize(15);
        vsb.W(xpaVar2, xrb.ih, null);
        xpaVar2.setVisibility(8);
        addView(xpaVar2, rwe.d(-1, 60.0f, (xd6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        p59 p59Var = new p59(R.raw.voice_outlined2, hl.M(34.0f), hl.M(32.0f), true, null);
        this.h = p59Var;
        this.n = new p59(R.raw.hand_1, hl.M(34.0f), hl.M(32.0f), true, null);
        s59 s59Var = new s59(context);
        this.f = s59Var;
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        s59Var.setAnimation(p59Var);
        hf0 f0 = xrb.f0(xrb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        s59Var.setBackground(f0);
        s59Var.setImportantForAccessibility(2);
        addView(s59Var, rwe.d(48, -1.0f, (xd6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        s59Var.setOnClickListener(new uc5(this, b4));
        this.a = new ae5(hl.M(26.0f), hl.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x0121, code lost:
    
        if (r9 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0132, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0130, code lost:
    
        r7 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x012e, code lost:
    
        if (r9 == false) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0242 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02da  */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, be5, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z, boolean z2) {
        int w0;
        byte b;
        byte b2;
        boolean z3;
        boolean c;
        boolean c2;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        float M;
        int i2;
        boolean K;
        ?? r11;
        boolean z4;
        boolean z5;
        int w02;
        if (this.F == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.G.raise_hand_rating == 0) ? false : true;
        s59 s59Var = this.f;
        s59Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.G.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.b0 || !z9 || z8) {
                this.b0 = z9;
                boolean z10 = this.a0;
                wd5 wd5Var = this.W;
                if (z10) {
                    hl.r(wd5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    hl.e3(wd5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(a77.B1(this.G.peer));
        if (groupCallParticipant2 != null) {
            this.G = groupCallParticipant2;
        }
        boolean z11 = this.G.muted_by_you && !c();
        boolean z12 = !c() ? (!this.G.muted || (this.b0 && z8)) && !z11 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.b0 && z8);
        if (z12) {
            boolean z13 = this.G.can_self_unmute;
        }
        boolean isEmpty = TextUtils.isEmpty(this.G.about);
        this.P = false;
        wd5 wd5Var2 = this.V;
        hl.r(wd5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    w0 = xrb.w0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    w02 = xrb.w0(null, xrb.jh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    w02 = xrb.w0(null, xrb.gh, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        hl.e3(wd5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = w02;
                z3 = z5;
                w0 = i3;
                c = c();
                xpa[] xpaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                xpa xpaVar = this.e;
                if (!c2) {
                }
                animatorSet = this.e0;
                if (animatorSet == null) {
                }
                if (z) {
                }
                animatorSet.cancel();
                this.e0 = null;
                if (z) {
                }
                if (!z) {
                }
            }
            z5 = false;
            if (z5) {
            }
            int i32 = w02;
            z3 = z5;
            w0 = i32;
            c = c();
            xpa[] xpaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            xpa xpaVar2 = this.e;
            if (!c2) {
            }
            animatorSet = this.e0;
            if (animatorSet == null) {
            }
            if (z) {
            }
            animatorSet.cancel();
            this.e0 = null;
            if (z) {
            }
            if (!z) {
            }
        } else {
            if (this.b0 && z8) {
                w0 = xrb.w0(null, xrb.hh, false);
                b2 = 1;
                z3 = false;
                c = c();
                xpa[] xpaVarArr22 = this.d;
                if (!c) {
                    vsb.W(xpaVarArr22[4], this.U, null);
                }
                c2 = c();
                xpa xpaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                xpaVarArr22[4].k(xd6.M0(2131743911, null));
                            } else {
                                xpaVarArr22[4].k(xd6.M0(2131743910, null));
                            }
                            vsb.W(xpaVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                xpaVarArr22[4].k(xd6.M0(2131743908, null));
                            } else {
                                xpaVarArr22[4].k(xd6.M0(2131743907, null));
                            }
                            vsb.W(xpaVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        xpaVarArr22[4].k(xd6.M0(2131743788, null));
                        vsb.W(xpaVarArr22[4], xrb.gh, null);
                    } else {
                        xpaVarArr22[4].k(xd6.M0(2131743909, null));
                        vsb.W(xpaVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        xpaVar22.l(xpaVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        xpaVar22.setTag(R.id.theme_bind, null);
                        xpaVar22.setTextColor(xpaVarArr22[b2].getTextColor());
                    } else {
                        xpaVar22.l(hl.K2(this.G.about), false);
                        this.g0 = -1;
                        vsb.W(xpaVar22, xrb.ih, null);
                    }
                } else if (isEmpty) {
                    xpaVarArr22[4].k("");
                    xpaVar22.l("", false);
                } else {
                    xpaVarArr22[4].k(hl.K2(this.G.about));
                    xpaVar22.l("", false);
                }
                animatorSet = this.e0;
                boolean z15 = animatorSet == null && !(b2 == this.Q && this.M == w0);
                if ((z || z15) && animatorSet != null) {
                    animatorSet.cancel();
                    this.e0 = null;
                }
                if (z || this.M != w0 || z15) {
                    if (!z) {
                        arrayList = new ArrayList();
                        int i4 = this.M;
                        this.M = w0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new cn(this, i4, w0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = gd2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                xpaVarArr22[1].setLeftDrawable(this.d0);
                                xpa xpaVar3 = xpaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                xpaVar3.k(xd6.a0("SpeakingWithVolume", null, 2131744990, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                xpaVarArr22[1].setLeftDrawable((Drawable) null);
                                xpaVarArr22[1].k(xd6.M0(2131744991, null));
                            }
                        } else {
                            i = 0;
                        }
                        if (!c()) {
                            b(4);
                        } else if (!z || b2 != this.Q || z15) {
                            if (z) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Property property = View.ALPHA;
                                float f = -2.0f;
                                Property property2 = View.TRANSLATION_Y;
                                if (b2 == 0) {
                                    int i6 = i;
                                    while (i6 < xpaVarArr22.length) {
                                        xpa xpaVar4 = xpaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : hl.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(xpaVar4, (Property<xpa, Float>) property2, fArr));
                                        xpa xpaVar5 = xpaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(xpaVar5, (Property<xpa, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < xpaVarArr22.length) {
                                        xpa xpaVar6 = xpaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = hl.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(xpaVar6, (Property<xpa, Float>) property2, fArr3));
                                        xpa xpaVar7 = xpaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(xpaVar7, (Property<xpa, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.Q = b2;
                        }
                        ae5 ae5Var = this.a;
                        ae5Var.i = b2;
                        if (!z) {
                            ae5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.e0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.e0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.e0 = animatorSet3;
                            animatorSet3.addListener(new uy1(this, b2, (byte) 2));
                            this.e0.playTogether(arrayList);
                            this.e0.setDuration(180L);
                            this.e0.start();
                        }
                        if (!z && this.K == z12 && this.L == z3) {
                            z4 = i;
                        } else {
                            p59 p59Var = this.h;
                            if (z3) {
                                s59Var.setAnimation(p59Var);
                                p59Var.N(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    K = p59Var.K(21);
                                } else {
                                    i2 = 64;
                                }
                                K = p59Var.K(i2);
                            } else {
                                K = p59Var.K(84);
                                if (z) {
                                    p59Var.N(83, this.T);
                                } else {
                                    p59Var.N(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                p59Var.I(p59Var.f - 1, false, true);
                                s59Var.invalidate();
                            } else {
                                if (K) {
                                    if (b2 == 3) {
                                        p59Var.H(63);
                                    } else if (z12 && this.L && !z3) {
                                        p59Var.H(0);
                                    } else if (z12) {
                                        p59Var.H(43);
                                    } else {
                                        p59Var.H(21);
                                    }
                                }
                                s59Var.d();
                                r11 = 0;
                            }
                            this.K = z12;
                            this.L = z3;
                            z4 = r11;
                        }
                        if (!this.b0) {
                            ae5Var.c(0.0d);
                        }
                        ae5Var.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.M = w0;
                    s59Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                    xrb.F1(s59Var.getDrawable(), w0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                ae5 ae5Var2 = this.a;
                ae5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                p59 p59Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.K = z12;
                this.L = z3;
                z4 = r11;
                if (!this.b0) {
                }
                ae5Var2.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                return;
            }
            w0 = xrb.w0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        xpa[] xpaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        xpa xpaVar222 = this.e;
        if (!c2) {
        }
        animatorSet = this.e0;
        if (animatorSet == null) {
        }
        if (z) {
        }
        animatorSet.cancel();
        this.e0 = null;
        if (z) {
        }
        if (!z) {
        }
    }

    public final void b(int i) {
        xpa[] xpaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            xpaVarArr = this.d;
            if (i3 >= xpaVarArr.length) {
                break;
            }
            xpaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < xpaVarArr.length) {
                xpaVarArr[i2].setTranslationY(i2 == i ? 0.0f : hl.M(-2.0f));
                xpaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < xpaVarArr.length) {
            xpa xpaVar = xpaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = hl.M(i2 == 0 ? 2.0f : -2.0f);
            }
            xpaVar.setTranslationY(M);
            xpaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
            i2++;
        }
    }

    public final boolean c() {
        long j = this.R;
        if (j > 0) {
            TLRPC.User user = this.H;
            return user != null && user.id == j;
        }
        TLRPC.Chat chat = this.I;
        return chat != null && chat.id == (-j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.O) {
            Paint paint = this.J;
            int alpha = paint.getAlpha();
            float f = this.f0;
            if (f != 0.0f) {
                paint.setAlpha((int) ((1.0f - f) * alpha));
            } else {
                paint.setAlpha((int) ((1.0f - this.d[4].getFullAlpha()) * alpha));
            }
            float M = xd6.a0 ? 0.0f : hl.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        de0 de0Var = this.b;
        int measuredWidth = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
        int measuredHeight = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
        ae5 ae5Var = this.a;
        ae5Var.f();
        if (this.f0 == 0.0f) {
            ae5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        de0Var.setScaleX(ae5Var.b());
        de0Var.setScaleY(ae5Var.b());
        float b = ae5Var.b();
        xd5 xd5Var = this.y;
        xd5Var.setScaleX(b);
        xd5Var.setScaleY(ae5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, ed2 ed2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = ed2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long B1 = a77.B1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        xpa xpaVar = this.c;
        de0 de0Var = this.b;
        rb0 rb0Var = this.E;
        ul ulVar = this.s;
        if (B1 > 0) {
            TLRPC.User X1 = ef7.s1(k5Var2.a).X1(Long.valueOf(B1));
            this.H = X1;
            this.I = null;
            int i = this.N.a;
            rb0Var.q(X1);
            xpaVar.l(jfc.r(this.H), false);
            c = ig3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    mi5 mi5Var = this.w;
                    if (mi5Var == null) {
                        mi5Var = new mi5(getContext());
                    }
                    this.w = mi5Var;
                    ulVar.g(mi5Var, z);
                } else if (ig3.f(user.emoji_status) != 0) {
                    ulVar.j(ig3.f(this.H.emoji_status), z);
                }
                ulVar.k(Integer.valueOf(xrb.w0(null, xrb.Ck, false)));
                xpaVar.i(ulVar);
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    de0Var.n(mp5.e(fileLocation), "50_50", rb0Var, null);
                } else {
                    mp5 l = mp5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    de0Var.n(l, "50_50", rb0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                ulVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new zd5(hl.M(14.0f), hl.M(14.0f), this.x);
                }
                ulVar.g(this.x, z);
            }
            ulVar.k(Integer.valueOf(xrb.w0(null, xrb.Ck, false)));
            xpaVar.i(ulVar);
            ImageReceiver imageReceiver2 = de0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = ef7.s1(k5Var2.a).M0(Long.valueOf(-B1));
            this.I = M0;
            this.H = null;
            int i3 = this.N.a;
            rb0Var.p(M0);
            c = ig3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                xpaVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    mi5 mi5Var2 = this.w;
                    if (mi5Var2 == null) {
                        mi5Var2 = new mi5(getContext());
                    }
                    this.w = mi5Var2;
                    ulVar.g(mi5Var2, z);
                } else if (ig3.f(chat2.emoji_status) != 0) {
                    ulVar.j(ig3.f(this.I.emoji_status), z);
                } else {
                    ulVar.g(null, z);
                }
                de0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    de0Var.n(mp5.e(fileLocation), "50_50", rb0Var, null);
                } else {
                    mp5 a = mp5.a(1, this.I);
                    this.c0 = a != null;
                    de0Var.n(a, "50_50", rb0Var, this.I);
                }
            }
        }
        ul ulVar2 = this.r;
        if (c != 0) {
            ulVar2.j(c, z);
            xpaVar.setLeftDrawable(ulVar2);
            ulVar2.k(Integer.valueOf(xrb.w0(null, xrb.Ck, false)));
        } else {
            ulVar2.g(null, z);
            xpaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = xrb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            s59 s59Var = this.f;
            s59Var.setColorFilter(porterDuffColorFilter);
            xrb.F1(s59Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public de0 getAvatarImageView() {
        return this.b;
    }

    public ae5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        xpa xpaVar = this.e;
        if (TextUtils.isEmpty(xpaVar.getText()) || !this.c0) {
            xpaVar = this.d[4];
        }
        if (xpaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return hl.M(8.0f) + xpaVar.getTop() + xpaVar.getTextHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.G;
    }

    public long getPeerId() {
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        if (groupCallParticipant == null) {
            return 0L;
        }
        return a77.B1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        ul ulVar = this.s;
        if (ulVar != null) {
            ulVar.a();
        }
        ul ulVar2 = this.r;
        if (ulVar2 != null) {
            ulVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            hl.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ul ulVar = this.s;
        if (ulVar != null) {
            ulVar.b();
        }
        ul ulVar2 = this.r;
        if (ulVar2 != null) {
            ulVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xd6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742937 : 2131742874, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        xpa[] xpaVarArr = this.d;
        if (z) {
            xpaVarArr[4].setTranslationY(0.0f);
        } else {
            xpaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        ae5 ae5Var = this.a;
        if (d <= 1.5d) {
            ae5Var.c(0.0d);
            return;
        }
        boolean z = this.a0;
        wd5 wd5Var = this.W;
        if (z) {
            hl.r(wd5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        ae5Var.c(d);
        hl.e3(wd5Var, 500L);
        this.a0 = true;
    }

    public void setDrawAvatar(boolean z) {
        de0 de0Var = this.b;
        if (de0Var.getImageReceiver().R0 != z) {
            de0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.f0 = f;
        this.c.setTranslationX((xd6.a0 ? hl.M(53.0f) : -hl.M(53.0f)) * f);
        boolean c = c();
        xpa xpaVar = this.e;
        xpa[] xpaVarArr = this.d;
        if (!c || f <= 0.0f) {
            xpaVar.setVisibility(8);
            for (int i = 0; i < xpaVarArr.length; i++) {
                if (TextUtils.isEmpty(xpaVarArr[4].getText()) || xpaVarArr[4].getLineCount() <= 1) {
                    xpaVarArr[i].setTranslationX((xd6.a0 ? hl.M(53.0f) : -hl.M(53.0f)) * f);
                    xpaVarArr[i].h(0, 0);
                } else {
                    xpaVarArr[i].h(hl.M(92.0f), xd6.a0 ? hl.M(48.0f) : hl.M(53.0f));
                    xpaVarArr[i].setFullAlpha(f);
                    xpaVarArr[i].setTranslationX(0.0f);
                    xpaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            xpaVar.setTranslationX((xd6.a0 ? -hl.M(53.0f) : hl.M(53.0f)) * f2);
            xpaVar.setVisibility(0);
            xpaVar.setAlpha(f);
            xpaVarArr[4].setAlpha(f2);
            xpa xpaVar2 = xpaVarArr[4];
            boolean z = xd6.a0;
            int M = hl.M(53.0f);
            if (!z) {
                M = -M;
            }
            xpaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        s59 s59Var = this.f;
        s59Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        s59Var.setScaleX(f4);
        s59Var.setScaleY(f4);
        invalidate();
    }

    @Override // qrb
    public final void updateColors() {
        xpa xpaVar;
        xpa[] xpaVarArr;
        xpa xpaVar2;
        try {
            this.J.setColor(xrb.w0(null, xrb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (xpaVar = this.e) != null && (xpaVarArr = this.d) != null && i < xpaVarArr.length && (xpaVar2 = xpaVarArr[i]) != null) {
                vsb.a0(xpaVar2);
                xpaVar.setTextColor(xpaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(be5 be5Var) {
    }
}
