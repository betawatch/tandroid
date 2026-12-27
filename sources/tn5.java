// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tn5 {
    public final qi9 a = new qi9(R.raw.voice_mini, an.M(24.0f), an.M(24.0f), true, null);
    public final qi9 b = new qi9(R.raw.hand_2, an.M(15.0f), an.M(15.0f), true, null);
    public ti9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public sn5 g;
    public TLRPC.GroupCallParticipant h;
    public final rn5 i;
    public final rn5 j;
    public boolean k;
    public final rn5 l;
    public final rn5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [rn5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [rn5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [rn5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [rn5] */
    public tn5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: rn5
            public final /* synthetic */ tn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                tn5 tn5Var = this.b;
                switch (b2) {
                    case 0:
                        tn5Var.b.O(0, null);
                        qi9 qi9Var = tn5Var.a;
                        qi9Var.O(0, null);
                        ti9 ti9Var = tn5Var.c;
                        if (ti9Var != null) {
                            ti9Var.setAnimation(qi9Var);
                            break;
                        }
                        break;
                    case 1:
                        qi9 qi9Var2 = tn5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = q28.E1;
                        if (nextInt >= 32) {
                            int i3 = q28.P3;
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
                        qi9Var2.L(i2);
                        qi9Var2.O(i2 - 1, tn5Var.i);
                        qi9Var2.I(i);
                        ti9 ti9Var2 = tn5Var.c;
                        if (ti9Var2 != null) {
                            ti9Var2.setAnimation(qi9Var2);
                            tn5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        tn5Var.e = false;
                        sn5 sn5Var = tn5Var.g;
                        if (sn5Var != null) {
                            sn5Var.a();
                        }
                        tn5Var.d = false;
                        break;
                    default:
                        tn5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: rn5
            public final /* synthetic */ tn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                tn5 tn5Var = this.b;
                switch (b22) {
                    case 0:
                        tn5Var.b.O(0, null);
                        qi9 qi9Var = tn5Var.a;
                        qi9Var.O(0, null);
                        ti9 ti9Var = tn5Var.c;
                        if (ti9Var != null) {
                            ti9Var.setAnimation(qi9Var);
                            break;
                        }
                        break;
                    case 1:
                        qi9 qi9Var2 = tn5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = q28.E1;
                        if (nextInt >= 32) {
                            int i3 = q28.P3;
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
                        qi9Var2.L(i2);
                        qi9Var2.O(i2 - 1, tn5Var.i);
                        qi9Var2.I(i);
                        ti9 ti9Var2 = tn5Var.c;
                        if (ti9Var2 != null) {
                            ti9Var2.setAnimation(qi9Var2);
                            tn5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        tn5Var.e = false;
                        sn5 sn5Var = tn5Var.g;
                        if (sn5Var != null) {
                            sn5Var.a();
                        }
                        tn5Var.d = false;
                        break;
                    default:
                        tn5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: rn5
            public final /* synthetic */ tn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                tn5 tn5Var = this.b;
                switch (b22) {
                    case 0:
                        tn5Var.b.O(0, null);
                        qi9 qi9Var = tn5Var.a;
                        qi9Var.O(0, null);
                        ti9 ti9Var = tn5Var.c;
                        if (ti9Var != null) {
                            ti9Var.setAnimation(qi9Var);
                            break;
                        }
                        break;
                    case 1:
                        qi9 qi9Var2 = tn5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = q28.E1;
                        if (nextInt >= 32) {
                            int i3 = q28.P3;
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
                        qi9Var2.L(i2);
                        qi9Var2.O(i2 - 1, tn5Var.i);
                        qi9Var2.I(i);
                        ti9 ti9Var2 = tn5Var.c;
                        if (ti9Var2 != null) {
                            ti9Var2.setAnimation(qi9Var2);
                            tn5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        tn5Var.e = false;
                        sn5 sn5Var = tn5Var.g;
                        if (sn5Var != null) {
                            sn5Var.a();
                        }
                        tn5Var.d = false;
                        break;
                    default:
                        tn5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: rn5
            public final /* synthetic */ tn5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                tn5 tn5Var = this.b;
                switch (b22) {
                    case 0:
                        tn5Var.b.O(0, null);
                        qi9 qi9Var = tn5Var.a;
                        qi9Var.O(0, null);
                        ti9 ti9Var = tn5Var.c;
                        if (ti9Var != null) {
                            ti9Var.setAnimation(qi9Var);
                            break;
                        }
                        break;
                    case 1:
                        qi9 qi9Var2 = tn5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = q28.E1;
                        if (nextInt >= 32) {
                            int i3 = q28.P3;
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
                        qi9Var2.L(i2);
                        qi9Var2.O(i2 - 1, tn5Var.i);
                        qi9Var2.I(i);
                        ti9 ti9Var2 = tn5Var.c;
                        if (ti9Var2 != null) {
                            ti9Var2.setAnimation(qi9Var2);
                            tn5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        tn5Var.e = false;
                        sn5 sn5Var = tn5Var.g;
                        if (sn5Var != null) {
                            sn5Var.a();
                        }
                        tn5Var.d = false;
                        break;
                    default:
                        tn5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            rn5 rn5Var = this.l;
            if (z) {
                an.r(rn5Var);
            }
            if (!this.e) {
                this.e = true;
                sn5 sn5Var = this.g;
                if (sn5Var != null) {
                    sn5Var.a();
                }
            }
            an.i3(rn5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        an.r(this.l);
        an.r(this.j);
        an.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        qi9 qi9Var;
        int i;
        boolean L;
        if (this.c == null || (groupCallParticipant = this.h) == null || (qi9Var = this.a) == null) {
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
                an.i3(this.m, 5000 - j2);
            }
            L = qi9Var.L(136);
        } else {
            this.c.setAnimation(qi9Var);
            qi9Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = qi9Var.L(36);
            } else {
                i = 99;
            }
            L = qi9Var.L(i);
        }
        if (!z) {
            qi9Var.J(qi9Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                qi9Var.I(99);
                qi9Var.L(136);
            } else if (z4 && this.f && !z5) {
                qi9Var.I(0);
                qi9Var.L(36);
            } else if (z4) {
                qi9Var.I(69);
                qi9Var.L(99);
            } else {
                qi9Var.I(36);
                qi9Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(qi9Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            sn5 sn5Var = this.g;
            if (sn5Var != null) {
                sn5Var.a();
            }
        }
    }
}
