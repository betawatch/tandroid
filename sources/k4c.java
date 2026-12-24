// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class k4c extends na7 {
    public final /* synthetic */ l4c g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4c(l4c l4cVar) {
        super((byte) 1);
        this.g = l4cVar;
    }

    @Override // na7
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // na7
    public final void G(long j) {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            MediaController.x().f0(fi7Var, (float) ((j / 1000.0d) / fi7Var.P0()));
        }
    }

    @Override // na7
    public final void M(int i) {
        yxa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        cn.g3(new vub(this, (byte) 10));
    }

    @Override // na7
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != yxa.J0) {
            MediaController.x().j0(z ? 2 : 0);
        }
        this.g.b.A0(yxa.J0 ? 1 : 0);
        cn.g3(new vub(this, (byte) 10));
    }

    @Override // na7
    public final void S() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var == null || !fi7Var.U3()) {
            return;
        }
        MediaController.x().S(false);
    }

    @Override // na7
    public final void V() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var == null || !fi7Var.U3()) {
            return;
        }
        MediaController.x().T();
    }

    @Override // na7
    public final void Y(long j) {
        MediaController.x().R((int) j);
    }

    @Override // na7
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        l4c l4cVar = this.g;
        if (equals) {
            yxa.F((yxa.O0 + 1) % 3);
            l4cVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.x().j0(yxa.J0 ? 0 : 2);
            l4cVar.b.A0(yxa.J0 ? 1 : 0);
        }
    }

    @Override // na7
    public final void k() {
        MediaController.x().P(MediaController.x().y0, true);
    }

    @Override // na7
    public final void n() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            MediaController.x().Q(fi7Var);
            return;
        }
        l4c l4cVar = this.g;
        if (l4cVar.d != 0) {
            q(yz6.p(new StringBuilder(), l4cVar.d, "_0"), null);
        }
    }

    @Override // na7
    public final void q(String str, Bundle bundle) {
        l4c l4cVar = this.g;
        bb7 bb7Var = l4cVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) l4cVar.j.f(parseLong);
                if (arrayList == null) {
                    l4cVar.e(new fpb(this, str, bundle, (byte) 10), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) l4cVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                l4cVar.d = parseLong;
                pq7.v1(l4cVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.x().m0(arrayList, (fi7) arrayList.get(parseInt), 0L, false, null, 0L);
                bb7Var.w0(arrayList2);
                if (km3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) l4cVar.h.f(parseLong);
                    ((oa7) bb7Var.b).a.setQueueTitle(user != null ? j03.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) l4cVar.i.f(-parseLong);
                    ((oa7) bb7Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override // na7
    public final void t(String str) {
        String str2;
        l4c l4cVar = this.g;
        ArrayList arrayList = l4cVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (km3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) l4cVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) l4cVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // na7
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
