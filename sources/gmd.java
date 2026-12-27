// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gmd extends r97 {
    public final /* synthetic */ hmd g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmd(hmd hmdVar) {
        super((byte) 1);
        this.g = hmdVar;
    }

    @Override // r97
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // r97
    public final void G(long j) {
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var != null) {
            MediaController.x().f0(hh7Var, (float) ((j / 1000.0d) / hh7Var.P0()));
        }
    }

    @Override // r97
    public final void M(int i) {
        pwa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        an.h3(new ptb(this, (byte) 10));
    }

    @Override // r97
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != pwa.J0) {
            MediaController.x().j0(z ? 2 : 0);
        }
        this.g.b.A0(pwa.J0 ? 1 : 0);
        an.h3(new ptb(this, (byte) 10));
    }

    @Override // r97
    public final void S() {
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var == null || !hh7Var.U3()) {
            return;
        }
        MediaController.x().S(false);
    }

    @Override // r97
    public final void V() {
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var == null || !hh7Var.U3()) {
            return;
        }
        MediaController.x().T();
    }

    @Override // r97
    public final void Y(long j) {
        MediaController.x().R((int) j);
    }

    @Override // r97
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        hmd hmdVar = this.g;
        if (equals) {
            pwa.F((pwa.O0 + 1) % 3);
            hmdVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.x().j0(pwa.J0 ? 0 : 2);
            hmdVar.b.A0(pwa.J0 ? 1 : 0);
        }
    }

    @Override // r97
    public final void k() {
        MediaController.x().P(MediaController.x().y0, true);
    }

    @Override // r97
    public final void n() {
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var != null) {
            MediaController.x().Q(hh7Var);
            return;
        }
        hmd hmdVar = this.g;
        if (hmdVar.d != 0) {
            q(cz6.q(new StringBuilder(), hmdVar.d, "_0"), null);
        }
    }

    @Override // r97
    public final void q(String str, Bundle bundle) {
        hmd hmdVar = this.g;
        fa7 fa7Var = hmdVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) hmdVar.j.f(parseLong);
                if (arrayList == null) {
                    hmdVar.e(new znb(this, str, bundle, (byte) 9), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) hmdVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                hmdVar.d = parseLong;
                wp7.w1(hmdVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.x().m0(arrayList, (hh7) arrayList.get(parseInt), 0L, false, null, 0L);
                fa7Var.v0(arrayList2);
                if (cm3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) hmdVar.h.f(parseLong);
                    ((s97) fa7Var.b).a.setQueueTitle(user != null ? a03.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) hmdVar.i.f(-parseLong);
                    ((s97) fa7Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // r97
    public final void t(String str) {
        String str2;
        hmd hmdVar = this.g;
        ArrayList arrayList = hmdVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (cm3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) hmdVar.h.f(longValue);
                if (user == null) {
                    continue;
                } else {
                    String str3 = user.first_name;
                    String lowerCase2 = str3 != null ? str3.toLowerCase() : null;
                    String str4 = user.last_name;
                    String lowerCase3 = str4 != null ? str4.toLowerCase() : null;
                    if ((lowerCase2 != null && lowerCase2.contains(lowerCase)) || (lowerCase3 != null && lowerCase3.contains(lowerCase))) {
                        q(longValue + "_0", null);
                        return;
                    }
                }
            } else {
                TLRPC.Chat chat = (TLRPC.Chat) hmdVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // r97
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
