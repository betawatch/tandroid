// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k8d implements ko3, vd {
    public final /* synthetic */ m8d a;

    public /* synthetic */ k8d(m8d m8dVar) {
        this.a = m8dVar;
    }

    @Override // ko3
    public final void a(kp6 kp6Var, ArrayList arrayList) {
        m8d m8dVar = this.a;
        ArrayList arrayList2 = m8dVar.s;
        if (m8dVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lo3 lo3Var = (lo3) obj;
            TLObject tLObject = lo3Var.a;
            if ((tLObject instanceof TLRPC.User) && m8d.e0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) lo3Var.a);
            }
        }
        za zaVar = m8dVar.a;
        if (zaVar != null) {
            zaVar.g3.O(true);
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        m8d m8dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            m8dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
