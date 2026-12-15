// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ei5 {
    public final gb9 a = new gb9(R.raw.voice_mini, bm.M(24.0f), bm.M(24.0f), true, null);
    public final gb9 b = new gb9(R.raw.hand_2, bm.M(15.0f), bm.M(15.0f), true, null);
    public jb9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public di5 g;
    public TLRPC.GroupCallParticipant h;
    public final ci5 i;
    public final ci5 j;
    public boolean k;
    public final ci5 l;
    public final ci5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [ci5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [ci5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ci5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ci5] */
    public ei5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: ci5
            public final /* synthetic */ ei5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                ei5 ei5Var = this.b;
                switch (b2) {
                    case 0:
                        ei5Var.b.O(0, null);
                        gb9 gb9Var = ei5Var.a;
                        gb9Var.O(0, null);
                        jb9 jb9Var = ei5Var.c;
                        if (jb9Var != null) {
                            jb9Var.setAnimation(gb9Var);
                            break;
                        }
                        break;
                    case 1:
                        gb9 gb9Var2 = ei5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = uv7.E1;
                        if (nextInt >= 32) {
                            int i3 = uv7.O3;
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
                        gb9Var2.L(i2);
                        gb9Var2.O(i2 - 1, ei5Var.i);
                        gb9Var2.I(i);
                        jb9 jb9Var2 = ei5Var.c;
                        if (jb9Var2 != null) {
                            jb9Var2.setAnimation(gb9Var2);
                            ei5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ei5Var.e = false;
                        di5 di5Var = ei5Var.g;
                        if (di5Var != null) {
                            di5Var.a();
                        }
                        ei5Var.d = false;
                        break;
                    default:
                        ei5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: ci5
            public final /* synthetic */ ei5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                ei5 ei5Var = this.b;
                switch (b22) {
                    case 0:
                        ei5Var.b.O(0, null);
                        gb9 gb9Var = ei5Var.a;
                        gb9Var.O(0, null);
                        jb9 jb9Var = ei5Var.c;
                        if (jb9Var != null) {
                            jb9Var.setAnimation(gb9Var);
                            break;
                        }
                        break;
                    case 1:
                        gb9 gb9Var2 = ei5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = uv7.E1;
                        if (nextInt >= 32) {
                            int i3 = uv7.O3;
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
                        gb9Var2.L(i2);
                        gb9Var2.O(i2 - 1, ei5Var.i);
                        gb9Var2.I(i);
                        jb9 jb9Var2 = ei5Var.c;
                        if (jb9Var2 != null) {
                            jb9Var2.setAnimation(gb9Var2);
                            ei5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ei5Var.e = false;
                        di5 di5Var = ei5Var.g;
                        if (di5Var != null) {
                            di5Var.a();
                        }
                        ei5Var.d = false;
                        break;
                    default:
                        ei5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: ci5
            public final /* synthetic */ ei5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                ei5 ei5Var = this.b;
                switch (b22) {
                    case 0:
                        ei5Var.b.O(0, null);
                        gb9 gb9Var = ei5Var.a;
                        gb9Var.O(0, null);
                        jb9 jb9Var = ei5Var.c;
                        if (jb9Var != null) {
                            jb9Var.setAnimation(gb9Var);
                            break;
                        }
                        break;
                    case 1:
                        gb9 gb9Var2 = ei5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = uv7.E1;
                        if (nextInt >= 32) {
                            int i3 = uv7.O3;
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
                        gb9Var2.L(i2);
                        gb9Var2.O(i2 - 1, ei5Var.i);
                        gb9Var2.I(i);
                        jb9 jb9Var2 = ei5Var.c;
                        if (jb9Var2 != null) {
                            jb9Var2.setAnimation(gb9Var2);
                            ei5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ei5Var.e = false;
                        di5 di5Var = ei5Var.g;
                        if (di5Var != null) {
                            di5Var.a();
                        }
                        ei5Var.d = false;
                        break;
                    default:
                        ei5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: ci5
            public final /* synthetic */ ei5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                ei5 ei5Var = this.b;
                switch (b22) {
                    case 0:
                        ei5Var.b.O(0, null);
                        gb9 gb9Var = ei5Var.a;
                        gb9Var.O(0, null);
                        jb9 jb9Var = ei5Var.c;
                        if (jb9Var != null) {
                            jb9Var.setAnimation(gb9Var);
                            break;
                        }
                        break;
                    case 1:
                        gb9 gb9Var2 = ei5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = uv7.E1;
                        if (nextInt >= 32) {
                            int i3 = uv7.O3;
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
                        gb9Var2.L(i2);
                        gb9Var2.O(i2 - 1, ei5Var.i);
                        gb9Var2.I(i);
                        jb9 jb9Var2 = ei5Var.c;
                        if (jb9Var2 != null) {
                            jb9Var2.setAnimation(gb9Var2);
                            ei5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        ei5Var.e = false;
                        di5 di5Var = ei5Var.g;
                        if (di5Var != null) {
                            di5Var.a();
                        }
                        ei5Var.d = false;
                        break;
                    default:
                        ei5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            ci5 ci5Var = this.l;
            if (z) {
                bm.r(ci5Var);
            }
            if (!this.e) {
                this.e = true;
                di5 di5Var = this.g;
                if (di5Var != null) {
                    di5Var.a();
                }
            }
            bm.g3(ci5Var, 500L);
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
        gb9 gb9Var;
        int i;
        boolean L;
        if (this.c == null || (groupCallParticipant = this.h) == null || (gb9Var = this.a) == null) {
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
            L = gb9Var.L(136);
        } else {
            this.c.setAnimation(gb9Var);
            gb9Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = gb9Var.L(36);
            } else {
                i = 99;
            }
            L = gb9Var.L(i);
        }
        if (!z) {
            gb9Var.J(gb9Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                gb9Var.I(99);
                gb9Var.L(136);
            } else if (z4 && this.f && !z5) {
                gb9Var.I(0);
                gb9Var.L(36);
            } else if (z4) {
                gb9Var.I(69);
                gb9Var.L(99);
            } else {
                gb9Var.I(36);
                gb9Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(gb9Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            di5 di5Var = this.g;
            if (di5Var != null) {
                di5Var.a();
            }
        }
    }
}
