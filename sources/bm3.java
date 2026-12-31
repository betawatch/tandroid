// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class bm3 extends kgf {
    public final int T;
    public final int U;
    public final boolean V;
    public final am3 W;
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
    public final xl3 l0;
    public boolean m0;
    public final ol3 n0;

    public bm3(rb9 rb9Var, Context context, int i, int i2, boolean z, wue wueVar) {
        super(rb9Var, context, i, 0, true, null, wueVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new xl3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new ol3(this, (byte) 1);
        this.w = new z82(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new am3(i, new xl3(this, (byte) 1));
        this.c0 = pm.I2(pm.S2(rf6.M0(2131754130, null), -1, 0, new ag0(this, wueVar, context), null), true);
        O(false);
        cw6.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        rb9 rb9Var = this.d;
        if (isEmpty) {
            if (!this.m0) {
                if (rb9Var != null) {
                    for (int i = 0; i < rb9Var.getChildCount(); i++) {
                        if (!(rb9Var.getChildAt(i) instanceof zm4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        if (this.h0 && !this.f0 && rb9Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= rb9Var.getChildCount()) {
                    break;
                }
                if (!(rb9Var.getChildAt(i2) instanceof zm4)) {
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
        oee oeeVar = new oee();
        oeeVar.broadcasts_only = false;
        int i2 = this.U;
        if (i2 != 0) {
            oeeVar.flags |= 1;
            oeeVar.folder_id = i2;
        }
        oeeVar.q = this.k0;
        oeeVar.limit = 25;
        oeeVar.filter = new ric((byte) 2);
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.Z;
            if (!arrayList.isEmpty()) {
                z77 z77Var = (z77) c50.g(1, arrayList);
                oeeVar.offset_rate = this.i0;
                oeeVar.offset_id = z77Var.j1();
                if (z77Var.k.peer_id == null) {
                    oeeVar.offset_peer = new p4c();
                } else {
                    oeeVar.offset_peer = gg7.w1(i3).p1(z77Var.k.peer_id);
                }
                pm.i3(new vs1(this, i, oeeVar, z, (byte) 3), !z ? 800L : 0L);
                if (z) {
                    this.g0 = true;
                    o5e o5eVar = new o5e();
                    o5eVar.limit = 30;
                    o5eVar.bots = true;
                    o5eVar.q = this.k0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(o5eVar, new mc((byte) 0), new ye2(this, o5eVar, (byte) 12));
                    return;
                }
                return;
            }
        }
        oeeVar.offset_rate = 0;
        oeeVar.offset_id = 0;
        oeeVar.offset_peer = new p4c();
        pm.i3(new vs1(this, i, oeeVar, z, (byte) 3), !z ? 800L : 0L);
        if (z) {
        }
    }
}
