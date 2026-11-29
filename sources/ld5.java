// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ld5 {
    public final q49 a = new q49(R.raw.voice_mini, hm.L(24.0f), hm.L(24.0f), true, null);
    public final q49 b = new q49(R.raw.hand_2, hm.L(15.0f), hm.L(15.0f), true, null);
    public t49 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public kd5 g;
    public TLRPC.GroupCallParticipant h;
    public final jd5 i;
    public final jd5 j;
    public boolean k;
    public final jd5 l;
    public final jd5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [jd5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [jd5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [jd5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [jd5] */
    public ld5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: jd5
            public final /* synthetic */ ld5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                ld5 ld5Var = this.b;
                switch (b2) {
                    case 0:
                        ld5Var.b.N(0, null);
                        q49 q49Var = ld5Var.a;
                        q49Var.N(0, null);
                        t49 t49Var = ld5Var.c;
                        if (t49Var != null) {
                            t49Var.setAnimation(q49Var);
                            break;
                        }
                        break;
                    case 1:
                        q49 q49Var2 = ld5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = op7.E1;
                        if (nextInt >= 32) {
                            int i3 = op7.O3;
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
                        q49Var2.K(i2);
                        q49Var2.N(i2 - 1, ld5Var.i);
                        q49Var2.H(i);
                        t49 t49Var2 = ld5Var.c;
                        if (t49Var2 != null) {
                            t49Var2.setAnimation(q49Var2);
                            ld5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ld5Var.e = false;
                        kd5 kd5Var = ld5Var.g;
                        if (kd5Var != null) {
                            kd5Var.a();
                        }
                        ld5Var.d = false;
                        break;
                    default:
                        ld5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: jd5
            public final /* synthetic */ ld5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                ld5 ld5Var = this.b;
                switch (b22) {
                    case 0:
                        ld5Var.b.N(0, null);
                        q49 q49Var = ld5Var.a;
                        q49Var.N(0, null);
                        t49 t49Var = ld5Var.c;
                        if (t49Var != null) {
                            t49Var.setAnimation(q49Var);
                            break;
                        }
                        break;
                    case 1:
                        q49 q49Var2 = ld5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = op7.E1;
                        if (nextInt >= 32) {
                            int i3 = op7.O3;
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
                        q49Var2.K(i2);
                        q49Var2.N(i2 - 1, ld5Var.i);
                        q49Var2.H(i);
                        t49 t49Var2 = ld5Var.c;
                        if (t49Var2 != null) {
                            t49Var2.setAnimation(q49Var2);
                            ld5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ld5Var.e = false;
                        kd5 kd5Var = ld5Var.g;
                        if (kd5Var != null) {
                            kd5Var.a();
                        }
                        ld5Var.d = false;
                        break;
                    default:
                        ld5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: jd5
            public final /* synthetic */ ld5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                ld5 ld5Var = this.b;
                switch (b22) {
                    case 0:
                        ld5Var.b.N(0, null);
                        q49 q49Var = ld5Var.a;
                        q49Var.N(0, null);
                        t49 t49Var = ld5Var.c;
                        if (t49Var != null) {
                            t49Var.setAnimation(q49Var);
                            break;
                        }
                        break;
                    case 1:
                        q49 q49Var2 = ld5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = op7.E1;
                        if (nextInt >= 32) {
                            int i3 = op7.O3;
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
                        q49Var2.K(i2);
                        q49Var2.N(i2 - 1, ld5Var.i);
                        q49Var2.H(i);
                        t49 t49Var2 = ld5Var.c;
                        if (t49Var2 != null) {
                            t49Var2.setAnimation(q49Var2);
                            ld5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ld5Var.e = false;
                        kd5 kd5Var = ld5Var.g;
                        if (kd5Var != null) {
                            kd5Var.a();
                        }
                        ld5Var.d = false;
                        break;
                    default:
                        ld5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: jd5
            public final /* synthetic */ ld5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                ld5 ld5Var = this.b;
                switch (b22) {
                    case 0:
                        ld5Var.b.N(0, null);
                        q49 q49Var = ld5Var.a;
                        q49Var.N(0, null);
                        t49 t49Var = ld5Var.c;
                        if (t49Var != null) {
                            t49Var.setAnimation(q49Var);
                            break;
                        }
                        break;
                    case 1:
                        q49 q49Var2 = ld5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = op7.E1;
                        if (nextInt >= 32) {
                            int i3 = op7.O3;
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
                        q49Var2.K(i2);
                        q49Var2.N(i2 - 1, ld5Var.i);
                        q49Var2.H(i);
                        t49 t49Var2 = ld5Var.c;
                        if (t49Var2 != null) {
                            t49Var2.setAnimation(q49Var2);
                            ld5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ld5Var.e = false;
                        kd5 kd5Var = ld5Var.g;
                        if (kd5Var != null) {
                            kd5Var.a();
                        }
                        ld5Var.d = false;
                        break;
                    default:
                        ld5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            jd5 jd5Var = this.l;
            if (z) {
                hm.r(jd5Var);
            }
            if (!this.e) {
                this.e = true;
                kd5 kd5Var = this.g;
                if (kd5Var != null) {
                    kd5Var.a();
                }
            }
            hm.d3(jd5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        hm.r(this.l);
        hm.r(this.j);
        hm.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        q49 q49Var;
        int i;
        boolean K;
        if (this.c == null || (groupCallParticipant = this.h) == null || (q49Var = this.a) == null) {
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
                hm.d3(this.m, 5000 - j2);
            }
            K = q49Var.K(op7.R1);
        } else {
            this.c.setAnimation(q49Var);
            q49Var.N(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                K = q49Var.K(36);
            } else {
                i = 99;
            }
            K = q49Var.K(i);
        }
        if (!z) {
            q49Var.I(q49Var.f - 1, false, true);
            this.c.invalidate();
        } else if (K) {
            if (z5) {
                q49Var.H(99);
                q49Var.K(op7.R1);
            } else if (z4 && this.f && !z5) {
                q49Var.H(0);
                q49Var.K(36);
            } else if (z4) {
                q49Var.H(69);
                q49Var.K(99);
            } else {
                q49Var.H(36);
                q49Var.K(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(q49Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            kd5 kd5Var = this.g;
            if (kd5Var != null) {
                kd5Var.a();
            }
        }
    }
}
