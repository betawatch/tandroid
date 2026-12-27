// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pnd extends fa7 {
    public final /* synthetic */ qnd g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pnd(qnd qndVar) {
        super((byte) 1);
        this.g = qndVar;
    }

    @Override // fa7
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // fa7
    public final void G(long j) {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            MediaController.x().f0(vh7Var, (float) ((j / 1000.0d) / vh7Var.P0()));
        }
    }

    @Override // fa7
    public final void M(int i) {
        pxa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        an.h3(new oub(this, (byte) 10));
    }

    @Override // fa7
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != pxa.J0) {
            MediaController.x().j0(z ? 2 : 0);
        }
        this.g.b.y0(pxa.J0 ? 1 : 0);
        an.h3(new oub(this, (byte) 10));
    }

    @Override // fa7
    public final void S() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var == null || !vh7Var.U3()) {
            return;
        }
        MediaController.x().S(false);
    }

    @Override // fa7
    public final void V() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var == null || !vh7Var.U3()) {
            return;
        }
        MediaController.x().T();
    }

    @Override // fa7
    public final void Y(long j) {
        MediaController.x().R((int) j);
    }

    @Override // fa7
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        qnd qndVar = this.g;
        if (equals) {
            pxa.F((pxa.O0 + 1) % 3);
            qndVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.x().j0(pxa.J0 ? 0 : 2);
            qndVar.b.y0(pxa.J0 ? 1 : 0);
        }
    }

    @Override // fa7
    public final void k() {
        MediaController.x().P(MediaController.x().y0, true);
    }

    @Override // fa7
    public final void n() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            MediaController.x().Q(vh7Var);
            return;
        }
        qnd qndVar = this.g;
        if (qndVar.d != 0) {
            q(qz6.q(new StringBuilder(), qndVar.d, "_0"), null);
        }
    }

    @Override // fa7
    public final void q(String str, Bundle bundle) {
        qnd qndVar = this.g;
        ta7 ta7Var = qndVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) qndVar.j.f(parseLong);
                if (arrayList == null) {
                    qndVar.e(new yob(this, str, bundle, (byte) 10), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) qndVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                qndVar.d = parseLong;
                kq7.w1(qndVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.x().m0(arrayList, (vh7) arrayList.get(parseInt), 0L, false, null, 0L);
                ta7Var.v0(arrayList2);
                if (dm3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) qndVar.h.f(parseLong);
                    ((ga7) ta7Var.b).a.setQueueTitle(user != null ? b03.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) qndVar.i.f(-parseLong);
                    ((ga7) ta7Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override // fa7
    public final void t(String str) {
        String str2;
        qnd qndVar = this.g;
        ArrayList arrayList = qndVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (dm3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) qndVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) qndVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // fa7
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
