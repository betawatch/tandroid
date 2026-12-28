// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qrf implements re, vo3 {
    public final /* synthetic */ wrf a;

    public /* synthetic */ qrf(wrf wrfVar) {
        this.a = wrfVar;
    }

    @Override // vo3
    public final void a(xo6 xo6Var, ArrayList arrayList) {
        wrf wrfVar = this.a;
        ArrayList arrayList2 = wrfVar.s;
        if (wrfVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wo3 wo3Var = (wo3) obj;
            TLObject tLObject = wo3Var.a;
            if ((tLObject instanceof qzc) && wrf.m0((qzc) tLObject)) {
                arrayList2.add((qzc) wo3Var.a);
            }
        }
        xa xaVar = wrfVar.a;
        if (xaVar != null) {
            xaVar.j3.O(true);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        wrf wrfVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            wrfVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
