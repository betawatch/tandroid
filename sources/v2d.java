// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class v2d implements wn3, ud {
    public final /* synthetic */ x2d a;

    public /* synthetic */ v2d(x2d x2dVar) {
        this.a = x2dVar;
    }

    @Override // wn3
    public final void a(vn6 vn6Var, ArrayList arrayList) {
        x2d x2dVar = this.a;
        ArrayList arrayList2 = x2dVar.s;
        if (x2dVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xn3 xn3Var = (xn3) obj;
            TLObject tLObject = xn3Var.a;
            if ((tLObject instanceof TLRPC.User) && x2d.f0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) xn3Var.a);
            }
        }
        ya yaVar = x2dVar.a;
        if (yaVar != null) {
            yaVar.h3.O(true);
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        x2d x2dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            x2dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
