// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rmb extends hy6 {
    public final /* synthetic */ smb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rmb(smb smbVar) {
        super((byte) 1);
        this.g = smbVar;
    }

    @Override // hy6
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // hy6
    public final void G(long j) {
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null) {
            MediaController.z().l0(y57Var, (float) ((j / 1000.0d) / y57Var.L0()));
        }
    }

    @Override // hy6
    public final void M(int i) {
        kha.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        gl.d3(new ibb(this, (byte) 15));
    }

    @Override // hy6
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != kha.J0) {
            MediaController.z().o0(z ? 2 : 0);
        }
        this.g.b.v0(kha.J0 ? 1 : 0);
        gl.d3(new ibb(this, (byte) 15));
    }

    @Override // hy6
    public final void S() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var == null || !y57Var.I3()) {
            return;
        }
        MediaController.z().Y(false);
    }

    @Override // hy6
    public final void V() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var == null || !y57Var.I3()) {
            return;
        }
        MediaController.z().Z();
    }

    @Override // hy6
    public final void Y(long j) {
        MediaController.z().X((int) j);
    }

    @Override // hy6
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        smb smbVar = this.g;
        if (equals) {
            kha.D((kha.O0 + 1) % 3);
            smbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.z().o0(kha.J0 ? 0 : 2);
            smbVar.b.v0(kha.J0 ? 1 : 0);
        }
    }

    @Override // hy6
    public final void k() {
        MediaController.z().V(MediaController.z().v0, true);
    }

    @Override // hy6
    public final void n() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null) {
            MediaController.z().W(y57Var);
            return;
        }
        smb smbVar = this.g;
        if (smbVar.d != 0) {
            q(uv6.p(new StringBuilder(), smbVar.d, "_0"), null);
        }
    }

    @Override // hy6
    public final void q(String str, Bundle bundle) {
        smb smbVar = this.g;
        vy6 vy6Var = smbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) smbVar.j.f(parseLong);
                if (arrayList == null) {
                    smbVar.e(new dva(this, str, bundle, (byte) 25), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) smbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                smbVar.d = parseLong;
                ce7.s1(smbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.z().r0(arrayList, (y57) arrayList.get(parseInt), 0L, false, null, 0L);
                vy6Var.t0(arrayList2);
                if (fg3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) smbVar.h.f(parseLong);
                    ((iy6) vy6Var.b).a.setQueueTitle(user != null ? uv2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) smbVar.i.f(-parseLong);
                    ((iy6) vy6Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override // hy6
    public final void t(String str) {
        String str2;
        smb smbVar = this.g;
        ArrayList arrayList = smbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (fg3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) smbVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) smbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // hy6
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
