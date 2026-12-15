// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ci5 {
    public final eb9 a = new eb9(R.raw.voice_mini, bm.M(24.0f), bm.M(24.0f), true, null);
    public final eb9 b = new eb9(R.raw.hand_2, bm.M(15.0f), bm.M(15.0f), true, null);
    public hb9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public bi5 g;
    public TLRPC.GroupCallParticipant h;
    public final ai5 i;
    public final ai5 j;
    public boolean k;
    public final ai5 l;
    public final ai5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [ai5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [ai5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ai5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ai5] */
    public ci5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: ai5
            public final /* synthetic */ ci5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                ci5 ci5Var = this.b;
                switch (b2) {
                    case 0:
                        ci5Var.b.O(0, null);
                        eb9 eb9Var = ci5Var.a;
                        eb9Var.O(0, null);
                        hb9 hb9Var = ci5Var.c;
                        if (hb9Var != null) {
                            hb9Var.setAnimation(eb9Var);
                            break;
                        }
                        break;
                    case 1:
                        eb9 eb9Var2 = ci5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = sv7.E1;
                        if (nextInt >= 32) {
                            int i3 = sv7.O3;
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
                        eb9Var2.L(i2);
                        eb9Var2.O(i2 - 1, ci5Var.i);
                        eb9Var2.I(i);
                        hb9 hb9Var2 = ci5Var.c;
                        if (hb9Var2 != null) {
                            hb9Var2.setAnimation(eb9Var2);
                            ci5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ci5Var.e = false;
                        bi5 bi5Var = ci5Var.g;
                        if (bi5Var != null) {
                            bi5Var.a();
                        }
                        ci5Var.d = false;
                        break;
                    default:
                        ci5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: ai5
            public final /* synthetic */ ci5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                ci5 ci5Var = this.b;
                switch (b22) {
                    case 0:
                        ci5Var.b.O(0, null);
                        eb9 eb9Var = ci5Var.a;
                        eb9Var.O(0, null);
                        hb9 hb9Var = ci5Var.c;
                        if (hb9Var != null) {
                            hb9Var.setAnimation(eb9Var);
                            break;
                        }
                        break;
                    case 1:
                        eb9 eb9Var2 = ci5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = sv7.E1;
                        if (nextInt >= 32) {
                            int i3 = sv7.O3;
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
                        eb9Var2.L(i2);
                        eb9Var2.O(i2 - 1, ci5Var.i);
                        eb9Var2.I(i);
                        hb9 hb9Var2 = ci5Var.c;
                        if (hb9Var2 != null) {
                            hb9Var2.setAnimation(eb9Var2);
                            ci5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ci5Var.e = false;
                        bi5 bi5Var = ci5Var.g;
                        if (bi5Var != null) {
                            bi5Var.a();
                        }
                        ci5Var.d = false;
                        break;
                    default:
                        ci5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: ai5
            public final /* synthetic */ ci5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                ci5 ci5Var = this.b;
                switch (b22) {
                    case 0:
                        ci5Var.b.O(0, null);
                        eb9 eb9Var = ci5Var.a;
                        eb9Var.O(0, null);
                        hb9 hb9Var = ci5Var.c;
                        if (hb9Var != null) {
                            hb9Var.setAnimation(eb9Var);
                            break;
                        }
                        break;
                    case 1:
                        eb9 eb9Var2 = ci5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = sv7.E1;
                        if (nextInt >= 32) {
                            int i3 = sv7.O3;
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
                        eb9Var2.L(i2);
                        eb9Var2.O(i2 - 1, ci5Var.i);
                        eb9Var2.I(i);
                        hb9 hb9Var2 = ci5Var.c;
                        if (hb9Var2 != null) {
                            hb9Var2.setAnimation(eb9Var2);
                            ci5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ci5Var.e = false;
                        bi5 bi5Var = ci5Var.g;
                        if (bi5Var != null) {
                            bi5Var.a();
                        }
                        ci5Var.d = false;
                        break;
                    default:
                        ci5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: ai5
            public final /* synthetic */ ci5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                ci5 ci5Var = this.b;
                switch (b22) {
                    case 0:
                        ci5Var.b.O(0, null);
                        eb9 eb9Var = ci5Var.a;
                        eb9Var.O(0, null);
                        hb9 hb9Var = ci5Var.c;
                        if (hb9Var != null) {
                            hb9Var.setAnimation(eb9Var);
                            break;
                        }
                        break;
                    case 1:
                        eb9 eb9Var2 = ci5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = sv7.E1;
                        if (nextInt >= 32) {
                            int i3 = sv7.O3;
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
                        eb9Var2.L(i2);
                        eb9Var2.O(i2 - 1, ci5Var.i);
                        eb9Var2.I(i);
                        hb9 hb9Var2 = ci5Var.c;
                        if (hb9Var2 != null) {
                            hb9Var2.setAnimation(eb9Var2);
                            ci5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ci5Var.e = false;
                        bi5 bi5Var = ci5Var.g;
                        if (bi5Var != null) {
                            bi5Var.a();
                        }
                        ci5Var.d = false;
                        break;
                    default:
                        ci5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            ai5 ai5Var = this.l;
            if (z) {
                bm.r(ai5Var);
            }
            if (!this.e) {
                this.e = true;
                bi5 bi5Var = this.g;
                if (bi5Var != null) {
                    bi5Var.a();
                }
            }
            bm.g3(ai5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        bm.r(this.l);
        bm.r(this.j);
        bm.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        eb9 eb9Var;
        int i;
        boolean L;
        if (this.c == null || (groupCallParticipant = this.h) == null || (eb9Var = this.a) == null) {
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
                bm.g3(this.m, 5000 - j2);
            }
            L = eb9Var.L(136);
        } else {
            this.c.setAnimation(eb9Var);
            eb9Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = eb9Var.L(36);
            } else {
                i = 99;
            }
            L = eb9Var.L(i);
        }
        if (!z) {
            eb9Var.J(eb9Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                eb9Var.I(99);
                eb9Var.L(136);
            } else if (z4 && this.f && !z5) {
                eb9Var.I(0);
                eb9Var.L(36);
            } else if (z4) {
                eb9Var.I(69);
                eb9Var.L(99);
            } else {
                eb9Var.I(36);
                eb9Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(eb9Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            bi5 bi5Var = this.g;
            if (bi5Var != null) {
                bi5Var.a();
            }
        }
    }
}
