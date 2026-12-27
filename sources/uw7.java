// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uw7 extends r97 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uw7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // r97
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                hh7 hh7Var = MediaController.x().y0;
                if (hh7Var != null) {
                    MediaController.x().f0(hh7Var, (j / 1000) / ((float) hh7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                oqh.v.b("onSeekTo %d", Long.valueOf(j));
                gq9 gq9Var = ((oqh) obj).n;
                if (gq9Var != null) {
                    gq9Var.q(new g97(j));
                    break;
                }
                break;
        }
    }

    @Override // r97
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                pwa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                hh7 hh7Var = MediaController.x().y0;
                if (hh7Var != null) {
                    musicPlayerService.a(hh7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // r97
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!pwa.J0) {
                        MediaController.x().j0(2);
                    }
                } else if (pwa.J0) {
                    MediaController.x().j0(0);
                }
                fa7 fa7Var = MusicPlayerService.w;
                if (fa7Var != null) {
                    fa7Var.A0(pwa.J0 ? 1 : 0);
                }
                hh7 hh7Var = MediaController.x().y0;
                if (hh7Var != null) {
                    musicPlayerService.a(hh7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // r97
    public final void S() {
        switch (this.g) {
            case 0:
                hh7 hh7Var = MediaController.x().y0;
                if (hh7Var != null && hh7Var.U3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            default:
                oqh.v.b("onSkipToNext", new Object[0]);
                gq9 gq9Var = ((oqh) this.h).n;
                if (gq9Var != null) {
                    t2h.e("Must be called from the main thread.");
                    if (!gq9Var.w()) {
                        gq9.t();
                        break;
                    } else {
                        gq9.x(new ngf(gq9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // r97
    public final void V() {
        switch (this.g) {
            case 0:
                hh7 hh7Var = MediaController.x().y0;
                if (hh7Var != null && hh7Var.U3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            default:
                oqh.v.b("onSkipToPrevious", new Object[0]);
                gq9 gq9Var = ((oqh) this.h).n;
                if (gq9Var != null) {
                    t2h.e("Must be called from the main thread.");
                    if (!gq9Var.w()) {
                        gq9.t();
                        break;
                    } else {
                        gq9.x(new ngf(gq9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // r97
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    pwa.F((pwa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    y40 y40Var = y40.R2;
                    if (y40Var != null) {
                        y40Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (pwa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    fa7 fa7Var = MusicPlayerService.w;
                    if (fa7Var != null) {
                        fa7Var.A0(pwa.J0 ? 1 : 0);
                    }
                    y40 y40Var2 = y40.R2;
                    if (y40Var2 != null) {
                        y40Var2.T0();
                    }
                }
                hh7 hh7Var = MediaController.x().y0;
                if (hh7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(hh7Var, false);
                    break;
                }
                break;
            default:
                oqh oqhVar = (oqh) obj;
                oqh.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -oqhVar.e.c;
                            gq9 gq9Var = oqhVar.n;
                            if (gq9Var != null) {
                                long min = Math.min(gq9Var.g(), Math.max(0L, gq9Var.a() + j));
                                gq9 gq9Var2 = oqhVar.n;
                                if (gq9Var2 != null) {
                                    gq9Var2.q(new g97(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            qra qraVar = oqhVar.d;
                            if (qraVar != null) {
                                qraVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            qra qraVar2 = oqhVar.d;
                            if (qraVar2 != null) {
                                qraVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = oqhVar.e.c;
                            gq9 gq9Var3 = oqhVar.n;
                            if (gq9Var3 != null) {
                                long min2 = Math.min(gq9Var3.g(), Math.max(0L, gq9Var3.a() + j2));
                                gq9 gq9Var4 = oqhVar.n;
                                if (gq9Var4 != null) {
                                    gq9Var4.q(new g97(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(oqhVar.g);
                oqhVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // r97
    public final boolean i(Intent intent) {
        gq9 gq9Var;
        switch (this.g) {
            case 1:
                oqh.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (gq9Var = ((oqh) this.h).n) == null) {
                    return true;
                }
                gq9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // r97
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            default:
                oqh.v.b("onPause", new Object[0]);
                gq9 gq9Var = ((oqh) this.h).n;
                if (gq9Var != null) {
                    gq9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // r97
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                break;
            default:
                oqh.v.b("onPlay", new Object[0]);
                gq9 gq9Var = ((oqh) this.h).n;
                if (gq9Var != null) {
                    gq9Var.r();
                    break;
                }
                break;
        }
    }
}
