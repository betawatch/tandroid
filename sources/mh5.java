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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class mh5 extends FrameLayout implements bwb {
    public final zc0 E;
    public te2 F;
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
    public final hh5 S;
    public final hh5 T;
    public int U;
    public final hh5 V;
    public final hh5 W;
    public final lh5 a;
    public boolean a0;
    public final lf0 b;
    public boolean b0;
    public final kua c;
    public boolean c0;
    public final kua[] d;
    public final Drawable d0;
    public final kua e;
    public AnimatorSet e0;
    public final ca9 f;
    public float f0;
    public int g0;
    public final z99 h;
    public final z99 n;
    public final nm r;
    public final nm s;
    public wl5 w;
    public Drawable x;
    public final ih5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [hh5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [hh5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [hh5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [hh5] */
    public mh5(Context context) {
        super(context);
        byte b = 5;
        this.d = new kua[5];
        final byte b2 = 0;
        this.S = new Runnable(this) { // from class: hh5
            public final /* synthetic */ mh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                mh5 mh5Var = this.b;
                switch (b3) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        break;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ru7.E1;
                        if (nextInt >= 32) {
                            int i3 = ru7.O3;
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
                        z99Var2.L(i2);
                        z99Var2.O(i2 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i);
                        ca9Var.d();
                        break;
                    case 2:
                        mh5Var.a(true, true);
                        break;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        break;
                    default:
                        mh5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b3 = 1;
        this.T = new Runnable(this) { // from class: hh5
            public final /* synthetic */ mh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                int i = 0;
                mh5 mh5Var = this.b;
                switch (b32) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        break;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ru7.E1;
                        if (nextInt >= 32) {
                            int i3 = ru7.O3;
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
                        z99Var2.L(i2);
                        z99Var2.O(i2 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i);
                        ca9Var.d();
                        break;
                    case 2:
                        mh5Var.a(true, true);
                        break;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        break;
                    default:
                        mh5Var.a(true, true);
                        break;
                }
            }
        };
        this.U = jwb.gh;
        final byte b4 = 2;
        this.V = new Runnable(this) { // from class: hh5
            public final /* synthetic */ mh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                int i = 0;
                mh5 mh5Var = this.b;
                switch (b32) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        break;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ru7.E1;
                        if (nextInt >= 32) {
                            int i3 = ru7.O3;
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
                        z99Var2.L(i2);
                        z99Var2.O(i2 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i);
                        ca9Var.d();
                        break;
                    case 2:
                        mh5Var.a(true, true);
                        break;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        break;
                    default:
                        mh5Var.a(true, true);
                        break;
                }
            }
        };
        this.W = new Runnable(this) { // from class: hh5
            public final /* synthetic */ mh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = r2;
                int i = 0;
                mh5 mh5Var = this.b;
                switch (b32) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        break;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ru7.E1;
                        if (nextInt >= 32) {
                            int i3 = ru7.O3;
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
                        z99Var2.L(i2);
                        z99Var2.O(i2 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i);
                        ca9Var.d();
                        break;
                    case 2:
                        mh5Var.a(true, true);
                        break;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        break;
                    default:
                        mh5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: hh5
            public final /* synthetic */ mh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                int i = 0;
                mh5 mh5Var = this.b;
                switch (b32) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        break;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ru7.E1;
                        if (nextInt >= 32) {
                            int i3 = ru7.O3;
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
                        z99Var2.L(i2);
                        z99Var2.O(i2 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i);
                        ca9Var.d();
                        break;
                    case 2:
                        mh5Var.a(true, true);
                        break;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        break;
                    default:
                        mh5Var.a(true, true);
                        break;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(jwb.x0(null, jwb.Vg, false));
        this.E = new zc0((ewb) null);
        setClipChildren(false);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(24.0f));
        boolean z = jh6.a0;
        addView(lf0Var, b1f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        ih5 ih5Var = new ih5(this, context);
        this.y = ih5Var;
        ih5Var.setSize(am.M(26.0f));
        ih5Var.setProgressColor(-1);
        ih5Var.setNoProgress(false);
        boolean z2 = jh6.a0;
        addView(ih5Var, b1f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        am.W3(ih5Var, false, 1.0f, true, false);
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        hxb.W(kuaVar, jwb.ch, null);
        kuaVar.setTypeface(am.o());
        kuaVar.setTextSize(16);
        kuaVar.setDrawablePadding(am.M(6.0f));
        kuaVar.setGravity((jh6.a0 ? 5 : 3) | 48);
        boolean z3 = jh6.a0;
        addView(kuaVar, b1f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new nm(am.M(20.0f), 9, kuaVar, false);
        this.s = new nm(am.M(20.0f), 9, kuaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        hxb.x(this, drawable, jwb.fh, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            kua[] kuaVarArr = this.d;
            if (i >= kuaVarArr.length) {
                break;
            }
            kuaVarArr[i] = new jh5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((jh6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                hxb.W(this.d[i], jwb.gh, null);
                View view = this.d[i];
                boolean z4 = jh6.a0;
                addView(view, b1f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    hxb.W(this.d[i], jwb.eh, null);
                    this.d[i].k(jh6.M0(2131748604, null));
                } else if (i == 1) {
                    hxb.W(this.d[i], jwb.fh, null);
                    this.d[i].k(jh6.M0(2131744921, null));
                    this.d[i].setDrawablePadding(am.M(2.0f));
                } else if (i == 2) {
                    hxb.W(this.d[i], jwb.hh, null);
                    this.d[i].k(jh6.M0(2131742928, null));
                } else if (i == 3) {
                    hxb.W(this.d[i], jwb.eh, null);
                    this.d[i].k(jh6.M0(2131742427, null));
                }
                View view2 = this.d[i];
                boolean z5 = jh6.a0;
                addView(view2, b1f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        kua kuaVar2 = new kua(context);
        this.e = kuaVar2;
        kuaVar2.setMaxLines(3);
        kuaVar2.setTextSize(15);
        hxb.W(kuaVar2, jwb.gh, null);
        kuaVar2.setVisibility(8);
        addView(kuaVar2, b1f.d(-1, 60.0f, (jh6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        z99 z99Var = new z99(R.raw.voice_outlined2, am.M(34.0f), am.M(32.0f), true, null);
        this.h = z99Var;
        this.n = new z99(R.raw.hand_1, am.M(34.0f), am.M(32.0f), true, null);
        ca9 ca9Var = new ca9(context);
        this.f = ca9Var;
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        ca9Var.setAnimation(z99Var);
        pg0 f0 = jwb.f0(jwb.x0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        ca9Var.setBackground(f0);
        ca9Var.setImportantForAccessibility(2);
        addView(ca9Var, b1f.d(48, -1.0f, (jh6.a0 ? (byte) 3 : (byte) 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        ca9Var.setOnClickListener(new tf5(this, b));
        this.a = new lh5(am.M(26.0f), am.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, mh5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z, boolean z2) {
        int x0;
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
        boolean L;
        ?? r11;
        boolean z4;
        boolean z5;
        int x02;
        if (this.F == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.G.raise_hand_rating == 0) ? false : true;
        ca9 ca9Var = this.f;
        ca9Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.G.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.b0 || !z9 || z8) {
                this.b0 = z9;
                boolean z10 = this.a0;
                hh5 hh5Var = this.W;
                if (z10) {
                    am.r(hh5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    am.g3(hh5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(ca7.C1(this.G.peer));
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
        hh5 hh5Var2 = this.V;
        am.r(hh5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    x0 = jwb.x0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    x02 = jwb.x0(null, jwb.hh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    x02 = jwb.x0(null, jwb.eh, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        am.g3(hh5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = x02;
                z3 = z5;
                x0 = i3;
                c = c();
                kua[] kuaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                kua kuaVar = this.e;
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
            int i32 = x02;
            z3 = z5;
            x0 = i32;
            c = c();
            kua[] kuaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            kua kuaVar2 = this.e;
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
                x0 = jwb.x0(null, jwb.fh, false);
                b2 = 1;
                z3 = false;
                c = c();
                kua[] kuaVarArr22 = this.d;
                if (!c) {
                    hxb.W(kuaVarArr22[4], this.U, null);
                }
                c2 = c();
                kua kuaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                kuaVarArr22[4].k(jh6.M0(2131743838, null));
                            } else {
                                kuaVarArr22[4].k(jh6.M0(2131743837, null));
                            }
                            hxb.W(kuaVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                kuaVarArr22[4].k(jh6.M0(2131743835, null));
                            } else {
                                kuaVarArr22[4].k(jh6.M0(2131743834, null));
                            }
                            hxb.W(kuaVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        kuaVarArr22[4].k(jh6.M0(2131743715, null));
                        hxb.W(kuaVarArr22[4], jwb.eh, null);
                    } else {
                        kuaVarArr22[4].k(jh6.M0(2131743836, null));
                        hxb.W(kuaVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        kuaVar22.l(kuaVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        kuaVar22.setTag(R.id.theme_bind, null);
                        kuaVar22.setTextColor(kuaVarArr22[b2].getTextColor());
                    } else {
                        kuaVar22.l(am.M2(this.G.about), false);
                        this.g0 = -1;
                        hxb.W(kuaVar22, jwb.gh, null);
                    }
                } else if (isEmpty) {
                    kuaVarArr22[4].k("");
                    kuaVar22.l("", false);
                } else {
                    kuaVarArr22[4].k(am.M2(this.G.about));
                    kuaVar22.l("", false);
                }
                animatorSet = this.e0;
                boolean z15 = animatorSet == null && !(b2 == this.Q && this.M == x0);
                if ((z || z15) && animatorSet != null) {
                    animatorSet.cancel();
                    this.e0 = null;
                }
                if (z || this.M != x0 || z15) {
                    if (!z) {
                        arrayList = new ArrayList();
                        int i4 = this.M;
                        this.M = x0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new bo(this, i4, x0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = ve2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                kuaVarArr22[1].setLeftDrawable(this.d0);
                                kua kuaVar3 = kuaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                kuaVar3.k(jh6.a0("SpeakingWithVolume", null, 2131744920, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                kuaVarArr22[1].setLeftDrawable((Drawable) null);
                                kuaVarArr22[1].k(jh6.M0(2131744921, null));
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
                                    while (i6 < kuaVarArr22.length) {
                                        kua kuaVar4 = kuaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : am.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(kuaVar4, (Property<kua, Float>) property2, fArr));
                                        kua kuaVar5 = kuaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(kuaVar5, (Property<kua, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < kuaVarArr22.length) {
                                        kua kuaVar6 = kuaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = am.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(kuaVar6, (Property<kua, Float>) property2, fArr3));
                                        kua kuaVar7 = kuaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(kuaVar7, (Property<kua, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.Q = b2;
                        }
                        lh5 lh5Var = this.a;
                        lh5Var.i = b2;
                        if (!z) {
                            lh5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.e0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.e0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.e0 = animatorSet3;
                            animatorSet3.addListener(new yz1(this, b2, (byte) 2));
                            this.e0.playTogether(arrayList);
                            this.e0.setDuration(180L);
                            this.e0.start();
                        }
                        if (!z && this.K == z12 && this.L == z3) {
                            z4 = i;
                        } else {
                            z99 z99Var = this.h;
                            if (z3) {
                                ca9Var.setAnimation(z99Var);
                                z99Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    L = z99Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = z99Var.L(i2);
                            } else {
                                L = z99Var.L(84);
                                if (z) {
                                    z99Var.O(83, this.T);
                                } else {
                                    z99Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                z99Var.J(z99Var.f - 1, false, true);
                                ca9Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        z99Var.I(63);
                                    } else if (z12 && this.L && !z3) {
                                        z99Var.I(0);
                                    } else if (z12) {
                                        z99Var.I(43);
                                    } else {
                                        z99Var.I(21);
                                    }
                                }
                                ca9Var.d();
                                r11 = 0;
                            }
                            this.K = z12;
                            this.L = z3;
                            z4 = r11;
                        }
                        if (!this.b0) {
                            lh5Var.c(0.0d);
                        }
                        lh5Var.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.M = x0;
                    ca9Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
                    jwb.H1(ca9Var.getDrawable(), x0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                lh5 lh5Var2 = this.a;
                lh5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                z99 z99Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.K = z12;
                this.L = z3;
                z4 = r11;
                if (!this.b0) {
                }
                lh5Var2.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                return;
            }
            x0 = jwb.x0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        kua[] kuaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        kua kuaVar222 = this.e;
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
        kua[] kuaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            kuaVarArr = this.d;
            if (i3 >= kuaVarArr.length) {
                break;
            }
            kuaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < kuaVarArr.length) {
                kuaVarArr[i2].setTranslationY(i2 == i ? 0.0f : am.M(-2.0f));
                kuaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < kuaVarArr.length) {
            kua kuaVar = kuaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = am.M(i2 == 0 ? 2.0f : -2.0f);
            }
            kuaVar.setTranslationY(M);
            kuaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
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
            float M = jh6.a0 ? 0.0f : am.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        lf0 lf0Var = this.b;
        int measuredWidth = (lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft();
        int measuredHeight = (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop();
        lh5 lh5Var = this.a;
        lh5Var.f();
        if (this.f0 == 0.0f) {
            lh5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        lf0Var.setScaleX(lh5Var.b());
        lf0Var.setScaleY(lh5Var.b());
        float b = lh5Var.b();
        ih5 ih5Var = this.y;
        ih5Var.setScaleX(b);
        ih5Var.setScaleY(lh5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, te2 te2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = te2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long C1 = ca7.C1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        kua kuaVar = this.c;
        lf0 lf0Var = this.b;
        zc0 zc0Var = this.E;
        nm nmVar = this.s;
        if (C1 > 0) {
            TLRPC.User X1 = li7.s1(k5Var2.a).X1(Long.valueOf(C1));
            this.H = X1;
            this.I = null;
            int i = this.N.a;
            zc0Var.q(X1);
            kuaVar.l(rjc.r(this.H), false);
            c = fi3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    wl5 wl5Var = this.w;
                    if (wl5Var == null) {
                        wl5Var = new wl5(getContext());
                    }
                    this.w = wl5Var;
                    nmVar.g(wl5Var, z);
                } else if (fi3.f(user.emoji_status) != 0) {
                    nmVar.j(fi3.f(this.H.emoji_status), z);
                }
                nmVar.k(Integer.valueOf(jwb.x0(null, jwb.Ak, false)));
                kuaVar.i(nmVar);
                ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    lf0Var.n(vs5.e(fileLocation), "50_50", zc0Var, null);
                } else {
                    vs5 l = vs5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    lf0Var.n(l, "50_50", zc0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                nmVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new kh5(am.M(14.0f), am.M(14.0f), this.x);
                }
                nmVar.g(this.x, z);
            }
            nmVar.k(Integer.valueOf(jwb.x0(null, jwb.Ak, false)));
            kuaVar.i(nmVar);
            ImageReceiver imageReceiver2 = lf0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = li7.s1(k5Var2.a).M0(Long.valueOf(-C1));
            this.I = M0;
            this.H = null;
            int i3 = this.N.a;
            zc0Var.p(M0);
            c = fi3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                kuaVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    wl5 wl5Var2 = this.w;
                    if (wl5Var2 == null) {
                        wl5Var2 = new wl5(getContext());
                    }
                    this.w = wl5Var2;
                    nmVar.g(wl5Var2, z);
                } else if (fi3.f(chat2.emoji_status) != 0) {
                    nmVar.j(fi3.f(this.I.emoji_status), z);
                } else {
                    nmVar.g(null, z);
                }
                lf0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    lf0Var.n(vs5.e(fileLocation), "50_50", zc0Var, null);
                } else {
                    vs5 a = vs5.a(1, this.I);
                    this.c0 = a != null;
                    lf0Var.n(a, "50_50", zc0Var, this.I);
                }
            }
        }
        nm nmVar2 = this.r;
        if (c != 0) {
            nmVar2.j(c, z);
            kuaVar.setLeftDrawable(nmVar2);
            nmVar2.k(Integer.valueOf(jwb.x0(null, jwb.Ak, false)));
        } else {
            nmVar2.g(null, z);
            kuaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = jwb.x0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            ca9 ca9Var = this.f;
            ca9Var.setColorFilter(porterDuffColorFilter);
            jwb.H1(ca9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public lf0 getAvatarImageView() {
        return this.b;
    }

    public lh5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        kua kuaVar = this.e;
        if (TextUtils.isEmpty(kuaVar.getText()) || !this.c0) {
            kuaVar = this.d[4];
        }
        if (kuaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return am.M(8.0f) + kuaVar.getTop() + kuaVar.getTextHeight();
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
        return ca7.C1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        nm nmVar = this.s;
        if (nmVar != null) {
            nmVar.a();
        }
        nm nmVar2 = this.r;
        if (nmVar2 != null) {
            nmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            am.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        nm nmVar = this.s;
        if (nmVar != null) {
            nmVar.b();
        }
        nm nmVar2 = this.r;
        if (nmVar2 != null) {
            nmVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, jh6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742864 : 2131742801, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        kua[] kuaVarArr = this.d;
        if (z) {
            kuaVarArr[4].setTranslationY(0.0f);
        } else {
            kuaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        lh5 lh5Var = this.a;
        if (d <= 1.5d) {
            lh5Var.c(0.0d);
            return;
        }
        boolean z = this.a0;
        hh5 hh5Var = this.W;
        if (z) {
            am.r(hh5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        lh5Var.c(d);
        am.g3(hh5Var, 500L);
        this.a0 = true;
    }

    public void setDrawAvatar(boolean z) {
        lf0 lf0Var = this.b;
        if (lf0Var.getImageReceiver().R0 != z) {
            lf0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.f0 = f;
        this.c.setTranslationX((jh6.a0 ? am.M(53.0f) : -am.M(53.0f)) * f);
        boolean c = c();
        kua kuaVar = this.e;
        kua[] kuaVarArr = this.d;
        if (!c || f <= 0.0f) {
            kuaVar.setVisibility(8);
            for (int i = 0; i < kuaVarArr.length; i++) {
                if (TextUtils.isEmpty(kuaVarArr[4].getText()) || kuaVarArr[4].getLineCount() <= 1) {
                    kuaVarArr[i].setTranslationX((jh6.a0 ? am.M(53.0f) : -am.M(53.0f)) * f);
                    kuaVarArr[i].h(0, 0);
                } else {
                    kuaVarArr[i].h(am.M(92.0f), jh6.a0 ? am.M(48.0f) : am.M(53.0f));
                    kuaVarArr[i].setFullAlpha(f);
                    kuaVarArr[i].setTranslationX(0.0f);
                    kuaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            kuaVar.setTranslationX((jh6.a0 ? -am.M(53.0f) : am.M(53.0f)) * f2);
            kuaVar.setVisibility(0);
            kuaVar.setAlpha(f);
            kuaVarArr[4].setAlpha(f2);
            kua kuaVar2 = kuaVarArr[4];
            boolean z = jh6.a0;
            int M = am.M(53.0f);
            if (!z) {
                M = -M;
            }
            kuaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        ca9 ca9Var = this.f;
        ca9Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        ca9Var.setScaleX(f4);
        ca9Var.setScaleY(f4);
        invalidate();
    }

    @Override // bwb
    public final void updateColors() {
        kua kuaVar;
        kua[] kuaVarArr;
        kua kuaVar2;
        try {
            this.J.setColor(jwb.x0(null, jwb.Vg, false));
            int i = this.g0;
            if (i >= 0 && (kuaVar = this.e) != null && (kuaVarArr = this.d) != null && i < kuaVarArr.length && (kuaVar2 = kuaVarArr[i]) != null) {
                hxb.a0(kuaVar2);
                kuaVar.setTextColor(kuaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(mh5 mh5Var) {
    }
}
