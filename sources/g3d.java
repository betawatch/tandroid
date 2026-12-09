// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g3d implements xn3, vd {
    public final /* synthetic */ i3d a;

    public /* synthetic */ g3d(i3d i3dVar) {
        this.a = i3dVar;
    }

    @Override // xn3
    public final void a(wn6 wn6Var, ArrayList arrayList) {
        i3d i3dVar = this.a;
        ArrayList arrayList2 = i3dVar.s;
        if (i3dVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yn3 yn3Var = (yn3) obj;
            TLObject tLObject = yn3Var.a;
            if ((tLObject instanceof TLRPC.User) && i3d.e0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) yn3Var.a);
            }
        }
        za zaVar = i3dVar.a;
        if (zaVar != null) {
            zaVar.h3.O(true);
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        i3d i3dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            i3dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
