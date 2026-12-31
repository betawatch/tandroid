// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g1a extends kgf {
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
    public final qb3 i0;
    public final /* synthetic */ jl3 j0;
    public final /* synthetic */ sk3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1a(sk3 sk3Var, rb9 rb9Var, Activity activity, int i, int i2, jl3 jl3Var) {
        super(rb9Var, activity, i, 0, false, null, null);
        this.k0 = sk3Var;
        this.j0 = jl3Var;
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        this.i0 = new qb3((Object) this, (byte) 16);
        this.w = new z82(this, (byte) 20);
        this.T = i;
        this.U = i2;
        O(false);
    }

    @Override // kgf
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        y0a y0aVar = this.k0.m0;
        y0aVar.e(this.c0 || this.d0 || (arrayList = this.V) == null || !arrayList.isEmpty() || (arrayList2 = this.W) == null || !arrayList2.isEmpty() || (arrayList3 = this.Y) == null || !arrayList3.isEmpty() || (arrayList4 = this.X) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.h0)) {
            y0aVar.d.setText(rf6.M0(2131747703, null));
            y0aVar.e.setVisibility(8);
        } else {
            y0aVar.d.setText(rf6.M0(2131747767, null));
            y0aVar.e.setVisibility(0);
            y0aVar.e.setText(rf6.M0(2131747768, null));
        }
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
        oee oeeVar = new oee();
        oeeVar.broadcasts_only = true;
        int i2 = this.U;
        if (i2 != 0) {
            oeeVar.flags |= 1;
            oeeVar.folder_id = i2;
        }
        oeeVar.q = this.h0;
        oeeVar.limit = 25;
        oeeVar.filter = new ric((byte) 2);
        byte b = 0;
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.V;
            if (!arrayList.isEmpty()) {
                z77 z77Var = (z77) c50.g(1, arrayList);
                oeeVar.offset_rate = this.f0;
                oeeVar.offset_id = z77Var.j1();
                if (z77Var.k.peer_id == null) {
                    oeeVar.offset_peer = new p4c();
                } else {
                    oeeVar.offset_peer = gg7.w1(i3).p1(z77Var.k.peer_id);
                }
                pm.i3(new vs1((Object) this, i, (Object) oeeVar, z, (byte) 4), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    o5e o5eVar = new o5e();
                    o5eVar.limit = 20;
                    o5eVar.broadcasts = true;
                    o5eVar.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(o5eVar, new mc(b), new ye2((Object) this, (Object) o5eVar, (byte) 13));
                    return;
                }
                return;
            }
        }
        oeeVar.offset_rate = 0;
        oeeVar.offset_id = 0;
        oeeVar.offset_peer = new p4c();
        pm.i3(new vs1((Object) this, i, (Object) oeeVar, z, (byte) 4), !z ? 800L : 0L);
        if (z) {
        }
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = gg7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-((qub) obj).id));
            if (O0 != null && gd2.V(O0) && gd2.t0(O0) && !gd2.r0(O0)) {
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
