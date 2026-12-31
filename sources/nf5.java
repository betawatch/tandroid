// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nf5 {
    public final a79 a = new a79(R.raw.voice_mini, pm.M(24.0f), pm.M(24.0f), true, null);
    public final a79 b = new a79(R.raw.hand_2, pm.M(15.0f), pm.M(15.0f), true, null);
    public d79 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public mf5 g;
    public xyb h;
    public final lf5 i;
    public final lf5 j;
    public boolean k;
    public final lf5 l;
    public final lf5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [lf5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [lf5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [lf5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [lf5] */
    public nf5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: lf5
            public final /* synthetic */ nf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                nf5 nf5Var = this.b;
                switch (b2) {
                    case 0:
                        nf5Var.b.O(0, null);
                        a79 a79Var = nf5Var.a;
                        a79Var.O(0, null);
                        d79 d79Var = nf5Var.c;
                        if (d79Var != null) {
                            d79Var.setAnimation(a79Var);
                            break;
                        }
                        break;
                    case 1:
                        a79 a79Var2 = nf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ws7.E1;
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
                        a79Var2.L(i2);
                        a79Var2.O(i2 - 1, nf5Var.i);
                        a79Var2.I(i);
                        d79 d79Var2 = nf5Var.c;
                        if (d79Var2 != null) {
                            d79Var2.setAnimation(a79Var2);
                            nf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        nf5Var.e = false;
                        mf5 mf5Var = nf5Var.g;
                        if (mf5Var != null) {
                            mf5Var.a();
                        }
                        nf5Var.d = false;
                        break;
                    default:
                        nf5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: lf5
            public final /* synthetic */ nf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                nf5 nf5Var = this.b;
                switch (b22) {
                    case 0:
                        nf5Var.b.O(0, null);
                        a79 a79Var = nf5Var.a;
                        a79Var.O(0, null);
                        d79 d79Var = nf5Var.c;
                        if (d79Var != null) {
                            d79Var.setAnimation(a79Var);
                            break;
                        }
                        break;
                    case 1:
                        a79 a79Var2 = nf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ws7.E1;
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
                        a79Var2.L(i2);
                        a79Var2.O(i2 - 1, nf5Var.i);
                        a79Var2.I(i);
                        d79 d79Var2 = nf5Var.c;
                        if (d79Var2 != null) {
                            d79Var2.setAnimation(a79Var2);
                            nf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        nf5Var.e = false;
                        mf5 mf5Var = nf5Var.g;
                        if (mf5Var != null) {
                            mf5Var.a();
                        }
                        nf5Var.d = false;
                        break;
                    default:
                        nf5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: lf5
            public final /* synthetic */ nf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                nf5 nf5Var = this.b;
                switch (b22) {
                    case 0:
                        nf5Var.b.O(0, null);
                        a79 a79Var = nf5Var.a;
                        a79Var.O(0, null);
                        d79 d79Var = nf5Var.c;
                        if (d79Var != null) {
                            d79Var.setAnimation(a79Var);
                            break;
                        }
                        break;
                    case 1:
                        a79 a79Var2 = nf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ws7.E1;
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
                        a79Var2.L(i2);
                        a79Var2.O(i2 - 1, nf5Var.i);
                        a79Var2.I(i);
                        d79 d79Var2 = nf5Var.c;
                        if (d79Var2 != null) {
                            d79Var2.setAnimation(a79Var2);
                            nf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        nf5Var.e = false;
                        mf5 mf5Var = nf5Var.g;
                        if (mf5Var != null) {
                            mf5Var.a();
                        }
                        nf5Var.d = false;
                        break;
                    default:
                        nf5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: lf5
            public final /* synthetic */ nf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                nf5 nf5Var = this.b;
                switch (b22) {
                    case 0:
                        nf5Var.b.O(0, null);
                        a79 a79Var = nf5Var.a;
                        a79Var.O(0, null);
                        d79 d79Var = nf5Var.c;
                        if (d79Var != null) {
                            d79Var.setAnimation(a79Var);
                            break;
                        }
                        break;
                    case 1:
                        a79 a79Var2 = nf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ws7.E1;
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
                        a79Var2.L(i2);
                        a79Var2.O(i2 - 1, nf5Var.i);
                        a79Var2.I(i);
                        d79 d79Var2 = nf5Var.c;
                        if (d79Var2 != null) {
                            d79Var2.setAnimation(a79Var2);
                            nf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        nf5Var.e = false;
                        mf5 mf5Var = nf5Var.g;
                        if (mf5Var != null) {
                            mf5Var.a();
                        }
                        nf5Var.d = false;
                        break;
                    default:
                        nf5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            lf5 lf5Var = this.l;
            if (z) {
                pm.r(lf5Var);
            }
            if (!this.e) {
                this.e = true;
                mf5 mf5Var = this.g;
                if (mf5Var != null) {
                    mf5Var.a();
                }
            }
            pm.i3(lf5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        pm.r(this.l);
        pm.r(this.j);
        pm.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        xyb xybVar;
        a79 a79Var;
        int i;
        boolean L;
        if (this.c == null || (xybVar = this.h) == null || (a79Var = this.a) == null) {
            return;
        }
        boolean z2 = xybVar.muted_by_you && !xybVar.self;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xyb xybVar2 = this.h;
        boolean z3 = elapsedRealtime - xybVar2.lastVoiceUpdateTime < 500 ? xybVar2.hasVoiceDelayed : xybVar2.hasVoice;
        boolean z4 = !xybVar2.self ? (!xybVar2.muted || (this.e && z3)) && !z2 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e && z3);
        xyb xybVar3 = this.h;
        boolean z5 = (((!xybVar3.muted || this.e) && !z2) || xybVar3.can_self_unmute || xybVar3.raise_hand_rating == 0) ? false : true;
        if (z5) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j = this.h.lastRaiseHandDate;
            long j2 = elapsedRealtime2 - j;
            if (j != 0 && j2 <= 5000) {
                pm.i3(this.m, 5000 - j2);
            }
            L = a79Var.L(136);
        } else {
            this.c.setAnimation(a79Var);
            a79Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = a79Var.L(36);
            } else {
                i = 99;
            }
            L = a79Var.L(i);
        }
        if (!z) {
            a79Var.J(a79Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                a79Var.I(99);
                a79Var.L(136);
            } else if (z4 && this.f && !z5) {
                a79Var.I(0);
                a79Var.L(36);
            } else if (z4) {
                a79Var.I(69);
                a79Var.L(99);
            } else {
                a79Var.I(36);
                a79Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(a79Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            mf5 mf5Var = this.g;
            if (mf5Var != null) {
                mf5Var.a();
            }
        }
    }
}
