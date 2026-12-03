// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class aqb extends a17 {
    public final /* synthetic */ bqb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aqb(bqb bqbVar) {
        super((byte) 1);
        this.g = bqbVar;
    }

    @Override // a17
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // a17
    public final void G(long j) {
        t87 t87Var = MediaController.y().v0;
        if (t87Var != null) {
            MediaController.y().j0(t87Var, (float) ((j / 1000.0d) / t87Var.L0()));
        }
    }

    @Override // a17
    public final void M(int i) {
        mka.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        ol.d3(new ocb(this, (byte) 18));
    }

    @Override // a17
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != mka.I0) {
            MediaController.y().m0(z ? 2 : 0);
        }
        this.g.b.x0(mka.I0 ? 1 : 0);
        ol.d3(new ocb(this, (byte) 18));
    }

    @Override // a17
    public final void S() {
        t87 t87Var = MediaController.y().v0;
        if (t87Var == null || !t87Var.I3()) {
            return;
        }
        MediaController.y().W(false);
    }

    @Override // a17
    public final void V() {
        t87 t87Var = MediaController.y().v0;
        if (t87Var == null || !t87Var.I3()) {
            return;
        }
        MediaController.y().X();
    }

    @Override // a17
    public final void Y(long j) {
        MediaController.y().V((int) j);
    }

    @Override // a17
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        bqb bqbVar = this.g;
        if (equals) {
            mka.D((mka.N0 + 1) % 3);
            bqbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.y().m0(mka.I0 ? 0 : 2);
            bqbVar.b.x0(mka.I0 ? 1 : 0);
        }
    }

    @Override // a17
    public final void k() {
        MediaController.y().T(MediaController.y().v0, true);
    }

    @Override // a17
    public final void n() {
        t87 t87Var = MediaController.y().v0;
        if (t87Var != null) {
            MediaController.y().U(t87Var);
            return;
        }
        bqb bqbVar = this.g;
        if (bqbVar.d != 0) {
            q(ny6.p(new StringBuilder(), bqbVar.d, "_0"), null);
        }
    }

    @Override // a17
    public final void q(String str, Bundle bundle) {
        bqb bqbVar = this.g;
        o17 o17Var = bqbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) bqbVar.j.f(parseLong);
                if (arrayList == null) {
                    bqbVar.e(new jya(this, str, bundle, (byte) 25), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) bqbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                bqbVar.d = parseLong;
                zg7.s1(bqbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.y().p0(arrayList, (t87) arrayList.get(parseInt), 0L, false, null, 0L);
                o17Var.v0(arrayList2);
                if (uh3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) bqbVar.h.f(parseLong);
                    ((b17) o17Var.b).a.setQueueTitle(user != null ? ix2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) bqbVar.i.f(-parseLong);
                    ((b17) o17Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // a17
    public final void t(String str) {
        String str2;
        bqb bqbVar = this.g;
        ArrayList arrayList = bqbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (uh3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) bqbVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) bqbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // a17
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
