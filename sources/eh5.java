// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eh5 {
    public final z99 a = new z99(R.raw.voice_mini, am.M(24.0f), am.M(24.0f), true, null);
    public final z99 b = new z99(R.raw.hand_2, am.M(15.0f), am.M(15.0f), true, null);
    public ca9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public dh5 g;
    public TLRPC.GroupCallParticipant h;
    public final ch5 i;
    public final ch5 j;
    public boolean k;
    public final ch5 l;
    public final ch5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [ch5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [ch5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ch5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ch5] */
    public eh5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: ch5
            public final /* synthetic */ eh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                eh5 eh5Var = this.b;
                switch (b2) {
                    case 0:
                        eh5Var.b.O(0, null);
                        z99 z99Var = eh5Var.a;
                        z99Var.O(0, null);
                        ca9 ca9Var = eh5Var.c;
                        if (ca9Var != null) {
                            ca9Var.setAnimation(z99Var);
                            break;
                        }
                        break;
                    case 1:
                        z99 z99Var2 = eh5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ru7.E1;
                        if (nextInt >= 32) {
                            int i3 = ru7.O3;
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
                        z99Var2.L(i2);
                        z99Var2.O(i2 - 1, eh5Var.i);
                        z99Var2.I(i);
                        ca9 ca9Var2 = eh5Var.c;
                        if (ca9Var2 != null) {
                            ca9Var2.setAnimation(z99Var2);
                            eh5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        eh5Var.e = false;
                        dh5 dh5Var = eh5Var.g;
                        if (dh5Var != null) {
                            dh5Var.a();
                        }
                        eh5Var.d = false;
                        break;
                    default:
                        eh5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: ch5
            public final /* synthetic */ eh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                eh5 eh5Var = this.b;
                switch (b22) {
                    case 0:
                        eh5Var.b.O(0, null);
                        z99 z99Var = eh5Var.a;
                        z99Var.O(0, null);
                        ca9 ca9Var = eh5Var.c;
                        if (ca9Var != null) {
                            ca9Var.setAnimation(z99Var);
                            break;
                        }
                        break;
                    case 1:
                        z99 z99Var2 = eh5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ru7.E1;
                        if (nextInt >= 32) {
                            int i3 = ru7.O3;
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
                        z99Var2.L(i2);
                        z99Var2.O(i2 - 1, eh5Var.i);
                        z99Var2.I(i);
                        ca9 ca9Var2 = eh5Var.c;
                        if (ca9Var2 != null) {
                            ca9Var2.setAnimation(z99Var2);
                            eh5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        eh5Var.e = false;
                        dh5 dh5Var = eh5Var.g;
                        if (dh5Var != null) {
                            dh5Var.a();
                        }
                        eh5Var.d = false;
                        break;
                    default:
                        eh5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: ch5
            public final /* synthetic */ eh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                eh5 eh5Var = this.b;
                switch (b22) {
                    case 0:
                        eh5Var.b.O(0, null);
                        z99 z99Var = eh5Var.a;
                        z99Var.O(0, null);
                        ca9 ca9Var = eh5Var.c;
                        if (ca9Var != null) {
                            ca9Var.setAnimation(z99Var);
                            break;
                        }
                        break;
                    case 1:
                        z99 z99Var2 = eh5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ru7.E1;
                        if (nextInt >= 32) {
                            int i3 = ru7.O3;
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
                        z99Var2.L(i2);
                        z99Var2.O(i2 - 1, eh5Var.i);
                        z99Var2.I(i);
                        ca9 ca9Var2 = eh5Var.c;
                        if (ca9Var2 != null) {
                            ca9Var2.setAnimation(z99Var2);
                            eh5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        eh5Var.e = false;
                        dh5 dh5Var = eh5Var.g;
                        if (dh5Var != null) {
                            dh5Var.a();
                        }
                        eh5Var.d = false;
                        break;
                    default:
                        eh5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: ch5
            public final /* synthetic */ eh5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                eh5 eh5Var = this.b;
                switch (b22) {
                    case 0:
                        eh5Var.b.O(0, null);
                        z99 z99Var = eh5Var.a;
                        z99Var.O(0, null);
                        ca9 ca9Var = eh5Var.c;
                        if (ca9Var != null) {
                            ca9Var.setAnimation(z99Var);
                            break;
                        }
                        break;
                    case 1:
                        z99 z99Var2 = eh5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ru7.E1;
                        if (nextInt >= 32) {
                            int i3 = ru7.O3;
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
                        z99Var2.L(i2);
                        z99Var2.O(i2 - 1, eh5Var.i);
                        z99Var2.I(i);
                        ca9 ca9Var2 = eh5Var.c;
                        if (ca9Var2 != null) {
                            ca9Var2.setAnimation(z99Var2);
                            eh5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        eh5Var.e = false;
                        dh5 dh5Var = eh5Var.g;
                        if (dh5Var != null) {
                            dh5Var.a();
                        }
                        eh5Var.d = false;
                        break;
                    default:
                        eh5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            ch5 ch5Var = this.l;
            if (z) {
                am.r(ch5Var);
            }
            if (!this.e) {
                this.e = true;
                dh5 dh5Var = this.g;
                if (dh5Var != null) {
                    dh5Var.a();
                }
            }
            am.g3(ch5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        am.r(this.l);
        am.r(this.j);
        am.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        z99 z99Var;
        int i;
        boolean L;
        if (this.c == null || (groupCallParticipant = this.h) == null || (z99Var = this.a) == null) {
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
                am.g3(this.m, 5000 - j2);
            }
            L = z99Var.L(136);
        } else {
            this.c.setAnimation(z99Var);
            z99Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = z99Var.L(36);
            } else {
                i = 99;
            }
            L = z99Var.L(i);
        }
        if (!z) {
            z99Var.J(z99Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                z99Var.I(99);
                z99Var.L(136);
            } else if (z4 && this.f && !z5) {
                z99Var.I(0);
                z99Var.L(36);
            } else if (z4) {
                z99Var.I(69);
                z99Var.L(99);
            } else {
                z99Var.I(36);
                z99Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(z99Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            dh5 dh5Var = this.g;
            if (dh5Var != null) {
                dh5Var.a();
            }
        }
    }
}
