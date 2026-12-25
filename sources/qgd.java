// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class qgd implements as3, we {
    public final /* synthetic */ tgd a;

    public /* synthetic */ qgd(tgd tgdVar) {
        this.a = tgdVar;
    }

    @Override // as3
    public final void a(jv6 jv6Var, ArrayList arrayList) {
        tgd tgdVar = this.a;
        ArrayList arrayList2 = tgdVar.s;
        if (tgdVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bs3 bs3Var = (bs3) obj;
            TLObject tLObject = bs3Var.a;
            if ((tLObject instanceof TLRPC.User) && tgd.l0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) bs3Var.a);
            }
        }
        za zaVar = tgdVar.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        tgd tgdVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            tgdVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
