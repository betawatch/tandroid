// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ag5 {
    public final d99 a = new d99(R.raw.voice_mini, ul.M(24.0f), ul.M(24.0f), true, null);
    public final d99 b = new d99(R.raw.hand_2, ul.M(15.0f), ul.M(15.0f), true, null);
    public g99 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public zf5 g;
    public TLRPC.GroupCallParticipant h;
    public final yf5 i;
    public final yf5 j;
    public boolean k;
    public final yf5 l;
    public final yf5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [yf5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [yf5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [yf5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [yf5] */
    public ag5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: yf5
            public final /* synthetic */ ag5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                ag5 ag5Var = this.b;
                switch (b2) {
                    case 0:
                        ag5Var.b.O(0, null);
                        d99 d99Var = ag5Var.a;
                        d99Var.O(0, null);
                        g99 g99Var = ag5Var.c;
                        if (g99Var != null) {
                            g99Var.setAnimation(d99Var);
                            break;
                        }
                        break;
                    case 1:
                        d99 d99Var2 = ag5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = yt7.E1;
                        if (nextInt >= 32) {
                            int i3 = yt7.O3;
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
                        d99Var2.L(i2);
                        d99Var2.O(i2 - 1, ag5Var.i);
                        d99Var2.I(i);
                        g99 g99Var2 = ag5Var.c;
                        if (g99Var2 != null) {
                            g99Var2.setAnimation(d99Var2);
                            ag5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ag5Var.e = false;
                        zf5 zf5Var = ag5Var.g;
                        if (zf5Var != null) {
                            zf5Var.a();
                        }
                        ag5Var.d = false;
                        break;
                    default:
                        ag5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: yf5
            public final /* synthetic */ ag5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                ag5 ag5Var = this.b;
                switch (b22) {
                    case 0:
                        ag5Var.b.O(0, null);
                        d99 d99Var = ag5Var.a;
                        d99Var.O(0, null);
                        g99 g99Var = ag5Var.c;
                        if (g99Var != null) {
                            g99Var.setAnimation(d99Var);
                            break;
                        }
                        break;
                    case 1:
                        d99 d99Var2 = ag5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = yt7.E1;
                        if (nextInt >= 32) {
                            int i3 = yt7.O3;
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
                        d99Var2.L(i2);
                        d99Var2.O(i2 - 1, ag5Var.i);
                        d99Var2.I(i);
                        g99 g99Var2 = ag5Var.c;
                        if (g99Var2 != null) {
                            g99Var2.setAnimation(d99Var2);
                            ag5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ag5Var.e = false;
                        zf5 zf5Var = ag5Var.g;
                        if (zf5Var != null) {
                            zf5Var.a();
                        }
                        ag5Var.d = false;
                        break;
                    default:
                        ag5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: yf5
            public final /* synthetic */ ag5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                ag5 ag5Var = this.b;
                switch (b22) {
                    case 0:
                        ag5Var.b.O(0, null);
                        d99 d99Var = ag5Var.a;
                        d99Var.O(0, null);
                        g99 g99Var = ag5Var.c;
                        if (g99Var != null) {
                            g99Var.setAnimation(d99Var);
                            break;
                        }
                        break;
                    case 1:
                        d99 d99Var2 = ag5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = yt7.E1;
                        if (nextInt >= 32) {
                            int i3 = yt7.O3;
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
                        d99Var2.L(i2);
                        d99Var2.O(i2 - 1, ag5Var.i);
                        d99Var2.I(i);
                        g99 g99Var2 = ag5Var.c;
                        if (g99Var2 != null) {
                            g99Var2.setAnimation(d99Var2);
                            ag5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ag5Var.e = false;
                        zf5 zf5Var = ag5Var.g;
                        if (zf5Var != null) {
                            zf5Var.a();
                        }
                        ag5Var.d = false;
                        break;
                    default:
                        ag5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: yf5
            public final /* synthetic */ ag5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                ag5 ag5Var = this.b;
                switch (b22) {
                    case 0:
                        ag5Var.b.O(0, null);
                        d99 d99Var = ag5Var.a;
                        d99Var.O(0, null);
                        g99 g99Var = ag5Var.c;
                        if (g99Var != null) {
                            g99Var.setAnimation(d99Var);
                            break;
                        }
                        break;
                    case 1:
                        d99 d99Var2 = ag5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = yt7.E1;
                        if (nextInt >= 32) {
                            int i3 = yt7.O3;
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
                        d99Var2.L(i2);
                        d99Var2.O(i2 - 1, ag5Var.i);
                        d99Var2.I(i);
                        g99 g99Var2 = ag5Var.c;
                        if (g99Var2 != null) {
                            g99Var2.setAnimation(d99Var2);
                            ag5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ag5Var.e = false;
                        zf5 zf5Var = ag5Var.g;
                        if (zf5Var != null) {
                            zf5Var.a();
                        }
                        ag5Var.d = false;
                        break;
                    default:
                        ag5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            yf5 yf5Var = this.l;
            if (z) {
                ul.r(yf5Var);
            }
            if (!this.e) {
                this.e = true;
                zf5 zf5Var = this.g;
                if (zf5Var != null) {
                    zf5Var.a();
                }
            }
            ul.f3(yf5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        ul.r(this.l);
        ul.r(this.j);
        ul.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        d99 d99Var;
        int i;
        boolean L;
        if (this.c == null || (groupCallParticipant = this.h) == null || (d99Var = this.a) == null) {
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
                ul.f3(this.m, 5000 - j2);
            }
            L = d99Var.L(136);
        } else {
            this.c.setAnimation(d99Var);
            d99Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = d99Var.L(36);
            } else {
                i = 99;
            }
            L = d99Var.L(i);
        }
        if (!z) {
            d99Var.J(d99Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                d99Var.I(99);
                d99Var.L(136);
            } else if (z4 && this.f && !z5) {
                d99Var.I(0);
                d99Var.L(36);
            } else if (z4) {
                d99Var.I(69);
                d99Var.L(99);
            } else {
                d99Var.I(36);
                d99Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(d99Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            zf5 zf5Var = this.g;
            if (zf5Var != null) {
                zf5Var.a();
            }
        }
    }
}
