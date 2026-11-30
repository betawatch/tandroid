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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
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

    public /* synthetic */ dv2(uv2 uv2Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, TLRPC.TL_contacts_importContacts tL_contacts_importContacts, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = uv2Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = tL_contacts_importContacts;
        this.c = i;
        this.g = hashMap3;
        this.b = z;
        this.h = hashMap4;
        this.m = arrayList;
        this.i = hashMap5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r18v5 */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        uv2 uv2Var;
        boolean z;
        boolean z2;
        ?? r16;
        switch (this.a) {
            case 0:
                uv2 uv2Var2 = (uv2) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                int i = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z3 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z4 = true;
                uv2Var2.n0++;
                if (tL_error == null) {
                    if (g11.a) {
                        yc4.b("contacts imported");
                    }
                    TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) tLObject;
                    if (tL_contacts_importedContacts.retry_contacts.isEmpty()) {
                        z2 = true;
                        r16 = 0;
                    } else {
                        int i2 = 0;
                        while (i2 < tL_contacts_importedContacts.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) tL_contacts_importedContacts.retry_contacts.get(i2).longValue()));
                            i2++;
                            z4 = z4;
                        }
                        z2 = z4;
                        r16 = 0;
                        zArr[0] = z2;
                        if (g11.a) {
                            yc4.b("result has retry contacts");
                        }
                    }
                    for (int i3 = r16; i3 < tL_contacts_importedContacts.popular_invites.size(); i3++) {
                        TLRPC.TL_popularContact tL_popularContact = tL_contacts_importedContacts.popular_invites.get(i3);
                        rv2 rv2Var = (rv2) hashMap2.get(sparseArray.get((int) tL_popularContact.client_id));
                        if (rv2Var != null) {
                            rv2Var.l = tL_popularContact.importers;
                        }
                    }
                    boolean z5 = z2;
                    uv2Var2.getMessagesStorage().n1(tL_contacts_importedContacts.users, null, z5, z5);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = r16; i4 < tL_contacts_importedContacts.imported.size(); i4++) {
                        TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                        tL_contact.user_id = tL_contacts_importedContacts.imported.get(i4).user_id;
                        arrayList2.add(tL_contact);
                    }
                    uv2Var = uv2Var2;
                    gl.d3(new jv2((byte) 0, 2, arrayList2, uv2Var, tL_contacts_importedContacts.users));
                    z = r16;
                } else {
                    uv2Var = uv2Var2;
                    boolean z6 = false;
                    int i5 = 0;
                    for (TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.l; i5 < tL_contacts_importContacts.contacts.size(); tL_contacts_importContacts = tL_contacts_importContacts) {
                        hashMap.remove(sparseArray.get((int) tL_contacts_importContacts.contacts.get(i5).client_id));
                        i5++;
                        z6 = z6;
                    }
                    z = z6;
                    zArr[z ? 1 : 0] = true;
                    if (g11.a) {
                        ck9.s(tL_error.text, new StringBuilder("import contacts error "));
                    }
                }
                if (uv2Var.n0 == i) {
                    if (!hashMap.isEmpty()) {
                        boolean z7 = z;
                        uv2Var.getMessagesStorage().a1(hashMap, z7, z7);
                    }
                    Utilities.d.c(new rr6(uv2Var, hashMap3, hashMap2, z3, hashMap4, arrayList, hashMap5, zArr));
                    break;
                }
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                sh5 sh5Var = (sh5) this.e;
                boolean z8 = this.b;
                Long l = (Long) this.f;
                m01 m01Var = (m01) this.g;
                Long l2 = (Long) this.h;
                Integer num = (Integer) this.i;
                Integer num2 = (Integer) this.j;
                byte[] bArr = (byte[]) this.k;
                e eVar = (e) this.l;
                int i6 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.C1;
                gl.d3(new l16(launchActivity, sh5Var, tLObject, z8, l, m01Var, l2, num, num2, bArr, eVar, i6, bundle));
                break;
        }
    }

    public /* synthetic */ dv2(LaunchActivity launchActivity, sh5 sh5Var, boolean z, Long l, m01 m01Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = sh5Var;
        this.b = z;
        this.f = l;
        this.g = m01Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
