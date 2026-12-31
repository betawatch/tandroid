// default package

import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv2 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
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

    public /* synthetic */ dv2(uv2 uv2Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, i5e i5eVar, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = uv2Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = i5eVar;
        this.c = i;
        this.g = hashMap3;
        this.b = z;
        this.h = hashMap4;
        this.m = arrayList;
        this.i = hashMap5;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                uv2 uv2Var = (uv2) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                i5e i5eVar = (i5e) this.l;
                int i = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z3 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z4 = true;
                uv2Var.q0++;
                if (jxbVar == null) {
                    if (n21.a) {
                        qe4.b("contacts imported");
                    }
                    gid gidVar = (gid) tLObject;
                    if (gidVar.retry_contacts.isEmpty()) {
                        z2 = true;
                        z = false;
                    } else {
                        int i2 = 0;
                        while (i2 < gidVar.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) gidVar.retry_contacts.get(i2).longValue()));
                            i2++;
                            z4 = z4;
                        }
                        z2 = z4;
                        z = false;
                        z = false;
                        zArr[0] = z2;
                        if (n21.a) {
                            qe4.b("result has retry contacts");
                        }
                    }
                    for (int i3 = z ? 1 : 0; i3 < gidVar.popular_invites.size(); i3++) {
                        lpc lpcVar = gidVar.popular_invites.get(i3);
                        rv2 rv2Var = (rv2) hashMap2.get(sparseArray.get((int) lpcVar.client_id));
                        if (rv2Var != null) {
                            rv2Var.l = lpcVar.importers;
                        }
                    }
                    boolean z5 = z2;
                    uv2Var.getMessagesStorage().s1(gidVar.users, null, z5, z5);
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = z ? 1 : 0;
                    while (i4 < gidVar.imported.size()) {
                        jub jubVar = new jub();
                        jubVar.user_id = gidVar.imported.get(i4).user_id;
                        arrayList2.add(jubVar);
                        i4++;
                        uv2Var = uv2Var;
                    }
                    pm.h3(new jv2(uv2Var, gidVar.users, 2, arrayList2, (byte) 0));
                } else {
                    boolean z6 = false;
                    int i5 = 0;
                    while (i5 < i5eVar.contacts.size()) {
                        hashMap.remove(sparseArray.get((int) i5eVar.contacts.get(i5).client_id));
                        i5++;
                        z6 = z6;
                    }
                    z = z6;
                    zArr[z ? 1 : 0] = true;
                    if (n21.a) {
                        dd8.q(jxbVar.text, new StringBuilder("import contacts error "));
                    }
                }
                if (uv2Var.q0 == i) {
                    if (!hashMap.isEmpty()) {
                        boolean z7 = z;
                        uv2Var.getMessagesStorage().f1(hashMap, z7, z7);
                    }
                    Utilities.d.b(new eu6(uv2Var, hashMap3, hashMap2, z3, hashMap4, arrayList, hashMap5, zArr));
                    break;
                }
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                b36 b36Var = (b36) this.e;
                boolean z8 = this.b;
                Long l = (Long) this.f;
                t11 t11Var = (t11) this.g;
                Long l2 = (Long) this.h;
                Integer num = (Integer) this.i;
                Integer num2 = (Integer) this.j;
                byte[] bArr = (byte[]) this.k;
                e eVar = (e) this.l;
                int i6 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.I1;
                pm.h3(new d46(launchActivity, b36Var, tLObject, z8, l, t11Var, l2, num, num2, bArr, eVar, i6, bundle));
                break;
        }
    }

    public /* synthetic */ dv2(LaunchActivity launchActivity, b36 b36Var, boolean z, Long l, t11 t11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = b36Var;
        this.b = z;
        this.f = l;
        this.g = t11Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
