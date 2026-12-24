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
import org.telegram.tlgen.TLMethod_contacts_importContacts;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jx2 implements RequestDelegate {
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

    public /* synthetic */ jx2(yx2 yx2Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, TLMethod_contacts_importContacts tLMethod_contacts_importContacts, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = yx2Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = tLMethod_contacts_importContacts;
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
                yx2 yx2Var = (yx2) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                TLMethod_contacts_importContacts tLMethod_contacts_importContacts = (TLMethod_contacts_importContacts) this.l;
                int i = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z3 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z4 = true;
                yx2Var.n0++;
                if (tL_error == null) {
                    if (l21.a) {
                        zf4.b("contacts imported");
                    }
                    TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) tLObject;
                    if (tL_contacts_importedContacts.retry_contacts.isEmpty()) {
                        z2 = true;
                        z = false;
                    } else {
                        int i2 = 0;
                        while (i2 < tL_contacts_importedContacts.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) tL_contacts_importedContacts.retry_contacts.get(i2).longValue()));
                            i2++;
                            z4 = z4;
                        }
                        z2 = z4;
                        z = false;
                        z = false;
                        zArr[0] = z2;
                        if (l21.a) {
                            zf4.b("result has retry contacts");
                        }
                    }
                    for (int i3 = z ? 1 : 0; i3 < tL_contacts_importedContacts.popular_invites.size(); i3++) {
                        TLRPC.TL_popularContact tL_popularContact = tL_contacts_importedContacts.popular_invites.get(i3);
                        vx2 vx2Var = (vx2) hashMap2.get(sparseArray.get((int) tL_popularContact.client_id));
                        if (vx2Var != null) {
                            vx2Var.l = tL_popularContact.importers;
                        }
                    }
                    boolean z5 = z2;
                    yx2Var.getMessagesStorage().q1(tL_contacts_importedContacts.users, null, z5, z5);
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = z ? 1 : 0;
                    while (i4 < tL_contacts_importedContacts.imported.size()) {
                        TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                        tL_contact.user_id = tL_contacts_importedContacts.imported.get(i4).user_id;
                        arrayList2.add(tL_contact);
                        i4++;
                        yx2Var = yx2Var;
                    }
                    bm.g3(new px2(yx2Var, tL_contacts_importedContacts.users, 2, arrayList2, (byte) 0));
                } else {
                    boolean z6 = false;
                    int i5 = 0;
                    while (i5 < tLMethod_contacts_importContacts.contacts.size()) {
                        hashMap.remove(sparseArray.get((int) tLMethod_contacts_importContacts.contacts.get(i5).client_id));
                        i5++;
                        z6 = z6;
                    }
                    z = z6;
                    zArr[z ? 1 : 0] = true;
                    if (l21.a) {
                        nu9.s(tL_error.text, new StringBuilder("import contacts error "));
                    }
                }
                if (yx2Var.n0 == i) {
                    if (!hashMap.isEmpty()) {
                        boolean z7 = z;
                        yx2Var.getMessagesStorage().d1(hashMap, z7, z7);
                    }
                    Utilities.d.b(new vx6(yx2Var, hashMap3, hashMap2, z3, hashMap4, arrayList, hashMap5, zArr));
                    break;
                }
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                n86 n86Var = (n86) this.e;
                boolean z8 = this.b;
                Long l = (Long) this.f;
                r11 r11Var = (r11) this.g;
                Long l2 = (Long) this.h;
                Integer num = (Integer) this.i;
                Integer num2 = (Integer) this.j;
                byte[] bArr = (byte[]) this.k;
                e eVar = (e) this.l;
                int i6 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.G1;
                bm.g3(new g76(launchActivity, n86Var, tLObject, z8, l, r11Var, l2, num, num2, bArr, eVar, i6, bundle));
                break;
        }
    }

    public /* synthetic */ jx2(LaunchActivity launchActivity, n86 n86Var, boolean z, Long l, r11 r11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = n86Var;
        this.b = z;
        this.f = l;
        this.g = r11Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
