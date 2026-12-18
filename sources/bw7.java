// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bw7 extends b97 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // b97
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null) {
                    MediaController.x().f0(ug7Var, (j / 1000) / ((float) ug7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                k6g.v.b("onSeekTo %d", Long.valueOf(j));
                tp9 tp9Var = ((k6g) obj).n;
                if (tp9Var != null) {
                    tp9Var.q(new q87(j));
                    break;
                }
                break;
        }
    }

    @Override // b97
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                hwa.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null) {
                    musicPlayerService.a(ug7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // b97
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!hwa.J0) {
                        MediaController.x().j0(2);
                    }
                } else if (hwa.J0) {
                    MediaController.x().j0(0);
                }
                p97 p97Var = MusicPlayerService.w;
                if (p97Var != null) {
                    p97Var.z0(hwa.J0 ? 1 : 0);
                }
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null) {
                    musicPlayerService.a(ug7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // b97
    public final void S() {
        switch (this.g) {
            case 0:
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null && ug7Var.N3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            default:
                k6g.v.b("onSkipToNext", new Object[0]);
                tp9 tp9Var = ((k6g) this.h).n;
                if (tp9Var != null) {
                    mif.e("Must be called from the main thread.");
                    if (!tp9Var.w()) {
                        tp9.t();
                        break;
                    } else {
                        tp9.x(new hwd(tp9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // b97
    public final void V() {
        switch (this.g) {
            case 0:
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null && ug7Var.N3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            default:
                k6g.v.b("onSkipToPrevious", new Object[0]);
                tp9 tp9Var = ((k6g) this.h).n;
                if (tp9Var != null) {
                    mif.e("Must be called from the main thread.");
                    if (!tp9Var.w()) {
                        tp9.t();
                        break;
                    } else {
                        tp9.x(new hwd(tp9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // b97
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    hwa.D((hwa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    z30 z30Var = z30.R2;
                    if (z30Var != null) {
                        z30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (hwa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    p97 p97Var = MusicPlayerService.w;
                    if (p97Var != null) {
                        p97Var.z0(hwa.J0 ? 1 : 0);
                    }
                    z30 z30Var2 = z30.R2;
                    if (z30Var2 != null) {
                        z30Var2.S0();
                    }
                }
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(ug7Var, false);
                    break;
                }
                break;
            default:
                k6g k6gVar = (k6g) obj;
                k6g.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -k6gVar.e.c;
                            tp9 tp9Var = k6gVar.n;
                            if (tp9Var != null) {
                                long min = Math.min(tp9Var.g(), Math.max(0L, tp9Var.a() + j));
                                tp9 tp9Var2 = k6gVar.n;
                                if (tp9Var2 != null) {
                                    tp9Var2.q(new q87(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            gra graVar = k6gVar.d;
                            if (graVar != null) {
                                graVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            gra graVar2 = k6gVar.d;
                            if (graVar2 != null) {
                                graVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = k6gVar.e.c;
                            tp9 tp9Var3 = k6gVar.n;
                            if (tp9Var3 != null) {
                                long min2 = Math.min(tp9Var3.g(), Math.max(0L, tp9Var3.a() + j2));
                                tp9 tp9Var4 = k6gVar.n;
                                if (tp9Var4 != null) {
                                    tp9Var4.q(new q87(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(k6gVar.g);
                k6gVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // b97
    public final boolean i(Intent intent) {
        tp9 tp9Var;
        switch (this.g) {
            case 1:
                k6g.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (tp9Var = ((k6g) this.h).n) == null) {
                    return true;
                }
                tp9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // b97
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            default:
                k6g.v.b("onPause", new Object[0]);
                tp9 tp9Var = ((k6g) this.h).n;
                if (tp9Var != null) {
                    tp9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // b97
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                break;
            default:
                k6g.v.b("onPlay", new Object[0]);
                tp9 tp9Var = ((k6g) this.h).n;
                if (tp9Var != null) {
                    tp9Var.r();
                    break;
                }
                break;
        }
    }
}
