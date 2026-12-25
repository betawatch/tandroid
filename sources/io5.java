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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class io5 extends FrameLayout implements w6c {
    public final le0 H;
    public dh2 I;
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
    public final do5 V;
    public final do5 W;
    public final ho5 a;
    public int a0;
    public final yg0 b;
    public final do5 b0;
    public final q4b c;
    public final do5 c0;
    public final q4b[] d;
    public boolean d0;
    public final q4b e;
    public boolean e0;
    public final yi9 f;
    public boolean f0;
    public final Drawable g0;
    public final vi9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final vi9 n;
    public final pn r;
    public final pn s;
    public rs5 w;
    public Drawable x;
    public final eo5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [do5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [do5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [do5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [do5] */
    public io5(Context context) {
        super(context);
        this.d = new q4b[5];
        final byte b = 0;
        this.V = new Runnable(this) { // from class: do5
            public final /* synthetic */ io5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                io5 io5Var = this.b;
                switch (b2) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        break;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v28.E1;
                        if (nextInt >= 32) {
                            int i3 = v28.P3;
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
                        vi9Var2.L(i2);
                        vi9Var2.O(i2 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i);
                        yi9Var.d();
                        break;
                    case 2:
                        io5Var.a(true, true);
                        break;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        break;
                    default:
                        io5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.W = new Runnable(this) { // from class: do5
            public final /* synthetic */ io5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                io5 io5Var = this.b;
                switch (b22) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        break;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v28.E1;
                        if (nextInt >= 32) {
                            int i3 = v28.P3;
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
                        vi9Var2.L(i2);
                        vi9Var2.O(i2 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i);
                        yi9Var.d();
                        break;
                    case 2:
                        io5Var.a(true, true);
                        break;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        break;
                    default:
                        io5Var.a(true, true);
                        break;
                }
            }
        };
        this.a0 = d7c.ah;
        final byte b3 = 2;
        this.b0 = new Runnable(this) { // from class: do5
            public final /* synthetic */ io5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                io5 io5Var = this.b;
                switch (b22) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        break;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v28.E1;
                        if (nextInt >= 32) {
                            int i3 = v28.P3;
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
                        vi9Var2.L(i2);
                        vi9Var2.O(i2 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i);
                        yi9Var.d();
                        break;
                    case 2:
                        io5Var.a(true, true);
                        break;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        break;
                    default:
                        io5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.c0 = new Runnable(this) { // from class: do5
            public final /* synthetic */ io5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                io5 io5Var = this.b;
                switch (b22) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        break;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v28.E1;
                        if (nextInt >= 32) {
                            int i3 = v28.P3;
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
                        vi9Var2.L(i2);
                        vi9Var2.O(i2 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i);
                        yi9Var.d();
                        break;
                    case 2:
                        io5Var.a(true, true);
                        break;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        break;
                    default:
                        io5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: do5
            public final /* synthetic */ io5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                io5 io5Var = this.b;
                switch (b22) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        break;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v28.E1;
                        if (nextInt >= 32) {
                            int i3 = v28.P3;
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
                        vi9Var2.L(i2);
                        vi9Var2.O(i2 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i);
                        yi9Var.d();
                        break;
                    case 2:
                        io5Var.a(true, true);
                        break;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        break;
                    default:
                        io5Var.a(true, true);
                        break;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(d7c.v0(null, d7c.Pg, false));
        this.H = new le0((z6c) null);
        setClipChildren(false);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z = uo6.a0;
        addView(yg0Var, eff.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        eo5 eo5Var = new eo5(this, context);
        this.y = eo5Var;
        eo5Var.setSize(cn.M(26.0f));
        eo5Var.setProgressColor(-1);
        eo5Var.setNoProgress(false);
        boolean z2 = uo6.a0;
        addView(eo5Var, eff.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        cn.X3(eo5Var, false, 1.0f, true, false);
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        f8c.W(q4bVar, d7c.Wg, null);
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(16);
        q4bVar.setDrawablePadding(cn.M(6.0f));
        q4bVar.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z3 = uo6.a0;
        addView(q4bVar, eff.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new pn(cn.M(20.0f), 9, q4bVar, false);
        this.s = new pn(cn.M(20.0f), 9, q4bVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.g0 = drawable;
        f8c.x(this, drawable, d7c.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            q4b[] q4bVarArr = this.d;
            if (i >= q4bVarArr.length) {
                break;
            }
            q4bVarArr[i] = new fo5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((uo6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                f8c.W(this.d[i], d7c.ah, null);
                View view = this.d[i];
                boolean z4 = uo6.a0;
                addView(view, eff.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    f8c.W(this.d[i], d7c.Yg, null);
                    this.d[i].k(uo6.M0(2131748516, null));
                } else if (i == 1) {
                    f8c.W(this.d[i], d7c.Zg, null);
                    this.d[i].k(uo6.M0(2131744798, null));
                    this.d[i].setDrawablePadding(cn.M(2.0f));
                } else if (i == 2) {
                    f8c.W(this.d[i], d7c.bh, null);
                    this.d[i].k(uo6.M0(2131742802, null));
                } else if (i == 3) {
                    f8c.W(this.d[i], d7c.Yg, null);
                    this.d[i].k(uo6.M0(2131742296, null));
                }
                View view2 = this.d[i];
                boolean z5 = uo6.a0;
                addView(view2, eff.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        q4b q4bVar2 = new q4b(context);
        this.e = q4bVar2;
        q4bVar2.setMaxLines(3);
        q4bVar2.setTextSize(15);
        f8c.W(q4bVar2, d7c.ah, null);
        byte b6 = 8;
        q4bVar2.setVisibility(8);
        addView(q4bVar2, eff.d(-1, 60.0f, (uo6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        vi9 vi9Var = new vi9(R.raw.voice_outlined2, cn.M(34.0f), cn.M(32.0f), true, null);
        this.h = vi9Var;
        this.n = new vi9(R.raw.hand_1, cn.M(34.0f), cn.M(32.0f), true, null);
        yi9 yi9Var = new yi9(context);
        this.f = yi9Var;
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        yi9Var.setAnimation(vi9Var);
        k3a d0 = d7c.d0(d7c.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        yi9Var.setBackground(d0);
        yi9Var.setImportantForAccessibility(2);
        addView(yi9Var, eff.d(48, -1.0f, (uo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        yi9Var.setOnClickListener(new w75(this, b6));
        this.a = new ho5(cn.M(26.0f), cn.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, io5, java.lang.Object] */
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
        yi9 yi9Var = this.f;
        yi9Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.J;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.J.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.e0 || !z9 || z8) {
                this.e0 = z9;
                boolean z10 = this.d0;
                do5 do5Var = this.c0;
                if (z10) {
                    cn.r(do5Var);
                    this.d0 = false;
                }
                if (this.e0) {
                    cn.h3(do5Var, 500 - uptimeMillis);
                    this.d0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.I.d.f(qh7.F1(this.J.peer));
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
        do5 do5Var2 = this.b0;
        cn.r(do5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.J;
        if ((groupCallParticipant3.muted && !this.e0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    v0 = d7c.v0(null, this.a0, false);
                    this.S = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    v02 = d7c.v0(null, d7c.bh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    v02 = d7c.v0(null, d7c.Yg, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.J.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        cn.h3(do5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = v02;
                z3 = z5;
                v0 = i3;
                c = c();
                q4b[] q4bVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                q4b q4bVar = this.e;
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
            q4b[] q4bVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            q4b q4bVar2 = this.e;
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
                v0 = d7c.v0(null, d7c.Zg, false);
                b2 = 1;
                z3 = false;
                c = c();
                q4b[] q4bVarArr22 = this.d;
                if (!c) {
                    f8c.W(q4bVarArr22[4], this.a0, null);
                }
                c2 = c();
                q4b q4bVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.f0;
                    if (isEmpty) {
                        TLRPC.User user = this.K;
                        if (z14) {
                            if (user != null) {
                                q4bVarArr22[4].k(uo6.M0(2131743715, null));
                            } else {
                                q4bVarArr22[4].k(uo6.M0(2131743714, null));
                            }
                            f8c.W(q4bVarArr22[4], this.a0, null);
                        } else {
                            if (user != null) {
                                q4bVarArr22[4].k(uo6.M0(2131743712, null));
                            } else {
                                q4bVarArr22[4].k(uo6.M0(2131743711, null));
                            }
                            f8c.W(q4bVarArr22[4], this.a0, null);
                        }
                    } else if (z14) {
                        q4bVarArr22[4].k(uo6.M0(2131743592, null));
                        f8c.W(q4bVarArr22[4], d7c.Yg, null);
                    } else {
                        q4bVarArr22[4].k(uo6.M0(2131743713, null));
                        f8c.W(q4bVarArr22[4], this.a0, null);
                    }
                    if (isEmpty) {
                        q4bVar22.l(q4bVarArr22[b2].getText(), false);
                        this.j0 = b2;
                        q4bVar22.setTag(R.id.theme_bind, null);
                        q4bVar22.setTextColor(q4bVarArr22[b2].getTextColor());
                    } else {
                        q4bVar22.l(cn.N2(this.J.about), false);
                        this.j0 = -1;
                        f8c.W(q4bVar22, d7c.ah, null);
                    }
                } else if (isEmpty) {
                    q4bVarArr22[4].k("");
                    q4bVar22.l("", false);
                } else {
                    q4bVarArr22[4].k(cn.N2(this.J.about));
                    q4bVar22.l("", false);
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
                        ofFloat.addUpdateListener(new ep(this, i4, v0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = fh2.H(this.J);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                q4bVarArr22[1].setLeftDrawable(this.g0);
                                q4b q4bVar3 = q4bVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                q4bVar3.k(uo6.a0("SpeakingWithVolume", null, 2131744797, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                q4bVarArr22[1].setLeftDrawable((Drawable) null);
                                q4bVarArr22[1].k(uo6.M0(2131744798, null));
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
                                    while (i6 < q4bVarArr22.length) {
                                        q4b q4bVar4 = q4bVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : cn.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(q4bVar4, (Property<q4b, Float>) property2, fArr));
                                        q4b q4bVar5 = q4bVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(q4bVar5, (Property<q4b, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < q4bVarArr22.length) {
                                        q4b q4bVar6 = q4bVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = cn.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(q4bVar6, (Property<q4b, Float>) property2, fArr3));
                                        q4b q4bVar7 = q4bVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(q4bVar7, (Property<q4b, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.T = b2;
                        }
                        ho5 ho5Var = this.a;
                        ho5Var.i = b2;
                        if (!z) {
                            ho5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.h0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.h0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.h0 = animatorSet3;
                            animatorSet3.addListener(new nz1(this, b2, (byte) 2));
                            this.h0.playTogether(arrayList);
                            this.h0.setDuration(180L);
                            this.h0.start();
                        }
                        if (!z && this.N == z12 && this.O == z3) {
                            z4 = i;
                        } else {
                            vi9 vi9Var = this.h;
                            if (z3) {
                                yi9Var.setAnimation(vi9Var);
                                vi9Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.O) {
                                    L = vi9Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = vi9Var.L(i2);
                            } else {
                                L = vi9Var.L(84);
                                if (z) {
                                    vi9Var.O(83, this.W);
                                } else {
                                    vi9Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                vi9Var.J(vi9Var.f - 1, false, true);
                                yi9Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        vi9Var.I(63);
                                    } else if (z12 && this.O && !z3) {
                                        vi9Var.I(0);
                                    } else if (z12) {
                                        vi9Var.I(43);
                                    } else {
                                        vi9Var.I(21);
                                    }
                                }
                                yi9Var.d();
                                r11 = 0;
                            }
                            this.N = z12;
                            this.O = z3;
                            z4 = r11;
                        }
                        if (!this.e0) {
                            ho5Var.c(0.0d);
                        }
                        ho5Var.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.P = v0;
                    yi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                    d7c.G1(yi9Var.getDrawable(), v0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                ho5 ho5Var2 = this.a;
                ho5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                vi9 vi9Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.N = z12;
                this.O = z3;
                z4 = r11;
                if (!this.e0) {
                }
                ho5Var2.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                return;
            }
            v0 = d7c.v0(null, this.a0, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.S = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        q4b[] q4bVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        q4b q4bVar222 = this.e;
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
        q4b[] q4bVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            q4bVarArr = this.d;
            if (i3 >= q4bVarArr.length) {
                break;
            }
            q4bVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < q4bVarArr.length) {
                q4bVarArr[i2].setTranslationY(i2 == i ? 0.0f : cn.M(-2.0f));
                q4bVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < q4bVarArr.length) {
            q4b q4bVar = q4bVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = cn.M(i2 == 0 ? 2.0f : -2.0f);
            }
            q4bVar.setTranslationY(M);
            q4bVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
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
            float M = uo6.a0 ? 0.0f : cn.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        yg0 yg0Var = this.b;
        int measuredWidth = (yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft();
        int measuredHeight = (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop();
        ho5 ho5Var = this.a;
        ho5Var.f();
        if (this.i0 == 0.0f) {
            ho5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        yg0Var.setScaleX(ho5Var.b());
        yg0Var.setScaleY(ho5Var.b());
        float b = ho5Var.b();
        eo5 eo5Var = this.y;
        eo5Var.setScaleX(b);
        eo5Var.setScaleY(ho5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, dh2 dh2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.I = dh2Var;
        this.Q = k5Var;
        this.U = j;
        this.J = groupCallParticipant;
        long F1 = qh7.F1(groupCallParticipant.peer);
        k5 k5Var2 = this.Q;
        q4b q4bVar = this.c;
        yg0 yg0Var = this.b;
        le0 le0Var = this.H;
        pn pnVar = this.s;
        if (F1 > 0) {
            TLRPC.User b2 = cq7.w1(k5Var2.a).b2(Long.valueOf(F1));
            this.K = b2;
            this.L = null;
            int i = this.Q.a;
            le0Var.q(b2);
            q4bVar.l(lvc.r(this.K), false);
            c = im3.c(this.K);
            TLRPC.User user = this.K;
            if (user != null) {
                if (user.verified) {
                    rs5 rs5Var = this.w;
                    if (rs5Var == null) {
                        rs5Var = new rs5(getContext());
                    }
                    this.w = rs5Var;
                    pnVar.g(rs5Var, z);
                } else if (im3.f(user.emoji_status) != 0) {
                    pnVar.j(im3.f(this.K.emoji_status), z);
                }
                pnVar.k(Integer.valueOf(d7c.v0(null, d7c.uk, false)));
                q4bVar.i(pnVar);
                ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.f0 = true;
                    yg0Var.m(tz5.e(fileLocation), "50_50", le0Var, null);
                } else {
                    tz5 l = tz5.l(i2, 1, this.K);
                    this.f0 = l != null;
                    yg0Var.m(l, "50_50", le0Var, this.K);
                }
            }
            TLRPC.User user2 = this.K;
            if (user2 == null || !user2.premium) {
                pnVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new go5(cn.M(14.0f), cn.M(14.0f), this.x);
                }
                pnVar.g(this.x, z);
            }
            pnVar.k(Integer.valueOf(d7c.v0(null, d7c.uk, false)));
            q4bVar.i(pnVar);
            ImageReceiver imageReceiver2 = yg0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat O0 = cq7.w1(k5Var2.a).O0(Long.valueOf(-F1));
            this.L = O0;
            this.K = null;
            int i3 = this.Q.a;
            le0Var.p(O0);
            c = im3.c(this.L);
            TLRPC.Chat chat = this.L;
            if (chat != null) {
                q4bVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.L;
                if (chat2.verified) {
                    rs5 rs5Var2 = this.w;
                    if (rs5Var2 == null) {
                        rs5Var2 = new rs5(getContext());
                    }
                    this.w = rs5Var2;
                    pnVar.g(rs5Var2, z);
                } else if (im3.f(chat2.emoji_status) != 0) {
                    pnVar.j(im3.f(this.L.emoji_status), z);
                } else {
                    pnVar.g(null, z);
                }
                yg0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.f0 = true;
                    yg0Var.m(tz5.e(fileLocation), "50_50", le0Var, null);
                } else {
                    tz5 a = tz5.a(1, this.L);
                    this.f0 = a != null;
                    yg0Var.m(a, "50_50", le0Var, this.L);
                }
            }
        }
        pn pnVar2 = this.r;
        if (c != 0) {
            pnVar2.j(c, z);
            q4bVar.setLeftDrawable(pnVar2);
            pnVar2.k(Integer.valueOf(d7c.v0(null, d7c.uk, false)));
        } else {
            pnVar2.g(null, z);
            q4bVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = d7c.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            yi9 yi9Var = this.f;
            yi9Var.setColorFilter(porterDuffColorFilter);
            d7c.G1(yi9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public yg0 getAvatarImageView() {
        return this.b;
    }

    public ho5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        q4b q4bVar = this.e;
        if (TextUtils.isEmpty(q4bVar.getText()) || !this.f0) {
            q4bVar = this.d[4];
        }
        if (q4bVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return cn.M(8.0f) + q4bVar.getTop() + q4bVar.getTextHeight();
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
        return qh7.F1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        pn pnVar = this.s;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = this.r;
        if (pnVar2 != null) {
            pnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            cn.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        pn pnVar = this.s;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = this.r;
        if (pnVar2 != null) {
            pnVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.J;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, uo6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742738 : 2131742675, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        q4b[] q4bVarArr = this.d;
        if (z) {
            q4bVarArr[4].setTranslationY(0.0f);
        } else {
            q4bVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        ho5 ho5Var = this.a;
        if (d <= 1.5d) {
            ho5Var.c(0.0d);
            return;
        }
        boolean z = this.d0;
        do5 do5Var = this.c0;
        if (z) {
            cn.r(do5Var);
        }
        if (!this.e0) {
            this.e0 = true;
            a(true, false);
        }
        ho5Var.c(d);
        cn.h3(do5Var, 500L);
        this.d0 = true;
    }

    public void setDrawAvatar(boolean z) {
        yg0 yg0Var = this.b;
        if (yg0Var.getImageReceiver().U0 != z) {
            yg0Var.getImageReceiver().u0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.i0 = f;
        this.c.setTranslationX((uo6.a0 ? cn.M(53.0f) : -cn.M(53.0f)) * f);
        boolean c = c();
        q4b q4bVar = this.e;
        q4b[] q4bVarArr = this.d;
        if (!c || f <= 0.0f) {
            q4bVar.setVisibility(8);
            for (int i = 0; i < q4bVarArr.length; i++) {
                if (TextUtils.isEmpty(q4bVarArr[4].getText()) || q4bVarArr[4].getLineCount() <= 1) {
                    q4bVarArr[i].setTranslationX((uo6.a0 ? cn.M(53.0f) : -cn.M(53.0f)) * f);
                    q4bVarArr[i].h(0, 0);
                } else {
                    q4bVarArr[i].h(cn.M(92.0f), uo6.a0 ? cn.M(48.0f) : cn.M(53.0f));
                    q4bVarArr[i].setFullAlpha(f);
                    q4bVarArr[i].setTranslationX(0.0f);
                    q4bVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            q4bVar.setTranslationX((uo6.a0 ? -cn.M(53.0f) : cn.M(53.0f)) * f2);
            q4bVar.setVisibility(0);
            q4bVar.setAlpha(f);
            q4bVarArr[4].setAlpha(f2);
            q4b q4bVar2 = q4bVarArr[4];
            boolean z = uo6.a0;
            int M = cn.M(53.0f);
            if (!z) {
                M = -M;
            }
            q4bVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.e0 && f == 0.0f);
        float f3 = 1.0f - f;
        yi9 yi9Var = this.f;
        yi9Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        yi9Var.setScaleX(f4);
        yi9Var.setScaleY(f4);
        invalidate();
    }

    @Override // w6c
    public final void updateColors() {
        q4b q4bVar;
        q4b[] q4bVarArr;
        q4b q4bVar2;
        try {
            this.M.setColor(d7c.v0(null, d7c.Pg, false));
            int i = this.j0;
            if (i >= 0 && (q4bVar = this.e) != null && (q4bVarArr = this.d) != null && i < q4bVarArr.length && (q4bVar2 = q4bVarArr[i]) != null) {
                f8c.a0(q4bVar2);
                q4bVar.setTextColor(q4bVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(io5 io5Var) {
    }
}
