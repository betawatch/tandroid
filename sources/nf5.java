// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nf5 {
    public final l79 a = new l79(R.raw.voice_mini, pl.M(24.0f), pl.M(24.0f), true, null);
    public final l79 b = new l79(R.raw.hand_2, pl.M(15.0f), pl.M(15.0f), true, null);
    public o79 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public mf5 g;
    public TLRPC.GroupCallParticipant h;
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
                        l79 l79Var = nf5Var.a;
                        l79Var.O(0, null);
                        o79 o79Var = nf5Var.c;
                        if (o79Var != null) {
                            o79Var.setAnimation(l79Var);
                            break;
                        }
                        break;
                    case 1:
                        l79 l79Var2 = nf5Var.b;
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
                        l79Var2.L(i2);
                        l79Var2.O(i2 - 1, nf5Var.i);
                        l79Var2.I(i);
                        o79 o79Var2 = nf5Var.c;
                        if (o79Var2 != null) {
                            o79Var2.setAnimation(l79Var2);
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
                        l79 l79Var = nf5Var.a;
                        l79Var.O(0, null);
                        o79 o79Var = nf5Var.c;
                        if (o79Var != null) {
                            o79Var.setAnimation(l79Var);
                            break;
                        }
                        break;
                    case 1:
                        l79 l79Var2 = nf5Var.b;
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
                        l79Var2.L(i2);
                        l79Var2.O(i2 - 1, nf5Var.i);
                        l79Var2.I(i);
                        o79 o79Var2 = nf5Var.c;
                        if (o79Var2 != null) {
                            o79Var2.setAnimation(l79Var2);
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
                        l79 l79Var = nf5Var.a;
                        l79Var.O(0, null);
                        o79 o79Var = nf5Var.c;
                        if (o79Var != null) {
                            o79Var.setAnimation(l79Var);
                            break;
                        }
                        break;
                    case 1:
                        l79 l79Var2 = nf5Var.b;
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
                        l79Var2.L(i2);
                        l79Var2.O(i2 - 1, nf5Var.i);
                        l79Var2.I(i);
                        o79 o79Var2 = nf5Var.c;
                        if (o79Var2 != null) {
                            o79Var2.setAnimation(l79Var2);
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
                        l79 l79Var = nf5Var.a;
                        l79Var.O(0, null);
                        o79 o79Var = nf5Var.c;
                        if (o79Var != null) {
                            o79Var.setAnimation(l79Var);
                            break;
                        }
                        break;
                    case 1:
                        l79 l79Var2 = nf5Var.b;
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
                        l79Var2.L(i2);
                        l79Var2.O(i2 - 1, nf5Var.i);
                        l79Var2.I(i);
                        o79 o79Var2 = nf5Var.c;
                        if (o79Var2 != null) {
                            o79Var2.setAnimation(l79Var2);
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
                pl.r(lf5Var);
            }
            if (!this.e) {
                this.e = true;
                mf5 mf5Var = this.g;
                if (mf5Var != null) {
                    mf5Var.a();
                }
            }
            pl.f3(lf5Var, 500L);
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
        l79 l79Var;
        int i;
        boolean L;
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
                pl.f3(this.m, 5000 - j2);
            }
            L = l79Var.L(es7.R1);
        } else {
            this.c.setAnimation(l79Var);
            l79Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = l79Var.L(36);
            } else {
                i = 99;
            }
            L = l79Var.L(i);
        }
        if (!z) {
            l79Var.J(l79Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                l79Var.I(99);
                l79Var.L(es7.R1);
            } else if (z4 && this.f && !z5) {
                l79Var.I(0);
                l79Var.L(36);
            } else if (z4) {
                l79Var.I(69);
                l79Var.L(99);
            } else {
                l79Var.I(36);
                l79Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(l79Var);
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
