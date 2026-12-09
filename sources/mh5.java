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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class mh5 extends FrameLayout implements fwb {
    public final zc0 E;
    public ue2 F;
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
    public final qua c;
    public boolean c0;
    public final qua[] d;
    public final Drawable d0;
    public final qua e;
    public AnimatorSet e0;
    public final la9 f;
    public float f0;
    public int g0;
    public final ia9 h;
    public final ia9 n;
    public final om r;
    public final om s;
    public xl5 w;
    public Drawable x;
    public final ih5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [hh5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [hh5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [hh5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [hh5] */
    public mh5(Context context) {
        super(context);
        byte b = 5;
        this.d = new qua[5];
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        break;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = dv7.E1;
                        if (nextInt >= 32) {
                            int i3 = dv7.O3;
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
                        ia9Var2.L(i2);
                        ia9Var2.O(i2 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i);
                        la9Var.d();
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        break;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = dv7.E1;
                        if (nextInt >= 32) {
                            int i3 = dv7.O3;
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
                        ia9Var2.L(i2);
                        ia9Var2.O(i2 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i);
                        la9Var.d();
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
        this.U = nwb.gh;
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        break;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = dv7.E1;
                        if (nextInt >= 32) {
                            int i3 = dv7.O3;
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
                        ia9Var2.L(i2);
                        ia9Var2.O(i2 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i);
                        la9Var.d();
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        break;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = dv7.E1;
                        if (nextInt >= 32) {
                            int i3 = dv7.O3;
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
                        ia9Var2.L(i2);
                        ia9Var2.O(i2 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i);
                        la9Var.d();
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        break;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = dv7.E1;
                        if (nextInt >= 32) {
                            int i3 = dv7.O3;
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
                        ia9Var2.L(i2);
                        ia9Var2.O(i2 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i);
                        la9Var.d();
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
        paint.setColor(nwb.x0(null, nwb.Vg, false));
        this.E = new zc0((iwb) null);
        setClipChildren(false);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = kh6.a0;
        addView(lf0Var, k1f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        ih5 ih5Var = new ih5(this, context);
        this.y = ih5Var;
        ih5Var.setSize(bm.M(26.0f));
        ih5Var.setProgressColor(-1);
        ih5Var.setNoProgress(false);
        boolean z2 = kh6.a0;
        addView(ih5Var, k1f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        bm.W3(ih5Var, false, 1.0f, true, false);
        qua quaVar = new qua(context);
        this.c = quaVar;
        lxb.W(quaVar, nwb.ch, null);
        quaVar.setTypeface(bm.o());
        quaVar.setTextSize(16);
        quaVar.setDrawablePadding(bm.M(6.0f));
        quaVar.setGravity((kh6.a0 ? 5 : 3) | 48);
        boolean z3 = kh6.a0;
        addView(quaVar, k1f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new om(bm.M(20.0f), 9, quaVar, false);
        this.s = new om(bm.M(20.0f), 9, quaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        lxb.x(this, drawable, nwb.fh, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            qua[] quaVarArr = this.d;
            if (i >= quaVarArr.length) {
                break;
            }
            quaVarArr[i] = new jh5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((kh6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                lxb.W(this.d[i], nwb.gh, null);
                View view = this.d[i];
                boolean z4 = kh6.a0;
                addView(view, k1f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    lxb.W(this.d[i], nwb.eh, null);
                    this.d[i].k(kh6.M0(2131748612, null));
                } else if (i == 1) {
                    lxb.W(this.d[i], nwb.fh, null);
                    this.d[i].k(kh6.M0(2131744935, null));
                    this.d[i].setDrawablePadding(bm.M(2.0f));
                } else if (i == 2) {
                    lxb.W(this.d[i], nwb.hh, null);
                    this.d[i].k(kh6.M0(2131742942, null));
                } else if (i == 3) {
                    lxb.W(this.d[i], nwb.eh, null);
                    this.d[i].k(kh6.M0(2131742441, null));
                }
                View view2 = this.d[i];
                boolean z5 = kh6.a0;
                addView(view2, k1f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        qua quaVar2 = new qua(context);
        this.e = quaVar2;
        quaVar2.setMaxLines(3);
        quaVar2.setTextSize(15);
        lxb.W(quaVar2, nwb.gh, null);
        quaVar2.setVisibility(8);
        addView(quaVar2, k1f.d(-1, 60.0f, (kh6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        ia9 ia9Var = new ia9(R.raw.voice_outlined2, bm.M(34.0f), bm.M(32.0f), true, null);
        this.h = ia9Var;
        this.n = new ia9(R.raw.hand_1, bm.M(34.0f), bm.M(32.0f), true, null);
        la9 la9Var = new la9(context);
        this.f = la9Var;
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        la9Var.setAnimation(ia9Var);
        pg0 f0 = nwb.f0(nwb.x0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        la9Var.setBackground(f0);
        la9Var.setImportantForAccessibility(2);
        addView(la9Var, k1f.d(48, -1.0f, (kh6.a0 ? (byte) 3 : (byte) 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        la9Var.setOnClickListener(new tf5(this, b));
        this.a = new lh5(bm.M(26.0f), bm.M(29.0f));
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
        la9 la9Var = this.f;
        la9Var.setEnabled(z7);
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
                    bm.r(hh5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    bm.g3(hh5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(pa7.C1(this.G.peer));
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
        bm.r(hh5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    x0 = nwb.x0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    x02 = nwb.x0(null, nwb.hh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    x02 = nwb.x0(null, nwb.eh, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        bm.g3(hh5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = x02;
                z3 = z5;
                x0 = i3;
                c = c();
                qua[] quaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                qua quaVar = this.e;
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
            qua[] quaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            qua quaVar2 = this.e;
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
                x0 = nwb.x0(null, nwb.fh, false);
                b2 = 1;
                z3 = false;
                c = c();
                qua[] quaVarArr22 = this.d;
                if (!c) {
                    lxb.W(quaVarArr22[4], this.U, null);
                }
                c2 = c();
                qua quaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                quaVarArr22[4].k(kh6.M0(2131743852, null));
                            } else {
                                quaVarArr22[4].k(kh6.M0(2131743851, null));
                            }
                            lxb.W(quaVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                quaVarArr22[4].k(kh6.M0(2131743849, null));
                            } else {
                                quaVarArr22[4].k(kh6.M0(2131743848, null));
                            }
                            lxb.W(quaVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        quaVarArr22[4].k(kh6.M0(2131743729, null));
                        lxb.W(quaVarArr22[4], nwb.eh, null);
                    } else {
                        quaVarArr22[4].k(kh6.M0(2131743850, null));
                        lxb.W(quaVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        quaVar22.l(quaVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        quaVar22.setTag(R.id.theme_bind, null);
                        quaVar22.setTextColor(quaVarArr22[b2].getTextColor());
                    } else {
                        quaVar22.l(bm.M2(this.G.about), false);
                        this.g0 = -1;
                        lxb.W(quaVar22, nwb.gh, null);
                    }
                } else if (isEmpty) {
                    quaVarArr22[4].k("");
                    quaVar22.l("", false);
                } else {
                    quaVarArr22[4].k(bm.M2(this.G.about));
                    quaVar22.l("", false);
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
                            int H = we2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                quaVarArr22[1].setLeftDrawable(this.d0);
                                qua quaVar3 = quaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                quaVar3.k(kh6.a0("SpeakingWithVolume", null, 2131744934, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                quaVarArr22[1].setLeftDrawable((Drawable) null);
                                quaVarArr22[1].k(kh6.M0(2131744935, null));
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
                                    while (i6 < quaVarArr22.length) {
                                        qua quaVar4 = quaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : bm.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(quaVar4, (Property<qua, Float>) property2, fArr));
                                        qua quaVar5 = quaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(quaVar5, (Property<qua, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < quaVarArr22.length) {
                                        qua quaVar6 = quaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = bm.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(quaVar6, (Property<qua, Float>) property2, fArr3));
                                        qua quaVar7 = quaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(quaVar7, (Property<qua, Float>) property, fArr4));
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
                            animatorSet3.addListener(new c02(this, b2, (byte) 2));
                            this.e0.playTogether(arrayList);
                            this.e0.setDuration(180L);
                            this.e0.start();
                        }
                        if (!z && this.K == z12 && this.L == z3) {
                            z4 = i;
                        } else {
                            ia9 ia9Var = this.h;
                            if (z3) {
                                la9Var.setAnimation(ia9Var);
                                ia9Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    L = ia9Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = ia9Var.L(i2);
                            } else {
                                L = ia9Var.L(84);
                                if (z) {
                                    ia9Var.O(83, this.T);
                                } else {
                                    ia9Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                ia9Var.J(ia9Var.f - 1, false, true);
                                la9Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        ia9Var.I(63);
                                    } else if (z12 && this.L && !z3) {
                                        ia9Var.I(0);
                                    } else if (z12) {
                                        ia9Var.I(43);
                                    } else {
                                        ia9Var.I(21);
                                    }
                                }
                                la9Var.d();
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
                    la9Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
                    nwb.H1(la9Var.getDrawable(), x0 & 620756991, true);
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
                ia9 ia9Var2 = this.h;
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
            x0 = nwb.x0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        qua[] quaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        qua quaVar222 = this.e;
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
        qua[] quaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            quaVarArr = this.d;
            if (i3 >= quaVarArr.length) {
                break;
            }
            quaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < quaVarArr.length) {
                quaVarArr[i2].setTranslationY(i2 == i ? 0.0f : bm.M(-2.0f));
                quaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < quaVarArr.length) {
            qua quaVar = quaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = bm.M(i2 == 0 ? 2.0f : -2.0f);
            }
            quaVar.setTranslationY(M);
            quaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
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
            float M = kh6.a0 ? 0.0f : bm.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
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
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, ue2 ue2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = ue2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long C1 = pa7.C1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        qua quaVar = this.c;
        lf0 lf0Var = this.b;
        zc0 zc0Var = this.E;
        om omVar = this.s;
        if (C1 > 0) {
            TLRPC.User X1 = xi7.s1(k5Var2.a).X1(Long.valueOf(C1));
            this.H = X1;
            this.I = null;
            int i = this.N.a;
            zc0Var.q(X1);
            quaVar.l(bkc.r(this.H), false);
            c = gi3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    xl5 xl5Var = this.w;
                    if (xl5Var == null) {
                        xl5Var = new xl5(getContext());
                    }
                    this.w = xl5Var;
                    omVar.g(xl5Var, z);
                } else if (gi3.f(user.emoji_status) != 0) {
                    omVar.j(gi3.f(this.H.emoji_status), z);
                }
                omVar.k(Integer.valueOf(nwb.x0(null, nwb.Ak, false)));
                quaVar.i(omVar);
                ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    lf0Var.n(ws5.e(fileLocation), "50_50", zc0Var, null);
                } else {
                    ws5 l = ws5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    lf0Var.n(l, "50_50", zc0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                omVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new kh5(bm.M(14.0f), bm.M(14.0f), this.x);
                }
                omVar.g(this.x, z);
            }
            omVar.k(Integer.valueOf(nwb.x0(null, nwb.Ak, false)));
            quaVar.i(omVar);
            ImageReceiver imageReceiver2 = lf0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = xi7.s1(k5Var2.a).M0(Long.valueOf(-C1));
            this.I = M0;
            this.H = null;
            int i3 = this.N.a;
            zc0Var.p(M0);
            c = gi3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                quaVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    xl5 xl5Var2 = this.w;
                    if (xl5Var2 == null) {
                        xl5Var2 = new xl5(getContext());
                    }
                    this.w = xl5Var2;
                    omVar.g(xl5Var2, z);
                } else if (gi3.f(chat2.emoji_status) != 0) {
                    omVar.j(gi3.f(this.I.emoji_status), z);
                } else {
                    omVar.g(null, z);
                }
                lf0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    lf0Var.n(ws5.e(fileLocation), "50_50", zc0Var, null);
                } else {
                    ws5 a = ws5.a(1, this.I);
                    this.c0 = a != null;
                    lf0Var.n(a, "50_50", zc0Var, this.I);
                }
            }
        }
        om omVar2 = this.r;
        if (c != 0) {
            omVar2.j(c, z);
            quaVar.setLeftDrawable(omVar2);
            omVar2.k(Integer.valueOf(nwb.x0(null, nwb.Ak, false)));
        } else {
            omVar2.g(null, z);
            quaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = nwb.x0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            la9 la9Var = this.f;
            la9Var.setColorFilter(porterDuffColorFilter);
            nwb.H1(la9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public lf0 getAvatarImageView() {
        return this.b;
    }

    public lh5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        qua quaVar = this.e;
        if (TextUtils.isEmpty(quaVar.getText()) || !this.c0) {
            quaVar = this.d[4];
        }
        if (quaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return bm.M(8.0f) + quaVar.getTop() + quaVar.getTextHeight();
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
        return pa7.C1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        om omVar = this.s;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = this.r;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            bm.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        om omVar = this.s;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.r;
        if (omVar2 != null) {
            omVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, kh6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742878 : 2131742815, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        qua[] quaVarArr = this.d;
        if (z) {
            quaVarArr[4].setTranslationY(0.0f);
        } else {
            quaVarArr[4].setFullAlpha(0.0f);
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
            bm.r(hh5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        lh5Var.c(d);
        bm.g3(hh5Var, 500L);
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
        this.c.setTranslationX((kh6.a0 ? bm.M(53.0f) : -bm.M(53.0f)) * f);
        boolean c = c();
        qua quaVar = this.e;
        qua[] quaVarArr = this.d;
        if (!c || f <= 0.0f) {
            quaVar.setVisibility(8);
            for (int i = 0; i < quaVarArr.length; i++) {
                if (TextUtils.isEmpty(quaVarArr[4].getText()) || quaVarArr[4].getLineCount() <= 1) {
                    quaVarArr[i].setTranslationX((kh6.a0 ? bm.M(53.0f) : -bm.M(53.0f)) * f);
                    quaVarArr[i].h(0, 0);
                } else {
                    quaVarArr[i].h(bm.M(92.0f), kh6.a0 ? bm.M(48.0f) : bm.M(53.0f));
                    quaVarArr[i].setFullAlpha(f);
                    quaVarArr[i].setTranslationX(0.0f);
                    quaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            quaVar.setTranslationX((kh6.a0 ? -bm.M(53.0f) : bm.M(53.0f)) * f2);
            quaVar.setVisibility(0);
            quaVar.setAlpha(f);
            quaVarArr[4].setAlpha(f2);
            qua quaVar2 = quaVarArr[4];
            boolean z = kh6.a0;
            int M = bm.M(53.0f);
            if (!z) {
                M = -M;
            }
            quaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        la9 la9Var = this.f;
        la9Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        la9Var.setScaleX(f4);
        la9Var.setScaleY(f4);
        invalidate();
    }

    @Override // fwb
    public final void updateColors() {
        qua quaVar;
        qua[] quaVarArr;
        qua quaVar2;
        try {
            this.J.setColor(nwb.x0(null, nwb.Vg, false));
            int i = this.g0;
            if (i >= 0 && (quaVar = this.e) != null && (quaVarArr = this.d) != null && i < quaVarArr.length && (quaVar2 = quaVarArr[i]) != null) {
                lxb.a0(quaVar2);
                quaVar.setTextColor(quaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(mh5 mh5Var) {
    }
}
