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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class cg5 extends FrameLayout implements evb {
    public final pc0 E;
    public le2 F;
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
    public final xf5 S;
    public final xf5 T;
    public int U;
    public final xf5 V;
    public final xf5 W;
    public final bg5 a;
    public boolean a0;
    public final bf0 b;
    public boolean b0;
    public final gta c;
    public boolean c0;
    public final gta[] d;
    public final Drawable d0;
    public final gta e;
    public AnimatorSet e0;
    public final x89 f;
    public float f0;
    public int g0;
    public final u89 h;
    public final u89 n;
    public final cm r;
    public final cm s;
    public nk5 w;
    public Drawable x;
    public final yf5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [xf5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [xf5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [xf5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [xf5] */
    public cg5(Context context) {
        super(context);
        this.d = new gta[5];
        final byte b = 0;
        this.S = new Runnable(this) { // from class: xf5
            public final /* synthetic */ cg5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                cg5 cg5Var = this.b;
                switch (b2) {
                    case 0:
                        cg5Var.n.O(0, null);
                        u89 u89Var = cg5Var.h;
                        u89Var.O(0, null);
                        cg5Var.f.setAnimation(u89Var);
                        break;
                    case 1:
                        x89 x89Var = cg5Var.f;
                        u89 u89Var2 = cg5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = rt7.E1;
                        if (nextInt >= 32) {
                            int i3 = rt7.O3;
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
                        u89Var2.L(i2);
                        u89Var2.O(i2 - 1, cg5Var.S);
                        x89Var.setAnimation(u89Var2);
                        u89Var2.I(i);
                        x89Var.d();
                        break;
                    case 2:
                        cg5Var.a(true, true);
                        break;
                    case 3:
                        cg5Var.b0 = false;
                        cg5Var.a(true, true);
                        cg5Var.a.c(0.0d);
                        cg5Var.a0 = false;
                        break;
                    default:
                        cg5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.T = new Runnable(this) { // from class: xf5
            public final /* synthetic */ cg5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                cg5 cg5Var = this.b;
                switch (b22) {
                    case 0:
                        cg5Var.n.O(0, null);
                        u89 u89Var = cg5Var.h;
                        u89Var.O(0, null);
                        cg5Var.f.setAnimation(u89Var);
                        break;
                    case 1:
                        x89 x89Var = cg5Var.f;
                        u89 u89Var2 = cg5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = rt7.E1;
                        if (nextInt >= 32) {
                            int i3 = rt7.O3;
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
                        u89Var2.L(i2);
                        u89Var2.O(i2 - 1, cg5Var.S);
                        x89Var.setAnimation(u89Var2);
                        u89Var2.I(i);
                        x89Var.d();
                        break;
                    case 2:
                        cg5Var.a(true, true);
                        break;
                    case 3:
                        cg5Var.b0 = false;
                        cg5Var.a(true, true);
                        cg5Var.a.c(0.0d);
                        cg5Var.a0 = false;
                        break;
                    default:
                        cg5Var.a(true, true);
                        break;
                }
            }
        };
        this.U = lvb.ih;
        final byte b3 = 2;
        this.V = new Runnable(this) { // from class: xf5
            public final /* synthetic */ cg5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                cg5 cg5Var = this.b;
                switch (b22) {
                    case 0:
                        cg5Var.n.O(0, null);
                        u89 u89Var = cg5Var.h;
                        u89Var.O(0, null);
                        cg5Var.f.setAnimation(u89Var);
                        break;
                    case 1:
                        x89 x89Var = cg5Var.f;
                        u89 u89Var2 = cg5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = rt7.E1;
                        if (nextInt >= 32) {
                            int i3 = rt7.O3;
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
                        u89Var2.L(i2);
                        u89Var2.O(i2 - 1, cg5Var.S);
                        x89Var.setAnimation(u89Var2);
                        u89Var2.I(i);
                        x89Var.d();
                        break;
                    case 2:
                        cg5Var.a(true, true);
                        break;
                    case 3:
                        cg5Var.b0 = false;
                        cg5Var.a(true, true);
                        cg5Var.a.c(0.0d);
                        cg5Var.a0 = false;
                        break;
                    default:
                        cg5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.W = new Runnable(this) { // from class: xf5
            public final /* synthetic */ cg5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                cg5 cg5Var = this.b;
                switch (b22) {
                    case 0:
                        cg5Var.n.O(0, null);
                        u89 u89Var = cg5Var.h;
                        u89Var.O(0, null);
                        cg5Var.f.setAnimation(u89Var);
                        break;
                    case 1:
                        x89 x89Var = cg5Var.f;
                        u89 u89Var2 = cg5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = rt7.E1;
                        if (nextInt >= 32) {
                            int i3 = rt7.O3;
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
                        u89Var2.L(i2);
                        u89Var2.O(i2 - 1, cg5Var.S);
                        x89Var.setAnimation(u89Var2);
                        u89Var2.I(i);
                        x89Var.d();
                        break;
                    case 2:
                        cg5Var.a(true, true);
                        break;
                    case 3:
                        cg5Var.b0 = false;
                        cg5Var.a(true, true);
                        cg5Var.a.c(0.0d);
                        cg5Var.a0 = false;
                        break;
                    default:
                        cg5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: xf5
            public final /* synthetic */ cg5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                cg5 cg5Var = this.b;
                switch (b22) {
                    case 0:
                        cg5Var.n.O(0, null);
                        u89 u89Var = cg5Var.h;
                        u89Var.O(0, null);
                        cg5Var.f.setAnimation(u89Var);
                        break;
                    case 1:
                        x89 x89Var = cg5Var.f;
                        u89 u89Var2 = cg5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = rt7.E1;
                        if (nextInt >= 32) {
                            int i3 = rt7.O3;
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
                        u89Var2.L(i2);
                        u89Var2.O(i2 - 1, cg5Var.S);
                        x89Var.setAnimation(u89Var2);
                        u89Var2.I(i);
                        x89Var.d();
                        break;
                    case 2:
                        cg5Var.a(true, true);
                        break;
                    case 3:
                        cg5Var.b0 = false;
                        cg5Var.a(true, true);
                        cg5Var.a.c(0.0d);
                        cg5Var.a0 = false;
                        break;
                    default:
                        cg5Var.a(true, true);
                        break;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(lvb.w0(null, lvb.Xg, false));
        this.E = new pc0((hvb) null);
        setClipChildren(false);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z = ag6.a0;
        addView(bf0Var, j0f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        yf5 yf5Var = new yf5(this, context);
        this.y = yf5Var;
        yf5Var.setSize(pl.M(26.0f));
        yf5Var.setProgressColor(-1);
        yf5Var.setNoProgress(false);
        boolean z2 = ag6.a0;
        addView(yf5Var, j0f.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        pl.V3(yf5Var, false, 1.0f, true, false);
        gta gtaVar = new gta(context);
        this.c = gtaVar;
        jwb.W(gtaVar, lvb.eh, null);
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(16);
        gtaVar.setDrawablePadding(pl.M(6.0f));
        gtaVar.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z3 = ag6.a0;
        addView(gtaVar, j0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new cm(pl.M(20.0f), 9, gtaVar, false);
        this.s = new cm(pl.M(20.0f), 9, gtaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        jwb.x(this, drawable, lvb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.d;
            if (i >= gtaVarArr.length) {
                break;
            }
            gtaVarArr[i] = new zf5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((ag6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                jwb.W(this.d[i], lvb.ih, null);
                View view = this.d[i];
                boolean z4 = ag6.a0;
                addView(view, j0f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    jwb.W(this.d[i], lvb.gh, null);
                    this.d[i].k(ag6.M0(2131748620, null));
                } else if (i == 1) {
                    jwb.W(this.d[i], lvb.hh, null);
                    this.d[i].k(ag6.M0(2131744943, null));
                    this.d[i].setDrawablePadding(pl.M(2.0f));
                } else if (i == 2) {
                    jwb.W(this.d[i], lvb.jh, null);
                    this.d[i].k(ag6.M0(2131742950, null));
                } else if (i == 3) {
                    jwb.W(this.d[i], lvb.gh, null);
                    this.d[i].k(ag6.M0(2131742449, null));
                }
                View view2 = this.d[i];
                boolean z5 = ag6.a0;
                addView(view2, j0f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        gta gtaVar2 = new gta(context);
        this.e = gtaVar2;
        gtaVar2.setMaxLines(3);
        gtaVar2.setTextSize(15);
        jwb.W(gtaVar2, lvb.ih, null);
        gtaVar2.setVisibility(8);
        addView(gtaVar2, j0f.d(-1, 60.0f, (ag6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        u89 u89Var = new u89(R.raw.voice_outlined2, pl.M(34.0f), pl.M(32.0f), true, null);
        this.h = u89Var;
        this.n = new u89(R.raw.hand_1, pl.M(34.0f), pl.M(32.0f), true, null);
        x89 x89Var = new x89(context);
        this.f = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        x89Var.setAnimation(u89Var);
        fg0 f0 = lvb.f0(lvb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        x89Var.setBackground(f0);
        x89Var.setImportantForAccessibility(2);
        addView(x89Var, j0f.d(48, -1.0f, (ag6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        x89Var.setOnClickListener(new ve5(this, b4));
        this.a = new bg5(pl.M(26.0f), pl.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, cg5, java.lang.Object] */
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
        boolean L;
        ?? r11;
        boolean z4;
        boolean z5;
        int w02;
        if (this.F == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.G.raise_hand_rating == 0) ? false : true;
        x89 x89Var = this.f;
        x89Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.G.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.b0 || !z9 || z8) {
                this.b0 = z9;
                boolean z10 = this.a0;
                xf5 xf5Var = this.W;
                if (z10) {
                    pl.r(xf5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    pl.f3(xf5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(e97.C1(this.G.peer));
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
        xf5 xf5Var2 = this.V;
        pl.r(xf5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    w0 = lvb.w0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    w02 = lvb.w0(null, lvb.jh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    w02 = lvb.w0(null, lvb.gh, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        pl.f3(xf5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = w02;
                z3 = z5;
                w0 = i3;
                c = c();
                gta[] gtaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                gta gtaVar = this.e;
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
            gta[] gtaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            gta gtaVar2 = this.e;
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
                w0 = lvb.w0(null, lvb.hh, false);
                b2 = 1;
                z3 = false;
                c = c();
                gta[] gtaVarArr22 = this.d;
                if (!c) {
                    jwb.W(gtaVarArr22[4], this.U, null);
                }
                c2 = c();
                gta gtaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                gtaVarArr22[4].k(ag6.M0(2131743860, null));
                            } else {
                                gtaVarArr22[4].k(ag6.M0(2131743859, null));
                            }
                            jwb.W(gtaVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                gtaVarArr22[4].k(ag6.M0(2131743857, null));
                            } else {
                                gtaVarArr22[4].k(ag6.M0(2131743856, null));
                            }
                            jwb.W(gtaVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        gtaVarArr22[4].k(ag6.M0(2131743737, null));
                        jwb.W(gtaVarArr22[4], lvb.gh, null);
                    } else {
                        gtaVarArr22[4].k(ag6.M0(2131743858, null));
                        jwb.W(gtaVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        gtaVar22.l(gtaVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        gtaVar22.setTag(R.id.theme_bind, null);
                        gtaVar22.setTextColor(gtaVarArr22[b2].getTextColor());
                    } else {
                        gtaVar22.l(pl.L2(this.G.about), false);
                        this.g0 = -1;
                        jwb.W(gtaVar22, lvb.ih, null);
                    }
                } else if (isEmpty) {
                    gtaVarArr22[4].k("");
                    gtaVar22.l("", false);
                } else {
                    gtaVarArr22[4].k(pl.L2(this.G.about));
                    gtaVar22.l("", false);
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
                        ofFloat.addUpdateListener(new pn(this, i4, w0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = ne2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                gtaVarArr22[1].setLeftDrawable(this.d0);
                                gta gtaVar3 = gtaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                gtaVar3.k(ag6.a0("SpeakingWithVolume", null, 2131744942, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                gtaVarArr22[1].setLeftDrawable((Drawable) null);
                                gtaVarArr22[1].k(ag6.M0(2131744943, null));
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
                                    while (i6 < gtaVarArr22.length) {
                                        gta gtaVar4 = gtaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : pl.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(gtaVar4, (Property<gta, Float>) property2, fArr));
                                        gta gtaVar5 = gtaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(gtaVar5, (Property<gta, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < gtaVarArr22.length) {
                                        gta gtaVar6 = gtaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = pl.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(gtaVar6, (Property<gta, Float>) property2, fArr3));
                                        gta gtaVar7 = gtaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(gtaVar7, (Property<gta, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.Q = b2;
                        }
                        bg5 bg5Var = this.a;
                        bg5Var.i = b2;
                        if (!z) {
                            bg5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.e0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.e0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.e0 = animatorSet3;
                            animatorSet3.addListener(new tz1(this, b2, (byte) 2));
                            this.e0.playTogether(arrayList);
                            this.e0.setDuration(180L);
                            this.e0.start();
                        }
                        if (!z && this.K == z12 && this.L == z3) {
                            z4 = i;
                        } else {
                            u89 u89Var = this.h;
                            if (z3) {
                                x89Var.setAnimation(u89Var);
                                u89Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    L = u89Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = u89Var.L(i2);
                            } else {
                                L = u89Var.L(84);
                                if (z) {
                                    u89Var.O(83, this.T);
                                } else {
                                    u89Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                u89Var.J(u89Var.f - 1, false, true);
                                x89Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        u89Var.I(63);
                                    } else if (z12 && this.L && !z3) {
                                        u89Var.I(0);
                                    } else if (z12) {
                                        u89Var.I(43);
                                    } else {
                                        u89Var.I(21);
                                    }
                                }
                                x89Var.d();
                                r11 = 0;
                            }
                            this.K = z12;
                            this.L = z3;
                            z4 = r11;
                        }
                        if (!this.b0) {
                            bg5Var.c(0.0d);
                        }
                        bg5Var.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.M = w0;
                    x89Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                    lvb.F1(x89Var.getDrawable(), w0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                bg5 bg5Var2 = this.a;
                bg5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                u89 u89Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.K = z12;
                this.L = z3;
                z4 = r11;
                if (!this.b0) {
                }
                bg5Var2.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                return;
            }
            w0 = lvb.w0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        gta[] gtaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        gta gtaVar222 = this.e;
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
        gta[] gtaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            gtaVarArr = this.d;
            if (i3 >= gtaVarArr.length) {
                break;
            }
            gtaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < gtaVarArr.length) {
                gtaVarArr[i2].setTranslationY(i2 == i ? 0.0f : pl.M(-2.0f));
                gtaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < gtaVarArr.length) {
            gta gtaVar = gtaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = pl.M(i2 == 0 ? 2.0f : -2.0f);
            }
            gtaVar.setTranslationY(M);
            gtaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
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
            float M = ag6.a0 ? 0.0f : pl.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        bf0 bf0Var = this.b;
        int measuredWidth = (bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft();
        int measuredHeight = (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop();
        bg5 bg5Var = this.a;
        bg5Var.f();
        if (this.f0 == 0.0f) {
            bg5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        bf0Var.setScaleX(bg5Var.b());
        bf0Var.setScaleY(bg5Var.b());
        float b = bg5Var.b();
        yf5 yf5Var = this.y;
        yf5Var.setScaleX(b);
        yf5Var.setScaleY(bg5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, le2 le2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = le2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long C1 = e97.C1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        gta gtaVar = this.c;
        bf0 bf0Var = this.b;
        pc0 pc0Var = this.E;
        cm cmVar = this.s;
        if (C1 > 0) {
            TLRPC.User X1 = kh7.s1(k5Var2.a).X1(Long.valueOf(C1));
            this.H = X1;
            this.I = null;
            int i = this.N.a;
            pc0Var.q(X1);
            gtaVar.l(bjc.r(this.H), false);
            c = uh3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    nk5 nk5Var = this.w;
                    if (nk5Var == null) {
                        nk5Var = new nk5(getContext());
                    }
                    this.w = nk5Var;
                    cmVar.g(nk5Var, z);
                } else if (uh3.f(user.emoji_status) != 0) {
                    cmVar.j(uh3.f(this.H.emoji_status), z);
                }
                cmVar.k(Integer.valueOf(lvb.w0(null, lvb.Ck, false)));
                gtaVar.i(cmVar);
                ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    bf0Var.n(lr5.e(fileLocation), "50_50", pc0Var, null);
                } else {
                    lr5 l = lr5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    bf0Var.n(l, "50_50", pc0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                cmVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new ag5(pl.M(14.0f), pl.M(14.0f), this.x);
                }
                cmVar.g(this.x, z);
            }
            cmVar.k(Integer.valueOf(lvb.w0(null, lvb.Ck, false)));
            gtaVar.i(cmVar);
            ImageReceiver imageReceiver2 = bf0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = kh7.s1(k5Var2.a).M0(Long.valueOf(-C1));
            this.I = M0;
            this.H = null;
            int i3 = this.N.a;
            pc0Var.p(M0);
            c = uh3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                gtaVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    nk5 nk5Var2 = this.w;
                    if (nk5Var2 == null) {
                        nk5Var2 = new nk5(getContext());
                    }
                    this.w = nk5Var2;
                    cmVar.g(nk5Var2, z);
                } else if (uh3.f(chat2.emoji_status) != 0) {
                    cmVar.j(uh3.f(this.I.emoji_status), z);
                } else {
                    cmVar.g(null, z);
                }
                bf0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    bf0Var.n(lr5.e(fileLocation), "50_50", pc0Var, null);
                } else {
                    lr5 a = lr5.a(1, this.I);
                    this.c0 = a != null;
                    bf0Var.n(a, "50_50", pc0Var, this.I);
                }
            }
        }
        cm cmVar2 = this.r;
        if (c != 0) {
            cmVar2.j(c, z);
            gtaVar.setLeftDrawable(cmVar2);
            cmVar2.k(Integer.valueOf(lvb.w0(null, lvb.Ck, false)));
        } else {
            cmVar2.g(null, z);
            gtaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = lvb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            x89 x89Var = this.f;
            x89Var.setColorFilter(porterDuffColorFilter);
            lvb.F1(x89Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public bf0 getAvatarImageView() {
        return this.b;
    }

    public bg5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        gta gtaVar = this.e;
        if (TextUtils.isEmpty(gtaVar.getText()) || !this.c0) {
            gtaVar = this.d[4];
        }
        if (gtaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return pl.M(8.0f) + gtaVar.getTop() + gtaVar.getTextHeight();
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
        return e97.C1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        cm cmVar = this.s;
        if (cmVar != null) {
            cmVar.a();
        }
        cm cmVar2 = this.r;
        if (cmVar2 != null) {
            cmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            pl.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        cm cmVar = this.s;
        if (cmVar != null) {
            cmVar.b();
        }
        cm cmVar2 = this.r;
        if (cmVar2 != null) {
            cmVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ag6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742886 : 2131742823, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        gta[] gtaVarArr = this.d;
        if (z) {
            gtaVarArr[4].setTranslationY(0.0f);
        } else {
            gtaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        bg5 bg5Var = this.a;
        if (d <= 1.5d) {
            bg5Var.c(0.0d);
            return;
        }
        boolean z = this.a0;
        xf5 xf5Var = this.W;
        if (z) {
            pl.r(xf5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        bg5Var.c(d);
        pl.f3(xf5Var, 500L);
        this.a0 = true;
    }

    public void setDrawAvatar(boolean z) {
        bf0 bf0Var = this.b;
        if (bf0Var.getImageReceiver().R0 != z) {
            bf0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.f0 = f;
        this.c.setTranslationX((ag6.a0 ? pl.M(53.0f) : -pl.M(53.0f)) * f);
        boolean c = c();
        gta gtaVar = this.e;
        gta[] gtaVarArr = this.d;
        if (!c || f <= 0.0f) {
            gtaVar.setVisibility(8);
            for (int i = 0; i < gtaVarArr.length; i++) {
                if (TextUtils.isEmpty(gtaVarArr[4].getText()) || gtaVarArr[4].getLineCount() <= 1) {
                    gtaVarArr[i].setTranslationX((ag6.a0 ? pl.M(53.0f) : -pl.M(53.0f)) * f);
                    gtaVarArr[i].h(0, 0);
                } else {
                    gtaVarArr[i].h(pl.M(92.0f), ag6.a0 ? pl.M(48.0f) : pl.M(53.0f));
                    gtaVarArr[i].setFullAlpha(f);
                    gtaVarArr[i].setTranslationX(0.0f);
                    gtaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            gtaVar.setTranslationX((ag6.a0 ? -pl.M(53.0f) : pl.M(53.0f)) * f2);
            gtaVar.setVisibility(0);
            gtaVar.setAlpha(f);
            gtaVarArr[4].setAlpha(f2);
            gta gtaVar2 = gtaVarArr[4];
            boolean z = ag6.a0;
            int M = pl.M(53.0f);
            if (!z) {
                M = -M;
            }
            gtaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        x89 x89Var = this.f;
        x89Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        x89Var.setScaleX(f4);
        x89Var.setScaleY(f4);
        invalidate();
    }

    @Override // evb
    public final void updateColors() {
        gta gtaVar;
        gta[] gtaVarArr;
        gta gtaVar2;
        try {
            this.J.setColor(lvb.w0(null, lvb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (gtaVar = this.e) != null && (gtaVarArr = this.d) != null && i < gtaVarArr.length && (gtaVar2 = gtaVarArr[i]) != null) {
                jwb.a0(gtaVar2);
                gtaVar.setTextColor(gtaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(cg5 cg5Var) {
    }
}
