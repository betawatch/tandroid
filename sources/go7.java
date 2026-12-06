// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class go7 extends r17 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ go7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // r17
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null) {
                    MediaController.z().k0(k97Var, (j / 1000) / ((float) k97Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                mtf.v.b("onSeekTo %d", Long.valueOf(j));
                vg9 vg9Var = ((mtf) obj).n;
                if (vg9Var != null) {
                    vg9Var.q(new g17(j));
                    break;
                }
                break;
        }
    }

    @Override // r17
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                fma.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null) {
                    musicPlayerService.a(k97Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // r17
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!fma.I0) {
                        MediaController.z().n0(2);
                    }
                } else if (fma.I0) {
                    MediaController.z().n0(0);
                }
                f27 f27Var = MusicPlayerService.w;
                if (f27Var != null) {
                    f27Var.v0(fma.I0 ? 1 : 0);
                }
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null) {
                    musicPlayerService.a(k97Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // r17
    public final void S() {
        switch (this.g) {
            case 0:
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null && k97Var.J3()) {
                    MediaController.z().X(false);
                    break;
                }
                break;
            default:
                mtf.v.b("onSkipToNext", new Object[0]);
                vg9 vg9Var = ((mtf) this.h).n;
                if (vg9Var != null) {
                    r4f.e("Must be called from the main thread.");
                    if (!vg9Var.w()) {
                        vg9.t();
                        break;
                    } else {
                        vg9.x(new cjd(vg9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // r17
    public final void V() {
        switch (this.g) {
            case 0:
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null && k97Var.J3()) {
                    MediaController.z().Y();
                    break;
                }
                break;
            default:
                mtf.v.b("onSkipToPrevious", new Object[0]);
                vg9 vg9Var = ((mtf) this.h).n;
                if (vg9Var != null) {
                    r4f.e("Must be called from the main thread.");
                    if (!vg9Var.w()) {
                        vg9.t();
                        break;
                    } else {
                        vg9.x(new cjd(vg9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // r17
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    fma.D((fma.N0 + 1) % 3);
                    MusicPlayerService.g();
                    l30 l30Var = l30.O2;
                    if (l30Var != null) {
                        l30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (fma.I0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    f27 f27Var = MusicPlayerService.w;
                    if (f27Var != null) {
                        f27Var.v0(fma.I0 ? 1 : 0);
                    }
                    l30 l30Var2 = l30.O2;
                    if (l30Var2 != null) {
                        l30Var2.S0();
                    }
                }
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(k97Var, false);
                    break;
                }
                break;
            default:
                mtf mtfVar = (mtf) obj;
                mtf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -mtfVar.e.c;
                            vg9 vg9Var = mtfVar.n;
                            if (vg9Var != null) {
                                long min = Math.min(vg9Var.g(), Math.max(0L, vg9Var.a() + j));
                                vg9 vg9Var2 = mtfVar.n;
                                if (vg9Var2 != null) {
                                    vg9Var2.q(new g17(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            gha ghaVar = mtfVar.d;
                            if (ghaVar != null) {
                                ghaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            gha ghaVar2 = mtfVar.d;
                            if (ghaVar2 != null) {
                                ghaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = mtfVar.e.c;
                            vg9 vg9Var3 = mtfVar.n;
                            if (vg9Var3 != null) {
                                long min2 = Math.min(vg9Var3.g(), Math.max(0L, vg9Var3.a() + j2));
                                vg9 vg9Var4 = mtfVar.n;
                                if (vg9Var4 != null) {
                                    vg9Var4.q(new g17(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(mtfVar.g);
                mtfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // r17
    public final boolean i(Intent intent) {
        vg9 vg9Var;
        switch (this.g) {
            case 1:
                mtf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (vg9Var = ((mtf) this.h).n) == null) {
                    return true;
                }
                vg9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // r17
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.z().U(MediaController.z().v0, true);
                break;
            default:
                mtf.v.b("onPause", new Object[0]);
                vg9 vg9Var = ((mtf) this.h).n;
                if (vg9Var != null) {
                    vg9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // r17
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().V(MediaController.z().v0);
                break;
            default:
                mtf.v.b("onPlay", new Object[0]);
                vg9 vg9Var = ((mtf) this.h).n;
                if (vg9Var != null) {
                    vg9Var.r();
                    break;
                }
                break;
        }
    }
}
