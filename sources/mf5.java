// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mf5 {
    public final l79 a = new l79(R.raw.voice_mini, ol.M(24.0f), ol.M(24.0f), true, null);
    public final l79 b = new l79(R.raw.hand_2, ol.M(15.0f), ol.M(15.0f), true, null);
    public o79 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public lf5 g;
    public TLRPC.GroupCallParticipant h;
    public final kf5 i;
    public final kf5 j;
    public boolean k;
    public final kf5 l;
    public final kf5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [kf5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [kf5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kf5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [kf5] */
    public mf5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: kf5
            public final /* synthetic */ mf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                mf5 mf5Var = this.b;
                switch (b2) {
                    case 0:
                        mf5Var.b.N(0, null);
                        l79 l79Var = mf5Var.a;
                        l79Var.N(0, null);
                        o79 o79Var = mf5Var.c;
                        if (o79Var != null) {
                            o79Var.setAnimation(l79Var);
                            break;
                        }
                        break;
                    case 1:
                        l79 l79Var2 = mf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = es7.E1;
                        if (nextInt >= 32) {
                            int i3 = es7.O3;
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
                        l79Var2.K(i2);
                        l79Var2.N(i2 - 1, mf5Var.i);
                        l79Var2.H(i);
                        o79 o79Var2 = mf5Var.c;
                        if (o79Var2 != null) {
                            o79Var2.setAnimation(l79Var2);
                            mf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        mf5Var.e = false;
                        lf5 lf5Var = mf5Var.g;
                        if (lf5Var != null) {
                            lf5Var.a();
                        }
                        mf5Var.d = false;
                        break;
                    default:
                        mf5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: kf5
            public final /* synthetic */ mf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                mf5 mf5Var = this.b;
                switch (b22) {
                    case 0:
                        mf5Var.b.N(0, null);
                        l79 l79Var = mf5Var.a;
                        l79Var.N(0, null);
                        o79 o79Var = mf5Var.c;
                        if (o79Var != null) {
                            o79Var.setAnimation(l79Var);
                            break;
                        }
                        break;
                    case 1:
                        l79 l79Var2 = mf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = es7.E1;
                        if (nextInt >= 32) {
                            int i3 = es7.O3;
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
                        l79Var2.K(i2);
                        l79Var2.N(i2 - 1, mf5Var.i);
                        l79Var2.H(i);
                        o79 o79Var2 = mf5Var.c;
                        if (o79Var2 != null) {
                            o79Var2.setAnimation(l79Var2);
                            mf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        mf5Var.e = false;
                        lf5 lf5Var = mf5Var.g;
                        if (lf5Var != null) {
                            lf5Var.a();
                        }
                        mf5Var.d = false;
                        break;
                    default:
                        mf5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: kf5
            public final /* synthetic */ mf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                mf5 mf5Var = this.b;
                switch (b22) {
                    case 0:
                        mf5Var.b.N(0, null);
                        l79 l79Var = mf5Var.a;
                        l79Var.N(0, null);
                        o79 o79Var = mf5Var.c;
                        if (o79Var != null) {
                            o79Var.setAnimation(l79Var);
                            break;
                        }
                        break;
                    case 1:
                        l79 l79Var2 = mf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = es7.E1;
                        if (nextInt >= 32) {
                            int i3 = es7.O3;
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
                        l79Var2.K(i2);
                        l79Var2.N(i2 - 1, mf5Var.i);
                        l79Var2.H(i);
                        o79 o79Var2 = mf5Var.c;
                        if (o79Var2 != null) {
                            o79Var2.setAnimation(l79Var2);
                            mf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        mf5Var.e = false;
                        lf5 lf5Var = mf5Var.g;
                        if (lf5Var != null) {
                            lf5Var.a();
                        }
                        mf5Var.d = false;
                        break;
                    default:
                        mf5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: kf5
            public final /* synthetic */ mf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                mf5 mf5Var = this.b;
                switch (b22) {
                    case 0:
                        mf5Var.b.N(0, null);
                        l79 l79Var = mf5Var.a;
                        l79Var.N(0, null);
                        o79 o79Var = mf5Var.c;
                        if (o79Var != null) {
                            o79Var.setAnimation(l79Var);
                            break;
                        }
                        break;
                    case 1:
                        l79 l79Var2 = mf5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = es7.E1;
                        if (nextInt >= 32) {
                            int i3 = es7.O3;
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
                        l79Var2.K(i2);
                        l79Var2.N(i2 - 1, mf5Var.i);
                        l79Var2.H(i);
                        o79 o79Var2 = mf5Var.c;
                        if (o79Var2 != null) {
                            o79Var2.setAnimation(l79Var2);
                            mf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        mf5Var.e = false;
                        lf5 lf5Var = mf5Var.g;
                        if (lf5Var != null) {
                            lf5Var.a();
                        }
                        mf5Var.d = false;
                        break;
                    default:
                        mf5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            kf5 kf5Var = this.l;
            if (z) {
                ol.r(kf5Var);
            }
            if (!this.e) {
                this.e = true;
                lf5 lf5Var = this.g;
                if (lf5Var != null) {
                    lf5Var.a();
                }
            }
            ol.e3(kf5Var, 500L);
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
        l79 l79Var;
        int i;
        boolean K;
        if (this.c == null || (groupCallParticipant = this.h) == null || (l79Var = this.a) == null) {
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
            K = l79Var.K(es7.R1);
        } else {
            this.c.setAnimation(l79Var);
            l79Var.N(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                K = l79Var.K(36);
            } else {
                i = 99;
            }
            K = l79Var.K(i);
        }
        if (!z) {
            l79Var.I(l79Var.f - 1, false, true);
            this.c.invalidate();
        } else if (K) {
            if (z5) {
                l79Var.H(99);
                l79Var.K(es7.R1);
            } else if (z4 && this.f && !z5) {
                l79Var.H(0);
                l79Var.K(36);
            } else if (z4) {
                l79Var.H(69);
                l79Var.K(99);
            } else {
                l79Var.H(36);
                l79Var.K(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(l79Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            lf5 lf5Var = this.g;
            if (lf5Var != null) {
                lf5Var.a();
            }
        }
    }
}
