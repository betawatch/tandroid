// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class iub extends i37 {
    public final /* synthetic */ jub g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iub(jub jubVar) {
        super((byte) 1);
        this.g = jubVar;
    }

    @Override // i37
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // i37
    public final void G(long j) {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null) {
            MediaController.y().f0(bb7Var, (float) ((j / 1000.0d) / bb7Var.M0()));
        }
    }

    @Override // i37
    public final void M(int i) {
        hoa.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        bm.f3(new fub(this, (byte) 1));
    }

    @Override // i37
    public final void P(int i) {
        boolean z = i == 1 || i == 2;
        if (z != hoa.J0) {
            MediaController.y().j0(z ? 2 : 0);
        }
        this.g.b.r0(hoa.J0 ? 1 : 0);
        bm.f3(new fub(this, (byte) 1));
    }

    @Override // i37
    public final void S() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var == null || !bb7Var.K3()) {
            return;
        }
        MediaController.y().S(false);
    }

    @Override // i37
    public final void V() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var == null || !bb7Var.K3()) {
            return;
        }
        MediaController.y().T();
    }

    @Override // i37
    public final void Y(long j) {
        MediaController.y().R((int) j);
    }

    @Override // i37
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        jub jubVar = this.g;
        if (equals) {
            hoa.D((hoa.O0 + 1) % 3);
            jubVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.y().j0(hoa.J0 ? 0 : 2);
            jubVar.b.r0(hoa.J0 ? 1 : 0);
        }
    }

    @Override // i37
    public final void k() {
        MediaController.y().P(MediaController.y().v0, true);
    }

    @Override // i37
    public final void n() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null) {
            MediaController.y().Q(bb7Var);
            return;
        }
        jub jubVar = this.g;
        if (jubVar.d != 0) {
            q(e37.p(new StringBuilder(), jubVar.d, "_0"), null);
        }
    }

    @Override // i37
    public final void q(String str, Bundle bundle) {
        jub jubVar = this.g;
        w37 w37Var = jubVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) jubVar.j.f(parseLong);
                if (arrayList == null) {
                    jubVar.e(new hub(this, str, bundle, (byte) 0), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) jubVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                jubVar.d = parseLong;
                mj7.s1(jubVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.y().m0(arrayList, (bb7) arrayList.get(parseInt), 0L, false, null, 0L);
                w37Var.p0(arrayList2);
                if (si3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) jubVar.h.f(parseLong);
                    ((j37) w37Var.b).a.setQueueTitle(user != null ? by2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) jubVar.i.f(-parseLong);
                    ((j37) w37Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // i37
    public final void t(String str) {
        String str2;
        jub jubVar = this.g;
        ArrayList arrayList = jubVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (si3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) jubVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) jubVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // i37
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
