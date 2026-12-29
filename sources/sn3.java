// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class sn3 extends f8f {
    public final int T;
    public final int U;
    public final boolean V;
    public final rn3 W;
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
    public final on3 l0;
    public boolean m0;
    public final fn3 n0;

    public sn3(ch9 ch9Var, Context context, int i, int i2, boolean z, ule uleVar) {
        super(ch9Var, context, i, 0, true, null, uleVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new on3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new fn3(this, (byte) 1);
        this.w = new ga2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new rn3(i, new on3(this, (byte) 1));
        this.c0 = nm.I2(nm.S2(fj6.M0(2131754130, null), -1, 0, new gg0(this, uleVar, context), null), true);
        O(false);
        zz6.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        ch9 ch9Var = this.d;
        if (isEmpty) {
            if (!this.m0) {
                if (ch9Var != null) {
                    for (int i = 0; i < ch9Var.getChildCount(); i++) {
                        if (!(ch9Var.getChildAt(i) instanceof lp4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        if (this.h0 && !this.f0 && ch9Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= ch9Var.getChildCount()) {
                    break;
                }
                if (!(ch9Var.getChildAt(i2) instanceof lp4)) {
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
        n5e n5eVar = new n5e();
        n5eVar.broadcasts_only = false;
        int i2 = this.U;
        if (i2 != 0) {
            n5eVar.flags |= 1;
            n5eVar.folder_id = i2;
        }
        n5eVar.q = this.k0;
        n5eVar.limit = 25;
        n5eVar.filter = new tic((byte) 2);
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.Z;
            if (!arrayList.isEmpty()) {
                dc7 dc7Var = (dc7) h50.g(1, arrayList);
                n5eVar.offset_rate = this.i0;
                n5eVar.offset_id = dc7Var.j1();
                if (dc7Var.k.peer_id == null) {
                    n5eVar.offset_peer = new o8c();
                } else {
                    n5eVar.offset_peer = mk7.w1(i3).p1(dc7Var.k.peer_id);
                }
                nm.i3(new tt1(this, i, n5eVar, z, (byte) 3), !z ? 800L : 0L);
                if (z) {
                    this.g0 = true;
                    mwd mwdVar = new mwd();
                    mwdVar.limit = 30;
                    mwdVar.bots = true;
                    mwdVar.q = this.k0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(mwdVar, new lc((byte) 0), new kg2(this, mwdVar, (byte) 12));
                    return;
                }
                return;
            }
        }
        n5eVar.offset_rate = 0;
        n5eVar.offset_id = 0;
        n5eVar.offset_peer = new o8c();
        nm.i3(new tt1(this, i, n5eVar, z, (byte) 3), !z ? 800L : 0L);
        if (z) {
        }
    }
}
