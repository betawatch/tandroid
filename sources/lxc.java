// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lxc {
    public final Activity a;
    public final int b;
    public final c05 c;
    public final String d;
    public final TL_fragment.TL_collectibleInfo e;
    public final h8c f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final TLRPC.User k;
    public boolean l;
    public hxc m;
    public fxc n;
    public d61 o;
    public boolean p;

    public lxc(Activity activity, int i, c05 c05Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, h8c h8cVar) {
        this.a = activity;
        this.b = i;
        this.c = c05Var;
        this.d = str;
        this.e = tL_collectibleInfo;
        this.f = h8cVar;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        this.j = peer == null ? 0L : km3.n(peer);
        pq7 v1 = pq7.v1(i);
        ArrayList arrayList = v1.y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (km3.y(dialog.id)) {
                b(v1.N0(Long.valueOf(-dialog.id)));
            }
        }
        long j = this.j;
        if (j < 0) {
            TLRPC.Chat N0 = v1.N0(Long.valueOf(-j));
            if (N0 == null || this.g.contains(N0) || this.h.contains(N0)) {
                return;
            }
            (hh2.V(N0) ? this.g : this.h).add(0, N0);
            return;
        }
        if (j <= 0 || j == hwc.h(i).e()) {
            return;
        }
        TLRPC.User a2 = v1.a2(Long.valueOf(this.j));
        if (a2 == null || !a2.bot) {
            this.k = a2;
        } else {
            this.i.add(a2);
        }
    }

    public final void a(ixc ixcVar) {
        ArrayList arrayList = ixcVar.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(pq7.v1(this.b).N0(Long.valueOf(((TLRPC.Chat) obj).id)));
        }
        ArrayList arrayList2 = ixcVar.b;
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
        if (chat == null || !hh2.T(chat) || hh2.r0(chat) || !hh2.t0(chat) || hh2.p0(chat)) {
            return;
        }
        if (chat.creator || chat.admin_rights != null) {
            ArrayList arrayList = hh2.V(chat) ? this.g : this.h;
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
