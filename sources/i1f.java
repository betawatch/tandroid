// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i1f implements wr3, ve {
    public final /* synthetic */ k1f a;

    public /* synthetic */ i1f(k1f k1fVar) {
        this.a = k1fVar;
    }

    @Override // wr3
    public final void a(fv6 fv6Var, ArrayList arrayList) {
        k1f k1fVar = this.a;
        ArrayList arrayList2 = k1fVar.s;
        if (k1fVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xr3 xr3Var = (xr3) obj;
            TLObject tLObject = xr3Var.a;
            if ((tLObject instanceof TLRPC.User) && k1f.m0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) xr3Var.a);
            }
        }
        za zaVar = k1fVar.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        k1f k1fVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            k1fVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
