// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class lr6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ lr6(ut6 ut6Var, String str, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final String str = this.c;
        final ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: ps6
                    @Override // java.lang.Runnable
                    public final void run() {
                        char c;
                        ArrayList arrayList;
                        switch (b2) {
                            case 0:
                                ut6 ut6Var2 = ut6Var;
                                String str2 = str;
                                TLObject tLObject2 = tLObject;
                                ArrayList arrayList2 = (ArrayList) ut6Var2.e0.get(str2);
                                if (tLObject2 != null) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    uzc uzcVar = jpdVar.set;
                                    if (uzcVar != null) {
                                        ut6Var2.M.k(uzcVar.id, jpdVar);
                                        String str3 = jpdVar.set.short_name;
                                        if (str3 != null) {
                                            ut6Var2.R.put(str3.toLowerCase(), jpdVar);
                                        }
                                    }
                                    int size = arrayList2.size();
                                    int i = 0;
                                    while (i < size) {
                                        a9c a9cVar = (a9c) arrayList2.get(i);
                                        dsb J0 = n57.J0(a9cVar);
                                        int size2 = jpdVar.documents.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < size2) {
                                                dsb dsbVar = jpdVar.documents.get(i2);
                                                arrayList = arrayList2;
                                                if (dsbVar.id == J0.id && dsbVar.dc_id == J0.dc_id) {
                                                    a9cVar.stickerVerified = 1;
                                                } else {
                                                    i2++;
                                                    arrayList2 = arrayList;
                                                }
                                            } else {
                                                arrayList = arrayList2;
                                            }
                                        }
                                        if (a9cVar.stickerVerified == 0) {
                                            a9cVar.stickerVerified = 2;
                                        }
                                        i++;
                                        arrayList2 = arrayList;
                                    }
                                    c = 0;
                                } else {
                                    c = 0;
                                    int size3 = arrayList2.size();
                                    int i3 = 0;
                                    while (true) {
                                        arrayList2 = arrayList2;
                                        if (i3 < size3) {
                                            ((a9c) arrayList2.get(i3)).stickerVerified = 2;
                                            i3++;
                                        }
                                    }
                                }
                                jq7 notificationCenter = ut6Var2.getNotificationCenter();
                                Object[] objArr = new Object[1];
                                objArr[c] = arrayList2;
                                notificationCenter.k(jq7.s1, objArr);
                                hg7 messagesStorage = ut6Var2.getMessagesStorage();
                                messagesStorage.getClass();
                                Utilities.d.b(new q51(messagesStorage, arrayList2, (byte) 16));
                                break;
                            default:
                                ut6 ut6Var3 = ut6Var;
                                String str4 = str;
                                TLObject tLObject3 = tLObject;
                                HashMap hashMap = ut6Var3.O0;
                                ArrayList arrayList3 = (ArrayList) hashMap.get(str4);
                                if (arrayList3 != null) {
                                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                        if (tLObject3 != null) {
                                            ((qjf) arrayList3.get(i4)).a(Boolean.TRUE, (jpd) tLObject3);
                                        } else {
                                            ((qjf) arrayList3.get(i4)).a(Boolean.FALSE, null);
                                        }
                                    }
                                }
                                hashMap.remove(str4);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: ps6
                    @Override // java.lang.Runnable
                    public final void run() {
                        char c;
                        ArrayList arrayList;
                        switch (b3) {
                            case 0:
                                ut6 ut6Var2 = ut6Var;
                                String str2 = str;
                                TLObject tLObject2 = tLObject;
                                ArrayList arrayList2 = (ArrayList) ut6Var2.e0.get(str2);
                                if (tLObject2 != null) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    uzc uzcVar = jpdVar.set;
                                    if (uzcVar != null) {
                                        ut6Var2.M.k(uzcVar.id, jpdVar);
                                        String str3 = jpdVar.set.short_name;
                                        if (str3 != null) {
                                            ut6Var2.R.put(str3.toLowerCase(), jpdVar);
                                        }
                                    }
                                    int size = arrayList2.size();
                                    int i = 0;
                                    while (i < size) {
                                        a9c a9cVar = (a9c) arrayList2.get(i);
                                        dsb J0 = n57.J0(a9cVar);
                                        int size2 = jpdVar.documents.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < size2) {
                                                dsb dsbVar = jpdVar.documents.get(i2);
                                                arrayList = arrayList2;
                                                if (dsbVar.id == J0.id && dsbVar.dc_id == J0.dc_id) {
                                                    a9cVar.stickerVerified = 1;
                                                } else {
                                                    i2++;
                                                    arrayList2 = arrayList;
                                                }
                                            } else {
                                                arrayList = arrayList2;
                                            }
                                        }
                                        if (a9cVar.stickerVerified == 0) {
                                            a9cVar.stickerVerified = 2;
                                        }
                                        i++;
                                        arrayList2 = arrayList;
                                    }
                                    c = 0;
                                } else {
                                    c = 0;
                                    int size3 = arrayList2.size();
                                    int i3 = 0;
                                    while (true) {
                                        arrayList2 = arrayList2;
                                        if (i3 < size3) {
                                            ((a9c) arrayList2.get(i3)).stickerVerified = 2;
                                            i3++;
                                        }
                                    }
                                }
                                jq7 notificationCenter = ut6Var2.getNotificationCenter();
                                Object[] objArr = new Object[1];
                                objArr[c] = arrayList2;
                                notificationCenter.k(jq7.s1, objArr);
                                hg7 messagesStorage = ut6Var2.getMessagesStorage();
                                messagesStorage.getClass();
                                Utilities.d.b(new q51(messagesStorage, arrayList2, (byte) 16));
                                break;
                            default:
                                ut6 ut6Var3 = ut6Var;
                                String str4 = str;
                                TLObject tLObject3 = tLObject;
                                HashMap hashMap = ut6Var3.O0;
                                ArrayList arrayList3 = (ArrayList) hashMap.get(str4);
                                if (arrayList3 != null) {
                                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                        if (tLObject3 != null) {
                                            ((qjf) arrayList3.get(i4)).a(Boolean.TRUE, (jpd) tLObject3);
                                        } else {
                                            ((qjf) arrayList3.get(i4)).a(Boolean.FALSE, null);
                                        }
                                    }
                                }
                                hashMap.remove(str4);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
