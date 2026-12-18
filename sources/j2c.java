// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j2c extends b97 {
    public final /* synthetic */ k2c g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2c(k2c k2cVar) {
        super((byte) 1);
        this.g = k2cVar;
    }

    @Override // b97
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // b97
    public final void G(long j) {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null) {
            MediaController.x().f0(ug7Var, (float) ((j / 1000.0d) / ug7Var.M0()));
        }
    }

    @Override // b97
    public final void M(int i) {
        hwa.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        cm.f3(new stb(this, (byte) 7));
    }

    @Override // b97
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != hwa.J0) {
            MediaController.x().j0(z ? 2 : 0);
        }
        this.g.b.z0(hwa.J0 ? 1 : 0);
        cm.f3(new stb(this, (byte) 7));
    }

    @Override // b97
    public final void S() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null || !ug7Var.N3()) {
            return;
        }
        MediaController.x().S(false);
    }

    @Override // b97
    public final void V() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null || !ug7Var.N3()) {
            return;
        }
        MediaController.x().T();
    }

    @Override // b97
    public final void Y(long j) {
        MediaController.x().R((int) j);
    }

    @Override // b97
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        k2c k2cVar = this.g;
        if (equals) {
            hwa.D((hwa.O0 + 1) % 3);
            k2cVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.x().j0(hwa.J0 ? 0 : 2);
            k2cVar.b.z0(hwa.J0 ? 1 : 0);
        }
    }

    @Override // b97
    public final void k() {
        MediaController.x().P(MediaController.x().y0, true);
    }

    @Override // b97
    public final void n() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null) {
            MediaController.x().Q(ug7Var);
            return;
        }
        k2c k2cVar = this.g;
        if (k2cVar.d != 0) {
            q(ny6.p(new StringBuilder(), k2cVar.d, "_0"), null);
        }
    }

    @Override // b97
    public final void q(String str, Bundle bundle) {
        k2c k2cVar = this.g;
        p97 p97Var = k2cVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) k2cVar.j.f(parseLong);
                if (arrayList == null) {
                    k2cVar.e(new hsb(this, str, bundle, (byte) 3), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) k2cVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                k2cVar.d = parseLong;
                ep7.s1(k2cVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.x().m0(arrayList, (ug7) arrayList.get(parseInt), 0L, false, null, 0L);
                p97Var.v0(arrayList2);
                if (gl3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) k2cVar.h.f(parseLong);
                    ((c97) p97Var.b).a.setQueueTitle(user != null ? gz2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) k2cVar.i.f(-parseLong);
                    ((c97) p97Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // b97
    public final void t(String str) {
        String str2;
        k2c k2cVar = this.g;
        ArrayList arrayList = k2cVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (gl3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) k2cVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) k2cVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // b97
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
