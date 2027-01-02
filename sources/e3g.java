// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e3g implements te, zl3 {
    public final /* synthetic */ j3g a;

    public /* synthetic */ e3g(j3g j3gVar) {
        this.a = j3gVar;
    }

    @Override // zl3
    public final void c(xj6 xj6Var, ArrayList arrayList) {
        j3g j3gVar = this.a;
        ArrayList arrayList2 = j3gVar.s;
        if (j3gVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            am3 am3Var = (am3) obj;
            TLObject tLObject = am3Var.a;
            if ((tLObject instanceof w8d) && j3g.k0((w8d) tLObject)) {
                arrayList2.add((w8d) am3Var.a);
            }
        }
        za zaVar = j3gVar.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        j3g j3gVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            j3gVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
