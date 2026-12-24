// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qwb extends n47 {
    public final /* synthetic */ rwb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwb(rwb rwbVar) {
        super((byte) 1);
        this.g = rwbVar;
    }

    @Override // n47
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // n47
    public final void G(long j) {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            MediaController.y().f0(fc7Var, (float) ((j / 1000.0d) / fc7Var.P0()));
        }
    }

    @Override // n47
    public final void M(int i) {
        hqa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        bm.g3(new mcb(this, (byte) 29));
    }

    @Override // n47
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != hqa.K0) {
            MediaController.y().j0(z ? 2 : 0);
        }
        this.g.b.w0(hqa.K0 ? 1 : 0);
        bm.g3(new mcb(this, (byte) 29));
    }

    @Override // n47
    public final void S() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null || !fc7Var.S3()) {
            return;
        }
        MediaController.y().S(false);
    }

    @Override // n47
    public final void V() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null || !fc7Var.S3()) {
            return;
        }
        MediaController.y().T();
    }

    @Override // n47
    public final void Y(long j) {
        MediaController.y().R((int) j);
    }

    @Override // n47
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        rwb rwbVar = this.g;
        if (equals) {
            hqa.F((hqa.P0 + 1) % 3);
            rwbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.y().j0(hqa.K0 ? 0 : 2);
            rwbVar.b.w0(hqa.K0 ? 1 : 0);
        }
    }

    @Override // n47
    public final void k() {
        MediaController.y().P(MediaController.y().v0, true);
    }

    @Override // n47
    public final void n() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            MediaController.y().Q(fc7Var);
            return;
        }
        rwb rwbVar = this.g;
        if (rwbVar.d != 0) {
            q(j47.p(new StringBuilder(), rwbVar.d, "_0"), null);
        }
    }

    @Override // n47
    public final void q(String str, Bundle bundle) {
        rwb rwbVar = this.g;
        b57 b57Var = rwbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) rwbVar.j.f(parseLong);
                if (arrayList == null) {
                    rwbVar.e(new djb(this, str, bundle, (byte) 8), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) rwbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                rwbVar.d = parseLong;
                pk7.u1(rwbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.y().m0(arrayList, (fc7) arrayList.get(parseInt), 0L, false, null, 0L);
                b57Var.t0(arrayList2);
                if (qi3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) rwbVar.h.f(parseLong);
                    ((o47) b57Var.b).a.setQueueTitle(user != null ? yx2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) rwbVar.i.f(-parseLong);
                    ((o47) b57Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // n47
    public final void t(String str) {
        String str2;
        rwb rwbVar = this.g;
        ArrayList arrayList = rwbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (qi3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) rwbVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) rwbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // n47
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
