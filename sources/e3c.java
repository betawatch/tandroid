// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e3c extends y97 {
    public final /* synthetic */ f3c g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3c(f3c f3cVar) {
        super((byte) 1);
        this.g = f3cVar;
    }

    @Override // y97
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // y97
    public final void G(long j) {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            MediaController.x().f0(qh7Var, (float) ((j / 1000.0d) / qh7Var.P0()));
        }
    }

    @Override // y97
    public final void M(int i) {
        xwa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        cn.g3(new tsb(this, (byte) 12));
    }

    @Override // y97
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != xwa.J0) {
            MediaController.x().j0(z ? 2 : 0);
        }
        this.g.b.B0(xwa.J0 ? 1 : 0);
        cn.g3(new tsb(this, (byte) 12));
    }

    @Override // y97
    public final void S() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var == null || !qh7Var.U3()) {
            return;
        }
        MediaController.x().S(false);
    }

    @Override // y97
    public final void V() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var == null || !qh7Var.U3()) {
            return;
        }
        MediaController.x().T();
    }

    @Override // y97
    public final void Y(long j) {
        MediaController.x().R((int) j);
    }

    @Override // y97
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        f3c f3cVar = this.g;
        if (equals) {
            xwa.F((xwa.O0 + 1) % 3);
            f3cVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.x().j0(xwa.J0 ? 0 : 2);
            f3cVar.b.B0(xwa.J0 ? 1 : 0);
        }
    }

    @Override // y97
    public final void k() {
        MediaController.x().P(MediaController.x().y0, true);
    }

    @Override // y97
    public final void n() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            MediaController.x().Q(qh7Var);
            return;
        }
        f3c f3cVar = this.g;
        if (f3cVar.d != 0) {
            q(jz6.q(new StringBuilder(), f3cVar.d, "_0"), null);
        }
    }

    @Override // y97
    public final void q(String str, Bundle bundle) {
        f3c f3cVar = this.g;
        ma7 ma7Var = f3cVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) f3cVar.j.f(parseLong);
                if (arrayList == null) {
                    f3cVar.e(new gob(this, str, bundle, (byte) 9), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) f3cVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                f3cVar.d = parseLong;
                cq7.w1(f3cVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.x().m0(arrayList, (qh7) arrayList.get(parseInt), 0L, false, null, 0L);
                ma7Var.w0(arrayList2);
                if (im3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) f3cVar.h.f(parseLong);
                    ((z97) ma7Var.b).a.setQueueTitle(user != null ? h03.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) f3cVar.i.f(-parseLong);
                    ((z97) ma7Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override // y97
    public final void t(String str) {
        String str2;
        f3c f3cVar = this.g;
        ArrayList arrayList = f3cVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (im3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) f3cVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) f3cVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // y97
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
