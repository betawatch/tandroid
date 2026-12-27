// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class qq3 extends kce {
    public final int T;
    public final int U;
    public final boolean V;
    public final pq3 W;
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
    public final mq3 l0;
    public boolean m0;
    public final dq3 n0;

    public qq3(pn9 pn9Var, Context context, int i, int i2, boolean z, bqd bqdVar) {
        super(pn9Var, context, i, 0, true, null, bqdVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new mq3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new dq3(this, (byte) 1);
        this.w = new gc2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new pq3(i, new mq3(this, (byte) 1));
        this.c0 = an.I2(an.S2(oo6.M0(2131754130, null), -1, 0, new zg0(this, bqdVar, context), null), true);
        O(false);
        c57.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        pn9 pn9Var = this.d;
        if (isEmpty) {
            if (!this.m0) {
                if (pn9Var != null) {
                    for (int i = 0; i < pn9Var.getChildCount(); i++) {
                        if (!(pn9Var.getChildAt(i) instanceof ht4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        if (this.h0 && !this.f0 && pn9Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= pn9Var.getChildCount()) {
                    break;
                }
                if (!(pn9Var.getChildAt(i2) instanceof ht4)) {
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
        i9d i9dVar = new i9d();
        i9dVar.broadcasts_only = false;
        int i2 = this.U;
        if (i2 != 0) {
            i9dVar.flags |= 1;
            i9dVar.folder_id = i2;
        }
        i9dVar.q = this.k0;
        i9dVar.limit = 25;
        i9dVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.Z;
            if (!arrayList.isEmpty()) {
                hh7 hh7Var = (hh7) w50.g(1, arrayList);
                i9dVar.offset_rate = this.i0;
                i9dVar.offset_id = hh7Var.i1();
                if (hh7Var.k.peer_id == null) {
                    i9dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    i9dVar.offset_peer = wp7.w1(i3).q1(hh7Var.k.peer_id);
                }
                an.i3(new ev1(this, i, i9dVar, z, (byte) 3), !z ? 800L : 0L);
                if (z) {
                    this.g0 = true;
                    g0d g0dVar = new g0d();
                    g0dVar.limit = 30;
                    g0dVar.bots = true;
                    g0dVar.q = this.k0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(g0dVar, new oc((byte) 0), new ui2(this, g0dVar, (byte) 12));
                    return;
                }
                return;
            }
        }
        i9dVar.offset_rate = 0;
        i9dVar.offset_id = 0;
        i9dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
        an.i3(new ev1(this, i, i9dVar, z, (byte) 3), !z ? 800L : 0L);
        if (z) {
        }
    }
}
