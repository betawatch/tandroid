// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lf5 {
    public final k79 a = new k79(R.raw.voice_mini, ol.M(24.0f), ol.M(24.0f), true, null);
    public final k79 b = new k79(R.raw.hand_2, ol.M(15.0f), ol.M(15.0f), true, null);
    public n79 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public kf5 g;
    public TLRPC.GroupCallParticipant h;
    public final jf5 i;
    public final jf5 j;
    public boolean k;
    public final jf5 l;
    public final jf5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [jf5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [jf5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [jf5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [jf5] */
    public lf5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: jf5
            public final /* synthetic */ lf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                lf5 lf5Var = this.b;
                switch (b2) {
                    case 0:
                        lf5Var.b.O(0, null);
                        k79 k79Var = lf5Var.a;
                        k79Var.O(0, null);
                        n79 n79Var = lf5Var.c;
                        if (n79Var != null) {
                            n79Var.setAnimation(k79Var);
                            break;
                        }
                        break;
                    case 1:
                        k79 k79Var2 = lf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ds7.E1;
                        if (nextInt >= 32) {
                            int i3 = ds7.O3;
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
                        k79Var2.L(i2);
                        k79Var2.O(i2 - 1, lf5Var.i);
                        k79Var2.I(i);
                        n79 n79Var2 = lf5Var.c;
                        if (n79Var2 != null) {
                            n79Var2.setAnimation(k79Var2);
                            lf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        lf5Var.e = false;
                        kf5 kf5Var = lf5Var.g;
                        if (kf5Var != null) {
                            kf5Var.a();
                        }
                        lf5Var.d = false;
                        break;
                    default:
                        lf5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: jf5
            public final /* synthetic */ lf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                lf5 lf5Var = this.b;
                switch (b22) {
                    case 0:
                        lf5Var.b.O(0, null);
                        k79 k79Var = lf5Var.a;
                        k79Var.O(0, null);
                        n79 n79Var = lf5Var.c;
                        if (n79Var != null) {
                            n79Var.setAnimation(k79Var);
                            break;
                        }
                        break;
                    case 1:
                        k79 k79Var2 = lf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ds7.E1;
                        if (nextInt >= 32) {
                            int i3 = ds7.O3;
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
                        k79Var2.L(i2);
                        k79Var2.O(i2 - 1, lf5Var.i);
                        k79Var2.I(i);
                        n79 n79Var2 = lf5Var.c;
                        if (n79Var2 != null) {
                            n79Var2.setAnimation(k79Var2);
                            lf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        lf5Var.e = false;
                        kf5 kf5Var = lf5Var.g;
                        if (kf5Var != null) {
                            kf5Var.a();
                        }
                        lf5Var.d = false;
                        break;
                    default:
                        lf5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: jf5
            public final /* synthetic */ lf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                lf5 lf5Var = this.b;
                switch (b22) {
                    case 0:
                        lf5Var.b.O(0, null);
                        k79 k79Var = lf5Var.a;
                        k79Var.O(0, null);
                        n79 n79Var = lf5Var.c;
                        if (n79Var != null) {
                            n79Var.setAnimation(k79Var);
                            break;
                        }
                        break;
                    case 1:
                        k79 k79Var2 = lf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ds7.E1;
                        if (nextInt >= 32) {
                            int i3 = ds7.O3;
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
                        k79Var2.L(i2);
                        k79Var2.O(i2 - 1, lf5Var.i);
                        k79Var2.I(i);
                        n79 n79Var2 = lf5Var.c;
                        if (n79Var2 != null) {
                            n79Var2.setAnimation(k79Var2);
                            lf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        lf5Var.e = false;
                        kf5 kf5Var = lf5Var.g;
                        if (kf5Var != null) {
                            kf5Var.a();
                        }
                        lf5Var.d = false;
                        break;
                    default:
                        lf5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: jf5
            public final /* synthetic */ lf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                lf5 lf5Var = this.b;
                switch (b22) {
                    case 0:
                        lf5Var.b.O(0, null);
                        k79 k79Var = lf5Var.a;
                        k79Var.O(0, null);
                        n79 n79Var = lf5Var.c;
                        if (n79Var != null) {
                            n79Var.setAnimation(k79Var);
                            break;
                        }
                        break;
                    case 1:
                        k79 k79Var2 = lf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ds7.E1;
                        if (nextInt >= 32) {
                            int i3 = ds7.O3;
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
                        k79Var2.L(i2);
                        k79Var2.O(i2 - 1, lf5Var.i);
                        k79Var2.I(i);
                        n79 n79Var2 = lf5Var.c;
                        if (n79Var2 != null) {
                            n79Var2.setAnimation(k79Var2);
                            lf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        lf5Var.e = false;
                        kf5 kf5Var = lf5Var.g;
                        if (kf5Var != null) {
                            kf5Var.a();
                        }
                        lf5Var.d = false;
                        break;
                    default:
                        lf5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            jf5 jf5Var = this.l;
            if (z) {
                ol.r(jf5Var);
            }
            if (!this.e) {
                this.e = true;
                kf5 kf5Var = this.g;
                if (kf5Var != null) {
                    kf5Var.a();
                }
            }
            ol.e3(jf5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        ol.r(this.l);
        ol.r(this.j);
        ol.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        k79 k79Var;
        int i;
        boolean L;
        if (this.c == null || (groupCallParticipant = this.h) == null || (k79Var = this.a) == null) {
            return;
        }
        boolean z2 = groupCallParticipant.muted_by_you && !groupCallParticipant.self;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant2 = this.h;
        boolean z3 = elapsedRealtime - groupCallParticipant2.lastVoiceUpdateTime < 500 ? groupCallParticipant2.hasVoiceDelayed : groupCallParticipant2.hasVoice;
        boolean z4 = !groupCallParticipant2.self ? (!groupCallParticipant2.muted || (this.e && z3)) && !z2 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e && z3);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.h;
        boolean z5 = (((!groupCallParticipant3.muted || this.e) && !z2) || groupCallParticipant3.can_self_unmute || groupCallParticipant3.raise_hand_rating == 0) ? false : true;
        if (z5) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j = this.h.lastRaiseHandDate;
            long j2 = elapsedRealtime2 - j;
            if (j != 0 && j2 <= 5000) {
                ol.e3(this.m, 5000 - j2);
            }
            L = k79Var.L(ds7.R1);
        } else {
            this.c.setAnimation(k79Var);
            k79Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = k79Var.L(36);
            } else {
                i = 99;
            }
            L = k79Var.L(i);
        }
        if (!z) {
            k79Var.J(k79Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                k79Var.I(99);
                k79Var.L(ds7.R1);
            } else if (z4 && this.f && !z5) {
                k79Var.I(0);
                k79Var.L(36);
            } else if (z4) {
                k79Var.I(69);
                k79Var.L(99);
            } else {
                k79Var.I(36);
                k79Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(k79Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            kf5 kf5Var = this.g;
            if (kf5Var != null) {
                kf5Var.a();
            }
        }
    }
}
