// default package

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pk7 extends ky6 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // ky6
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

    @Override // ky6
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                n57 n57Var = MediaController.x().y0;
                if (n57Var != null) {
                    MediaController.x().f0(n57Var, (j / 1000) / ((float) n57Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            case 1:
                n57 n57Var2 = MediaController.x().y0;
                if (n57Var2 != null) {
                    MediaController.x().f0(n57Var2, (float) ((j / 1000.0d) / n57Var2.P0()));
                    break;
                }
                break;
            default:
                iti.v.b("onSeekTo %d", Long.valueOf(j));
                pa9 pa9Var = ((iti) obj).n;
                if (pa9Var != null) {
                    pa9Var.q(new zx6(j));
                    break;
                }
                break;
        }
    }

    @Override // ky6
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
                yda.F(i3);
                MusicPlayerService.g();
                n57 n57Var = MediaController.x().y0;
                if (n57Var != null) {
                    musicPlayerService.a(n57Var, false);
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    i2 = 2;
                } else if (i == 2 || i == 3) {
                    i2 = 1;
                }
                yda.F(i2);
                ((gre) obj).f();
                pm.h3(new x7b(this, (byte) 11));
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // ky6
    public final void P(int i) {
        byte b = this.g;
        Object obj = this.h;
        boolean z = true;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if (i == 1 || i == 2) {
                    if (!yda.J0) {
                        MediaController.x().j0(2);
                    }
                } else if (yda.J0) {
                    MediaController.x().j0(0);
                }
                yy6 yy6Var = MusicPlayerService.w;
                if (yy6Var != null) {
                    yy6Var.u0(yda.J0 ? 1 : 0);
                }
                n57 n57Var = MediaController.x().y0;
                if (n57Var != null) {
                    musicPlayerService.a(n57Var, false);
                    break;
                }
                break;
            case 1:
                if (i != 1 && i != 2) {
                    z = false;
                }
                if (z != yda.J0) {
                    MediaController.x().j0(z ? 2 : 0);
                }
                ((gre) obj).b.u0(yda.J0 ? 1 : 0);
                pm.h3(new x7b(this, (byte) 11));
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // ky6
    public final void S() {
        switch (this.g) {
            case 0:
                n57 n57Var = MediaController.x().y0;
                if (n57Var != null && n57Var.W3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            case 1:
                n57 n57Var2 = MediaController.x().y0;
                if (n57Var2 != null && n57Var2.W3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            default:
                iti.v.b("onSkipToNext", new Object[0]);
                pa9 pa9Var = ((iti) this.h).n;
                if (pa9Var != null) {
                    c7i.e("Must be called from the main thread.");
                    if (!pa9Var.w()) {
                        pa9.t();
                        break;
                    } else {
                        pa9.x(new mjg(pa9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // ky6
    public final void V() {
        switch (this.g) {
            case 0:
                n57 n57Var = MediaController.x().y0;
                if (n57Var != null && n57Var.W3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            case 1:
                n57 n57Var2 = MediaController.x().y0;
                if (n57Var2 != null && n57Var2.W3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            default:
                iti.v.b("onSkipToPrevious", new Object[0]);
                pa9 pa9Var = ((iti) this.h).n;
                if (pa9Var != null) {
                    c7i.e("Must be called from the main thread.");
                    if (!pa9Var.w()) {
                        pa9.t();
                        break;
                    } else {
                        pa9.x(new mjg(pa9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    @Override // ky6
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
    @Override // ky6
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    yda.F((yda.O0 + 1) % 3);
                    MusicPlayerService.g();
                    d40 d40Var = d40.R2;
                    if (d40Var != null) {
                        d40Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (yda.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    yy6 yy6Var = MusicPlayerService.w;
                    if (yy6Var != null) {
                        yy6Var.u0(yda.J0 ? 1 : 0);
                    }
                    d40 d40Var2 = d40.R2;
                    if (d40Var2 != null) {
                        d40Var2.T0();
                    }
                }
                n57 n57Var = MediaController.x().y0;
                if (n57Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(n57Var, false);
                    break;
                }
                break;
            case 1:
                gre greVar = (gre) obj;
                if (!"org.telegram.android.musicplayer.repeat".equals(str)) {
                    if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                        MediaController.x().j0(yda.J0 ? 0 : 2);
                        greVar.b.u0(yda.J0 ? 1 : 0);
                        break;
                    }
                } else {
                    yda.F((yda.O0 + 1) % 3);
                    greVar.f();
                    break;
                }
                break;
            default:
                iti itiVar = (iti) obj;
                iti.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -itiVar.e.c;
                            pa9 pa9Var = itiVar.n;
                            if (pa9Var != null) {
                                long min = Math.min(pa9Var.g(), Math.max(0L, pa9Var.a() + j));
                                pa9 pa9Var2 = itiVar.n;
                                if (pa9Var2 != null) {
                                    pa9Var2.q(new zx6(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            g9a g9aVar = itiVar.d;
                            if (g9aVar != null) {
                                g9aVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            g9a g9aVar2 = itiVar.d;
                            if (g9aVar2 != null) {
                                g9aVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = itiVar.e.c;
                            pa9 pa9Var3 = itiVar.n;
                            if (pa9Var3 != null) {
                                long min2 = Math.min(pa9Var3.g(), Math.max(0L, pa9Var3.a() + j2));
                                pa9 pa9Var4 = itiVar.n;
                                if (pa9Var4 != null) {
                                    pa9Var4.q(new zx6(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(itiVar.g);
                itiVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // ky6
    public final boolean i(Intent intent) {
        pa9 pa9Var;
        switch (this.g) {
            case 2:
                iti.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (pa9Var = ((iti) this.h).n) == null) {
                    return true;
                }
                pa9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // ky6
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            case 1:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            default:
                iti.v.b("onPause", new Object[0]);
                pa9 pa9Var = ((iti) this.h).n;
                if (pa9Var != null) {
                    pa9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // ky6
    public final void n() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                break;
            case 1:
                gre greVar = (gre) obj;
                n57 n57Var = MediaController.x().y0;
                if (n57Var != null) {
                    MediaController.x().Q(n57Var);
                    break;
                } else if (greVar.d != 0) {
                    q(tm6.s(new StringBuilder(), greVar.d, "_0"), null);
                    break;
                }
                break;
            default:
                iti.v.b("onPlay", new Object[0]);
                pa9 pa9Var = ((iti) obj).n;
                if (pa9Var != null) {
                    pa9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // ky6
    public final void q(String str, Bundle bundle) {
        switch (this.g) {
            case 1:
                gre greVar = (gre) this.h;
                yy6 yy6Var = greVar.b;
                if (!TextUtils.isEmpty(str)) {
                    String[] split = str.split("_");
                    if (split.length == 2) {
                        try {
                            long parseLong = Long.parseLong(split[0]);
                            int parseInt = Integer.parseInt(split[1]);
                            ArrayList arrayList = (ArrayList) greVar.j.f(parseLong);
                            if (arrayList != null) {
                                ArrayList arrayList2 = (ArrayList) greVar.k.f(parseLong);
                                if (parseInt >= 0 && parseInt < arrayList.size()) {
                                    greVar.d = parseLong;
                                    rd7.w1(greVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                                    MediaController.x().m0(arrayList, (n57) arrayList.get(parseInt), 0L, false, null, 0L);
                                    yy6Var.s0(arrayList2);
                                    if (!pth.D(parseLong)) {
                                        jlb jlbVar = (jlb) greVar.i.f(-parseLong);
                                        ((ly6) yy6Var.b).a.setQueueTitle(jlbVar != null ? jlbVar.title : "DELETED CHAT");
                                        break;
                                    } else {
                                        w8d w8dVar = (w8d) greVar.h.f(parseLong);
                                        ((ly6) yy6Var.b).a.setQueueTitle(w8dVar != null ? wu2.m(0, w8dVar.first_name, w8dVar.last_name) : "DELETED USER");
                                        break;
                                    }
                                }
                            } else {
                                greVar.e(new r2b((Object) this, (Object) str, (Object) bundle, (byte) 11), parseLong);
                                break;
                            }
                        } catch (Exception e) {
                            xc4.g(e, true);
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

    @Override // ky6
    public final void t(String str) {
        String str2;
        switch (this.g) {
            case 1:
                gre greVar = (gre) this.h;
                ArrayList arrayList = greVar.g;
                if (str != null && str.length() != 0) {
                    String lowerCase = str.toLowerCase();
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (!pth.D(longValue)) {
                            jlb jlbVar = (jlb) greVar.i.f(-longValue);
                            if (jlbVar != null && (str2 = jlbVar.title) != null && str2.toLowerCase().contains(lowerCase)) {
                                q(longValue + "_0", null);
                                break;
                            }
                        } else {
                            w8d w8dVar = (w8d) greVar.h.f(longValue);
                            if (w8dVar != null) {
                                String str3 = w8dVar.first_name;
                                String lowerCase2 = str3 != null ? str3.toLowerCase() : null;
                                String str4 = w8dVar.last_name;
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

    @Override // ky6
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
