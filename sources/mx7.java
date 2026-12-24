// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mx7 extends na7 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mx7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // na7
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null) {
                    MediaController.x().f0(fi7Var, (j / 1000) / ((float) fi7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                w8g.v.b("onSeekTo %d", Long.valueOf(j));
                lr9 lr9Var = ((w8g) obj).n;
                if (lr9Var != null) {
                    lr9Var.q(new ca7(j));
                    break;
                }
                break;
        }
    }

    @Override // na7
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                yxa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null) {
                    musicPlayerService.a(fi7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // na7
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!yxa.J0) {
                        MediaController.x().j0(2);
                    }
                } else if (yxa.J0) {
                    MediaController.x().j0(0);
                }
                bb7 bb7Var = MusicPlayerService.w;
                if (bb7Var != null) {
                    bb7Var.A0(yxa.J0 ? 1 : 0);
                }
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null) {
                    musicPlayerService.a(fi7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // na7
    public final void S() {
        switch (this.g) {
            case 0:
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null && fi7Var.U3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            default:
                w8g.v.b("onSkipToNext", new Object[0]);
                lr9 lr9Var = ((w8g) this.h).n;
                if (lr9Var != null) {
                    zkf.e("Must be called from the main thread.");
                    if (!lr9Var.w()) {
                        lr9.t();
                        break;
                    } else {
                        lr9.x(new vyd(lr9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // na7
    public final void V() {
        switch (this.g) {
            case 0:
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null && fi7Var.U3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            default:
                w8g.v.b("onSkipToPrevious", new Object[0]);
                lr9 lr9Var = ((w8g) this.h).n;
                if (lr9Var != null) {
                    zkf.e("Must be called from the main thread.");
                    if (!lr9Var.w()) {
                        lr9.t();
                        break;
                    } else {
                        lr9.x(new vyd(lr9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // na7
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    yxa.F((yxa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    a50 a50Var = a50.R2;
                    if (a50Var != null) {
                        a50Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (yxa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    bb7 bb7Var = MusicPlayerService.w;
                    if (bb7Var != null) {
                        bb7Var.A0(yxa.J0 ? 1 : 0);
                    }
                    a50 a50Var2 = a50.R2;
                    if (a50Var2 != null) {
                        a50Var2.T0();
                    }
                }
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(fi7Var, false);
                    break;
                }
                break;
            default:
                w8g w8gVar = (w8g) obj;
                w8g.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -w8gVar.e.c;
                            lr9 lr9Var = w8gVar.n;
                            if (lr9Var != null) {
                                long min = Math.min(lr9Var.g(), Math.max(0L, lr9Var.a() + j));
                                lr9 lr9Var2 = w8gVar.n;
                                if (lr9Var2 != null) {
                                    lr9Var2.q(new ca7(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            xsa xsaVar = w8gVar.d;
                            if (xsaVar != null) {
                                xsaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            xsa xsaVar2 = w8gVar.d;
                            if (xsaVar2 != null) {
                                xsaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = w8gVar.e.c;
                            lr9 lr9Var3 = w8gVar.n;
                            if (lr9Var3 != null) {
                                long min2 = Math.min(lr9Var3.g(), Math.max(0L, lr9Var3.a() + j2));
                                lr9 lr9Var4 = w8gVar.n;
                                if (lr9Var4 != null) {
                                    lr9Var4.q(new ca7(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(w8gVar.g);
                w8gVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // na7
    public final boolean i(Intent intent) {
        lr9 lr9Var;
        switch (this.g) {
            case 1:
                w8g.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (lr9Var = ((w8g) this.h).n) == null) {
                    return true;
                }
                lr9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // na7
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            default:
                w8g.v.b("onPause", new Object[0]);
                lr9 lr9Var = ((w8g) this.h).n;
                if (lr9Var != null) {
                    lr9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // na7
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                break;
            default:
                w8g.v.b("onPlay", new Object[0]);
                lr9 lr9Var = ((w8g) this.h).n;
                if (lr9Var != null) {
                    lr9Var.r();
                    break;
                }
                break;
        }
    }
}
