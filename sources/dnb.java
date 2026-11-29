// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dnb extends az6 {
    public final /* synthetic */ enb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnb(enb enbVar) {
        super((byte) 1);
        this.g = enbVar;
    }

    @Override // az6
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // az6
    public final void G(long j) {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            MediaController.z().k0(s67Var, (float) ((j / 1000.0d) / s67Var.L0()));
        }
    }

    @Override // az6
    public final void M(int i) {
        rha.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        hm.c3(new bab(this, (byte) 17));
    }

    @Override // az6
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != rha.J0) {
            MediaController.z().n0(z ? 2 : 0);
        }
        this.g.b.s0(rha.J0 ? 1 : 0);
        hm.c3(new bab(this, (byte) 17));
    }

    @Override // az6
    public final void S() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var == null || !s67Var.I3()) {
            return;
        }
        MediaController.z().X(false);
    }

    @Override // az6
    public final void V() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var == null || !s67Var.I3()) {
            return;
        }
        MediaController.z().Y();
    }

    @Override // az6
    public final void Y(long j) {
        MediaController.z().W((int) j);
    }

    @Override // az6
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        enb enbVar = this.g;
        if (equals) {
            rha.D((rha.O0 + 1) % 3);
            enbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.z().n0(rha.J0 ? 0 : 2);
            enbVar.b.s0(rha.J0 ? 1 : 0);
        }
    }

    @Override // az6
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override // az6
    public final void n() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            MediaController.z().V(s67Var);
            return;
        }
        enb enbVar = this.g;
        if (enbVar.d != 0) {
            q(ow6.p(new StringBuilder(), enbVar.d, "_0"), null);
        }
    }

    @Override // az6
    public final void q(String str, Bundle bundle) {
        enb enbVar = this.g;
        oz6 oz6Var = enbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) enbVar.j.f(parseLong);
                if (arrayList == null) {
                    enbVar.e(new kza(this, str, bundle, (byte) 19), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) enbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                enbVar.d = parseLong;
                ye7.t1(enbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.z().q0(arrayList, (s67) arrayList.get(parseInt), 0L, false, null, 0L);
                oz6Var.q0(arrayList2);
                if (fh3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) enbVar.h.f(parseLong);
                    ((bz6) oz6Var.b).a.setQueueTitle(user != null ? rw2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) enbVar.i.f(-parseLong);
                    ((bz6) oz6Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // az6
    public final void t(String str) {
        String str2;
        enb enbVar = this.g;
        ArrayList arrayList = enbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (fh3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) enbVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) enbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // az6
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
