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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class hi5 extends FrameLayout implements oxb {
    public final ad0 E;
    public ze2 F;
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
    public final ci5 S;
    public final ci5 T;
    public int U;
    public final ci5 V;
    public final ci5 W;
    public final gi5 a;
    public boolean a0;
    public final mf0 b;
    public boolean b0;
    public final sva c;
    public boolean c0;
    public final sva[] d;
    public final Drawable d0;
    public final sva e;
    public AnimatorSet e0;
    public final db9 f;
    public float f0;
    public int g0;
    public final ab9 h;
    public final ab9 n;
    public final om r;
    public final om s;
    public rm5 w;
    public Drawable x;
    public final di5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [ci5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [ci5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ci5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [ci5] */
    public hi5(Context context) {
        super(context);
        byte b = 5;
        this.d = new sva[5];
        final byte b2 = 0;
        this.S = new Runnable(this) { // from class: ci5
            public final /* synthetic */ hi5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                hi5 hi5Var = this.b;
                switch (b3) {
                    case 0:
                        hi5Var.n.O(0, null);
                        ab9 ab9Var = hi5Var.h;
                        ab9Var.O(0, null);
                        hi5Var.f.setAnimation(ab9Var);
                        break;
                    case 1:
                        db9 db9Var = hi5Var.f;
                        ab9 ab9Var2 = hi5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ov7.E1;
                        if (nextInt >= 32) {
                            int i3 = ov7.O3;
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
                        ab9Var2.L(i2);
                        ab9Var2.O(i2 - 1, hi5Var.S);
                        db9Var.setAnimation(ab9Var2);
                        ab9Var2.I(i);
                        db9Var.d();
                        break;
                    case 2:
                        hi5Var.a(true, true);
                        break;
                    case 3:
                        hi5Var.b0 = false;
                        hi5Var.a(true, true);
                        hi5Var.a.c(0.0d);
                        hi5Var.a0 = false;
                        break;
                    default:
                        hi5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b3 = 1;
        this.T = new Runnable(this) { // from class: ci5
            public final /* synthetic */ hi5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                int i = 0;
                hi5 hi5Var = this.b;
                switch (b32) {
                    case 0:
                        hi5Var.n.O(0, null);
                        ab9 ab9Var = hi5Var.h;
                        ab9Var.O(0, null);
                        hi5Var.f.setAnimation(ab9Var);
                        break;
                    case 1:
                        db9 db9Var = hi5Var.f;
                        ab9 ab9Var2 = hi5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ov7.E1;
                        if (nextInt >= 32) {
                            int i3 = ov7.O3;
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
                        ab9Var2.L(i2);
                        ab9Var2.O(i2 - 1, hi5Var.S);
                        db9Var.setAnimation(ab9Var2);
                        ab9Var2.I(i);
                        db9Var.d();
                        break;
                    case 2:
                        hi5Var.a(true, true);
                        break;
                    case 3:
                        hi5Var.b0 = false;
                        hi5Var.a(true, true);
                        hi5Var.a.c(0.0d);
                        hi5Var.a0 = false;
                        break;
                    default:
                        hi5Var.a(true, true);
                        break;
                }
            }
        };
        this.U = vxb.ah;
        final byte b4 = 2;
        this.V = new Runnable(this) { // from class: ci5
            public final /* synthetic */ hi5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                int i = 0;
                hi5 hi5Var = this.b;
                switch (b32) {
                    case 0:
                        hi5Var.n.O(0, null);
                        ab9 ab9Var = hi5Var.h;
                        ab9Var.O(0, null);
                        hi5Var.f.setAnimation(ab9Var);
                        break;
                    case 1:
                        db9 db9Var = hi5Var.f;
                        ab9 ab9Var2 = hi5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ov7.E1;
                        if (nextInt >= 32) {
                            int i3 = ov7.O3;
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
                        ab9Var2.L(i2);
                        ab9Var2.O(i2 - 1, hi5Var.S);
                        db9Var.setAnimation(ab9Var2);
                        ab9Var2.I(i);
                        db9Var.d();
                        break;
                    case 2:
                        hi5Var.a(true, true);
                        break;
                    case 3:
                        hi5Var.b0 = false;
                        hi5Var.a(true, true);
                        hi5Var.a.c(0.0d);
                        hi5Var.a0 = false;
                        break;
                    default:
                        hi5Var.a(true, true);
                        break;
                }
            }
        };
        this.W = new Runnable(this) { // from class: ci5
            public final /* synthetic */ hi5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = r2;
                int i = 0;
                hi5 hi5Var = this.b;
                switch (b32) {
                    case 0:
                        hi5Var.n.O(0, null);
                        ab9 ab9Var = hi5Var.h;
                        ab9Var.O(0, null);
                        hi5Var.f.setAnimation(ab9Var);
                        break;
                    case 1:
                        db9 db9Var = hi5Var.f;
                        ab9 ab9Var2 = hi5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ov7.E1;
                        if (nextInt >= 32) {
                            int i3 = ov7.O3;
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
                        ab9Var2.L(i2);
                        ab9Var2.O(i2 - 1, hi5Var.S);
                        db9Var.setAnimation(ab9Var2);
                        ab9Var2.I(i);
                        db9Var.d();
                        break;
                    case 2:
                        hi5Var.a(true, true);
                        break;
                    case 3:
                        hi5Var.b0 = false;
                        hi5Var.a(true, true);
                        hi5Var.a.c(0.0d);
                        hi5Var.a0 = false;
                        break;
                    default:
                        hi5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: ci5
            public final /* synthetic */ hi5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                int i = 0;
                hi5 hi5Var = this.b;
                switch (b32) {
                    case 0:
                        hi5Var.n.O(0, null);
                        ab9 ab9Var = hi5Var.h;
                        ab9Var.O(0, null);
                        hi5Var.f.setAnimation(ab9Var);
                        break;
                    case 1:
                        db9 db9Var = hi5Var.f;
                        ab9 ab9Var2 = hi5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ov7.E1;
                        if (nextInt >= 32) {
                            int i3 = ov7.O3;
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
                        ab9Var2.L(i2);
                        ab9Var2.O(i2 - 1, hi5Var.S);
                        db9Var.setAnimation(ab9Var2);
                        ab9Var2.I(i);
                        db9Var.d();
                        break;
                    case 2:
                        hi5Var.a(true, true);
                        break;
                    case 3:
                        hi5Var.b0 = false;
                        hi5Var.a(true, true);
                        hi5Var.a.c(0.0d);
                        hi5Var.a0 = false;
                        break;
                    default:
                        hi5Var.a(true, true);
                        break;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(vxb.v0(null, vxb.Pg, false));
        this.E = new ad0((rxb) null);
        setClipChildren(false);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = fi6.a0;
        addView(mf0Var, x2f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        di5 di5Var = new di5(this, context);
        this.y = di5Var;
        di5Var.setSize(bm.M(26.0f));
        di5Var.setProgressColor(-1);
        di5Var.setNoProgress(false);
        boolean z2 = fi6.a0;
        addView(di5Var, x2f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        bm.W3(di5Var, false, 1.0f, true, false);
        sva svaVar = new sva(context);
        this.c = svaVar;
        xyb.W(svaVar, vxb.Wg, null);
        svaVar.setTypeface(bm.o());
        svaVar.setTextSize(16);
        svaVar.setDrawablePadding(bm.M(6.0f));
        svaVar.setGravity((fi6.a0 ? 5 : 3) | 48);
        boolean z3 = fi6.a0;
        addView(svaVar, x2f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new om(bm.M(20.0f), 9, svaVar, false);
        this.s = new om(bm.M(20.0f), 9, svaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        xyb.x(this, drawable, vxb.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            sva[] svaVarArr = this.d;
            if (i >= svaVarArr.length) {
                break;
            }
            svaVarArr[i] = new ei5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((fi6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                xyb.W(this.d[i], vxb.ah, null);
                View view = this.d[i];
                boolean z4 = fi6.a0;
                addView(view, x2f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    xyb.W(this.d[i], vxb.Yg, null);
                    this.d[i].k(fi6.M0(2131748595, null));
                } else if (i == 1) {
                    xyb.W(this.d[i], vxb.Zg, null);
                    this.d[i].k(fi6.M0(2131744905, null));
                    this.d[i].setDrawablePadding(bm.M(2.0f));
                } else if (i == 2) {
                    xyb.W(this.d[i], vxb.bh, null);
                    this.d[i].k(fi6.M0(2131742911, null));
                } else if (i == 3) {
                    xyb.W(this.d[i], vxb.Yg, null);
                    this.d[i].k(fi6.M0(2131742407, null));
                }
                View view2 = this.d[i];
                boolean z5 = fi6.a0;
                addView(view2, x2f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        sva svaVar2 = new sva(context);
        this.e = svaVar2;
        svaVar2.setMaxLines(3);
        svaVar2.setTextSize(15);
        xyb.W(svaVar2, vxb.ah, null);
        svaVar2.setVisibility(8);
        addView(svaVar2, x2f.d(-1, 60.0f, (fi6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        ab9 ab9Var = new ab9(R.raw.voice_outlined2, bm.M(34.0f), bm.M(32.0f), true, null);
        this.h = ab9Var;
        this.n = new ab9(R.raw.hand_1, bm.M(34.0f), bm.M(32.0f), true, null);
        db9 db9Var = new db9(context);
        this.f = db9Var;
        db9Var.setScaleType(ImageView.ScaleType.CENTER);
        db9Var.setAnimation(ab9Var);
        tv9 c0 = vxb.c0(vxb.v0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(c0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        db9Var.setBackground(c0);
        db9Var.setImportantForAccessibility(2);
        addView(db9Var, x2f.d(48, -1.0f, (fi6.a0 ? (byte) 3 : (byte) 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        db9Var.setOnClickListener(new og5(this, b));
        this.a = new gi5(bm.M(26.0f), bm.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, hi5, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z, boolean z2) {
        int v0;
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
        int v02;
        if (this.F == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.G.raise_hand_rating == 0) ? false : true;
        db9 db9Var = this.f;
        db9Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.G.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.b0 || !z9 || z8) {
                this.b0 = z9;
                boolean z10 = this.a0;
                ci5 ci5Var = this.W;
                if (z10) {
                    bm.r(ci5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    bm.g3(ci5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(xa7.C1(this.G.peer));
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
        ci5 ci5Var2 = this.V;
        bm.r(ci5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    v0 = vxb.v0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    v02 = vxb.v0(null, vxb.bh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    v02 = vxb.v0(null, vxb.Yg, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        bm.g3(ci5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = v02;
                z3 = z5;
                v0 = i3;
                c = c();
                sva[] svaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                sva svaVar = this.e;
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
            int i32 = v02;
            z3 = z5;
            v0 = i32;
            c = c();
            sva[] svaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            sva svaVar2 = this.e;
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
                v0 = vxb.v0(null, vxb.Zg, false);
                b2 = 1;
                z3 = false;
                c = c();
                sva[] svaVarArr22 = this.d;
                if (!c) {
                    xyb.W(svaVarArr22[4], this.U, null);
                }
                c2 = c();
                sva svaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                svaVarArr22[4].k(fi6.M0(2131743822, null));
                            } else {
                                svaVarArr22[4].k(fi6.M0(2131743821, null));
                            }
                            xyb.W(svaVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                svaVarArr22[4].k(fi6.M0(2131743819, null));
                            } else {
                                svaVarArr22[4].k(fi6.M0(2131743818, null));
                            }
                            xyb.W(svaVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        svaVarArr22[4].k(fi6.M0(2131743699, null));
                        xyb.W(svaVarArr22[4], vxb.Yg, null);
                    } else {
                        svaVarArr22[4].k(fi6.M0(2131743820, null));
                        xyb.W(svaVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        svaVar22.l(svaVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        svaVar22.setTag(R.id.theme_bind, null);
                        svaVar22.setTextColor(svaVarArr22[b2].getTextColor());
                    } else {
                        svaVar22.l(bm.M2(this.G.about), false);
                        this.g0 = -1;
                        xyb.W(svaVar22, vxb.ah, null);
                    }
                } else if (isEmpty) {
                    svaVarArr22[4].k("");
                    svaVar22.l("", false);
                } else {
                    svaVarArr22[4].k(bm.M2(this.G.about));
                    svaVar22.l("", false);
                }
                animatorSet = this.e0;
                boolean z15 = animatorSet == null && !(b2 == this.Q && this.M == v0);
                if ((z || z15) && animatorSet != null) {
                    animatorSet.cancel();
                    this.e0 = null;
                }
                if (z || this.M != v0 || z15) {
                    if (!z) {
                        arrayList = new ArrayList();
                        int i4 = this.M;
                        this.M = v0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new co(this, i4, v0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = bf2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                svaVarArr22[1].setLeftDrawable(this.d0);
                                sva svaVar3 = svaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                svaVar3.k(fi6.a0("SpeakingWithVolume", null, 2131744904, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                svaVarArr22[1].setLeftDrawable((Drawable) null);
                                svaVarArr22[1].k(fi6.M0(2131744905, null));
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
                                    while (i6 < svaVarArr22.length) {
                                        sva svaVar4 = svaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : bm.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(svaVar4, (Property<sva, Float>) property2, fArr));
                                        sva svaVar5 = svaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(svaVar5, (Property<sva, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < svaVarArr22.length) {
                                        sva svaVar6 = svaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = bm.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(svaVar6, (Property<sva, Float>) property2, fArr3));
                                        sva svaVar7 = svaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(svaVar7, (Property<sva, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.Q = b2;
                        }
                        gi5 gi5Var = this.a;
                        gi5Var.i = b2;
                        if (!z) {
                            gi5Var.j = b2 != 1 ? 1.0f : 0.0f;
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
                            ab9 ab9Var = this.h;
                            if (z3) {
                                db9Var.setAnimation(ab9Var);
                                ab9Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    L = ab9Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = ab9Var.L(i2);
                            } else {
                                L = ab9Var.L(84);
                                if (z) {
                                    ab9Var.O(83, this.T);
                                } else {
                                    ab9Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                ab9Var.J(ab9Var.f - 1, false, true);
                                db9Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        ab9Var.I(63);
                                    } else if (z12 && this.L && !z3) {
                                        ab9Var.I(0);
                                    } else if (z12) {
                                        ab9Var.I(43);
                                    } else {
                                        ab9Var.I(21);
                                    }
                                }
                                db9Var.d();
                                r11 = 0;
                            }
                            this.K = z12;
                            this.L = z3;
                            z4 = r11;
                        }
                        if (!this.b0) {
                            gi5Var.c(0.0d);
                        }
                        gi5Var.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.M = v0;
                    db9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                    vxb.F1(db9Var.getDrawable(), v0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                gi5 gi5Var2 = this.a;
                gi5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                ab9 ab9Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.K = z12;
                this.L = z3;
                z4 = r11;
                if (!this.b0) {
                }
                gi5Var2.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                return;
            }
            v0 = vxb.v0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        sva[] svaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        sva svaVar222 = this.e;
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
        sva[] svaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            svaVarArr = this.d;
            if (i3 >= svaVarArr.length) {
                break;
            }
            svaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < svaVarArr.length) {
                svaVarArr[i2].setTranslationY(i2 == i ? 0.0f : bm.M(-2.0f));
                svaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < svaVarArr.length) {
            sva svaVar = svaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = bm.M(i2 == 0 ? 2.0f : -2.0f);
            }
            svaVar.setTranslationY(M);
            svaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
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
            float M = fi6.a0 ? 0.0f : bm.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        mf0 mf0Var = this.b;
        int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        gi5 gi5Var = this.a;
        gi5Var.f();
        if (this.f0 == 0.0f) {
            gi5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        mf0Var.setScaleX(gi5Var.b());
        mf0Var.setScaleY(gi5Var.b());
        float b = gi5Var.b();
        di5 di5Var = this.y;
        di5Var.setScaleX(b);
        di5Var.setScaleY(gi5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, ze2 ze2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = ze2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long C1 = xa7.C1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        sva svaVar = this.c;
        mf0 mf0Var = this.b;
        ad0 ad0Var = this.E;
        om omVar = this.s;
        if (C1 > 0) {
            TLRPC.User X1 = ij7.s1(k5Var2.a).X1(Long.valueOf(C1));
            this.H = X1;
            this.I = null;
            int i = this.N.a;
            ad0Var.q(X1);
            svaVar.l(klc.r(this.H), false);
            c = ri3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    rm5 rm5Var = this.w;
                    if (rm5Var == null) {
                        rm5Var = new rm5(getContext());
                    }
                    this.w = rm5Var;
                    omVar.g(rm5Var, z);
                } else if (ri3.f(user.emoji_status) != 0) {
                    omVar.j(ri3.f(this.H.emoji_status), z);
                }
                omVar.k(Integer.valueOf(vxb.v0(null, vxb.uk, false)));
                svaVar.i(omVar);
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    mf0Var.n(qt5.e(fileLocation), "50_50", ad0Var, null);
                } else {
                    qt5 l = qt5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    mf0Var.n(l, "50_50", ad0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                omVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new fi5(bm.M(14.0f), bm.M(14.0f), this.x);
                }
                omVar.g(this.x, z);
            }
            omVar.k(Integer.valueOf(vxb.v0(null, vxb.uk, false)));
            svaVar.i(omVar);
            ImageReceiver imageReceiver2 = mf0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = ij7.s1(k5Var2.a).M0(Long.valueOf(-C1));
            this.I = M0;
            this.H = null;
            int i3 = this.N.a;
            ad0Var.p(M0);
            c = ri3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                svaVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    rm5 rm5Var2 = this.w;
                    if (rm5Var2 == null) {
                        rm5Var2 = new rm5(getContext());
                    }
                    this.w = rm5Var2;
                    omVar.g(rm5Var2, z);
                } else if (ri3.f(chat2.emoji_status) != 0) {
                    omVar.j(ri3.f(this.I.emoji_status), z);
                } else {
                    omVar.g(null, z);
                }
                mf0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    mf0Var.n(qt5.e(fileLocation), "50_50", ad0Var, null);
                } else {
                    qt5 a = qt5.a(1, this.I);
                    this.c0 = a != null;
                    mf0Var.n(a, "50_50", ad0Var, this.I);
                }
            }
        }
        om omVar2 = this.r;
        if (c != 0) {
            omVar2.j(c, z);
            svaVar.setLeftDrawable(omVar2);
            omVar2.k(Integer.valueOf(vxb.v0(null, vxb.uk, false)));
        } else {
            omVar2.g(null, z);
            svaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = vxb.v0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            db9 db9Var = this.f;
            db9Var.setColorFilter(porterDuffColorFilter);
            vxb.F1(db9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public mf0 getAvatarImageView() {
        return this.b;
    }

    public gi5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        sva svaVar = this.e;
        if (TextUtils.isEmpty(svaVar.getText()) || !this.c0) {
            svaVar = this.d[4];
        }
        if (svaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return bm.M(8.0f) + svaVar.getTop() + svaVar.getTextHeight();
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
        return xa7.C1(groupCallParticipant.peer);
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
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fi6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742847 : 2131742784, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        sva[] svaVarArr = this.d;
        if (z) {
            svaVarArr[4].setTranslationY(0.0f);
        } else {
            svaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        gi5 gi5Var = this.a;
        if (d <= 1.5d) {
            gi5Var.c(0.0d);
            return;
        }
        boolean z = this.a0;
        ci5 ci5Var = this.W;
        if (z) {
            bm.r(ci5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        gi5Var.c(d);
        bm.g3(ci5Var, 500L);
        this.a0 = true;
    }

    public void setDrawAvatar(boolean z) {
        mf0 mf0Var = this.b;
        if (mf0Var.getImageReceiver().R0 != z) {
            mf0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.f0 = f;
        this.c.setTranslationX((fi6.a0 ? bm.M(53.0f) : -bm.M(53.0f)) * f);
        boolean c = c();
        sva svaVar = this.e;
        sva[] svaVarArr = this.d;
        if (!c || f <= 0.0f) {
            svaVar.setVisibility(8);
            for (int i = 0; i < svaVarArr.length; i++) {
                if (TextUtils.isEmpty(svaVarArr[4].getText()) || svaVarArr[4].getLineCount() <= 1) {
                    svaVarArr[i].setTranslationX((fi6.a0 ? bm.M(53.0f) : -bm.M(53.0f)) * f);
                    svaVarArr[i].h(0, 0);
                } else {
                    svaVarArr[i].h(bm.M(92.0f), fi6.a0 ? bm.M(48.0f) : bm.M(53.0f));
                    svaVarArr[i].setFullAlpha(f);
                    svaVarArr[i].setTranslationX(0.0f);
                    svaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            svaVar.setTranslationX((fi6.a0 ? -bm.M(53.0f) : bm.M(53.0f)) * f2);
            svaVar.setVisibility(0);
            svaVar.setAlpha(f);
            svaVarArr[4].setAlpha(f2);
            sva svaVar2 = svaVarArr[4];
            boolean z = fi6.a0;
            int M = bm.M(53.0f);
            if (!z) {
                M = -M;
            }
            svaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        db9 db9Var = this.f;
        db9Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        db9Var.setScaleX(f4);
        db9Var.setScaleY(f4);
        invalidate();
    }

    @Override // oxb
    public final void updateColors() {
        sva svaVar;
        sva[] svaVarArr;
        sva svaVar2;
        try {
            this.J.setColor(vxb.v0(null, vxb.Pg, false));
            int i = this.g0;
            if (i >= 0 && (svaVar = this.e) != null && (svaVarArr = this.d) != null && i < svaVarArr.length && (svaVar2 = svaVarArr[i]) != null) {
                xyb.a0(svaVar2);
                svaVar.setTextColor(svaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(hi5 hi5Var) {
    }
}
