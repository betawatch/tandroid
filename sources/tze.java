// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tze implements vr3, ve {
    public final /* synthetic */ vze a;

    public /* synthetic */ tze(vze vzeVar) {
        this.a = vzeVar;
    }

    @Override // vr3
    public final void a(dv6 dv6Var, ArrayList arrayList) {
        vze vzeVar = this.a;
        ArrayList arrayList2 = vzeVar.s;
        if (vzeVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wr3 wr3Var = (wr3) obj;
            TLObject tLObject = wr3Var.a;
            if ((tLObject instanceof TLRPC.User) && vze.m0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) wr3Var.a);
            }
        }
        za zaVar = vzeVar.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        vze vzeVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            vzeVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
