// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class rn3 extends o4f {
    public final int T;
    public final int U;
    public final boolean V;
    public final qn3 W;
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
    public final nn3 l0;
    public boolean m0;
    public final en3 n0;

    public rn3(kf9 kf9Var, Context context, int i, int i2, boolean z, wie wieVar) {
        super(kf9Var, context, i, 0, true, null, wieVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new nn3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new en3(this, (byte) 1);
        this.w = new fa2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new qn3(i, new nn3(this, (byte) 1));
        this.c0 = nm.I2(nm.S2(ki6.M0(2131754130, null), -1, 0, new gg0(this, wieVar, context), null), true);
        O(false);
        sy6.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        kf9 kf9Var = this.d;
        if (isEmpty) {
            if (!this.m0) {
                if (kf9Var != null) {
                    for (int i = 0; i < kf9Var.getChildCount(); i++) {
                        if (!(kf9Var.getChildAt(i) instanceof kp4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        if (this.h0 && !this.f0 && kf9Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= kf9Var.getChildCount()) {
                    break;
                }
                if (!(kf9Var.getChildAt(i2) instanceof kp4)) {
                    i2++;
                } else if (this.h0 && !this.f0 && !TextUtils.isEmpty(this.k0)) {
                    X(true);
                }
            }
        }
        this.m0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(boolean z) {
        this.f0 = true;
        int i = this.j0 + 1;
        this.j0 = i;
        q2e q2eVar = new q2e();
        q2eVar.broadcasts_only = false;
        int i2 = this.U;
        if (i2 != 0) {
            q2eVar.flags |= 1;
            q2eVar.folder_id = i2;
        }
        q2eVar.q = this.k0;
        q2eVar.limit = 25;
        q2eVar.filter = new bgc((byte) 2);
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.Z;
            if (!arrayList.isEmpty()) {
                xa7 xa7Var = (xa7) h50.g(1, arrayList);
                q2eVar.offset_rate = this.i0;
                q2eVar.offset_id = xa7Var.j1();
                if (xa7Var.k.peer_id == null) {
                    q2eVar.offset_peer = new x5c();
                } else {
                    q2eVar.offset_peer = gj7.w1(i3).p1(xa7Var.k.peer_id);
                }
                nm.i3(new rt1(this, i, q2eVar, z, (byte) 3), !z ? 800L : 0L);
                if (z) {
                    this.g0 = true;
                    rtd rtdVar = new rtd();
                    rtdVar.limit = 30;
                    rtdVar.bots = true;
                    rtdVar.q = this.k0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(rtdVar, new lc((byte) 0), new jg2(this, rtdVar, (byte) 12));
                    return;
                }
                return;
            }
        }
        q2eVar.offset_rate = 0;
        q2eVar.offset_id = 0;
        q2eVar.offset_peer = new x5c();
        nm.i3(new rt1(this, i, q2eVar, z, (byte) 3), !z ? 800L : 0L);
        if (z) {
        }
    }
}
