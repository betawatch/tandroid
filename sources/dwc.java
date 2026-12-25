// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dwc {
    public final Activity a;
    public final int b;
    public final a05 c;
    public final String d;
    public final TL_fragment.TL_collectibleInfo e;
    public final z6c f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final TLRPC.User k;
    public boolean l;
    public wvc m;
    public wbc n;
    public b61 o;
    public boolean p;

    public dwc(Activity activity, int i, a05 a05Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, z6c z6cVar) {
        this.a = activity;
        this.b = i;
        this.c = a05Var;
        this.d = str;
        this.e = tL_collectibleInfo;
        this.f = z6cVar;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        this.j = peer == null ? 0L : im3.n(peer);
        cq7 w1 = cq7.w1(i);
        ArrayList arrayList = w1.y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (im3.y(dialog.id)) {
                b(w1.O0(Long.valueOf(-dialog.id)));
            }
        }
        long j = this.j;
        if (j < 0) {
            TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
            if (O0 == null || this.g.contains(O0) || this.h.contains(O0)) {
                return;
            }
            (fh2.V(O0) ? this.g : this.h).add(0, O0);
            return;
        }
        if (j <= 0 || j == yuc.h(i).e()) {
            return;
        }
        TLRPC.User b2 = w1.b2(Long.valueOf(this.j));
        if (b2 == null || !b2.bot) {
            this.k = b2;
        } else {
            this.i.add(b2);
        }
    }

    public final void a(awc awcVar) {
        ArrayList arrayList = awcVar.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(cq7.w1(this.b).O0(Long.valueOf(((TLRPC.Chat) obj).id)));
        }
        ArrayList arrayList2 = awcVar.b;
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
        if (chat == null || !fh2.T(chat) || fh2.r0(chat) || !fh2.t0(chat) || fh2.p0(chat)) {
            return;
        }
        if (chat.creator || chat.admin_rights != null) {
            ArrayList arrayList = fh2.V(chat) ? this.g : this.h;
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
