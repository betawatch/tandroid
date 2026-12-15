// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class aq7 extends i37 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aq7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // i37
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null) {
                    MediaController.y().f0(bb7Var, (j / 1000) / ((float) bb7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                cwf.v.b("onSeekTo %d", Long.valueOf(j));
                vi9 vi9Var = ((cwf) obj).n;
                if (vi9Var != null) {
                    vi9Var.q(new w27(j));
                    break;
                }
                break;
        }
    }

    @Override // i37
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                hoa.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null) {
                    musicPlayerService.a(bb7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // i37
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!hoa.J0) {
                        MediaController.y().j0(2);
                    }
                } else if (hoa.J0) {
                    MediaController.y().j0(0);
                }
                w37 w37Var = MusicPlayerService.w;
                if (w37Var != null) {
                    w37Var.r0(hoa.J0 ? 1 : 0);
                }
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null) {
                    musicPlayerService.a(bb7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // i37
    public final void S() {
        switch (this.g) {
            case 0:
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null && bb7Var.K3()) {
                    MediaController.y().S(false);
                    break;
                }
                break;
            default:
                cwf.v.b("onSkipToNext", new Object[0]);
                vi9 vi9Var = ((cwf) this.h).n;
                if (vi9Var != null) {
                    l7f.e("Must be called from the main thread.");
                    if (!vi9Var.w()) {
                        vi9.t();
                        break;
                    } else {
                        vi9.x(new sld(vi9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // i37
    public final void V() {
        switch (this.g) {
            case 0:
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null && bb7Var.K3()) {
                    MediaController.y().T();
                    break;
                }
                break;
            default:
                cwf.v.b("onSkipToPrevious", new Object[0]);
                vi9 vi9Var = ((cwf) this.h).n;
                if (vi9Var != null) {
                    l7f.e("Must be called from the main thread.");
                    if (!vi9Var.w()) {
                        vi9.t();
                        break;
                    } else {
                        vi9.x(new sld(vi9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // i37
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    hoa.D((hoa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (hoa.J0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    w37 w37Var = MusicPlayerService.w;
                    if (w37Var != null) {
                        w37Var.r0(hoa.J0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.S0();
                    }
                }
                bb7 bb7Var = MediaController.y().v0;
                if (bb7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(bb7Var, false);
                    break;
                }
                break;
            default:
                cwf cwfVar = (cwf) obj;
                cwf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -cwfVar.e.c;
                            vi9 vi9Var = cwfVar.n;
                            if (vi9Var != null) {
                                long min = Math.min(vi9Var.g(), Math.max(0L, vi9Var.a() + j));
                                vi9 vi9Var2 = cwfVar.n;
                                if (vi9Var2 != null) {
                                    vi9Var2.q(new w27(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            hja hjaVar = cwfVar.d;
                            if (hjaVar != null) {
                                hjaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            hja hjaVar2 = cwfVar.d;
                            if (hjaVar2 != null) {
                                hjaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = cwfVar.e.c;
                            vi9 vi9Var3 = cwfVar.n;
                            if (vi9Var3 != null) {
                                long min2 = Math.min(vi9Var3.g(), Math.max(0L, vi9Var3.a() + j2));
                                vi9 vi9Var4 = cwfVar.n;
                                if (vi9Var4 != null) {
                                    vi9Var4.q(new w27(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(cwfVar.g);
                cwfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // i37
    public final boolean i(Intent intent) {
        vi9 vi9Var;
        switch (this.g) {
            case 1:
                cwf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (vi9Var = ((cwf) this.h).n) == null) {
                    return true;
                }
                vi9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // i37
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.y().P(MediaController.y().v0, true);
                break;
            default:
                cwf.v.b("onPause", new Object[0]);
                vi9 vi9Var = ((cwf) this.h).n;
                if (vi9Var != null) {
                    vi9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // i37
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.y().Q(MediaController.y().v0);
                break;
            default:
                cwf.v.b("onPlay", new Object[0]);
                vi9 vi9Var = ((cwf) this.h).n;
                if (vi9Var != null) {
                    vi9Var.r();
                    break;
                }
                break;
        }
    }
}
