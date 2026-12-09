// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qsb extends v27 {
    public final /* synthetic */ rsb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsb(rsb rsbVar) {
        super((byte) 1);
        this.g = rsbVar;
    }

    @Override // v27
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // v27
    public final void G(long j) {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            MediaController.z().k0(pa7Var, (float) ((j / 1000.0d) / pa7Var.M0()));
        }
    }

    @Override // v27
    public final void M(int i) {
        bna.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        bm.f3(new psb(this, (byte) 0));
    }

    @Override // v27
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != bna.I0) {
            MediaController.z().n0(z ? 2 : 0);
        }
        this.g.b.w0(bna.I0 ? 1 : 0);
        bm.f3(new psb(this, (byte) 0));
    }

    @Override // v27
    public final void S() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var == null || !pa7Var.J3()) {
            return;
        }
        MediaController.z().X(false);
    }

    @Override // v27
    public final void V() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var == null || !pa7Var.J3()) {
            return;
        }
        MediaController.z().Y();
    }

    @Override // v27
    public final void Y(long j) {
        MediaController.z().W((int) j);
    }

    @Override // v27
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        rsb rsbVar = this.g;
        if (equals) {
            bna.D((bna.N0 + 1) % 3);
            rsbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.z().n0(bna.I0 ? 0 : 2);
            rsbVar.b.w0(bna.I0 ? 1 : 0);
        }
    }

    @Override // v27
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override // v27
    public final void n() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            MediaController.z().V(pa7Var);
            return;
        }
        rsb rsbVar = this.g;
        if (rsbVar.d != 0) {
            q(j07.p(new StringBuilder(), rsbVar.d, "_0"), null);
        }
    }

    @Override // v27
    public final void q(String str, Bundle bundle) {
        rsb rsbVar = this.g;
        j37 j37Var = rsbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) rsbVar.j.f(parseLong);
                if (arrayList == null) {
                    rsbVar.e(new n0b(this, str, bundle, (byte) 27), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) rsbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                rsbVar.d = parseLong;
                xi7.s1(rsbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.z().q0(arrayList, (pa7) arrayList.get(parseInt), 0L, false, null, 0L);
                j37Var.u0(arrayList2);
                if (gi3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) rsbVar.h.f(parseLong);
                    ((w27) j37Var.b).a.setQueueTitle(user != null ? sx2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) rsbVar.i.f(-parseLong);
                    ((w27) j37Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override // v27
    public final void t(String str) {
        String str2;
        rsb rsbVar = this.g;
        ArrayList arrayList = rsbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (gi3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) rsbVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) rsbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // v27
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
