// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nrb extends l17 {
    public final /* synthetic */ orb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nrb(orb orbVar) {
        super((byte) 1);
        this.g = orbVar;
    }

    @Override // l17
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // l17
    public final void G(long j) {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            MediaController.z().k0(e97Var, (float) ((j / 1000.0d) / e97Var.M0()));
        }
    }

    @Override // l17
    public final void M(int i) {
        tla.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        pl.e3(new icb(this, (byte) 24));
    }

    @Override // l17
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != tla.I0) {
            MediaController.z().n0(z ? 2 : 0);
        }
        this.g.b.x0(tla.I0 ? 1 : 0);
        pl.e3(new icb(this, (byte) 24));
    }

    @Override // l17
    public final void S() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null || !e97Var.J3()) {
            return;
        }
        MediaController.z().X(false);
    }

    @Override // l17
    public final void V() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null || !e97Var.J3()) {
            return;
        }
        MediaController.z().Y();
    }

    @Override // l17
    public final void Y(long j) {
        MediaController.z().W((int) j);
    }

    @Override // l17
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        orb orbVar = this.g;
        if (equals) {
            tla.D((tla.N0 + 1) % 3);
            orbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.z().n0(tla.I0 ? 0 : 2);
            orbVar.b.x0(tla.I0 ? 1 : 0);
        }
    }

    @Override // l17
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override // l17
    public final void n() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            MediaController.z().V(e97Var);
            return;
        }
        orb orbVar = this.g;
        if (orbVar.d != 0) {
            q(wx6.q(new StringBuilder(), orbVar.d, "_0"), null);
        }
    }

    @Override // l17
    public final void q(String str, Bundle bundle) {
        orb orbVar = this.g;
        z17 z17Var = orbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) orbVar.j.f(parseLong);
                if (arrayList == null) {
                    orbVar.e(new mza(this, str, bundle, (byte) 27), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) orbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                orbVar.d = parseLong;
                kh7.s1(orbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.z().q0(arrayList, (e97) arrayList.get(parseInt), 0L, false, null, 0L);
                z17Var.v0(arrayList2);
                if (uh3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) orbVar.h.f(parseLong);
                    ((m17) z17Var.b).a.setQueueTitle(user != null ? ix2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) orbVar.i.f(-parseLong);
                    ((m17) z17Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override // l17
    public final void t(String str) {
        String str2;
        orb orbVar = this.g;
        ArrayList arrayList = orbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (uh3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) orbVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) orbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // l17
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
