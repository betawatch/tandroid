// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class jvf implements re, wo3 {
    public final /* synthetic */ pvf a;

    public /* synthetic */ jvf(pvf pvfVar) {
        this.a = pvfVar;
    }

    @Override // wo3
    public final void a(sp6 sp6Var, ArrayList arrayList) {
        pvf pvfVar = this.a;
        ArrayList arrayList2 = pvfVar.s;
        if (pvfVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xo3 xo3Var = (xo3) obj;
            TLObject tLObject = xo3Var.a;
            if ((tLObject instanceof k2d) && pvf.m0((k2d) tLObject)) {
                arrayList2.add((k2d) xo3Var.a);
            }
        }
        xa xaVar = pvfVar.a;
        if (xaVar != null) {
            xaVar.j3.O(true);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        pvf pvfVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            pvfVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
