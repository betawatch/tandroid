// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cpc {
    public final Activity a;
    public final int b;
    public final cv4 c;
    public final String d;
    public final TL_fragment.TL_collectibleInfo e;
    public final k0c f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final TLRPC.User k;
    public boolean l;
    public yoc m;
    public pfc n;
    public j41 o;
    public boolean p;

    public cpc(Activity activity, int i, cv4 cv4Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, k0c k0cVar) {
        this.a = activity;
        this.b = i;
        this.c = cv4Var;
        this.d = str;
        this.e = tL_collectibleInfo;
        this.f = k0cVar;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        this.j = peer == null ? 0L : qi3.n(peer);
        pk7 u1 = pk7.u1(i);
        ArrayList arrayList = u1.y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (qi3.y(dialog.id)) {
                b(u1.M0(Long.valueOf(-dialog.id)));
            }
        }
        long j = this.j;
        if (j < 0) {
            TLRPC.Chat M0 = u1.M0(Long.valueOf(-j));
            if (M0 == null || this.g.contains(M0) || this.h.contains(M0)) {
                return;
            }
            (bf2.V(M0) ? this.g : this.h).add(0, M0);
            return;
        }
        if (j <= 0 || j == znc.h(i).e()) {
            return;
        }
        TLRPC.User Z1 = u1.Z1(Long.valueOf(this.j));
        if (Z1 == null || !Z1.bot) {
            this.k = Z1;
        } else {
            this.i.add(Z1);
        }
    }

    public final void a(zoc zocVar) {
        ArrayList arrayList = zocVar.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(pk7.u1(this.b).M0(Long.valueOf(((TLRPC.Chat) obj).id)));
        }
        ArrayList arrayList2 = zocVar.b;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            TLRPC.User user = (TLRPC.User) obj2;
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            boolean z = false;
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                z |= ((TLRPC.User) obj3).id == user.id;
            }
            if (!z) {
                arrayList3.add(user);
            }
        }
    }

    public final void b(TLRPC.Chat chat) {
        if (chat == null || !bf2.T(chat) || bf2.r0(chat) || !bf2.t0(chat) || bf2.p0(chat)) {
            return;
        }
        if (chat.creator || chat.admin_rights != null) {
            ArrayList arrayList = bf2.V(chat) ? this.g : this.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((TLRPC.Chat) obj).id == chat.id) {
                    return;
                }
            }
            arrayList.add(chat);
        }
    }
}
