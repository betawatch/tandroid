// default package

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class uf2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ uf2(wu2 wu2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = wu2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        int indexOf;
        byte b = 1;
        switch (this.a) {
            case 0:
                ag2 ag2Var = (ag2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                w8d w8dVar = (w8d) this.f;
                ag2Var.getClass();
                pm.h3(new s5a(ag2Var, bvbVar, tLObject, iArr, arrayList, z, w8dVar));
                break;
            case 1:
                wu2 wu2Var = (wu2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (bvbVar == null) {
                    wu2Var.getMessagesController().d4((k8d) tLObject, false);
                    hg7 messagesStorage = wu2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new q51(messagesStorage, arrayList2, (byte) 21));
                    }
                    Utilities.h.b(new ku2(wu2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        w8d w8dVar2 = (w8d) arrayList3.get(i);
                        if (!TextUtils.isEmpty(w8dVar2.phone)) {
                            wu2Var.getMessagesStorage().e(w8dVar2.phone, "");
                            tu2 tu2Var = (tu2) wu2Var.d0.get(w8dVar2.phone);
                            if (tu2Var != null && (indexOf = tu2Var.g.indexOf(w8dVar2.phone)) != -1) {
                                tu2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    pm.h3(new hi((Object) wu2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                a27 a27Var = (a27) this.d;
                inb inbVar = (inb) this.e;
                boolean z3 = this.c;
                w8d w8dVar3 = (w8d) this.f;
                xce xceVar = (xce) this.b;
                if (bvbVar == null) {
                    rd7.w1(a27Var.k).d4((p8d) tLObject, false);
                }
                pm.h3(new s5a(a27Var, bvbVar, tLObject, inbVar, z3, w8dVar3, xceVar));
                break;
            case 3:
                pm.h3(new d6a(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                u6a u6aVar = (u6a) this.d;
                boolean z4 = this.c;
                n57 n57Var = (n57) this.e;
                d9e d9eVar = (d9e) this.b;
                e eVar = (e) this.f;
                if (bvbVar == null) {
                    if (z4 && n57Var != null) {
                        n57Var.B2 = true;
                    }
                    u6aVar.getMessagesController().d4((k8d) tLObject, false);
                    pm.h3(new ws1(u6aVar, n57Var));
                    break;
                } else {
                    if (ud4.r(bvbVar.text)) {
                        String str2 = bvbVar.text;
                        fb7 fb7Var = new fb7(u6aVar, d9eVar, n57Var, eVar, z4);
                        if (n57Var != null) {
                            g4c g4cVar = d9eVar.rich_message;
                            if (g4cVar instanceof h4c) {
                                h4c h4cVar = (h4c) g4cVar;
                                ArrayList arrayList4 = new ArrayList(h4cVar.documents.size() + h4cVar.photos.size());
                                arrayList4.addAll(h4cVar.photos);
                                arrayList4.addAll(h4cVar.documents);
                                if (!arrayList4.isEmpty()) {
                                    int c = ud4.c(str2);
                                    if (c < 0 || c >= arrayList4.size()) {
                                        c = 0;
                                    }
                                    u6aVar.getFileRefController().u(new Object[]{arrayList4.get(c), fb7Var}, n57Var);
                                    break;
                                }
                            }
                        }
                    }
                    pm.h3(new iy9((Object) u6aVar, (Object) n57Var, (byte) 6));
                    if (eVar != null) {
                        pm.h3(new k4a(u6aVar, bvbVar, eVar, d9eVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 5:
                Utilities.d.b(new s5a((lja) this.d, tLObject, (v4c) this.e, (tg9) this.b, bvbVar, this.c, (String) this.f));
                break;
            default:
                pm.h3(new s5a((mef) this.d, bvbVar, this.c, tLObject, (byte[]) this.e, (String) this.b, (ped) this.f));
                break;
        }
    }

    public /* synthetic */ uf2(a27 a27Var, inb inbVar, boolean z, w8d w8dVar, xce xceVar) {
        this.a = (byte) 2;
        this.d = a27Var;
        this.e = inbVar;
        this.c = z;
        this.f = w8dVar;
        this.b = xceVar;
    }

    public /* synthetic */ uf2(u6a u6aVar, lee leeVar, ku1 ku1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = u6aVar;
        this.e = leeVar;
        this.b = ku1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ uf2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public /* synthetic */ uf2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
