// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class tq3 extends wde {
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
    public final bg3 i0;

    public tq3(oo9 oo9Var, Activity activity, int i, int i2) {
        super(oo9Var, activity, i, 0, false, null, null);
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        ffa ffaVar = (ffa) this;
        this.i0 = new bg3(ffaVar, (byte) 16);
        this.w = new hc2(ffaVar, (byte) 20);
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
        sad sadVar = new sad();
        sadVar.broadcasts_only = true;
        int i2 = this.U;
        if (i2 != 0) {
            sadVar.flags |= 1;
            sadVar.folder_id = i2;
        }
        sadVar.q = this.h0;
        sadVar.limit = 25;
        sadVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.V;
            if (!arrayList.isEmpty()) {
                vh7 vh7Var = (vh7) w50.g(1, arrayList);
                sadVar.offset_rate = this.f0;
                sadVar.offset_id = vh7Var.i1();
                if (vh7Var.k.peer_id == null) {
                    sadVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    sadVar.offset_peer = kq7.w1(i3).q1(vh7Var.k.peer_id);
                }
                an.i3(new fv1(this, i, sadVar, z, (byte) 4), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    o1d o1dVar = new o1d();
                    o1dVar.limit = 20;
                    o1dVar.broadcasts = true;
                    o1dVar.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(o1dVar, new oc((byte) 0), new vi2(this, o1dVar, (byte) 13));
                    return;
                }
                return;
            }
        }
        sadVar.offset_rate = 0;
        sadVar.offset_id = 0;
        sadVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
        an.i3(new fv1(this, i, sadVar, z, (byte) 4), !z ? 800L : 0L);
        if (z) {
        }
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = kq7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-((TLRPC.Dialog) obj).id));
            if (O0 != null && yg2.V(O0) && yg2.t0(O0) && !yg2.r0(O0)) {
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
