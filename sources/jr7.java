// default package

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jr7 extends p47 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jr7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // p47
    public final void A(String str, Bundle bundle) {
        switch (this.g) {
            case 1:
                t(str);
                break;
            default:
                super.A(str, bundle);
                break;
        }
    }

    @Override // p47
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null) {
                    MediaController.x().f0(dc7Var, (j / 1000) / ((float) dc7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            case 1:
                dc7 dc7Var2 = MediaController.x().y0;
                if (dc7Var2 != null) {
                    MediaController.x().f0(dc7Var2, (float) ((j / 1000.0d) / dc7Var2.P0()));
                    break;
                }
                break;
            default:
                emi.v.b("onSeekTo %d", Long.valueOf(j));
                sj9 sj9Var = ((emi) obj).n;
                if (sj9Var != null) {
                    sj9Var.q(new e47(j));
                    break;
                }
                break;
        }
    }

    @Override // p47
    public final void M(int i) {
        byte b = this.g;
        Object obj = this.h;
        int i2 = 0;
        int i3 = 1;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if (i == 1) {
                    i3 = 2;
                } else if (i != 2 && i != 3) {
                    i3 = 0;
                }
                apa.F(i3);
                MusicPlayerService.g();
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null) {
                    musicPlayerService.a(dc7Var, false);
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    i2 = 2;
                } else if (i == 2 || i == 3) {
                    i2 = 1;
                }
                apa.F(i2);
                ((zhe) obj).f();
                nm.h3(new vib(this, (byte) 15));
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // p47
    public final void P(int i) {
        byte b = this.g;
        Object obj = this.h;
        boolean z = true;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if (i == 1 || i == 2) {
                    if (!apa.J0) {
                        MediaController.x().j0(2);
                    }
                } else if (apa.J0) {
                    MediaController.x().j0(0);
                }
                d57 d57Var = MusicPlayerService.w;
                if (d57Var != null) {
                    d57Var.p0(apa.J0 ? 1 : 0);
                }
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null) {
                    musicPlayerService.a(dc7Var, false);
                    break;
                }
                break;
            case 1:
                if (i != 1 && i != 2) {
                    z = false;
                }
                if (z != apa.J0) {
                    MediaController.x().j0(z ? 2 : 0);
                }
                ((zhe) obj).b.p0(apa.J0 ? 1 : 0);
                nm.h3(new vib(this, (byte) 15));
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // p47
    public final void S() {
        switch (this.g) {
            case 0:
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null && dc7Var.W3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            case 1:
                dc7 dc7Var2 = MediaController.x().y0;
                if (dc7Var2 != null && dc7Var2.W3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            default:
                emi.v.b("onSkipToNext", new Object[0]);
                sj9 sj9Var = ((emi) this.h).n;
                if (sj9Var != null) {
                    ryh.e("Must be called from the main thread.");
                    if (!sj9Var.w()) {
                        sj9.t();
                        break;
                    } else {
                        sj9.x(new dcg(sj9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // p47
    public final void V() {
        switch (this.g) {
            case 0:
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null && dc7Var.W3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            case 1:
                dc7 dc7Var2 = MediaController.x().y0;
                if (dc7Var2 != null && dc7Var2.W3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            default:
                emi.v.b("onSkipToPrevious", new Object[0]);
                sj9 sj9Var = ((emi) this.h).n;
                if (sj9Var != null) {
                    ryh.e("Must be called from the main thread.");
                    if (!sj9Var.w()) {
                        sj9.t();
                        break;
                    } else {
                        sj9.x(new dcg(sj9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    @Override // p47
    public final void Y(long j) {
        switch (this.g) {
            case 1:
                MediaController.x().R((int) j);
                break;
            default:
                super.Y(j);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p47
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    apa.F((apa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    j40 j40Var = j40.R2;
                    if (j40Var != null) {
                        j40Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (apa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    d57 d57Var = MusicPlayerService.w;
                    if (d57Var != null) {
                        d57Var.p0(apa.J0 ? 1 : 0);
                    }
                    j40 j40Var2 = j40.R2;
                    if (j40Var2 != null) {
                        j40Var2.T0();
                    }
                }
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(dc7Var, false);
                    break;
                }
                break;
            case 1:
                zhe zheVar = (zhe) obj;
                if (!"org.telegram.android.musicplayer.repeat".equals(str)) {
                    if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                        MediaController.x().j0(apa.J0 ? 0 : 2);
                        zheVar.b.p0(apa.J0 ? 1 : 0);
                        break;
                    }
                } else {
                    apa.F((apa.O0 + 1) % 3);
                    zheVar.f();
                    break;
                }
                break;
            default:
                emi emiVar = (emi) obj;
                emi.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -emiVar.e.c;
                            sj9 sj9Var = emiVar.n;
                            if (sj9Var != null) {
                                long min = Math.min(sj9Var.g(), Math.max(0L, sj9Var.a() + j));
                                sj9 sj9Var2 = emiVar.n;
                                if (sj9Var2 != null) {
                                    sj9Var2.q(new e47(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            bka bkaVar = emiVar.d;
                            if (bkaVar != null) {
                                bkaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            bka bkaVar2 = emiVar.d;
                            if (bkaVar2 != null) {
                                bkaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = emiVar.e.c;
                            sj9 sj9Var3 = emiVar.n;
                            if (sj9Var3 != null) {
                                long min2 = Math.min(sj9Var3.g(), Math.max(0L, sj9Var3.a() + j2));
                                sj9 sj9Var4 = emiVar.n;
                                if (sj9Var4 != null) {
                                    sj9Var4.q(new e47(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(emiVar.g);
                emiVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // p47
    public final boolean i(Intent intent) {
        sj9 sj9Var;
        switch (this.g) {
            case 2:
                emi.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (sj9Var = ((emi) this.h).n) == null) {
                    return true;
                }
                sj9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // p47
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            case 1:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            default:
                emi.v.b("onPause", new Object[0]);
                sj9 sj9Var = ((emi) this.h).n;
                if (sj9Var != null) {
                    sj9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // p47
    public final void n() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                break;
            case 1:
                zhe zheVar = (zhe) obj;
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null) {
                    MediaController.x().Q(dc7Var);
                    break;
                } else if (zheVar.d != 0) {
                    q(zt6.r(new StringBuilder(), zheVar.d, "_0"), null);
                    break;
                }
                break;
            default:
                emi.v.b("onPlay", new Object[0]);
                sj9 sj9Var = ((emi) obj).n;
                if (sj9Var != null) {
                    sj9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // p47
    public final void q(String str, Bundle bundle) {
        switch (this.g) {
            case 1:
                zhe zheVar = (zhe) this.h;
                d57 d57Var = zheVar.b;
                if (!TextUtils.isEmpty(str)) {
                    String[] split = str.split("_");
                    if (split.length == 2) {
                        try {
                            long parseLong = Long.parseLong(split[0]);
                            int parseInt = Integer.parseInt(split[1]);
                            ArrayList arrayList = (ArrayList) zheVar.j.f(parseLong);
                            if (arrayList != null) {
                                ArrayList arrayList2 = (ArrayList) zheVar.k.f(parseLong);
                                if (parseInt >= 0 && parseInt < arrayList.size()) {
                                    zheVar.d = parseLong;
                                    mk7.w1(zheVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                                    MediaController.x().m0(arrayList, (dc7) arrayList.get(parseInt), 0L, false, null, 0L);
                                    d57Var.l0(arrayList2);
                                    if (!gj3.D(parseLong)) {
                                        bxb bxbVar = (bxb) zheVar.i.f(-parseLong);
                                        ((q47) d57Var.b).a.setQueueTitle(bxbVar != null ? bxbVar.title : "DELETED CHAT");
                                        break;
                                    } else {
                                        k2d k2dVar = (k2d) zheVar.h.f(parseLong);
                                        ((q47) d57Var.b).a.setQueueTitle(k2dVar != null ? jx2.m(0, k2dVar.first_name, k2dVar.last_name) : "DELETED USER");
                                        break;
                                    }
                                }
                            } else {
                                zheVar.e(new bfb((Object) this, (Object) str, (Object) bundle, (byte) 11), parseLong);
                                break;
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            default:
                super.q(str, bundle);
                break;
        }
    }

    @Override // p47
    public final void t(String str) {
        String str2;
        switch (this.g) {
            case 1:
                zhe zheVar = (zhe) this.h;
                ArrayList arrayList = zheVar.g;
                if (str != null && str.length() != 0) {
                    String lowerCase = str.toLowerCase();
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (!gj3.D(longValue)) {
                            bxb bxbVar = (bxb) zheVar.i.f(-longValue);
                            if (bxbVar != null && (str2 = bxbVar.title) != null && str2.toLowerCase().contains(lowerCase)) {
                                q(longValue + "_0", null);
                                break;
                            }
                        } else {
                            k2d k2dVar = (k2d) zheVar.h.f(longValue);
                            if (k2dVar != null) {
                                String str3 = k2dVar.first_name;
                                String lowerCase2 = str3 != null ? str3.toLowerCase() : null;
                                String str4 = k2dVar.last_name;
                                String lowerCase3 = str4 != null ? str4.toLowerCase() : null;
                                if ((lowerCase2 != null && lowerCase2.contains(lowerCase)) || (lowerCase3 != null && lowerCase3.contains(lowerCase))) {
                                    q(longValue + "_0", null);
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // p47
    public final void x(String str, Bundle bundle) {
        switch (this.g) {
            case 1:
                q(str, bundle);
                break;
            default:
                super.x(str, bundle);
                break;
        }
    }
}
