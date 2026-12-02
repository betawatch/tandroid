// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hpb extends g07 {
    public final /* synthetic */ ipb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpb(ipb ipbVar) {
        super((byte) 1);
        this.g = ipbVar;
    }

    @Override // g07
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // g07
    public final void G(long j) {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            MediaController.z().k0(z77Var, (float) ((j / 1000.0d) / z77Var.L0()));
        }
    }

    @Override // g07
    public final void M(int i) {
        wja.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        gl.d3(new pbb(this, (byte) 20));
    }

    @Override // g07
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != wja.J0) {
            MediaController.z().n0(z ? 2 : 0);
        }
        this.g.b.w0(wja.J0 ? 1 : 0);
        gl.d3(new pbb(this, (byte) 20));
    }

    @Override // g07
    public final void S() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null || !z77Var.I3()) {
            return;
        }
        MediaController.z().X(false);
    }

    @Override // g07
    public final void V() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null || !z77Var.I3()) {
            return;
        }
        MediaController.z().Y();
    }

    @Override // g07
    public final void Y(long j) {
        MediaController.z().W((int) j);
    }

    @Override // g07
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        ipb ipbVar = this.g;
        if (equals) {
            wja.D((wja.O0 + 1) % 3);
            ipbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.z().n0(wja.J0 ? 0 : 2);
            ipbVar.b.w0(wja.J0 ? 1 : 0);
        }
    }

    @Override // g07
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override // g07
    public final void n() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            MediaController.z().V(z77Var);
            return;
        }
        ipb ipbVar = this.g;
        if (ipbVar.d != 0) {
            q(rw6.q(new StringBuilder(), ipbVar.d, "_0"), null);
        }
    }

    @Override // g07
    public final void q(String str, Bundle bundle) {
        ipb ipbVar = this.g;
        u07 u07Var = ipbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) ipbVar.j.f(parseLong);
                if (arrayList == null) {
                    ipbVar.e(new qxa(this, str, bundle, (byte) 25), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) ipbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                ipbVar.d = parseLong;
                fg7.s1(ipbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.z().q0(arrayList, (z77) arrayList.get(parseInt), 0L, false, null, 0L);
                u07Var.u0(arrayList2);
                if (bh3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) ipbVar.h.f(parseLong);
                    ((h07) u07Var.b).a.setQueueTitle(user != null ? pw2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) ipbVar.i.f(-parseLong);
                    ((h07) u07Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override // g07
    public final void t(String str) {
        String str2;
        ipb ipbVar = this.g;
        ArrayList arrayList = ipbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (bh3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) ipbVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) ipbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // g07
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
