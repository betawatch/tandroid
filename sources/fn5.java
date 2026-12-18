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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class fn5 extends FrameLayout implements c6c {
    public final ld0 H;
    public bg2 I;
    public TLRPC.GroupCallParticipant J;
    public TLRPC.User K;
    public TLRPC.Chat L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public k5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final an5 V;
    public final an5 W;
    public final en5 a;
    public int a0;
    public final xf0 b;
    public final an5 b0;
    public final t3b c;
    public final an5 c0;
    public final t3b[] d;
    public boolean d0;
    public final t3b e;
    public boolean e0;
    public final ei9 f;
    public boolean f0;
    public final Drawable g0;
    public final bi9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final bi9 n;
    public final pm r;
    public final pm s;
    public or5 w;
    public Drawable x;
    public final bn5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [an5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [an5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [an5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [an5] */
    public fn5(Context context) {
        super(context);
        this.d = new t3b[5];
        final byte b = 0;
        this.V = new Runnable(this) { // from class: an5
            public final /* synthetic */ fn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                fn5 fn5Var = this.b;
                switch (b2) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        break;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v18.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        bi9Var2.L(i2);
                        bi9Var2.O(i2 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i);
                        ei9Var.d();
                        break;
                    case 2:
                        fn5Var.a(true, true);
                        break;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        break;
                    default:
                        fn5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.W = new Runnable(this) { // from class: an5
            public final /* synthetic */ fn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                fn5 fn5Var = this.b;
                switch (b22) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        break;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v18.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        bi9Var2.L(i2);
                        bi9Var2.O(i2 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i);
                        ei9Var.d();
                        break;
                    case 2:
                        fn5Var.a(true, true);
                        break;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        break;
                    default:
                        fn5Var.a(true, true);
                        break;
                }
            }
        };
        this.a0 = j6c.ah;
        final byte b3 = 2;
        this.b0 = new Runnable(this) { // from class: an5
            public final /* synthetic */ fn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                fn5 fn5Var = this.b;
                switch (b22) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        break;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v18.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        bi9Var2.L(i2);
                        bi9Var2.O(i2 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i);
                        ei9Var.d();
                        break;
                    case 2:
                        fn5Var.a(true, true);
                        break;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        break;
                    default:
                        fn5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.c0 = new Runnable(this) { // from class: an5
            public final /* synthetic */ fn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                fn5 fn5Var = this.b;
                switch (b22) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        break;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v18.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        bi9Var2.L(i2);
                        bi9Var2.O(i2 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i);
                        ei9Var.d();
                        break;
                    case 2:
                        fn5Var.a(true, true);
                        break;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        break;
                    default:
                        fn5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: an5
            public final /* synthetic */ fn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                fn5 fn5Var = this.b;
                switch (b22) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        break;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v18.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        bi9Var2.L(i2);
                        bi9Var2.O(i2 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i);
                        ei9Var.d();
                        break;
                    case 2:
                        fn5Var.a(true, true);
                        break;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        break;
                    default:
                        fn5Var.a(true, true);
                        break;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(j6c.v0(null, j6c.Pg, false));
        this.H = new ld0((f6c) null);
        setClipChildren(false);
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.setRoundRadius(cm.M(24.0f));
        boolean z = on6.a0;
        addView(xf0Var, zdf.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        bn5 bn5Var = new bn5(this, context);
        this.y = bn5Var;
        bn5Var.setSize(cm.M(26.0f));
        bn5Var.setProgressColor(-1);
        bn5Var.setNoProgress(false);
        boolean z2 = on6.a0;
        addView(bn5Var, zdf.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        cm.W3(bn5Var, false, 1.0f, true, false);
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        m7c.W(t3bVar, j6c.Wg, null);
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(16);
        t3bVar.setDrawablePadding(cm.M(6.0f));
        t3bVar.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z3 = on6.a0;
        addView(t3bVar, zdf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new pm(cm.M(20.0f), 9, t3bVar, false);
        this.s = new pm(cm.M(20.0f), 9, t3bVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.g0 = drawable;
        m7c.x(this, drawable, j6c.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            t3b[] t3bVarArr = this.d;
            if (i >= t3bVarArr.length) {
                break;
            }
            t3bVarArr[i] = new cn5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((on6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                m7c.W(this.d[i], j6c.ah, null);
                View view = this.d[i];
                boolean z4 = on6.a0;
                addView(view, zdf.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    m7c.W(this.d[i], j6c.Yg, null);
                    this.d[i].k(on6.M0(2131748559, null));
                } else if (i == 1) {
                    m7c.W(this.d[i], j6c.Zg, null);
                    this.d[i].k(on6.M0(2131744869, null));
                    this.d[i].setDrawablePadding(cm.M(2.0f));
                } else if (i == 2) {
                    m7c.W(this.d[i], j6c.bh, null);
                    this.d[i].k(on6.M0(2131742875, null));
                } else if (i == 3) {
                    m7c.W(this.d[i], j6c.Yg, null);
                    this.d[i].k(on6.M0(2131742369, null));
                }
                View view2 = this.d[i];
                boolean z5 = on6.a0;
                addView(view2, zdf.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        t3b t3bVar2 = new t3b(context);
        this.e = t3bVar2;
        t3bVar2.setMaxLines(3);
        t3bVar2.setTextSize(15);
        m7c.W(t3bVar2, j6c.ah, null);
        t3bVar2.setVisibility(8);
        addView(t3bVar2, zdf.d(-1, 60.0f, (on6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        bi9 bi9Var = new bi9(R.raw.voice_outlined2, cm.M(34.0f), cm.M(32.0f), true, null);
        this.h = bi9Var;
        this.n = new bi9(R.raw.hand_1, cm.M(34.0f), cm.M(32.0f), true, null);
        ei9 ei9Var = new ei9(context);
        this.f = ei9Var;
        ei9Var.setScaleType(ImageView.ScaleType.CENTER);
        ei9Var.setAnimation(bi9Var);
        w2a c0 = j6c.c0(j6c.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(c0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        ei9Var.setBackground(c0);
        ei9Var.setImportantForAccessibility(2);
        addView(ei9Var, zdf.d(48, -1.0f, (on6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        ei9Var.setOnClickListener(new ck5(this, (byte) 6));
        this.a = new en5(cm.M(26.0f), cm.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, fn5, java.lang.Object] */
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
        if (this.I == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.J.raise_hand_rating == 0) ? false : true;
        ei9 ei9Var = this.f;
        ei9Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.J;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.J.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.e0 || !z9 || z8) {
                this.e0 = z9;
                boolean z10 = this.d0;
                an5 an5Var = this.c0;
                if (z10) {
                    cm.r(an5Var);
                    this.d0 = false;
                }
                if (this.e0) {
                    cm.g3(an5Var, 500 - uptimeMillis);
                    this.d0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.I.d.f(ug7.C1(this.J.peer));
        if (groupCallParticipant2 != null) {
            this.J = groupCallParticipant2;
        }
        boolean z11 = this.J.muted_by_you && !c();
        boolean z12 = !c() ? (!this.J.muted || (this.e0 && z8)) && !z11 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e0 && z8);
        if (z12) {
            boolean z13 = this.J.can_self_unmute;
        }
        boolean isEmpty = TextUtils.isEmpty(this.J.about);
        this.S = false;
        an5 an5Var2 = this.b0;
        cm.r(an5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.J;
        if ((groupCallParticipant3.muted && !this.e0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    v0 = j6c.v0(null, this.a0, false);
                    this.S = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    v02 = j6c.v0(null, j6c.bh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    v02 = j6c.v0(null, j6c.Yg, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.J.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        cm.g3(an5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = v02;
                z3 = z5;
                v0 = i3;
                c = c();
                t3b[] t3bVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                t3b t3bVar = this.e;
                if (!c2) {
                }
                animatorSet = this.h0;
                if (animatorSet == null) {
                }
                if (z) {
                }
                animatorSet.cancel();
                this.h0 = null;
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
            t3b[] t3bVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            t3b t3bVar2 = this.e;
            if (!c2) {
            }
            animatorSet = this.h0;
            if (animatorSet == null) {
            }
            if (z) {
            }
            animatorSet.cancel();
            this.h0 = null;
            if (z) {
            }
            if (!z) {
            }
        } else {
            if (this.e0 && z8) {
                v0 = j6c.v0(null, j6c.Zg, false);
                b2 = 1;
                z3 = false;
                c = c();
                t3b[] t3bVarArr22 = this.d;
                if (!c) {
                    m7c.W(t3bVarArr22[4], this.a0, null);
                }
                c2 = c();
                t3b t3bVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.f0;
                    if (isEmpty) {
                        TLRPC.User user = this.K;
                        if (z14) {
                            if (user != null) {
                                t3bVarArr22[4].k(on6.M0(2131743786, null));
                            } else {
                                t3bVarArr22[4].k(on6.M0(2131743785, null));
                            }
                            m7c.W(t3bVarArr22[4], this.a0, null);
                        } else {
                            if (user != null) {
                                t3bVarArr22[4].k(on6.M0(2131743783, null));
                            } else {
                                t3bVarArr22[4].k(on6.M0(2131743782, null));
                            }
                            m7c.W(t3bVarArr22[4], this.a0, null);
                        }
                    } else if (z14) {
                        t3bVarArr22[4].k(on6.M0(2131743663, null));
                        m7c.W(t3bVarArr22[4], j6c.Yg, null);
                    } else {
                        t3bVarArr22[4].k(on6.M0(2131743784, null));
                        m7c.W(t3bVarArr22[4], this.a0, null);
                    }
                    if (isEmpty) {
                        t3bVar22.l(t3bVarArr22[b2].getText(), false);
                        this.j0 = b2;
                        t3bVar22.setTag(R.id.theme_bind, null);
                        t3bVar22.setTextColor(t3bVarArr22[b2].getTextColor());
                    } else {
                        t3bVar22.l(cm.M2(this.J.about), false);
                        this.j0 = -1;
                        m7c.W(t3bVar22, j6c.ah, null);
                    }
                } else if (isEmpty) {
                    t3bVarArr22[4].k("");
                    t3bVar22.l("", false);
                } else {
                    t3bVarArr22[4].k(cm.M2(this.J.about));
                    t3bVar22.l("", false);
                }
                animatorSet = this.h0;
                boolean z15 = animatorSet == null && !(b2 == this.T && this.P == v0);
                if ((z || z15) && animatorSet != null) {
                    animatorSet.cancel();
                    this.h0 = null;
                }
                if (z || this.P != v0 || z15) {
                    if (!z) {
                        arrayList = new ArrayList();
                        int i4 = this.P;
                        this.P = v0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new eo(this, i4, v0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = dg2.H(this.J);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                t3bVarArr22[1].setLeftDrawable(this.g0);
                                t3b t3bVar3 = t3bVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                t3bVar3.k(on6.a0("SpeakingWithVolume", null, 2131744868, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                t3bVarArr22[1].setLeftDrawable((Drawable) null);
                                t3bVarArr22[1].k(on6.M0(2131744869, null));
                            }
                        } else {
                            i = 0;
                        }
                        if (!c()) {
                            b(4);
                        } else if (!z || b2 != this.T || z15) {
                            if (z) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Property property = View.ALPHA;
                                float f = -2.0f;
                                Property property2 = View.TRANSLATION_Y;
                                if (b2 == 0) {
                                    int i6 = i;
                                    while (i6 < t3bVarArr22.length) {
                                        t3b t3bVar4 = t3bVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : cm.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(t3bVar4, (Property<t3b, Float>) property2, fArr));
                                        t3b t3bVar5 = t3bVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(t3bVar5, (Property<t3b, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < t3bVarArr22.length) {
                                        t3b t3bVar6 = t3bVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = cm.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(t3bVar6, (Property<t3b, Float>) property2, fArr3));
                                        t3b t3bVar7 = t3bVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(t3bVar7, (Property<t3b, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.T = b2;
                        }
                        en5 en5Var = this.a;
                        en5Var.i = b2;
                        if (!z) {
                            en5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.h0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.h0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.h0 = animatorSet3;
                            animatorSet3.addListener(new ry1(this, b2, (byte) 2));
                            this.h0.playTogether(arrayList);
                            this.h0.setDuration(180L);
                            this.h0.start();
                        }
                        if (!z && this.N == z12 && this.O == z3) {
                            z4 = i;
                        } else {
                            bi9 bi9Var = this.h;
                            if (z3) {
                                ei9Var.setAnimation(bi9Var);
                                bi9Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.O) {
                                    L = bi9Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = bi9Var.L(i2);
                            } else {
                                L = bi9Var.L(84);
                                if (z) {
                                    bi9Var.O(83, this.W);
                                } else {
                                    bi9Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                bi9Var.J(bi9Var.f - 1, false, true);
                                ei9Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        bi9Var.I(63);
                                    } else if (z12 && this.O && !z3) {
                                        bi9Var.I(0);
                                    } else if (z12) {
                                        bi9Var.I(43);
                                    } else {
                                        bi9Var.I(21);
                                    }
                                }
                                ei9Var.d();
                                r11 = 0;
                            }
                            this.N = z12;
                            this.O = z3;
                            z4 = r11;
                        }
                        if (!this.e0) {
                            en5Var.c(0.0d);
                        }
                        en5Var.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.P = v0;
                    ei9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                    j6c.F1(ei9Var.getDrawable(), v0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                en5 en5Var2 = this.a;
                en5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                bi9 bi9Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.N = z12;
                this.O = z3;
                z4 = r11;
                if (!this.e0) {
                }
                en5Var2.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                return;
            }
            v0 = j6c.v0(null, this.a0, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.S = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        t3b[] t3bVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        t3b t3bVar222 = this.e;
        if (!c2) {
        }
        animatorSet = this.h0;
        if (animatorSet == null) {
        }
        if (z) {
        }
        animatorSet.cancel();
        this.h0 = null;
        if (z) {
        }
        if (!z) {
        }
    }

    public final void b(int i) {
        t3b[] t3bVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            t3bVarArr = this.d;
            if (i3 >= t3bVarArr.length) {
                break;
            }
            t3bVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < t3bVarArr.length) {
                t3bVarArr[i2].setTranslationY(i2 == i ? 0.0f : cm.M(-2.0f));
                t3bVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < t3bVarArr.length) {
            t3b t3bVar = t3bVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = cm.M(i2 == 0 ? 2.0f : -2.0f);
            }
            t3bVar.setTranslationY(M);
            t3bVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
            i2++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            TLRPC.User user = this.K;
            return user != null && user.id == j;
        }
        TLRPC.Chat chat = this.L;
        return chat != null && chat.id == (-j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.R) {
            Paint paint = this.M;
            int alpha = paint.getAlpha();
            float f = this.i0;
            if (f != 0.0f) {
                paint.setAlpha((int) ((1.0f - f) * alpha));
            } else {
                paint.setAlpha((int) ((1.0f - this.d[4].getFullAlpha()) * alpha));
            }
            float M = on6.a0 ? 0.0f : cm.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        xf0 xf0Var = this.b;
        int measuredWidth = (xf0Var.getMeasuredWidth() / 2) + xf0Var.getLeft();
        int measuredHeight = (xf0Var.getMeasuredHeight() / 2) + xf0Var.getTop();
        en5 en5Var = this.a;
        en5Var.f();
        if (this.i0 == 0.0f) {
            en5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        xf0Var.setScaleX(en5Var.b());
        xf0Var.setScaleY(en5Var.b());
        float b = en5Var.b();
        bn5 bn5Var = this.y;
        bn5Var.setScaleX(b);
        bn5Var.setScaleY(en5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, bg2 bg2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.I = bg2Var;
        this.Q = k5Var;
        this.U = j;
        this.J = groupCallParticipant;
        long C1 = ug7.C1(groupCallParticipant.peer);
        k5 k5Var2 = this.Q;
        t3b t3bVar = this.c;
        xf0 xf0Var = this.b;
        ld0 ld0Var = this.H;
        pm pmVar = this.s;
        if (C1 > 0) {
            TLRPC.User X1 = ep7.s1(k5Var2.a).X1(Long.valueOf(C1));
            this.K = X1;
            this.L = null;
            int i = this.Q.a;
            ld0Var.q(X1);
            t3bVar.l(muc.r(this.K), false);
            c = gl3.c(this.K);
            TLRPC.User user = this.K;
            if (user != null) {
                if (user.verified) {
                    or5 or5Var = this.w;
                    if (or5Var == null) {
                        or5Var = new or5(getContext());
                    }
                    this.w = or5Var;
                    pmVar.g(or5Var, z);
                } else if (gl3.f(user.emoji_status) != 0) {
                    pmVar.j(gl3.f(this.K.emoji_status), z);
                }
                pmVar.k(Integer.valueOf(j6c.v0(null, j6c.uk, false)));
                t3bVar.i(pmVar);
                ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.f0 = true;
                    xf0Var.m(qy5.e(fileLocation), "50_50", ld0Var, null);
                } else {
                    qy5 l = qy5.l(i2, 1, this.K);
                    this.f0 = l != null;
                    xf0Var.m(l, "50_50", ld0Var, this.K);
                }
            }
            TLRPC.User user2 = this.K;
            if (user2 == null || !user2.premium) {
                pmVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new dn5(cm.M(14.0f), cm.M(14.0f), this.x);
                }
                pmVar.g(this.x, z);
            }
            pmVar.k(Integer.valueOf(j6c.v0(null, j6c.uk, false)));
            t3bVar.i(pmVar);
            ImageReceiver imageReceiver2 = xf0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = ep7.s1(k5Var2.a).M0(Long.valueOf(-C1));
            this.L = M0;
            this.K = null;
            int i3 = this.Q.a;
            ld0Var.p(M0);
            c = gl3.c(this.L);
            TLRPC.Chat chat = this.L;
            if (chat != null) {
                t3bVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.L;
                if (chat2.verified) {
                    or5 or5Var2 = this.w;
                    if (or5Var2 == null) {
                        or5Var2 = new or5(getContext());
                    }
                    this.w = or5Var2;
                    pmVar.g(or5Var2, z);
                } else if (gl3.f(chat2.emoji_status) != 0) {
                    pmVar.j(gl3.f(this.L.emoji_status), z);
                } else {
                    pmVar.g(null, z);
                }
                xf0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.f0 = true;
                    xf0Var.m(qy5.e(fileLocation), "50_50", ld0Var, null);
                } else {
                    qy5 a = qy5.a(1, this.L);
                    this.f0 = a != null;
                    xf0Var.m(a, "50_50", ld0Var, this.L);
                }
            }
        }
        pm pmVar2 = this.r;
        if (c != 0) {
            pmVar2.j(c, z);
            t3bVar.setLeftDrawable(pmVar2);
            pmVar2.k(Integer.valueOf(j6c.v0(null, j6c.uk, false)));
        } else {
            pmVar2.g(null, z);
            t3bVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = j6c.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            ei9 ei9Var = this.f;
            ei9Var.setColorFilter(porterDuffColorFilter);
            j6c.F1(ei9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public xf0 getAvatarImageView() {
        return this.b;
    }

    public en5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        t3b t3bVar = this.e;
        if (TextUtils.isEmpty(t3bVar.getText()) || !this.f0) {
            t3bVar = this.d[4];
        }
        if (t3bVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return cm.M(8.0f) + t3bVar.getTop() + t3bVar.getTextHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        TLRPC.GroupCallParticipant groupCallParticipant = this.J;
        if (groupCallParticipant == null) {
            return 0L;
        }
        return ug7.C1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        pm pmVar = this.s;
        if (pmVar != null) {
            pmVar.a();
        }
        pm pmVar2 = this.r;
        if (pmVar2 != null) {
            pmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            cm.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        pm pmVar = this.s;
        if (pmVar != null) {
            pmVar.b();
        }
        pm pmVar2 = this.r;
        if (pmVar2 != null) {
            pmVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.J;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, on6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742811 : 2131742748, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        t3b[] t3bVarArr = this.d;
        if (z) {
            t3bVarArr[4].setTranslationY(0.0f);
        } else {
            t3bVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        en5 en5Var = this.a;
        if (d <= 1.5d) {
            en5Var.c(0.0d);
            return;
        }
        boolean z = this.d0;
        an5 an5Var = this.c0;
        if (z) {
            cm.r(an5Var);
        }
        if (!this.e0) {
            this.e0 = true;
            a(true, false);
        }
        en5Var.c(d);
        cm.g3(an5Var, 500L);
        this.d0 = true;
    }

    public void setDrawAvatar(boolean z) {
        xf0 xf0Var = this.b;
        if (xf0Var.getImageReceiver().U0 != z) {
            xf0Var.getImageReceiver().u0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.i0 = f;
        this.c.setTranslationX((on6.a0 ? cm.M(53.0f) : -cm.M(53.0f)) * f);
        boolean c = c();
        t3b t3bVar = this.e;
        t3b[] t3bVarArr = this.d;
        if (!c || f <= 0.0f) {
            t3bVar.setVisibility(8);
            for (int i = 0; i < t3bVarArr.length; i++) {
                if (TextUtils.isEmpty(t3bVarArr[4].getText()) || t3bVarArr[4].getLineCount() <= 1) {
                    t3bVarArr[i].setTranslationX((on6.a0 ? cm.M(53.0f) : -cm.M(53.0f)) * f);
                    t3bVarArr[i].h(0, 0);
                } else {
                    t3bVarArr[i].h(cm.M(92.0f), on6.a0 ? cm.M(48.0f) : cm.M(53.0f));
                    t3bVarArr[i].setFullAlpha(f);
                    t3bVarArr[i].setTranslationX(0.0f);
                    t3bVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            t3bVar.setTranslationX((on6.a0 ? -cm.M(53.0f) : cm.M(53.0f)) * f2);
            t3bVar.setVisibility(0);
            t3bVar.setAlpha(f);
            t3bVarArr[4].setAlpha(f2);
            t3b t3bVar2 = t3bVarArr[4];
            boolean z = on6.a0;
            int M = cm.M(53.0f);
            if (!z) {
                M = -M;
            }
            t3bVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.e0 && f == 0.0f);
        float f3 = 1.0f - f;
        ei9 ei9Var = this.f;
        ei9Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        ei9Var.setScaleX(f4);
        ei9Var.setScaleY(f4);
        invalidate();
    }

    @Override // c6c
    public final void updateColors() {
        t3b t3bVar;
        t3b[] t3bVarArr;
        t3b t3bVar2;
        try {
            this.M.setColor(j6c.v0(null, j6c.Pg, false));
            int i = this.j0;
            if (i >= 0 && (t3bVar = this.e) != null && (t3bVarArr = this.d) != null && i < t3bVarArr.length && (t3bVar2 = t3bVarArr[i]) != null) {
                m7c.a0(t3bVar2);
                t3bVar.setTextColor(t3bVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(fn5 fn5Var) {
    }
}
