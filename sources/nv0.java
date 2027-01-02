// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv0 implements lj7, xj3 {
    public final /* synthetic */ sw0 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ String c;
    public final /* synthetic */ mib d;
    public final /* synthetic */ qw0 e;

    public /* synthetic */ nv0(sw0 sw0Var, boolean[] zArr, String str, mib mibVar, qw0 qw0Var) {
        this.a = sw0Var;
        this.b = zArr;
        this.c = str;
        this.d = mibVar;
        this.e = qw0Var;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // lj7
    public final void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.b[0] = true;
        xee xeeVar = new xee();
        sw0 sw0Var = this.a;
        rd7.w1(sw0Var.Q);
        xeeVar.peer = rd7.q1(sw0Var.b0);
        String str = this.c;
        xeeVar.webapp_req_id = str;
        xeeVar.button_id = this.d.button_id;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xeeVar.requested_peers.add(rd7.w1(sw0Var.Q).n1(((Long) obj).longValue()));
        }
        ConnectionsManager.getInstance(sw0Var.Q).sendRequestTyped(xeeVar, new mc((byte) 0), new fv0(sw0Var, this.e, str, (byte) 2));
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        byte b = 1;
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            xee xeeVar = new xee();
            sw0 sw0Var = this.a;
            rd7.w1(sw0Var.Q);
            xeeVar.peer = rd7.q1(sw0Var.b0);
            String str = this.c;
            xeeVar.webapp_req_id = str;
            xeeVar.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((gg7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                xeeVar.requested_peers.add(rd7.w1(sw0Var.Q).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(sw0Var.Q).sendRequestTyped(xeeVar, new mc((byte) 0), new fv0(sw0Var, this.e, str, b));
        }
        dk3Var.finishFragment();
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }
}
