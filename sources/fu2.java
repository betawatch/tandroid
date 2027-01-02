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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu2 implements RequestDelegate {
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

    public /* synthetic */ fu2(wu2 wu2Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, n5e n5eVar, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = wu2Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = n5eVar;
        this.c = i;
        this.g = hashMap3;
        this.b = z;
        this.h = hashMap4;
        this.m = arrayList;
        this.i = hashMap5;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                wu2 wu2Var = (wu2) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                n5e n5eVar = (n5e) this.l;
                int i = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z3 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z4 = true;
                wu2Var.q0++;
                if (bvbVar == null) {
                    if (i21.a) {
                        xc4.b("contacts imported");
                    }
                    kid kidVar = (kid) tLObject;
                    if (kidVar.retry_contacts.isEmpty()) {
                        z2 = true;
                        z = false;
                    } else {
                        int i2 = 0;
                        while (i2 < kidVar.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) kidVar.retry_contacts.get(i2).longValue()));
                            i2++;
                            z4 = z4;
                        }
                        z2 = z4;
                        z = false;
                        z = false;
                        zArr[0] = z2;
                        if (i21.a) {
                            xc4.b("result has retry contacts");
                        }
                    }
                    for (int i3 = z ? 1 : 0; i3 < kidVar.popular_invites.size(); i3++) {
                        uoc uocVar = kidVar.popular_invites.get(i3);
                        tu2 tu2Var = (tu2) hashMap2.get(sparseArray.get((int) uocVar.client_id));
                        if (tu2Var != null) {
                            tu2Var.l = uocVar.importers;
                        }
                    }
                    boolean z5 = z2;
                    wu2Var.getMessagesStorage().s1(kidVar.users, null, z5, z5);
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = z ? 1 : 0;
                    while (i4 < kidVar.imported.size()) {
                        ppb ppbVar = new ppb();
                        ppbVar.user_id = kidVar.imported.get(i4).user_id;
                        arrayList2.add(ppbVar);
                        i4++;
                        wu2Var = wu2Var;
                    }
                    pm.h3(new lu2(wu2Var, kidVar.users, 2, arrayList2, (byte) 0));
                } else {
                    boolean z6 = false;
                    int i5 = 0;
                    while (i5 < n5eVar.contacts.size()) {
                        hashMap.remove(sparseArray.get((int) n5eVar.contacts.get(i5).client_id));
                        i5++;
                        z6 = z6;
                    }
                    z = z6;
                    zArr[z ? 1 : 0] = true;
                    if (i21.a) {
                        s98.q(bvbVar.text, new StringBuilder("import contacts error "));
                    }
                }
                if (wu2Var.q0 == i) {
                    if (!hashMap.isEmpty()) {
                        boolean z7 = z;
                        wu2Var.getMessagesStorage().f1(hashMap, z7, z7);
                    }
                    Utilities.d.b(new wr6(wu2Var, hashMap3, hashMap2, z3, hashMap4, arrayList, hashMap5, zArr));
                    break;
                }
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                y06 y06Var = (y06) this.e;
                boolean z8 = this.b;
                Long l = (Long) this.f;
                o11 o11Var = (o11) this.g;
                Long l2 = (Long) this.h;
                Integer num = (Integer) this.i;
                Integer num2 = (Integer) this.j;
                byte[] bArr = (byte[]) this.k;
                e eVar = (e) this.l;
                int i6 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.I1;
                pm.h3(new z16(launchActivity, y06Var, tLObject, z8, l, o11Var, l2, num, num2, bArr, eVar, i6, bundle));
                break;
        }
    }

    public /* synthetic */ fu2(LaunchActivity launchActivity, y06 y06Var, boolean z, Long l, o11 o11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = y06Var;
        this.b = z;
        this.f = l;
        this.g = o11Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
