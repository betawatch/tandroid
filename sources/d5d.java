// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d5d implements jo3, vd {
    public final /* synthetic */ f5d a;

    public /* synthetic */ d5d(f5d f5dVar) {
        this.a = f5dVar;
    }

    @Override // jo3
    public final void a(wo6 wo6Var, ArrayList arrayList) {
        f5d f5dVar = this.a;
        ArrayList arrayList2 = f5dVar.s;
        if (f5dVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ko3 ko3Var = (ko3) obj;
            TLObject tLObject = ko3Var.a;
            if ((tLObject instanceof TLRPC.User) && f5d.f0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) ko3Var.a);
            }
        }
        za zaVar = f5dVar.a;
        if (zaVar != null) {
            zaVar.h3.O(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        f5d f5dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            f5dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
