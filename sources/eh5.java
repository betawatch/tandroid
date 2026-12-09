// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eh5 {
    public final ia9 a = new ia9(R.raw.voice_mini, bm.M(24.0f), bm.M(24.0f), true, null);
    public final ia9 b = new ia9(R.raw.hand_2, bm.M(15.0f), bm.M(15.0f), true, null);
    public la9 c;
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
                        ia9 ia9Var = eh5Var.a;
                        ia9Var.O(0, null);
                        la9 la9Var = eh5Var.c;
                        if (la9Var != null) {
                            la9Var.setAnimation(ia9Var);
                            break;
                        }
                        break;
                    case 1:
                        ia9 ia9Var2 = eh5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = dv7.E1;
                        if (nextInt >= 32) {
                            int i3 = dv7.O3;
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
                        ia9Var2.L(i2);
                        ia9Var2.O(i2 - 1, eh5Var.i);
                        ia9Var2.I(i);
                        la9 la9Var2 = eh5Var.c;
                        if (la9Var2 != null) {
                            la9Var2.setAnimation(ia9Var2);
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
                        ia9 ia9Var = eh5Var.a;
                        ia9Var.O(0, null);
                        la9 la9Var = eh5Var.c;
                        if (la9Var != null) {
                            la9Var.setAnimation(ia9Var);
                            break;
                        }
                        break;
                    case 1:
                        ia9 ia9Var2 = eh5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = dv7.E1;
                        if (nextInt >= 32) {
                            int i3 = dv7.O3;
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
                        ia9Var2.L(i2);
                        ia9Var2.O(i2 - 1, eh5Var.i);
                        ia9Var2.I(i);
                        la9 la9Var2 = eh5Var.c;
                        if (la9Var2 != null) {
                            la9Var2.setAnimation(ia9Var2);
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
                        ia9 ia9Var = eh5Var.a;
                        ia9Var.O(0, null);
                        la9 la9Var = eh5Var.c;
                        if (la9Var != null) {
                            la9Var.setAnimation(ia9Var);
                            break;
                        }
                        break;
                    case 1:
                        ia9 ia9Var2 = eh5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = dv7.E1;
                        if (nextInt >= 32) {
                            int i3 = dv7.O3;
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
                        ia9Var2.L(i2);
                        ia9Var2.O(i2 - 1, eh5Var.i);
                        ia9Var2.I(i);
                        la9 la9Var2 = eh5Var.c;
                        if (la9Var2 != null) {
                            la9Var2.setAnimation(ia9Var2);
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
                        ia9 ia9Var = eh5Var.a;
                        ia9Var.O(0, null);
                        la9 la9Var = eh5Var.c;
                        if (la9Var != null) {
                            la9Var.setAnimation(ia9Var);
                            break;
                        }
                        break;
                    case 1:
                        ia9 ia9Var2 = eh5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = dv7.E1;
                        if (nextInt >= 32) {
                            int i3 = dv7.O3;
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
                        ia9Var2.L(i2);
                        ia9Var2.O(i2 - 1, eh5Var.i);
                        ia9Var2.I(i);
                        la9 la9Var2 = eh5Var.c;
                        if (la9Var2 != null) {
                            la9Var2.setAnimation(ia9Var2);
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
                bm.r(ch5Var);
            }
            if (!this.e) {
                this.e = true;
                dh5 dh5Var = this.g;
                if (dh5Var != null) {
                    dh5Var.a();
                }
            }
            bm.g3(ch5Var, 500L);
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
        ia9 ia9Var;
        int i;
        boolean L;
        if (this.c == null || (groupCallParticipant = this.h) == null || (ia9Var = this.a) == null) {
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
            L = ia9Var.L(136);
        } else {
            this.c.setAnimation(ia9Var);
            ia9Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = ia9Var.L(36);
            } else {
                i = 99;
            }
            L = ia9Var.L(i);
        }
        if (!z) {
            ia9Var.J(ia9Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                ia9Var.I(99);
                ia9Var.L(136);
            } else if (z4 && this.f && !z5) {
                ia9Var.I(0);
                ia9Var.L(36);
            } else if (z4) {
                ia9Var.I(69);
                ia9Var.L(99);
            } else {
                ia9Var.I(36);
                ia9Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(ia9Var);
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
