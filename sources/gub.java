// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gub extends h37 {
    public final /* synthetic */ hub g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gub(hub hubVar) {
        super((byte) 1);
        this.g = hubVar;
    }

    @Override // h37
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // h37
    public final void G(long j) {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null) {
            MediaController.y().f0(ab7Var, (float) ((j / 1000.0d) / ab7Var.M0()));
        }
    }

    @Override // h37
    public final void M(int i) {
        goa.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        bm.f3(new cub(this, (byte) 1));
    }

    @Override // h37
    public final void P(int i) {
        boolean z = i == 1 || i == 2;
        if (z != goa.J0) {
            MediaController.y().j0(z ? 2 : 0);
        }
        this.g.b.r0(goa.J0 ? 1 : 0);
        bm.f3(new cub(this, (byte) 1));
    }

    @Override // h37
    public final void S() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var == null || !ab7Var.K3()) {
            return;
        }
        MediaController.y().S(false);
    }

    @Override // h37
    public final void V() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var == null || !ab7Var.K3()) {
            return;
        }
        MediaController.y().T();
    }

    @Override // h37
    public final void Y(long j) {
        MediaController.y().R((int) j);
    }

    @Override // h37
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        hub hubVar = this.g;
        if (equals) {
            goa.D((goa.O0 + 1) % 3);
            hubVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.y().j0(goa.J0 ? 0 : 2);
            hubVar.b.r0(goa.J0 ? 1 : 0);
        }
    }

    @Override // h37
    public final void k() {
        MediaController.y().P(MediaController.y().v0, true);
    }

    @Override // h37
    public final void n() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null) {
            MediaController.y().Q(ab7Var);
            return;
        }
        hub hubVar = this.g;
        if (hubVar.d != 0) {
            q(d37.p(new StringBuilder(), hubVar.d, "_0"), null);
        }
    }

    @Override // h37
    public final void q(String str, Bundle bundle) {
        hub hubVar = this.g;
        v37 v37Var = hubVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            byte b = 0;
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) hubVar.j.f(parseLong);
                if (arrayList == null) {
                    hubVar.e(new fub(this, str, bundle, b), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) hubVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                hubVar.d = parseLong;
                lj7.s1(hubVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.y().m0(arrayList, (ab7) arrayList.get(parseInt), 0L, false, null, 0L);
                v37Var.p0(arrayList2);
                if (si3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) hubVar.h.f(parseLong);
                    ((i37) v37Var.b).a.setQueueTitle(user != null ? by2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) hubVar.i.f(-parseLong);
                    ((i37) v37Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    @Override // h37
    public final void t(String str) {
        String str2;
        hub hubVar = this.g;
        ArrayList arrayList = hubVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (si3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) hubVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) hubVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // h37
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
