// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rd5 {
    public final n39 a = new n39(R.raw.voice_mini, pm.M(24.0f), pm.M(24.0f), true, null);
    public final n39 b = new n39(R.raw.hand_2, pm.M(15.0f), pm.M(15.0f), true, null);
    public p39 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public qd5 g;
    public pwb h;
    public final pd5 i;
    public final pd5 j;
    public boolean k;
    public final pd5 l;
    public final pd5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [pd5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [pd5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [pd5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [pd5] */
    public rd5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: pd5
            public final /* synthetic */ rd5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                rd5 rd5Var = this.b;
                switch (b2) {
                    case 0:
                        rd5Var.b.O(0, null);
                        n39 n39Var = rd5Var.a;
                        n39Var.O(0, null);
                        p39 p39Var = rd5Var.c;
                        if (p39Var != null) {
                            p39Var.setAnimation(n39Var);
                            break;
                        }
                        break;
                    case 1:
                        n39 n39Var2 = rd5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = jq7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        n39Var2.L(i2);
                        n39Var2.O(i2 - 1, rd5Var.i);
                        n39Var2.I(i);
                        p39 p39Var2 = rd5Var.c;
                        if (p39Var2 != null) {
                            p39Var2.setAnimation(n39Var2);
                            rd5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        rd5Var.e = false;
                        qd5 qd5Var = rd5Var.g;
                        if (qd5Var != null) {
                            qd5Var.a();
                        }
                        rd5Var.d = false;
                        break;
                    default:
                        rd5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: pd5
            public final /* synthetic */ rd5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                rd5 rd5Var = this.b;
                switch (b22) {
                    case 0:
                        rd5Var.b.O(0, null);
                        n39 n39Var = rd5Var.a;
                        n39Var.O(0, null);
                        p39 p39Var = rd5Var.c;
                        if (p39Var != null) {
                            p39Var.setAnimation(n39Var);
                            break;
                        }
                        break;
                    case 1:
                        n39 n39Var2 = rd5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = jq7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        n39Var2.L(i2);
                        n39Var2.O(i2 - 1, rd5Var.i);
                        n39Var2.I(i);
                        p39 p39Var2 = rd5Var.c;
                        if (p39Var2 != null) {
                            p39Var2.setAnimation(n39Var2);
                            rd5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        rd5Var.e = false;
                        qd5 qd5Var = rd5Var.g;
                        if (qd5Var != null) {
                            qd5Var.a();
                        }
                        rd5Var.d = false;
                        break;
                    default:
                        rd5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: pd5
            public final /* synthetic */ rd5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                rd5 rd5Var = this.b;
                switch (b22) {
                    case 0:
                        rd5Var.b.O(0, null);
                        n39 n39Var = rd5Var.a;
                        n39Var.O(0, null);
                        p39 p39Var = rd5Var.c;
                        if (p39Var != null) {
                            p39Var.setAnimation(n39Var);
                            break;
                        }
                        break;
                    case 1:
                        n39 n39Var2 = rd5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = jq7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        n39Var2.L(i2);
                        n39Var2.O(i2 - 1, rd5Var.i);
                        n39Var2.I(i);
                        p39 p39Var2 = rd5Var.c;
                        if (p39Var2 != null) {
                            p39Var2.setAnimation(n39Var2);
                            rd5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        rd5Var.e = false;
                        qd5 qd5Var = rd5Var.g;
                        if (qd5Var != null) {
                            qd5Var.a();
                        }
                        rd5Var.d = false;
                        break;
                    default:
                        rd5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: pd5
            public final /* synthetic */ rd5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                rd5 rd5Var = this.b;
                switch (b22) {
                    case 0:
                        rd5Var.b.O(0, null);
                        n39 n39Var = rd5Var.a;
                        n39Var.O(0, null);
                        p39 p39Var = rd5Var.c;
                        if (p39Var != null) {
                            p39Var.setAnimation(n39Var);
                            break;
                        }
                        break;
                    case 1:
                        n39 n39Var2 = rd5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = jq7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        n39Var2.L(i2);
                        n39Var2.O(i2 - 1, rd5Var.i);
                        n39Var2.I(i);
                        p39 p39Var2 = rd5Var.c;
                        if (p39Var2 != null) {
                            p39Var2.setAnimation(n39Var2);
                            rd5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        rd5Var.e = false;
                        qd5 qd5Var = rd5Var.g;
                        if (qd5Var != null) {
                            qd5Var.a();
                        }
                        rd5Var.d = false;
                        break;
                    default:
                        rd5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            pd5 pd5Var = this.l;
            if (z) {
                pm.r(pd5Var);
            }
            if (!this.e) {
                this.e = true;
                qd5 qd5Var = this.g;
                if (qd5Var != null) {
                    qd5Var.a();
                }
            }
            pm.i3(pd5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        pm.r(this.l);
        pm.r(this.j);
        pm.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        pwb pwbVar;
        n39 n39Var;
        int i;
        boolean L;
        if (this.c == null || (pwbVar = this.h) == null || (n39Var = this.a) == null) {
            return;
        }
        boolean z2 = pwbVar.muted_by_you && !pwbVar.self;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        pwb pwbVar2 = this.h;
        boolean z3 = elapsedRealtime - pwbVar2.lastVoiceUpdateTime < 500 ? pwbVar2.hasVoiceDelayed : pwbVar2.hasVoice;
        boolean z4 = !pwbVar2.self ? (!pwbVar2.muted || (this.e && z3)) && !z2 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e && z3);
        pwb pwbVar3 = this.h;
        boolean z5 = (((!pwbVar3.muted || this.e) && !z2) || pwbVar3.can_self_unmute || pwbVar3.raise_hand_rating == 0) ? false : true;
        if (z5) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j = this.h.lastRaiseHandDate;
            long j2 = elapsedRealtime2 - j;
            if (j != 0 && j2 <= 5000) {
                pm.i3(this.m, 5000 - j2);
            }
            L = n39Var.L(136);
        } else {
            this.c.setAnimation(n39Var);
            n39Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = n39Var.L(36);
            } else {
                i = 99;
            }
            L = n39Var.L(i);
        }
        if (!z) {
            n39Var.J(n39Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                n39Var.I(99);
                n39Var.L(136);
            } else if (z4 && this.f && !z5) {
                n39Var.I(0);
                n39Var.L(36);
            } else if (z4) {
                n39Var.I(69);
                n39Var.L(99);
            } else {
                n39Var.I(36);
                n39Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(n39Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            qd5 qd5Var = this.g;
            if (qd5Var != null) {
                qd5Var.a();
            }
        }
    }
}
