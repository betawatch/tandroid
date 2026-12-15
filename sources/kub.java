// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kub extends k37 {
    public final /* synthetic */ lub g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kub(lub lubVar) {
        super((byte) 1);
        this.g = lubVar;
    }

    @Override // k37
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // k37
    public final void G(long j) {
        db7 db7Var = MediaController.y().v0;
        if (db7Var != null) {
            MediaController.y().f0(db7Var, (float) ((j / 1000.0d) / db7Var.M0()));
        }
    }

    @Override // k37
    public final void M(int i) {
        int i2 = 1;
        if (i == 1) {
            i2 = 2;
        } else if (i != 2 && i != 3) {
            i2 = 0;
        }
        joa.D(i2);
        this.g.f();
        bm.f3(new wrb(this, (byte) 2));
    }

    @Override // k37
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != joa.J0) {
            MediaController.y().j0(z ? 2 : 0);
        }
        this.g.b.r0(joa.J0 ? 1 : 0);
        bm.f3(new wrb(this, (byte) 2));
    }

    @Override // k37
    public final void S() {
        db7 db7Var = MediaController.y().v0;
        if (db7Var == null || !db7Var.K3()) {
            return;
        }
        MediaController.y().S(false);
    }

    @Override // k37
    public final void V() {
        db7 db7Var = MediaController.y().v0;
        if (db7Var == null || !db7Var.K3()) {
            return;
        }
        MediaController.y().T();
    }

    @Override // k37
    public final void Y(long j) {
        MediaController.y().R((int) j);
    }

    @Override // k37
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        lub lubVar = this.g;
        if (equals) {
            joa.D((joa.O0 + 1) % 3);
            lubVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.y().j0(joa.J0 ? 0 : 2);
            lubVar.b.r0(joa.J0 ? 1 : 0);
        }
    }

    @Override // k37
    public final void k() {
        MediaController.y().P(MediaController.y().v0, true);
    }

    @Override // k37
    public final void n() {
        db7 db7Var = MediaController.y().v0;
        if (db7Var != null) {
            MediaController.y().Q(db7Var);
            return;
        }
        lub lubVar = this.g;
        if (lubVar.d != 0) {
            q(g37.p(new StringBuilder(), lubVar.d, "_0"), null);
        }
    }

    @Override // k37
    public final void q(String str, Bundle bundle) {
        lub lubVar = this.g;
        y37 y37Var = lubVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) lubVar.j.f(parseLong);
                if (arrayList == null) {
                    lubVar.e(new jub(this, str, bundle, (byte) 0), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) lubVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                lubVar.d = parseLong;
                oj7.s1(lubVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.y().m0(arrayList, (db7) arrayList.get(parseInt), 0L, false, null, 0L);
                y37Var.p0(arrayList2);
                if (si3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) lubVar.h.f(parseLong);
                    ((l37) y37Var.b).a.setQueueTitle(user != null ? by2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) lubVar.i.f(-parseLong);
                    ((l37) y37Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // k37
    public final void t(String str) {
        String str2;
        lub lubVar = this.g;
        ArrayList arrayList = lubVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (si3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) lubVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) lubVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // k37
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
