// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uf5 {
    public final u89 a = new u89(R.raw.voice_mini, pl.M(24.0f), pl.M(24.0f), true, null);
    public final u89 b = new u89(R.raw.hand_2, pl.M(15.0f), pl.M(15.0f), true, null);
    public x89 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public tf5 g;
    public TLRPC.GroupCallParticipant h;
    public final sf5 i;
    public final sf5 j;
    public boolean k;
    public final sf5 l;
    public final sf5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [sf5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [sf5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [sf5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [sf5] */
    public uf5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: sf5
            public final /* synthetic */ uf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                uf5 uf5Var = this.b;
                switch (b2) {
                    case 0:
                        uf5Var.b.O(0, null);
                        u89 u89Var = uf5Var.a;
                        u89Var.O(0, null);
                        x89 x89Var = uf5Var.c;
                        if (x89Var != null) {
                            x89Var.setAnimation(u89Var);
                            break;
                        }
                        break;
                    case 1:
                        u89 u89Var2 = uf5Var.b;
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
                        u89Var2.O(i2 - 1, uf5Var.i);
                        u89Var2.I(i);
                        x89 x89Var2 = uf5Var.c;
                        if (x89Var2 != null) {
                            x89Var2.setAnimation(u89Var2);
                            uf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        uf5Var.e = false;
                        tf5 tf5Var = uf5Var.g;
                        if (tf5Var != null) {
                            tf5Var.a();
                        }
                        uf5Var.d = false;
                        break;
                    default:
                        uf5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: sf5
            public final /* synthetic */ uf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                uf5 uf5Var = this.b;
                switch (b22) {
                    case 0:
                        uf5Var.b.O(0, null);
                        u89 u89Var = uf5Var.a;
                        u89Var.O(0, null);
                        x89 x89Var = uf5Var.c;
                        if (x89Var != null) {
                            x89Var.setAnimation(u89Var);
                            break;
                        }
                        break;
                    case 1:
                        u89 u89Var2 = uf5Var.b;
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
                        u89Var2.O(i2 - 1, uf5Var.i);
                        u89Var2.I(i);
                        x89 x89Var2 = uf5Var.c;
                        if (x89Var2 != null) {
                            x89Var2.setAnimation(u89Var2);
                            uf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        uf5Var.e = false;
                        tf5 tf5Var = uf5Var.g;
                        if (tf5Var != null) {
                            tf5Var.a();
                        }
                        uf5Var.d = false;
                        break;
                    default:
                        uf5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: sf5
            public final /* synthetic */ uf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                uf5 uf5Var = this.b;
                switch (b22) {
                    case 0:
                        uf5Var.b.O(0, null);
                        u89 u89Var = uf5Var.a;
                        u89Var.O(0, null);
                        x89 x89Var = uf5Var.c;
                        if (x89Var != null) {
                            x89Var.setAnimation(u89Var);
                            break;
                        }
                        break;
                    case 1:
                        u89 u89Var2 = uf5Var.b;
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
                        u89Var2.O(i2 - 1, uf5Var.i);
                        u89Var2.I(i);
                        x89 x89Var2 = uf5Var.c;
                        if (x89Var2 != null) {
                            x89Var2.setAnimation(u89Var2);
                            uf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        uf5Var.e = false;
                        tf5 tf5Var = uf5Var.g;
                        if (tf5Var != null) {
                            tf5Var.a();
                        }
                        uf5Var.d = false;
                        break;
                    default:
                        uf5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: sf5
            public final /* synthetic */ uf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                uf5 uf5Var = this.b;
                switch (b22) {
                    case 0:
                        uf5Var.b.O(0, null);
                        u89 u89Var = uf5Var.a;
                        u89Var.O(0, null);
                        x89 x89Var = uf5Var.c;
                        if (x89Var != null) {
                            x89Var.setAnimation(u89Var);
                            break;
                        }
                        break;
                    case 1:
                        u89 u89Var2 = uf5Var.b;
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
                        u89Var2.O(i2 - 1, uf5Var.i);
                        u89Var2.I(i);
                        x89 x89Var2 = uf5Var.c;
                        if (x89Var2 != null) {
                            x89Var2.setAnimation(u89Var2);
                            uf5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        uf5Var.e = false;
                        tf5 tf5Var = uf5Var.g;
                        if (tf5Var != null) {
                            tf5Var.a();
                        }
                        uf5Var.d = false;
                        break;
                    default:
                        uf5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            sf5 sf5Var = this.l;
            if (z) {
                pl.r(sf5Var);
            }
            if (!this.e) {
                this.e = true;
                tf5 tf5Var = this.g;
                if (tf5Var != null) {
                    tf5Var.a();
                }
            }
            pl.f3(sf5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        pl.r(this.l);
        pl.r(this.j);
        pl.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        u89 u89Var;
        int i;
        boolean L;
        if (this.c == null || (groupCallParticipant = this.h) == null || (u89Var = this.a) == null) {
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
                pl.f3(this.m, 5000 - j2);
            }
            L = u89Var.L(136);
        } else {
            this.c.setAnimation(u89Var);
            u89Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = u89Var.L(36);
            } else {
                i = 99;
            }
            L = u89Var.L(i);
        }
        if (!z) {
            u89Var.J(u89Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                u89Var.I(99);
                u89Var.L(136);
            } else if (z4 && this.f && !z5) {
                u89Var.I(0);
                u89Var.L(36);
            } else if (z4) {
                u89Var.I(69);
                u89Var.L(99);
            } else {
                u89Var.I(36);
                u89Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(u89Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            tf5 tf5Var = this.g;
            if (tf5Var != null) {
                tf5Var.a();
            }
        }
    }
}
