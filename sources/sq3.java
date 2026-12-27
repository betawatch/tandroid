// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class sq3 extends kce {
    public final int T;
    public final int U;
    public final ArrayList V;
    public final ArrayList W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a0;
    public final ArrayList b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final ag3 i0;

    public sq3(pn9 pn9Var, Activity activity, int i, int i2) {
        super(pn9Var, activity, i, 0, false, null, null);
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        gea geaVar = (gea) this;
        this.i0 = new ag3(geaVar, (byte) 16);
        this.w = new gc2(geaVar, (byte) 20);
        this.T = i;
        this.U = i2;
        O(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(boolean z) {
        this.c0 = true;
        int i = this.g0 + 1;
        this.g0 = i;
        i9d i9dVar = new i9d();
        i9dVar.broadcasts_only = true;
        int i2 = this.U;
        if (i2 != 0) {
            i9dVar.flags |= 1;
            i9dVar.folder_id = i2;
        }
        i9dVar.q = this.h0;
        i9dVar.limit = 25;
        i9dVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.V;
            if (!arrayList.isEmpty()) {
                hh7 hh7Var = (hh7) w50.g(1, arrayList);
                i9dVar.offset_rate = this.f0;
                i9dVar.offset_id = hh7Var.i1();
                if (hh7Var.k.peer_id == null) {
                    i9dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    i9dVar.offset_peer = wp7.w1(i3).q1(hh7Var.k.peer_id);
                }
                an.i3(new ev1(this, i, i9dVar, z, (byte) 4), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    g0d g0dVar = new g0d();
                    g0dVar.limit = 20;
                    g0dVar.broadcasts = true;
                    g0dVar.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(g0dVar, new oc((byte) 0), new ui2(this, g0dVar, (byte) 13));
                    return;
                }
                return;
            }
        }
        i9dVar.offset_rate = 0;
        i9dVar.offset_id = 0;
        i9dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
        an.i3(new ev1(this, i, i9dVar, z, (byte) 4), !z ? 800L : 0L);
        if (z) {
        }
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = wp7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-((TLRPC.Dialog) obj).id));
            if (O0 != null && xg2.V(O0) && xg2.t0(O0) && !xg2.r0(O0)) {
                arrayList.add(O0);
                if (arrayList.size() >= 100) {
                    break;
                }
            }
        }
        ArrayList arrayList3 = this.b0;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
    }
}
