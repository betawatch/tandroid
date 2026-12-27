// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class rq3 extends wde {
    public final int T;
    public final int U;
    public final boolean V;
    public final qq3 W;
    public final ArrayList X;
    public final ArrayList Y;
    public final ArrayList Z;
    public boolean a0;
    public boolean b0;
    public final SpannableStringBuilder c0;
    public int d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public int i0;
    public int j0;
    public String k0;
    public final nq3 l0;
    public boolean m0;
    public final eq3 n0;

    public rq3(oo9 oo9Var, Context context, int i, int i2, boolean z, krd krdVar) {
        super(oo9Var, context, i, 0, true, null, krdVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new nq3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new eq3(this, (byte) 1);
        this.w = new hc2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new qq3(i, new nq3(this, (byte) 1));
        this.c0 = an.I2(an.S2(qo6.M0(2131754130, null), -1, 0, new zg0(this, krdVar, context), null), true);
        O(false);
        q57.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        oo9 oo9Var = this.d;
        if (isEmpty) {
            if (!this.m0) {
                if (oo9Var != null) {
                    for (int i = 0; i < oo9Var.getChildCount(); i++) {
                        if (!(oo9Var.getChildAt(i) instanceof it4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        if (this.h0 && !this.f0 && oo9Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= oo9Var.getChildCount()) {
                    break;
                }
                if (!(oo9Var.getChildAt(i2) instanceof it4)) {
                    i2++;
                } else if (this.h0 && !this.f0 && !TextUtils.isEmpty(this.k0)) {
                    X(true);
                }
            }
        }
        this.m0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(boolean z) {
        this.f0 = true;
        int i = this.j0 + 1;
        this.j0 = i;
        sad sadVar = new sad();
        sadVar.broadcasts_only = false;
        int i2 = this.U;
        if (i2 != 0) {
            sadVar.flags |= 1;
            sadVar.folder_id = i2;
        }
        sadVar.q = this.k0;
        sadVar.limit = 25;
        sadVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.Z;
            if (!arrayList.isEmpty()) {
                vh7 vh7Var = (vh7) w50.g(1, arrayList);
                sadVar.offset_rate = this.i0;
                sadVar.offset_id = vh7Var.i1();
                if (vh7Var.k.peer_id == null) {
                    sadVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    sadVar.offset_peer = kq7.w1(i3).q1(vh7Var.k.peer_id);
                }
                an.i3(new fv1(this, i, sadVar, z, (byte) 3), !z ? 800L : 0L);
                if (z) {
                    this.g0 = true;
                    o1d o1dVar = new o1d();
                    o1dVar.limit = 30;
                    o1dVar.bots = true;
                    o1dVar.q = this.k0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(o1dVar, new oc((byte) 0), new vi2(this, o1dVar, (byte) 12));
                    return;
                }
                return;
            }
        }
        sadVar.offset_rate = 0;
        sadVar.offset_id = 0;
        sadVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
        an.i3(new fv1(this, i, sadVar, z, (byte) 3), !z ? 800L : 0L);
        if (z) {
        }
    }
}
