// default package

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pg2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pg2(uv2 uv2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = uv2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        int indexOf;
        byte b = 1;
        switch (this.a) {
            case 0:
                vg2 vg2Var = (vg2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                s8d s8dVar = (s8d) this.f;
                vg2Var.getClass();
                pm.h3(new eaa(vg2Var, jxbVar, tLObject, iArr, arrayList, z, s8dVar));
                break;
            case 1:
                uv2 uv2Var = (uv2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (jxbVar == null) {
                    uv2Var.getMessagesController().d4((g8d) tLObject, false);
                    wi7 messagesStorage = uv2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new w51(messagesStorage, arrayList2, (byte) 21));
                    }
                    Utilities.h.b(new iv2(uv2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        s8d s8dVar2 = (s8d) arrayList3.get(i);
                        if (!TextUtils.isEmpty(s8dVar2.phone)) {
                            uv2Var.getMessagesStorage().e(s8dVar2.phone, "");
                            rv2 rv2Var = (rv2) uv2Var.d0.get(s8dVar2.phone);
                            if (rv2Var != null && (indexOf = rv2Var.g.indexOf(s8dVar2.phone)) != -1) {
                                rv2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    pm.h3(new gi((Object) uv2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                i47 i47Var = (i47) this.d;
                csb csbVar = (csb) this.e;
                boolean z3 = this.c;
                s8d s8dVar3 = (s8d) this.f;
                rce rceVar = (rce) this.b;
                if (jxbVar == null) {
                    gg7.w1(i47Var.k).d4((l8d) tLObject, false);
                }
                pm.h3(new eaa(i47Var, jxbVar, tLObject, csbVar, z3, s8dVar3, rceVar));
                break;
            case 3:
                pm.h3(new oaa(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                hba hbaVar = (hba) this.d;
                boolean z4 = this.c;
                z77 z77Var = (z77) this.e;
                y8e y8eVar = (y8e) this.b;
                e eVar = (e) this.f;
                if (jxbVar == null) {
                    if (z4 && z77Var != null) {
                        z77Var.B2 = true;
                    }
                    hbaVar.getMessagesController().d4((g8d) tLObject, false);
                    pm.h3(new ft1(hbaVar, z77Var));
                    break;
                } else {
                    if (nf4.r(jxbVar.text)) {
                        String str2 = jxbVar.text;
                        sd7 sd7Var = new sd7(hbaVar, y8eVar, z77Var, eVar, z4);
                        if (z77Var != null) {
                            w5c w5cVar = y8eVar.rich_message;
                            if (w5cVar instanceof x5c) {
                                x5c x5cVar = (x5c) w5cVar;
                                ArrayList arrayList4 = new ArrayList(x5cVar.documents.size() + x5cVar.photos.size());
                                arrayList4.addAll(x5cVar.photos);
                                arrayList4.addAll(x5cVar.documents);
                                if (!arrayList4.isEmpty()) {
                                    int c = nf4.c(str2);
                                    if (c < 0 || c >= arrayList4.size()) {
                                        c = 0;
                                    }
                                    hbaVar.getFileRefController().u(new Object[]{arrayList4.get(c), sd7Var}, z77Var);
                                    break;
                                }
                            }
                        }
                    }
                    pm.h3(new s2a((Object) hbaVar, (Object) z77Var, (byte) 6));
                    if (eVar != null) {
                        pm.h3(new w8a(hbaVar, jxbVar, eVar, y8eVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 5:
                Utilities.d.b(new eaa((hoa) this.d, tLObject, (l6c) this.e, (pk9) this.b, jxbVar, this.c, (String) this.f));
                break;
            default:
                pm.h3(new eaa((nef) this.d, jxbVar, this.c, tLObject, (byte[]) this.e, (String) this.b, (med) this.f));
                break;
        }
    }

    public /* synthetic */ pg2(i47 i47Var, csb csbVar, boolean z, s8d s8dVar, rce rceVar) {
        this.a = (byte) 2;
        this.d = i47Var;
        this.e = csbVar;
        this.c = z;
        this.f = s8dVar;
        this.b = rceVar;
    }

    public /* synthetic */ pg2(hba hbaVar, fee feeVar, wu1 wu1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = hbaVar;
        this.e = feeVar;
        this.b = wu1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ pg2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public /* synthetic */ pg2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
