// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pn7 extends a17 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // a17
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null) {
                    MediaController.y().j0(t87Var, (j / 1000) / ((float) t87Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                srf.v.b("onSeekTo %d", Long.valueOf(j));
                ff9 ff9Var = ((srf) obj).n;
                if (ff9Var != null) {
                    ff9Var.q(new p07(j));
                    break;
                }
                break;
        }
    }

    @Override // a17
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                mka.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null) {
                    musicPlayerService.a(t87Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // a17
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!mka.I0) {
                        MediaController.y().m0(2);
                    }
                } else if (mka.I0) {
                    MediaController.y().m0(0);
                }
                o17 o17Var = MusicPlayerService.w;
                if (o17Var != null) {
                    o17Var.x0(mka.I0 ? 1 : 0);
                }
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null) {
                    musicPlayerService.a(t87Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // a17
    public final void S() {
        switch (this.g) {
            case 0:
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null && t87Var.I3()) {
                    MediaController.y().W(false);
                    break;
                }
                break;
            default:
                srf.v.b("onSkipToNext", new Object[0]);
                ff9 ff9Var = ((srf) this.h).n;
                if (ff9Var != null) {
                    v2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        ff9.t();
                        break;
                    } else {
                        ff9.x(new ihd(ff9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // a17
    public final void V() {
        switch (this.g) {
            case 0:
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null && t87Var.I3()) {
                    MediaController.y().X();
                    break;
                }
                break;
            default:
                srf.v.b("onSkipToPrevious", new Object[0]);
                ff9 ff9Var = ((srf) this.h).n;
                if (ff9Var != null) {
                    v2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        ff9.t();
                        break;
                    } else {
                        ff9.x(new ihd(ff9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // a17
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    mka.D((mka.N0 + 1) % 3);
                    MusicPlayerService.g();
                    f30 f30Var = f30.O2;
                    if (f30Var != null) {
                        f30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (mka.I0) {
                        MediaController.y().m0(0);
                    } else {
                        MediaController.y().m0(2);
                    }
                    o17 o17Var = MusicPlayerService.w;
                    if (o17Var != null) {
                        o17Var.x0(mka.I0 ? 1 : 0);
                    }
                    f30 f30Var2 = f30.O2;
                    if (f30Var2 != null) {
                        f30Var2.S0();
                    }
                }
                t87 t87Var = MediaController.y().v0;
                if (t87Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(t87Var, false);
                    break;
                }
                break;
            default:
                srf srfVar = (srf) obj;
                srf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -srfVar.e.c;
                            ff9 ff9Var = srfVar.n;
                            if (ff9Var != null) {
                                long min = Math.min(ff9Var.g(), Math.max(0L, ff9Var.a() + j));
                                ff9 ff9Var2 = srfVar.n;
                                if (ff9Var2 != null) {
                                    ff9Var2.q(new p07(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            ofa ofaVar = srfVar.d;
                            if (ofaVar != null) {
                                ofaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            ofa ofaVar2 = srfVar.d;
                            if (ofaVar2 != null) {
                                ofaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = srfVar.e.c;
                            ff9 ff9Var3 = srfVar.n;
                            if (ff9Var3 != null) {
                                long min2 = Math.min(ff9Var3.g(), Math.max(0L, ff9Var3.a() + j2));
                                ff9 ff9Var4 = srfVar.n;
                                if (ff9Var4 != null) {
                                    ff9Var4.q(new p07(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(srfVar.g);
                srfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // a17
    public final boolean i(Intent intent) {
        ff9 ff9Var;
        switch (this.g) {
            case 1:
                srf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (ff9Var = ((srf) this.h).n) == null) {
                    return true;
                }
                ff9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // a17
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.y().T(MediaController.y().v0, true);
                break;
            default:
                srf.v.b("onPause", new Object[0]);
                ff9 ff9Var = ((srf) this.h).n;
                if (ff9Var != null) {
                    ff9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // a17
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.y().U(MediaController.y().v0);
                break;
            default:
                srf.v.b("onPlay", new Object[0]);
                ff9 ff9Var = ((srf) this.h).n;
                if (ff9Var != null) {
                    ff9Var.r();
                    break;
                }
                break;
        }
    }
}
