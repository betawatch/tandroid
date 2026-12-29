// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class un3 extends f8f {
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
    public final fd3 i0;

    public un3(ch9 ch9Var, Activity activity, int i, int i2) {
        super(ch9Var, activity, i, 0, false, null, null);
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        g7a g7aVar = (g7a) this;
        this.i0 = new fd3(g7aVar, (byte) 16);
        this.w = new ga2(g7aVar, (byte) 20);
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
        n5e n5eVar = new n5e();
        n5eVar.broadcasts_only = true;
        int i2 = this.U;
        if (i2 != 0) {
            n5eVar.flags |= 1;
            n5eVar.folder_id = i2;
        }
        n5eVar.q = this.h0;
        n5eVar.limit = 25;
        n5eVar.filter = new tic((byte) 2);
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.V;
            if (!arrayList.isEmpty()) {
                dc7 dc7Var = (dc7) h50.g(1, arrayList);
                n5eVar.offset_rate = this.f0;
                n5eVar.offset_id = dc7Var.j1();
                if (dc7Var.k.peer_id == null) {
                    n5eVar.offset_peer = new o8c();
                } else {
                    n5eVar.offset_peer = mk7.w1(i3).p1(dc7Var.k.peer_id);
                }
                nm.i3(new tt1(this, i, n5eVar, z, (byte) 4), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    mwd mwdVar = new mwd();
                    mwdVar.limit = 20;
                    mwdVar.broadcasts = true;
                    mwdVar.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(mwdVar, new lc((byte) 0), new kg2(this, mwdVar, (byte) 13));
                    return;
                }
                return;
            }
        }
        n5eVar.offset_rate = 0;
        n5eVar.offset_id = 0;
        n5eVar.offset_peer = new o8c();
        nm.i3(new tt1(this, i, n5eVar, z, (byte) 4), !z ? 800L : 0L);
        if (z) {
        }
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = mk7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-((g0c) obj).id));
            if (O0 != null && qe2.V(O0) && qe2.t0(O0) && !qe2.r0(O0)) {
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
