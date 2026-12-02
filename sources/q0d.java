// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q0d implements on3, md {
    public final /* synthetic */ s0d a;

    public /* synthetic */ q0d(s0d s0dVar) {
        this.a = s0dVar;
    }

    @Override // on3
    public final void a(am6 am6Var, ArrayList arrayList) {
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
            pn3 pn3Var = (pn3) obj;
            TLObject tLObject = pn3Var.a;
            if ((tLObject instanceof TLRPC.User) && s0d.e0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) pn3Var.a);
            }
        }
        wa waVar = s0dVar.a;
        if (waVar != null) {
            waVar.g3.O(true);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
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
