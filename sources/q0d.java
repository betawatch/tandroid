// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q0d implements pn3, nd {
    public final /* synthetic */ s0d a;

    public /* synthetic */ q0d(s0d s0dVar) {
        this.a = s0dVar;
    }

    @Override // pn3
    public final void a(bm6 bm6Var, ArrayList arrayList) {
        s0d s0dVar = this.a;
        ArrayList arrayList2 = s0dVar.s;
        if (s0dVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qn3 qn3Var = (qn3) obj;
            TLObject tLObject = qn3Var.a;
            if ((tLObject instanceof TLRPC.User) && s0d.e0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) qn3Var.a);
            }
        }
        wa waVar = s0dVar.a;
        if (waVar != null) {
            waVar.g3.O(true);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        s0d s0dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            s0dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
