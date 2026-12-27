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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class do5 extends FrameLayout implements hrd {
    public final je0 H;
    public wg2 I;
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
    public final yn5 V;
    public final yn5 W;
    public final co5 a;
    public int a0;
    public final vg0 b;
    public final yn5 b0;
    public final i5b c;
    public final yn5 c0;
    public final i5b[] d;
    public boolean d0;
    public final i5b e;
    public boolean e0;
    public final tj9 f;
    public boolean f0;
    public final Drawable g0;
    public final qj9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final qj9 n;
    public final nn r;
    public final nn s;
    public ms5 w;
    public Drawable x;
    public final zn5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [yn5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [yn5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [yn5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [yn5] */
    public do5(Context context) {
        super(context);
        this.d = new i5b[5];
        final byte b = 0;
        this.V = new Runnable(this) { // from class: yn5
            public final /* synthetic */ do5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                do5 do5Var = this.b;
                switch (b2) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        break;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = e38.E1;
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
                        qj9Var2.L(i2);
                        qj9Var2.O(i2 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i);
                        tj9Var.d();
                        break;
                    case 2:
                        do5Var.a(true, true);
                        break;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        break;
                    default:
                        do5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.W = new Runnable(this) { // from class: yn5
            public final /* synthetic */ do5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                do5 do5Var = this.b;
                switch (b22) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        break;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = e38.E1;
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
                        qj9Var2.L(i2);
                        qj9Var2.O(i2 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i);
                        tj9Var.d();
                        break;
                    case 2:
                        do5Var.a(true, true);
                        break;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        break;
                    default:
                        do5Var.a(true, true);
                        break;
                }
            }
        };
        this.a0 = ord.ah;
        final byte b3 = 2;
        this.b0 = new Runnable(this) { // from class: yn5
            public final /* synthetic */ do5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                do5 do5Var = this.b;
                switch (b22) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        break;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = e38.E1;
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
                        qj9Var2.L(i2);
                        qj9Var2.O(i2 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i);
                        tj9Var.d();
                        break;
                    case 2:
                        do5Var.a(true, true);
                        break;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        break;
                    default:
                        do5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.c0 = new Runnable(this) { // from class: yn5
            public final /* synthetic */ do5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                do5 do5Var = this.b;
                switch (b22) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        break;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = e38.E1;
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
                        qj9Var2.L(i2);
                        qj9Var2.O(i2 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i);
                        tj9Var.d();
                        break;
                    case 2:
                        do5Var.a(true, true);
                        break;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        break;
                    default:
                        do5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: yn5
            public final /* synthetic */ do5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                do5 do5Var = this.b;
                switch (b22) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        break;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = e38.E1;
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
                        qj9Var2.L(i2);
                        qj9Var2.O(i2 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i);
                        tj9Var.d();
                        break;
                    case 2:
                        do5Var.a(true, true);
                        break;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        break;
                    default:
                        do5Var.a(true, true);
                        break;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(ord.v0(null, ord.Pg, false));
        this.H = new je0((krd) null);
        setClipChildren(false);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(24.0f));
        boolean z = qo6.a0;
        addView(vg0Var, tzg.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        zn5 zn5Var = new zn5(this, context);
        this.y = zn5Var;
        zn5Var.setSize(an.M(26.0f));
        zn5Var.setProgressColor(-1);
        zn5Var.setNoProgress(false);
        boolean z2 = qo6.a0;
        addView(zn5Var, tzg.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        an.Y3(zn5Var, false, 1.0f, true, false);
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        qsd.W(i5bVar, ord.Wg, null);
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(16);
        i5bVar.setDrawablePadding(an.M(6.0f));
        i5bVar.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z3 = qo6.a0;
        addView(i5bVar, tzg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new nn(an.M(20.0f), 9, i5bVar, false);
        this.s = new nn(an.M(20.0f), 9, i5bVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.g0 = drawable;
        qsd.x(this, drawable, ord.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            i5b[] i5bVarArr = this.d;
            if (i >= i5bVarArr.length) {
                break;
            }
            i5bVarArr[i] = new ao5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((qo6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                qsd.W(this.d[i], ord.ah, null);
                View view = this.d[i];
                boolean z4 = qo6.a0;
                addView(view, tzg.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    qsd.W(this.d[i], ord.Yg, null);
                    this.d[i].k(qo6.M0(2131748516, null));
                } else if (i == 1) {
                    qsd.W(this.d[i], ord.Zg, null);
                    this.d[i].k(qo6.M0(2131744798, null));
                    this.d[i].setDrawablePadding(an.M(2.0f));
                } else if (i == 2) {
                    qsd.W(this.d[i], ord.bh, null);
                    this.d[i].k(qo6.M0(2131742802, null));
                } else if (i == 3) {
                    qsd.W(this.d[i], ord.Yg, null);
                    this.d[i].k(qo6.M0(2131742296, null));
                }
                View view2 = this.d[i];
                boolean z5 = qo6.a0;
                addView(view2, tzg.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        i5b i5bVar2 = new i5b(context);
        this.e = i5bVar2;
        i5bVar2.setMaxLines(3);
        i5bVar2.setTextSize(15);
        qsd.W(i5bVar2, ord.ah, null);
        byte b6 = 8;
        i5bVar2.setVisibility(8);
        addView(i5bVar2, tzg.d(-1, 60.0f, (qo6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        qj9 qj9Var = new qj9(R.raw.voice_outlined2, an.M(34.0f), an.M(32.0f), true, null);
        this.h = qj9Var;
        this.n = new qj9(R.raw.hand_1, an.M(34.0f), an.M(32.0f), true, null);
        tj9 tj9Var = new tj9(context);
        this.f = tj9Var;
        tj9Var.setScaleType(ImageView.ScaleType.CENTER);
        tj9Var.setAnimation(qj9Var);
        e4a d0 = ord.d0(ord.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        tj9Var.setBackground(d0);
        tj9Var.setImportantForAccessibility(2);
        addView(tj9Var, tzg.d(48, -1.0f, (qo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        tj9Var.setOnClickListener(new t75(this, b6));
        this.a = new co5(an.M(26.0f), an.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, do5, java.lang.Object] */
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
        tj9 tj9Var = this.f;
        tj9Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.J;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.J.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.e0 || !z9 || z8) {
                this.e0 = z9;
                boolean z10 = this.d0;
                yn5 yn5Var = this.c0;
                if (z10) {
                    an.r(yn5Var);
                    this.d0 = false;
                }
                if (this.e0) {
                    an.i3(yn5Var, 500 - uptimeMillis);
                    this.d0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.I.d.f(vh7.F1(this.J.peer));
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
        yn5 yn5Var2 = this.b0;
        an.r(yn5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.J;
        if ((groupCallParticipant3.muted && !this.e0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    v0 = ord.v0(null, this.a0, false);
                    this.S = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    v02 = ord.v0(null, ord.bh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    v02 = ord.v0(null, ord.Yg, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.J.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        an.i3(yn5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = v02;
                z3 = z5;
                v0 = i3;
                c = c();
                i5b[] i5bVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                i5b i5bVar = this.e;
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
            i5b[] i5bVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            i5b i5bVar2 = this.e;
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
                v0 = ord.v0(null, ord.Zg, false);
                b2 = 1;
                z3 = false;
                c = c();
                i5b[] i5bVarArr22 = this.d;
                if (!c) {
                    qsd.W(i5bVarArr22[4], this.a0, null);
                }
                c2 = c();
                i5b i5bVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.f0;
                    if (isEmpty) {
                        TLRPC.User user = this.K;
                        if (z14) {
                            if (user != null) {
                                i5bVarArr22[4].k(qo6.M0(2131743715, null));
                            } else {
                                i5bVarArr22[4].k(qo6.M0(2131743714, null));
                            }
                            qsd.W(i5bVarArr22[4], this.a0, null);
                        } else {
                            if (user != null) {
                                i5bVarArr22[4].k(qo6.M0(2131743712, null));
                            } else {
                                i5bVarArr22[4].k(qo6.M0(2131743711, null));
                            }
                            qsd.W(i5bVarArr22[4], this.a0, null);
                        }
                    } else if (z14) {
                        i5bVarArr22[4].k(qo6.M0(2131743592, null));
                        qsd.W(i5bVarArr22[4], ord.Yg, null);
                    } else {
                        i5bVarArr22[4].k(qo6.M0(2131743713, null));
                        qsd.W(i5bVarArr22[4], this.a0, null);
                    }
                    if (isEmpty) {
                        i5bVar22.l(i5bVarArr22[b2].getText(), false);
                        this.j0 = b2;
                        i5bVar22.setTag(R.id.theme_bind, null);
                        i5bVar22.setTextColor(i5bVarArr22[b2].getTextColor());
                    } else {
                        i5bVar22.l(an.O2(this.J.about), false);
                        this.j0 = -1;
                        qsd.W(i5bVar22, ord.ah, null);
                    }
                } else if (isEmpty) {
                    i5bVarArr22[4].k("");
                    i5bVar22.l("", false);
                } else {
                    i5bVarArr22[4].k(an.O2(this.J.about));
                    i5bVar22.l("", false);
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
                        ofFloat.addUpdateListener(new cp(this, i4, v0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = yg2.H(this.J);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                i5bVarArr22[1].setLeftDrawable(this.g0);
                                i5b i5bVar3 = i5bVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                i5bVar3.k(qo6.a0("SpeakingWithVolume", null, 2131744797, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                i5bVarArr22[1].setLeftDrawable((Drawable) null);
                                i5bVarArr22[1].k(qo6.M0(2131744798, null));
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
                                    while (i6 < i5bVarArr22.length) {
                                        i5b i5bVar4 = i5bVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : an.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(i5bVar4, (Property<i5b, Float>) property2, fArr));
                                        i5b i5bVar5 = i5bVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(i5bVar5, (Property<i5b, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < i5bVarArr22.length) {
                                        i5b i5bVar6 = i5bVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = an.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(i5bVar6, (Property<i5b, Float>) property2, fArr3));
                                        i5b i5bVar7 = i5bVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(i5bVar7, (Property<i5b, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.T = b2;
                        }
                        co5 co5Var = this.a;
                        co5Var.i = b2;
                        if (!z) {
                            co5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.h0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.h0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.h0 = animatorSet3;
                            animatorSet3.addListener(new iz1(this, b2, (byte) 2));
                            this.h0.playTogether(arrayList);
                            this.h0.setDuration(180L);
                            this.h0.start();
                        }
                        if (!z && this.N == z12 && this.O == z3) {
                            z4 = i;
                        } else {
                            qj9 qj9Var = this.h;
                            if (z3) {
                                tj9Var.setAnimation(qj9Var);
                                qj9Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.O) {
                                    L = qj9Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = qj9Var.L(i2);
                            } else {
                                L = qj9Var.L(84);
                                if (z) {
                                    qj9Var.O(83, this.W);
                                } else {
                                    qj9Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                qj9Var.J(qj9Var.f - 1, false, true);
                                tj9Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        qj9Var.I(63);
                                    } else if (z12 && this.O && !z3) {
                                        qj9Var.I(0);
                                    } else if (z12) {
                                        qj9Var.I(43);
                                    } else {
                                        qj9Var.I(21);
                                    }
                                }
                                tj9Var.d();
                                r11 = 0;
                            }
                            this.N = z12;
                            this.O = z3;
                            z4 = r11;
                        }
                        if (!this.e0) {
                            co5Var.c(0.0d);
                        }
                        co5Var.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.P = v0;
                    tj9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                    ord.G1(tj9Var.getDrawable(), v0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                co5 co5Var2 = this.a;
                co5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                qj9 qj9Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.N = z12;
                this.O = z3;
                z4 = r11;
                if (!this.e0) {
                }
                co5Var2.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                return;
            }
            v0 = ord.v0(null, this.a0, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.S = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        i5b[] i5bVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        i5b i5bVar222 = this.e;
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
        i5b[] i5bVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i5bVarArr = this.d;
            if (i3 >= i5bVarArr.length) {
                break;
            }
            i5bVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < i5bVarArr.length) {
                i5bVarArr[i2].setTranslationY(i2 == i ? 0.0f : an.M(-2.0f));
                i5bVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < i5bVarArr.length) {
            i5b i5bVar = i5bVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = an.M(i2 == 0 ? 2.0f : -2.0f);
            }
            i5bVar.setTranslationY(M);
            i5bVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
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
            float M = qo6.a0 ? 0.0f : an.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        vg0 vg0Var = this.b;
        int measuredWidth = (vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft();
        int measuredHeight = (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop();
        co5 co5Var = this.a;
        co5Var.f();
        if (this.i0 == 0.0f) {
            co5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        vg0Var.setScaleX(co5Var.b());
        vg0Var.setScaleY(co5Var.b());
        float b = co5Var.b();
        zn5 zn5Var = this.y;
        zn5Var.setScaleX(b);
        zn5Var.setScaleY(co5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, wg2 wg2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.I = wg2Var;
        this.Q = k5Var;
        this.U = j;
        this.J = groupCallParticipant;
        long F1 = vh7.F1(groupCallParticipant.peer);
        k5 k5Var2 = this.Q;
        i5b i5bVar = this.c;
        vg0 vg0Var = this.b;
        je0 je0Var = this.H;
        nn nnVar = this.s;
        if (F1 > 0) {
            TLRPC.User b2 = kq7.w1(k5Var2.a).b2(Long.valueOf(F1));
            this.K = b2;
            this.L = null;
            int i = this.Q.a;
            je0Var.q(b2);
            i5bVar.l(zfe.r(this.K), false);
            c = dm3.c(this.K);
            TLRPC.User user = this.K;
            if (user != null) {
                if (user.verified) {
                    ms5 ms5Var = this.w;
                    if (ms5Var == null) {
                        ms5Var = new ms5(getContext());
                    }
                    this.w = ms5Var;
                    nnVar.g(ms5Var, z);
                } else if (dm3.f(user.emoji_status) != 0) {
                    nnVar.j(dm3.f(this.K.emoji_status), z);
                }
                nnVar.k(Integer.valueOf(ord.v0(null, ord.uk, false)));
                i5bVar.i(nnVar);
                ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.f0 = true;
                    vg0Var.m(oz5.e(fileLocation), "50_50", je0Var, null);
                } else {
                    oz5 l = oz5.l(i2, 1, this.K);
                    this.f0 = l != null;
                    vg0Var.m(l, "50_50", je0Var, this.K);
                }
            }
            TLRPC.User user2 = this.K;
            if (user2 == null || !user2.premium) {
                nnVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new bo5(an.M(14.0f), an.M(14.0f), this.x);
                }
                nnVar.g(this.x, z);
            }
            nnVar.k(Integer.valueOf(ord.v0(null, ord.uk, false)));
            i5bVar.i(nnVar);
            ImageReceiver imageReceiver2 = vg0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat O0 = kq7.w1(k5Var2.a).O0(Long.valueOf(-F1));
            this.L = O0;
            this.K = null;
            int i3 = this.Q.a;
            je0Var.p(O0);
            c = dm3.c(this.L);
            TLRPC.Chat chat = this.L;
            if (chat != null) {
                i5bVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.L;
                if (chat2.verified) {
                    ms5 ms5Var2 = this.w;
                    if (ms5Var2 == null) {
                        ms5Var2 = new ms5(getContext());
                    }
                    this.w = ms5Var2;
                    nnVar.g(ms5Var2, z);
                } else if (dm3.f(chat2.emoji_status) != 0) {
                    nnVar.j(dm3.f(this.L.emoji_status), z);
                } else {
                    nnVar.g(null, z);
                }
                vg0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.f0 = true;
                    vg0Var.m(oz5.e(fileLocation), "50_50", je0Var, null);
                } else {
                    oz5 a = oz5.a(1, this.L);
                    this.f0 = a != null;
                    vg0Var.m(a, "50_50", je0Var, this.L);
                }
            }
        }
        nn nnVar2 = this.r;
        if (c != 0) {
            nnVar2.j(c, z);
            i5bVar.setLeftDrawable(nnVar2);
            nnVar2.k(Integer.valueOf(ord.v0(null, ord.uk, false)));
        } else {
            nnVar2.g(null, z);
            i5bVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = ord.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            tj9 tj9Var = this.f;
            tj9Var.setColorFilter(porterDuffColorFilter);
            ord.G1(tj9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public vg0 getAvatarImageView() {
        return this.b;
    }

    public co5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        i5b i5bVar = this.e;
        if (TextUtils.isEmpty(i5bVar.getText()) || !this.f0) {
            i5bVar = this.d[4];
        }
        if (i5bVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return an.M(8.0f) + i5bVar.getTop() + i5bVar.getTextHeight();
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
        return vh7.F1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        nn nnVar = this.s;
        if (nnVar != null) {
            nnVar.a();
        }
        nn nnVar2 = this.r;
        if (nnVar2 != null) {
            nnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            an.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        nn nnVar = this.s;
        if (nnVar != null) {
            nnVar.b();
        }
        nn nnVar2 = this.r;
        if (nnVar2 != null) {
            nnVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.J;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qo6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742738 : 2131742675, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        i5b[] i5bVarArr = this.d;
        if (z) {
            i5bVarArr[4].setTranslationY(0.0f);
        } else {
            i5bVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        co5 co5Var = this.a;
        if (d <= 1.5d) {
            co5Var.c(0.0d);
            return;
        }
        boolean z = this.d0;
        yn5 yn5Var = this.c0;
        if (z) {
            an.r(yn5Var);
        }
        if (!this.e0) {
            this.e0 = true;
            a(true, false);
        }
        co5Var.c(d);
        an.i3(yn5Var, 500L);
        this.d0 = true;
    }

    public void setDrawAvatar(boolean z) {
        vg0 vg0Var = this.b;
        if (vg0Var.getImageReceiver().U0 != z) {
            vg0Var.getImageReceiver().u0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.i0 = f;
        this.c.setTranslationX((qo6.a0 ? an.M(53.0f) : -an.M(53.0f)) * f);
        boolean c = c();
        i5b i5bVar = this.e;
        i5b[] i5bVarArr = this.d;
        if (!c || f <= 0.0f) {
            i5bVar.setVisibility(8);
            for (int i = 0; i < i5bVarArr.length; i++) {
                if (TextUtils.isEmpty(i5bVarArr[4].getText()) || i5bVarArr[4].getLineCount() <= 1) {
                    i5bVarArr[i].setTranslationX((qo6.a0 ? an.M(53.0f) : -an.M(53.0f)) * f);
                    i5bVarArr[i].h(0, 0);
                } else {
                    i5bVarArr[i].h(an.M(92.0f), qo6.a0 ? an.M(48.0f) : an.M(53.0f));
                    i5bVarArr[i].setFullAlpha(f);
                    i5bVarArr[i].setTranslationX(0.0f);
                    i5bVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            i5bVar.setTranslationX((qo6.a0 ? -an.M(53.0f) : an.M(53.0f)) * f2);
            i5bVar.setVisibility(0);
            i5bVar.setAlpha(f);
            i5bVarArr[4].setAlpha(f2);
            i5b i5bVar2 = i5bVarArr[4];
            boolean z = qo6.a0;
            int M = an.M(53.0f);
            if (!z) {
                M = -M;
            }
            i5bVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.e0 && f == 0.0f);
        float f3 = 1.0f - f;
        tj9 tj9Var = this.f;
        tj9Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        tj9Var.setScaleX(f4);
        tj9Var.setScaleY(f4);
        invalidate();
    }

    @Override // hrd
    public final void updateColors() {
        i5b i5bVar;
        i5b[] i5bVarArr;
        i5b i5bVar2;
        try {
            this.M.setColor(ord.v0(null, ord.Pg, false));
            int i = this.j0;
            if (i >= 0 && (i5bVar = this.e) != null && (i5bVarArr = this.d) != null && i < i5bVarArr.length && (i5bVar2 = i5bVarArr[i]) != null) {
                qsd.a0(i5bVar2);
                i5bVar.setTextColor(i5bVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(do5 do5Var) {
    }
}
