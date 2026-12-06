// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class urb extends r17 {
    public final /* synthetic */ vrb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public urb(vrb vrbVar) {
        super((byte) 1);
        this.g = vrbVar;
    }

    @Override // r17
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // r17
    public final void G(long j) {
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            MediaController.z().k0(k97Var, (float) ((j / 1000.0d) / k97Var.M0()));
        }
    }

    @Override // r17
    public final void M(int i) {
        fma.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        ul.e3(new rcb(this, (byte) 24));
    }

    @Override // r17
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != fma.I0) {
            MediaController.z().n0(z ? 2 : 0);
        }
        this.g.b.v0(fma.I0 ? 1 : 0);
        ul.e3(new rcb(this, (byte) 24));
    }

    @Override // r17
    public final void S() {
        k97 k97Var = MediaController.z().v0;
        if (k97Var == null || !k97Var.J3()) {
            return;
        }
        MediaController.z().X(false);
    }

    @Override // r17
    public final void V() {
        k97 k97Var = MediaController.z().v0;
        if (k97Var == null || !k97Var.J3()) {
            return;
        }
        MediaController.z().Y();
    }

    @Override // r17
    public final void Y(long j) {
        MediaController.z().W((int) j);
    }

    @Override // r17
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        vrb vrbVar = this.g;
        if (equals) {
            fma.D((fma.N0 + 1) % 3);
            vrbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.z().n0(fma.I0 ? 0 : 2);
            vrbVar.b.v0(fma.I0 ? 1 : 0);
        }
    }

    @Override // r17
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override // r17
    public final void n() {
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            MediaController.z().V(k97Var);
            return;
        }
        vrb vrbVar = this.g;
        if (vrbVar.d != 0) {
            q(ez6.p(new StringBuilder(), vrbVar.d, "_0"), null);
        }
    }

    @Override // r17
    public final void q(String str, Bundle bundle) {
        vrb vrbVar = this.g;
        f27 f27Var = vrbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) vrbVar.j.f(parseLong);
                if (arrayList == null) {
                    vrbVar.e(new vza(this, str, bundle, (byte) 27), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) vrbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                vrbVar.d = parseLong;
                qh7.s1(vrbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.z().q0(arrayList, (k97) arrayList.get(parseInt), 0L, false, null, 0L);
                f27Var.t0(arrayList2);
                if (ai3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) vrbVar.h.f(parseLong);
                    ((s17) f27Var.b).a.setQueueTitle(user != null ? nx2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) vrbVar.i.f(-parseLong);
                    ((s17) f27Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override // r17
    public final void t(String str) {
        String str2;
        vrb vrbVar = this.g;
        ArrayList arrayList = vrbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (ai3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) vrbVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) vrbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // r17
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
