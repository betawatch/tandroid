// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cq7 extends k37 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cq7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // k37
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null) {
                    MediaController.y().f0(db7Var, (j / 1000) / ((float) db7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                ewf.v.b("onSeekTo %d", Long.valueOf(j));
                xi9 xi9Var = ((ewf) obj).n;
                if (xi9Var != null) {
                    xi9Var.q(new y27(j));
                    break;
                }
                break;
        }
    }

    @Override // k37
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                joa.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null) {
                    musicPlayerService.a(db7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // k37
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!joa.J0) {
                        MediaController.y().j0(2);
                    }
                } else if (joa.J0) {
                    MediaController.y().j0(0);
                }
                y37 y37Var = MusicPlayerService.w;
                if (y37Var != null) {
                    y37Var.r0(joa.J0 ? 1 : 0);
                }
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null) {
                    musicPlayerService.a(db7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // k37
    public final void S() {
        switch (this.g) {
            case 0:
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null && db7Var.K3()) {
                    MediaController.y().S(false);
                    break;
                }
                break;
            default:
                ewf.v.b("onSkipToNext", new Object[0]);
                xi9 xi9Var = ((ewf) this.h).n;
                if (xi9Var != null) {
                    n7f.e("Must be called from the main thread.");
                    if (!xi9Var.w()) {
                        xi9.t();
                        break;
                    } else {
                        xi9.x(new uld(xi9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // k37
    public final void V() {
        switch (this.g) {
            case 0:
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null && db7Var.K3()) {
                    MediaController.y().T();
                    break;
                }
                break;
            default:
                ewf.v.b("onSkipToPrevious", new Object[0]);
                xi9 xi9Var = ((ewf) this.h).n;
                if (xi9Var != null) {
                    n7f.e("Must be called from the main thread.");
                    if (!xi9Var.w()) {
                        xi9.t();
                        break;
                    } else {
                        xi9.x(new uld(xi9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // k37
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    joa.D((joa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (joa.J0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    y37 y37Var = MusicPlayerService.w;
                    if (y37Var != null) {
                        y37Var.r0(joa.J0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.S0();
                    }
                }
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(db7Var, false);
                    break;
                }
                break;
            default:
                ewf ewfVar = (ewf) obj;
                ewf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -ewfVar.e.c;
                            xi9 xi9Var = ewfVar.n;
                            if (xi9Var != null) {
                                long min = Math.min(xi9Var.g(), Math.max(0L, xi9Var.a() + j));
                                xi9 xi9Var2 = ewfVar.n;
                                if (xi9Var2 != null) {
                                    xi9Var2.q(new y27(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            jja jjaVar = ewfVar.d;
                            if (jjaVar != null) {
                                jjaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            jja jjaVar2 = ewfVar.d;
                            if (jjaVar2 != null) {
                                jjaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = ewfVar.e.c;
                            xi9 xi9Var3 = ewfVar.n;
                            if (xi9Var3 != null) {
                                long min2 = Math.min(xi9Var3.g(), Math.max(0L, xi9Var3.a() + j2));
                                xi9 xi9Var4 = ewfVar.n;
                                if (xi9Var4 != null) {
                                    xi9Var4.q(new y27(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(ewfVar.g);
                ewfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // k37
    public final boolean i(Intent intent) {
        xi9 xi9Var;
        switch (this.g) {
            case 1:
                ewf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (xi9Var = ((ewf) this.h).n) == null) {
                    return true;
                }
                xi9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // k37
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.y().P(MediaController.y().v0, true);
                break;
            default:
                ewf.v.b("onPause", new Object[0]);
                xi9 xi9Var = ((ewf) this.h).n;
                if (xi9Var != null) {
                    xi9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // k37
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.y().Q(MediaController.y().v0);
                break;
            default:
                ewf.v.b("onPlay", new Object[0]);
                xi9 xi9Var = ((ewf) this.h).n;
                if (xi9Var != null) {
                    xi9Var.r();
                    break;
                }
                break;
        }
    }
}
