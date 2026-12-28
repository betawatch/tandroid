// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class tn3 extends o4f {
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
    public final ed3 i0;

    public tn3(kf9 kf9Var, Activity activity, int i, int i2) {
        super(kf9Var, activity, i, 0, false, null, null);
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        k5a k5aVar = (k5a) this;
        this.i0 = new ed3(k5aVar, (byte) 16);
        this.w = new fa2(k5aVar, (byte) 20);
        this.T = i;
        this.U = i2;
        O(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(boolean z) {
        this.c0 = true;
        int i = this.g0 + 1;
        this.g0 = i;
        q2e q2eVar = new q2e();
        q2eVar.broadcasts_only = true;
        int i2 = this.U;
        if (i2 != 0) {
            q2eVar.flags |= 1;
            q2eVar.folder_id = i2;
        }
        q2eVar.q = this.h0;
        q2eVar.limit = 25;
        q2eVar.filter = new bgc((byte) 2);
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.V;
            if (!arrayList.isEmpty()) {
                xa7 xa7Var = (xa7) h50.g(1, arrayList);
                q2eVar.offset_rate = this.f0;
                q2eVar.offset_id = xa7Var.j1();
                if (xa7Var.k.peer_id == null) {
                    q2eVar.offset_peer = new x5c();
                } else {
                    q2eVar.offset_peer = gj7.w1(i3).p1(xa7Var.k.peer_id);
                }
                nm.i3(new rt1(this, i, q2eVar, z, (byte) 4), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    rtd rtdVar = new rtd();
                    rtdVar.limit = 20;
                    rtdVar.broadcasts = true;
                    rtdVar.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(rtdVar, new lc((byte) 0), new jg2(this, rtdVar, (byte) 13));
                    return;
                }
                return;
            }
        }
        q2eVar.offset_rate = 0;
        q2eVar.offset_id = 0;
        q2eVar.offset_peer = new x5c();
        nm.i3(new rt1(this, i, q2eVar, z, (byte) 4), !z ? 800L : 0L);
        if (z) {
        }
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = gj7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            tub O0 = gj7.w1(i).O0(Long.valueOf(-((yxb) obj).id));
            if (O0 != null && pe2.V(O0) && pe2.t0(O0) && !pe2.r0(O0)) {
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
