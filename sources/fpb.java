// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fpb extends h07 {
    public final /* synthetic */ gpb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpb(gpb gpbVar) {
        super((byte) 1);
        this.g = gpbVar;
    }

    @Override // h07
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // h07
    public final void G(long j) {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            MediaController.z().k0(a87Var, (float) ((j / 1000.0d) / a87Var.L0()));
        }
    }

    @Override // h07
    public final void M(int i) {
        vja.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        gl.d3(new ubb(this, (byte) 18));
    }

    @Override // h07
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != vja.J0) {
            MediaController.z().n0(z ? 2 : 0);
        }
        this.g.b.w0(vja.J0 ? 1 : 0);
        gl.d3(new ubb(this, (byte) 18));
    }

    @Override // h07
    public final void S() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var == null || !a87Var.I3()) {
            return;
        }
        MediaController.z().X(false);
    }

    @Override // h07
    public final void V() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var == null || !a87Var.I3()) {
            return;
        }
        MediaController.z().Y();
    }

    @Override // h07
    public final void Y(long j) {
        MediaController.z().W((int) j);
    }

    @Override // h07
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        gpb gpbVar = this.g;
        if (equals) {
            vja.D((vja.O0 + 1) % 3);
            gpbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.z().n0(vja.J0 ? 0 : 2);
            gpbVar.b.w0(vja.J0 ? 1 : 0);
        }
    }

    @Override // h07
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override // h07
    public final void n() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            MediaController.z().V(a87Var);
            return;
        }
        gpb gpbVar = this.g;
        if (gpbVar.d != 0) {
            q(sw6.q(new StringBuilder(), gpbVar.d, "_0"), null);
        }
    }

    @Override // h07
    public final void q(String str, Bundle bundle) {
        gpb gpbVar = this.g;
        v07 v07Var = gpbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) gpbVar.j.f(parseLong);
                if (arrayList == null) {
                    gpbVar.e(new pxa(this, str, bundle, (byte) 24), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) gpbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                gpbVar.d = parseLong;
                fg7.s1(gpbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.z().q0(arrayList, (a87) arrayList.get(parseInt), 0L, false, null, 0L);
                v07Var.u0(arrayList2);
                if (bh3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) gpbVar.h.f(parseLong);
                    ((i07) v07Var.b).a.setQueueTitle(user != null ? pw2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) gpbVar.i.f(-parseLong);
                    ((i07) v07Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override // h07
    public final void t(String str) {
        String str2;
        gpb gpbVar = this.g;
        ArrayList arrayList = gpbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (bh3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) gpbVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) gpbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // h07
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
