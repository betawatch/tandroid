// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ix7 extends fa7 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ix7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // fa7
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null) {
                    MediaController.x().f0(vh7Var, (j / 1000) / ((float) vh7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                dsh.v.b("onSeekTo %d", Long.valueOf(j));
                fr9 fr9Var = ((dsh) obj).n;
                if (fr9Var != null) {
                    fr9Var.q(new u97(j));
                    break;
                }
                break;
        }
    }

    @Override // fa7
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                pxa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null) {
                    musicPlayerService.a(vh7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // fa7
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!pxa.J0) {
                        MediaController.x().j0(2);
                    }
                } else if (pxa.J0) {
                    MediaController.x().j0(0);
                }
                ta7 ta7Var = MusicPlayerService.w;
                if (ta7Var != null) {
                    ta7Var.y0(pxa.J0 ? 1 : 0);
                }
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null) {
                    musicPlayerService.a(vh7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // fa7
    public final void S() {
        switch (this.g) {
            case 0:
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null && vh7Var.U3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            default:
                dsh.v.b("onSkipToNext", new Object[0]);
                fr9 fr9Var = ((dsh) this.h).n;
                if (fr9Var != null) {
                    g4h.e("Must be called from the main thread.");
                    if (!fr9Var.w()) {
                        fr9.t();
                        break;
                    } else {
                        fr9.x(new cif(fr9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // fa7
    public final void V() {
        switch (this.g) {
            case 0:
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null && vh7Var.U3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            default:
                dsh.v.b("onSkipToPrevious", new Object[0]);
                fr9 fr9Var = ((dsh) this.h).n;
                if (fr9Var != null) {
                    g4h.e("Must be called from the main thread.");
                    if (!fr9Var.w()) {
                        fr9.t();
                        break;
                    } else {
                        fr9.x(new cif(fr9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // fa7
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    pxa.F((pxa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    y40 y40Var = y40.R2;
                    if (y40Var != null) {
                        y40Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (pxa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    ta7 ta7Var = MusicPlayerService.w;
                    if (ta7Var != null) {
                        ta7Var.y0(pxa.J0 ? 1 : 0);
                    }
                    y40 y40Var2 = y40.R2;
                    if (y40Var2 != null) {
                        y40Var2.T0();
                    }
                }
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(vh7Var, false);
                    break;
                }
                break;
            default:
                dsh dshVar = (dsh) obj;
                dsh.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -dshVar.e.c;
                            fr9 fr9Var = dshVar.n;
                            if (fr9Var != null) {
                                long min = Math.min(fr9Var.g(), Math.max(0L, fr9Var.a() + j));
                                fr9 fr9Var2 = dshVar.n;
                                if (fr9Var2 != null) {
                                    fr9Var2.q(new u97(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            psa psaVar = dshVar.d;
                            if (psaVar != null) {
                                psaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            psa psaVar2 = dshVar.d;
                            if (psaVar2 != null) {
                                psaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = dshVar.e.c;
                            fr9 fr9Var3 = dshVar.n;
                            if (fr9Var3 != null) {
                                long min2 = Math.min(fr9Var3.g(), Math.max(0L, fr9Var3.a() + j2));
                                fr9 fr9Var4 = dshVar.n;
                                if (fr9Var4 != null) {
                                    fr9Var4.q(new u97(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(dshVar.g);
                dshVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // fa7
    public final boolean i(Intent intent) {
        fr9 fr9Var;
        switch (this.g) {
            case 1:
                dsh.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (fr9Var = ((dsh) this.h).n) == null) {
                    return true;
                }
                fr9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // fa7
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            default:
                dsh.v.b("onPause", new Object[0]);
                fr9 fr9Var = ((dsh) this.h).n;
                if (fr9Var != null) {
                    fr9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // fa7
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                break;
            default:
                dsh.v.b("onPlay", new Object[0]);
                fr9 fr9Var = ((dsh) this.h).n;
                if (fr9Var != null) {
                    fr9Var.r();
                    break;
                }
                break;
        }
    }
}
