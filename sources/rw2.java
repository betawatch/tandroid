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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw2 implements RequestDelegate {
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

    public /* synthetic */ rw2(hx2 hx2Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, ltd ltdVar, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = hx2Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = ltdVar;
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
                hx2 hx2Var = (hx2) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                ltd ltdVar = (ltd) this.l;
                int i = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z3 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z4 = true;
                hx2Var.q0++;
                if (tL_error == null) {
                    if (y21.a) {
                        tg4.b("contacts imported");
                    }
                    k7d k7dVar = (k7d) tLObject;
                    if (k7dVar.retry_contacts.isEmpty()) {
                        z2 = true;
                        z = false;
                    } else {
                        int i2 = 0;
                        while (i2 < k7dVar.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) k7dVar.retry_contacts.get(i2).longValue()));
                            i2++;
                            z4 = z4;
                        }
                        z2 = z4;
                        z = false;
                        z = false;
                        zArr[0] = z2;
                        if (y21.a) {
                            tg4.b("result has retry contacts");
                        }
                    }
                    for (int i3 = z ? 1 : 0; i3 < k7dVar.popular_invites.size(); i3++) {
                        xjc xjcVar = k7dVar.popular_invites.get(i3);
                        ex2 ex2Var = (ex2) hashMap2.get(sparseArray.get((int) xjcVar.client_id));
                        if (ex2Var != null) {
                            ex2Var.l = xjcVar.importers;
                        }
                    }
                    boolean z5 = z2;
                    hx2Var.getMessagesStorage().r1(k7dVar.users, null, z5, z5);
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = z ? 1 : 0;
                    while (i4 < k7dVar.imported.size()) {
                        rxb rxbVar = new rxb();
                        rxbVar.user_id = k7dVar.imported.get(i4).user_id;
                        arrayList2.add(rxbVar);
                        i4++;
                        hx2Var = hx2Var;
                    }
                    nm.h3(new xw2(hx2Var, k7dVar.users, 2, arrayList2, (byte) 0));
                } else {
                    boolean z6 = false;
                    int i5 = 0;
                    while (i5 < ltdVar.contacts.size()) {
                        hashMap.remove(sparseArray.get((int) ltdVar.contacts.get(i5).client_id));
                        i5++;
                        z6 = z6;
                    }
                    z = z6;
                    zArr[z ? 1 : 0] = true;
                    if (y21.a) {
                        g59.r(tL_error.text, new StringBuilder("import contacts error "));
                    }
                }
                if (hx2Var.q0 == i) {
                    if (!hashMap.isEmpty()) {
                        boolean z7 = z;
                        hx2Var.getMessagesStorage().e1(hashMap, z7, z7);
                    }
                    Utilities.d.b(new uw6(hx2Var, hashMap3, hashMap2, z3, hashMap4, arrayList, hashMap5, zArr));
                    break;
                }
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                j66 j66Var = (j66) this.e;
                boolean z8 = this.b;
                Long l = (Long) this.f;
                d21 d21Var = (d21) this.g;
                Long l2 = (Long) this.h;
                Integer num = (Integer) this.i;
                Integer num2 = (Integer) this.j;
                byte[] bArr = (byte[]) this.k;
                e eVar = (e) this.l;
                int i6 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.I1;
                nm.h3(new f76(launchActivity, j66Var, tLObject, z8, l, d21Var, l2, num, num2, bArr, eVar, i6, bundle));
                break;
        }
    }

    public /* synthetic */ rw2(LaunchActivity launchActivity, j66 j66Var, boolean z, Long l, d21 d21Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = j66Var;
        this.b = z;
        this.f = l;
        this.g = d21Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
