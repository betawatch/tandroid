// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ao7 extends l17 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ao7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // l17
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null) {
                    MediaController.z().k0(e97Var, (j / 1000) / ((float) e97Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                gtf.v.b("onSeekTo %d", Long.valueOf(j));
                kg9 kg9Var = ((gtf) obj).n;
                if (kg9Var != null) {
                    kg9Var.q(new a17(j));
                    break;
                }
                break;
        }
    }

    @Override // l17
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                tla.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null) {
                    musicPlayerService.a(e97Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // l17
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!tla.I0) {
                        MediaController.z().n0(2);
                    }
                } else if (tla.I0) {
                    MediaController.z().n0(0);
                }
                z17 z17Var = MusicPlayerService.w;
                if (z17Var != null) {
                    z17Var.x0(tla.I0 ? 1 : 0);
                }
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null) {
                    musicPlayerService.a(e97Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // l17
    public final void S() {
        switch (this.g) {
            case 0:
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null && e97Var.J3()) {
                    MediaController.z().X(false);
                    break;
                }
                break;
            default:
                gtf.v.b("onSkipToNext", new Object[0]);
                kg9 kg9Var = ((gtf) this.h).n;
                if (kg9Var != null) {
                    n4f.e("Must be called from the main thread.");
                    if (!kg9Var.w()) {
                        kg9.t();
                        break;
                    } else {
                        kg9.x(new wid(kg9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // l17
    public final void V() {
        switch (this.g) {
            case 0:
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null && e97Var.J3()) {
                    MediaController.z().Y();
                    break;
                }
                break;
            default:
                gtf.v.b("onSkipToPrevious", new Object[0]);
                kg9 kg9Var = ((gtf) this.h).n;
                if (kg9Var != null) {
                    n4f.e("Must be called from the main thread.");
                    if (!kg9Var.w()) {
                        kg9.t();
                        break;
                    } else {
                        kg9.x(new wid(kg9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // l17
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    tla.D((tla.N0 + 1) % 3);
                    MusicPlayerService.g();
                    g30 g30Var = g30.O2;
                    if (g30Var != null) {
                        g30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (tla.I0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    z17 z17Var = MusicPlayerService.w;
                    if (z17Var != null) {
                        z17Var.x0(tla.I0 ? 1 : 0);
                    }
                    g30 g30Var2 = g30.O2;
                    if (g30Var2 != null) {
                        g30Var2.S0();
                    }
                }
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(e97Var, false);
                    break;
                }
                break;
            default:
                gtf gtfVar = (gtf) obj;
                gtf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -gtfVar.e.c;
                            kg9 kg9Var = gtfVar.n;
                            if (kg9Var != null) {
                                long min = Math.min(kg9Var.g(), Math.max(0L, kg9Var.a() + j));
                                kg9 kg9Var2 = gtfVar.n;
                                if (kg9Var2 != null) {
                                    kg9Var2.q(new a17(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            vga vgaVar = gtfVar.d;
                            if (vgaVar != null) {
                                vgaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            vga vgaVar2 = gtfVar.d;
                            if (vgaVar2 != null) {
                                vgaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = gtfVar.e.c;
                            kg9 kg9Var3 = gtfVar.n;
                            if (kg9Var3 != null) {
                                long min2 = Math.min(kg9Var3.g(), Math.max(0L, kg9Var3.a() + j2));
                                kg9 kg9Var4 = gtfVar.n;
                                if (kg9Var4 != null) {
                                    kg9Var4.q(new a17(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(gtfVar.g);
                gtfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // l17
    public final boolean i(Intent intent) {
        kg9 kg9Var;
        switch (this.g) {
            case 1:
                gtf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (kg9Var = ((gtf) this.h).n) == null) {
                    return true;
                }
                kg9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // l17
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.z().U(MediaController.z().v0, true);
                break;
            default:
                gtf.v.b("onPause", new Object[0]);
                kg9 kg9Var = ((gtf) this.h).n;
                if (kg9Var != null) {
                    kg9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // l17
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().V(MediaController.z().v0);
                break;
            default:
                gtf.v.b("onPlay", new Object[0]);
                kg9 kg9Var = ((gtf) this.h).n;
                if (kg9Var != null) {
                    kg9Var.r();
                    break;
                }
                break;
        }
    }
}
