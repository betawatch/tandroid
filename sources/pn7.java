// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pn7 extends b17 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // b17
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null) {
                    MediaController.z().k0(u87Var, (j / 1000) / ((float) u87Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                rrf.v.b("onSeekTo %d", Long.valueOf(j));
                ff9 ff9Var = ((rrf) obj).n;
                if (ff9Var != null) {
                    ff9Var.q(new p07(j));
                    break;
                }
                break;
        }
    }

    @Override // b17
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                mka.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null) {
                    musicPlayerService.a(u87Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // b17
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!mka.I0) {
                        MediaController.z().n0(2);
                    }
                } else if (mka.I0) {
                    MediaController.z().n0(0);
                }
                p17 p17Var = MusicPlayerService.w;
                if (p17Var != null) {
                    p17Var.x0(mka.I0 ? 1 : 0);
                }
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null) {
                    musicPlayerService.a(u87Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // b17
    public final void S() {
        switch (this.g) {
            case 0:
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null && u87Var.J3()) {
                    MediaController.z().X(false);
                    break;
                }
                break;
            default:
                rrf.v.b("onSkipToNext", new Object[0]);
                ff9 ff9Var = ((rrf) this.h).n;
                if (ff9Var != null) {
                    u2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        ff9.t();
                        break;
                    } else {
                        ff9.x(new hhd(ff9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // b17
    public final void V() {
        switch (this.g) {
            case 0:
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null && u87Var.J3()) {
                    MediaController.z().Y();
                    break;
                }
                break;
            default:
                rrf.v.b("onSkipToPrevious", new Object[0]);
                ff9 ff9Var = ((rrf) this.h).n;
                if (ff9Var != null) {
                    u2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        ff9.t();
                        break;
                    } else {
                        ff9.x(new hhd(ff9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // b17
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    mka.D((mka.N0 + 1) % 3);
                    MusicPlayerService.g();
                    g30 g30Var = g30.O2;
                    if (g30Var != null) {
                        g30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (mka.I0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    p17 p17Var = MusicPlayerService.w;
                    if (p17Var != null) {
                        p17Var.x0(mka.I0 ? 1 : 0);
                    }
                    g30 g30Var2 = g30.O2;
                    if (g30Var2 != null) {
                        g30Var2.S0();
                    }
                }
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(u87Var, false);
                    break;
                }
                break;
            default:
                rrf rrfVar = (rrf) obj;
                rrf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -rrfVar.e.c;
                            ff9 ff9Var = rrfVar.n;
                            if (ff9Var != null) {
                                long min = Math.min(ff9Var.g(), Math.max(0L, ff9Var.a() + j));
                                ff9 ff9Var2 = rrfVar.n;
                                if (ff9Var2 != null) {
                                    ff9Var2.q(new p07(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            ofa ofaVar = rrfVar.d;
                            if (ofaVar != null) {
                                ofaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            ofa ofaVar2 = rrfVar.d;
                            if (ofaVar2 != null) {
                                ofaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = rrfVar.e.c;
                            ff9 ff9Var3 = rrfVar.n;
                            if (ff9Var3 != null) {
                                long min2 = Math.min(ff9Var3.g(), Math.max(0L, ff9Var3.a() + j2));
                                ff9 ff9Var4 = rrfVar.n;
                                if (ff9Var4 != null) {
                                    ff9Var4.q(new p07(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(rrfVar.g);
                rrfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // b17
    public final boolean i(Intent intent) {
        ff9 ff9Var;
        switch (this.g) {
            case 1:
                rrf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (ff9Var = ((rrf) this.h).n) == null) {
                    return true;
                }
                ff9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // b17
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.z().U(MediaController.z().v0, true);
                break;
            default:
                rrf.v.b("onPause", new Object[0]);
                ff9 ff9Var = ((rrf) this.h).n;
                if (ff9Var != null) {
                    ff9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // b17
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().V(MediaController.z().v0);
                break;
            default:
                rrf.v.b("onPlay", new Object[0]);
                ff9 ff9Var = ((rrf) this.h).n;
                if (ff9Var != null) {
                    ff9Var.r();
                    break;
                }
                break;
        }
    }
}
