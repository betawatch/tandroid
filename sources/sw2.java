// default package

import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw2 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ Serializable i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Cloneable m;

    public /* synthetic */ sw2(jx2 jx2Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, gwd gwdVar, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = jx2Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = gwdVar;
        this.c = i;
        this.g = hashMap3;
        this.b = z;
        this.h = hashMap4;
        this.m = arrayList;
        this.i = hashMap5;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                jx2 jx2Var = (jx2) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                gwd gwdVar = (gwd) this.l;
                int i = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z3 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z4 = true;
                jx2Var.q0++;
                if (tL_error == null) {
                    if (z21.a) {
                        ug4.b("contacts imported");
                    }
                    ead eadVar = (ead) tLObject;
                    if (eadVar.retry_contacts.isEmpty()) {
                        z2 = true;
                        z = false;
                    } else {
                        int i2 = 0;
                        while (i2 < eadVar.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) eadVar.retry_contacts.get(i2).longValue()));
                            i2++;
                            z4 = z4;
                        }
                        z2 = z4;
                        z = false;
                        z = false;
                        zArr[0] = z2;
                        if (z21.a) {
                            ug4.b("result has retry contacts");
                        }
                    }
                    for (int i3 = z ? 1 : 0; i3 < eadVar.popular_invites.size(); i3++) {
                        pmc pmcVar = eadVar.popular_invites.get(i3);
                        gx2 gx2Var = (gx2) hashMap2.get(sparseArray.get((int) pmcVar.client_id));
                        if (gx2Var != null) {
                            gx2Var.l = pmcVar.importers;
                        }
                    }
                    boolean z5 = z2;
                    jx2Var.getMessagesStorage().s1(eadVar.users, null, z5, z5);
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = z ? 1 : 0;
                    while (i4 < eadVar.imported.size()) {
                        zzb zzbVar = new zzb();
                        zzbVar.user_id = eadVar.imported.get(i4).user_id;
                        arrayList2.add(zzbVar);
                        i4++;
                        jx2Var = jx2Var;
                    }
                    nm.h3(new yw2(jx2Var, eadVar.users, 2, arrayList2, (byte) 0));
                } else {
                    boolean z6 = false;
                    int i5 = 0;
                    while (i5 < gwdVar.contacts.size()) {
                        hashMap.remove(sparseArray.get((int) gwdVar.contacts.get(i5).client_id));
                        i5++;
                        z6 = z6;
                    }
                    z = z6;
                    zArr[z ? 1 : 0] = true;
                    if (z21.a) {
                        y69.r(tL_error.text, new StringBuilder("import contacts error "));
                    }
                }
                if (jx2Var.q0 == i) {
                    if (!hashMap.isEmpty()) {
                        boolean z7 = z;
                        jx2Var.getMessagesStorage().f1(hashMap, z7, z7);
                    }
                    Utilities.d.b(new ay6(jx2Var, hashMap3, hashMap2, z3, hashMap4, arrayList, hashMap5, zArr));
                    break;
                }
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                m66 m66Var = (m66) this.e;
                boolean z8 = this.b;
                Long l = (Long) this.f;
                e21 e21Var = (e21) this.g;
                Long l2 = (Long) this.h;
                Integer num = (Integer) this.i;
                Integer num2 = (Integer) this.j;
                byte[] bArr = (byte[]) this.k;
                e eVar = (e) this.l;
                int i6 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.I1;
                nm.h3(new i76(launchActivity, m66Var, tLObject, z8, l, e21Var, l2, num, num2, bArr, eVar, i6, bundle));
                break;
        }
    }

    public /* synthetic */ sw2(LaunchActivity launchActivity, m66 m66Var, boolean z, Long l, e21 e21Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = m66Var;
        this.b = z;
        this.f = l;
        this.g = e21Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
