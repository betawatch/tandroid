// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class er7 extends n47 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // n47
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null) {
                    MediaController.y().f0(fc7Var, (j / 1000) / ((float) fc7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                mzf.v.b("onSeekTo %d", Long.valueOf(j));
                sk9 sk9Var = ((mzf) obj).n;
                if (sk9Var != null) {
                    sk9Var.q(new b47(j));
                    break;
                }
                break;
        }
    }

    @Override // n47
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                hqa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null) {
                    musicPlayerService.a(fc7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // n47
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!hqa.K0) {
                        MediaController.y().j0(2);
                    }
                } else if (hqa.K0) {
                    MediaController.y().j0(0);
                }
                b57 b57Var = MusicPlayerService.w;
                if (b57Var != null) {
                    b57Var.w0(hqa.K0 ? 1 : 0);
                }
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null) {
                    musicPlayerService.a(fc7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // n47
    public final void S() {
        switch (this.g) {
            case 0:
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null && fc7Var.S3()) {
                    MediaController.y().S(false);
                    break;
                }
                break;
            default:
                mzf.v.b("onSkipToNext", new Object[0]);
                sk9 sk9Var = ((mzf) this.h).n;
                if (sk9Var != null) {
                    raf.e("Must be called from the main thread.");
                    if (!sk9Var.w()) {
                        sk9.t();
                        break;
                    } else {
                        sk9.x(new cpd(sk9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // n47
    public final void V() {
        switch (this.g) {
            case 0:
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null && fc7Var.S3()) {
                    MediaController.y().T();
                    break;
                }
                break;
            default:
                mzf.v.b("onSkipToPrevious", new Object[0]);
                sk9 sk9Var = ((mzf) this.h).n;
                if (sk9Var != null) {
                    raf.e("Must be called from the main thread.");
                    if (!sk9Var.w()) {
                        sk9.t();
                        break;
                    } else {
                        sk9.x(new cpd(sk9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // n47
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    hqa.F((hqa.P0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (hqa.K0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    b57 b57Var = MusicPlayerService.w;
                    if (b57Var != null) {
                        b57Var.w0(hqa.K0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.T0();
                    }
                }
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(fc7Var, false);
                    break;
                }
                break;
            default:
                mzf mzfVar = (mzf) obj;
                mzf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -mzfVar.e.c;
                            sk9 sk9Var = mzfVar.n;
                            if (sk9Var != null) {
                                long min = Math.min(sk9Var.g(), Math.max(0L, sk9Var.a() + j));
                                sk9 sk9Var2 = mzfVar.n;
                                if (sk9Var2 != null) {
                                    sk9Var2.q(new b47(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            fla flaVar = mzfVar.d;
                            if (flaVar != null) {
                                flaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            fla flaVar2 = mzfVar.d;
                            if (flaVar2 != null) {
                                flaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = mzfVar.e.c;
                            sk9 sk9Var3 = mzfVar.n;
                            if (sk9Var3 != null) {
                                long min2 = Math.min(sk9Var3.g(), Math.max(0L, sk9Var3.a() + j2));
                                sk9 sk9Var4 = mzfVar.n;
                                if (sk9Var4 != null) {
                                    sk9Var4.q(new b47(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(mzfVar.g);
                mzfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // n47
    public final boolean i(Intent intent) {
        sk9 sk9Var;
        switch (this.g) {
            case 1:
                mzf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (sk9Var = ((mzf) this.h).n) == null) {
                    return true;
                }
                sk9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // n47
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.y().P(MediaController.y().v0, true);
                break;
            default:
                mzf.v.b("onPause", new Object[0]);
                sk9 sk9Var = ((mzf) this.h).n;
                if (sk9Var != null) {
                    sk9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // n47
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.y().Q(MediaController.y().v0);
                break;
            default:
                mzf.v.b("onPlay", new Object[0]);
                sk9 sk9Var = ((mzf) this.h).n;
                if (sk9Var != null) {
                    sk9Var.r();
                    break;
                }
                break;
        }
    }
}
