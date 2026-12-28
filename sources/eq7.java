// default package

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class eq7 extends i37 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eq7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // i37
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

    @Override // i37
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null) {
                    MediaController.x().f0(xa7Var, (j / 1000) / ((float) xa7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            case 1:
                xa7 xa7Var2 = MediaController.x().y0;
                if (xa7Var2 != null) {
                    MediaController.x().f0(xa7Var2, (float) ((j / 1000.0d) / xa7Var2.P0()));
                    break;
                }
                break;
            default:
                kii.v.b("onSeekTo %d", Long.valueOf(j));
                ai9 ai9Var = ((kii) obj).n;
                if (ai9Var != null) {
                    ai9Var.q(new x27(j));
                    break;
                }
                break;
        }
    }

    @Override // i37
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
                fna.F(i3);
                MusicPlayerService.g();
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null) {
                    musicPlayerService.a(xa7Var, false);
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    i2 = 2;
                } else if (i == 2 || i == 3) {
                    i2 = 1;
                }
                fna.F(i2);
                ((dfe) obj).f();
                nm.h3(new ghb(this, (byte) 13));
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // i37
    public final void P(int i) {
        byte b = this.g;
        Object obj = this.h;
        boolean z = true;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if (i == 1 || i == 2) {
                    if (!fna.J0) {
                        MediaController.x().j0(2);
                    }
                } else if (fna.J0) {
                    MediaController.x().j0(0);
                }
                w37 w37Var = MusicPlayerService.w;
                if (w37Var != null) {
                    w37Var.o0(fna.J0 ? 1 : 0);
                }
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null) {
                    musicPlayerService.a(xa7Var, false);
                    break;
                }
                break;
            case 1:
                if (i != 1 && i != 2) {
                    z = false;
                }
                if (z != fna.J0) {
                    MediaController.x().j0(z ? 2 : 0);
                }
                ((dfe) obj).b.o0(fna.J0 ? 1 : 0);
                nm.h3(new ghb(this, (byte) 13));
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
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null && xa7Var.V3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            case 1:
                xa7 xa7Var2 = MediaController.x().y0;
                if (xa7Var2 != null && xa7Var2.V3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            default:
                kii.v.b("onSkipToNext", new Object[0]);
                ai9 ai9Var = ((kii) this.h).n;
                if (ai9Var != null) {
                    dvh.e("Must be called from the main thread.");
                    if (!ai9Var.w()) {
                        ai9.t();
                        break;
                    } else {
                        ai9.x(new j8g(ai9Var, (byte) 2));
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
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null && xa7Var.V3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            case 1:
                xa7 xa7Var2 = MediaController.x().y0;
                if (xa7Var2 != null && xa7Var2.V3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            default:
                kii.v.b("onSkipToPrevious", new Object[0]);
                ai9 ai9Var = ((kii) this.h).n;
                if (ai9Var != null) {
                    dvh.e("Must be called from the main thread.");
                    if (!ai9Var.w()) {
                        ai9.t();
                        break;
                    } else {
                        ai9.x(new j8g(ai9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    @Override // i37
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
    @Override // i37
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    fna.F((fna.O0 + 1) % 3);
                    MusicPlayerService.g();
                    j40 j40Var = j40.R2;
                    if (j40Var != null) {
                        j40Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (fna.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    w37 w37Var = MusicPlayerService.w;
                    if (w37Var != null) {
                        w37Var.o0(fna.J0 ? 1 : 0);
                    }
                    j40 j40Var2 = j40.R2;
                    if (j40Var2 != null) {
                        j40Var2.T0();
                    }
                }
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(xa7Var, false);
                    break;
                }
                break;
            case 1:
                dfe dfeVar = (dfe) obj;
                if (!"org.telegram.android.musicplayer.repeat".equals(str)) {
                    if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                        MediaController.x().j0(fna.J0 ? 0 : 2);
                        dfeVar.b.o0(fna.J0 ? 1 : 0);
                        break;
                    }
                } else {
                    fna.F((fna.O0 + 1) % 3);
                    dfeVar.f();
                    break;
                }
                break;
            default:
                kii kiiVar = (kii) obj;
                kii.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -kiiVar.e.c;
                            ai9 ai9Var = kiiVar.n;
                            if (ai9Var != null) {
                                long min = Math.min(ai9Var.g(), Math.max(0L, ai9Var.a() + j));
                                ai9 ai9Var2 = kiiVar.n;
                                if (ai9Var2 != null) {
                                    ai9Var2.q(new x27(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            hia hiaVar = kiiVar.d;
                            if (hiaVar != null) {
                                hiaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            hia hiaVar2 = kiiVar.d;
                            if (hiaVar2 != null) {
                                hiaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = kiiVar.e.c;
                            ai9 ai9Var3 = kiiVar.n;
                            if (ai9Var3 != null) {
                                long min2 = Math.min(ai9Var3.g(), Math.max(0L, ai9Var3.a() + j2));
                                ai9 ai9Var4 = kiiVar.n;
                                if (ai9Var4 != null) {
                                    ai9Var4.q(new x27(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(kiiVar.g);
                kiiVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // i37
    public final boolean i(Intent intent) {
        ai9 ai9Var;
        switch (this.g) {
            case 2:
                kii.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (ai9Var = ((kii) this.h).n) == null) {
                    return true;
                }
                ai9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // i37
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            case 1:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            default:
                kii.v.b("onPause", new Object[0]);
                ai9 ai9Var = ((kii) this.h).n;
                if (ai9Var != null) {
                    ai9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // i37
    public final void n() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                break;
            case 1:
                dfe dfeVar = (dfe) obj;
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null) {
                    MediaController.x().Q(xa7Var);
                    break;
                } else if (dfeVar.d != 0) {
                    q(ss6.r(new StringBuilder(), dfeVar.d, "_0"), null);
                    break;
                }
                break;
            default:
                kii.v.b("onPlay", new Object[0]);
                ai9 ai9Var = ((kii) obj).n;
                if (ai9Var != null) {
                    ai9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // i37
    public final void q(String str, Bundle bundle) {
        switch (this.g) {
            case 1:
                dfe dfeVar = (dfe) this.h;
                w37 w37Var = dfeVar.b;
                if (!TextUtils.isEmpty(str)) {
                    String[] split = str.split("_");
                    if (split.length == 2) {
                        try {
                            long parseLong = Long.parseLong(split[0]);
                            int parseInt = Integer.parseInt(split[1]);
                            ArrayList arrayList = (ArrayList) dfeVar.j.f(parseLong);
                            if (arrayList != null) {
                                ArrayList arrayList2 = (ArrayList) dfeVar.k.f(parseLong);
                                if (parseInt >= 0 && parseInt < arrayList.size()) {
                                    dfeVar.d = parseLong;
                                    gj7.w1(dfeVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                                    MediaController.x().m0(arrayList, (xa7) arrayList.get(parseInt), 0L, false, null, 0L);
                                    w37Var.l0(arrayList2);
                                    if (!fj3.D(parseLong)) {
                                        tub tubVar = (tub) dfeVar.i.f(-parseLong);
                                        ((j37) w37Var.b).a.setQueueTitle(tubVar != null ? tubVar.title : "DELETED CHAT");
                                        break;
                                    } else {
                                        qzc qzcVar = (qzc) dfeVar.h.f(parseLong);
                                        ((j37) w37Var.b).a.setQueueTitle(qzcVar != null ? hx2.m(0, qzcVar.first_name, qzcVar.last_name) : "DELETED USER");
                                        break;
                                    }
                                }
                            } else {
                                dfeVar.e(new pdb(this, str, bundle, (byte) 9), parseLong);
                                break;
                            }
                        } catch (Exception e) {
                            tg4.g(e, true);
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

    @Override // i37
    public final void t(String str) {
        String str2;
        switch (this.g) {
            case 1:
                dfe dfeVar = (dfe) this.h;
                ArrayList arrayList = dfeVar.g;
                if (str != null && str.length() != 0) {
                    String lowerCase = str.toLowerCase();
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (!fj3.D(longValue)) {
                            tub tubVar = (tub) dfeVar.i.f(-longValue);
                            if (tubVar != null && (str2 = tubVar.title) != null && str2.toLowerCase().contains(lowerCase)) {
                                q(longValue + "_0", null);
                                break;
                            }
                        } else {
                            qzc qzcVar = (qzc) dfeVar.h.f(longValue);
                            if (qzcVar != null) {
                                String str3 = qzcVar.first_name;
                                String lowerCase2 = str3 != null ? str3.toLowerCase() : null;
                                String str4 = qzcVar.last_name;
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

    @Override // i37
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
