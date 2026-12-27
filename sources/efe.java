// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class efe {
    public final Activity a;
    public final int b;
    public final vz4 c;
    public final String d;
    public final TL_fragment.TL_collectibleInfo e;
    public final bqd f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final TLRPC.User k;
    public boolean l;
    public yee m;
    public vvd n;
    public w51 o;
    public boolean p;

    public efe(Activity activity, int i, vz4 vz4Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, bqd bqdVar) {
        this.a = activity;
        this.b = i;
        this.c = vz4Var;
        this.d = str;
        this.e = tL_collectibleInfo;
        this.f = bqdVar;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        this.j = peer == null ? 0L : cm3.n(peer);
        wp7 w1 = wp7.w1(i);
        ArrayList arrayList = w1.y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (cm3.y(dialog.id)) {
                b(w1.O0(Long.valueOf(-dialog.id)));
            }
        }
        long j = this.j;
        if (j < 0) {
            TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
            if (O0 == null || this.g.contains(O0) || this.h.contains(O0)) {
                return;
            }
            (xg2.V(O0) ? this.g : this.h).add(0, O0);
            return;
        }
        if (j <= 0 || j == aee.h(i).e()) {
            return;
        }
        TLRPC.User b2 = w1.b2(Long.valueOf(this.j));
        if (b2 == null || !b2.bot) {
            this.k = b2;
        } else {
            this.i.add(b2);
        }
    }

    public final void a(bfe bfeVar) {
        ArrayList arrayList = bfeVar.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(wp7.w1(this.b).O0(Long.valueOf(((TLRPC.Chat) obj).id)));
        }
        ArrayList arrayList2 = bfeVar.b;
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
        if (chat == null || !xg2.T(chat) || xg2.r0(chat) || !xg2.t0(chat) || xg2.p0(chat)) {
            return;
        }
        if (chat.creator || chat.admin_rights != null) {
            ArrayList arrayList = xg2.V(chat) ? this.g : this.h;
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
