// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb4 b;

    public /* synthetic */ n8d(eb4 eb4Var, byte b) {
        this.a = b;
        this.b = eb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final eb4 eb4Var = this.b;
        switch (b) {
            case 0:
                if (!eb4Var.c) {
                    eb4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (q8d q8dVar : ((HashMap) eb4Var.d).values()) {
                        if (!TextUtils.isEmpty(q8dVar.b) && currentTimeMillis - q8dVar.a <= 604800000) {
                            arrayList.add(0, q8dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() { // from class: o8d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        eb4 eb4Var2 = eb4Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    q8d q8dVar2 = (q8d) arrayList2.get(i);
                                                    ((HashMap) eb4Var2.d).put(q8dVar2.b, q8dVar2);
                                                }
                                                eb4Var2.a = true;
                                                eb4Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(uf4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        zf4.g(e, true);
                                                        eb4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                p8d p8dVar = new p8d();
                                                p8dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(p8dVar.getObjectSize());
                                                p8dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    zf4.g(e2, true);
                                                }
                                                bm.f3(new n8d(eb4Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() { // from class: o8d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            eb4 eb4Var2 = eb4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        q8d q8dVar2 = (q8d) arrayList2.get(i);
                                        ((HashMap) eb4Var2.d).put(q8dVar2.b, q8dVar2);
                                    }
                                    eb4Var2.a = true;
                                    eb4Var2.b = false;
                                    break;
                                default:
                                    File file = new File(uf4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                            eb4Var2.c = false;
                                            return;
                                        }
                                    }
                                    p8d p8dVar = new p8d();
                                    p8dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(p8dVar.getObjectSize());
                                    p8dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        zf4.g(e2, true);
                                    }
                                    bm.f3(new n8d(eb4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(uf4.A(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        p8d p8dVar = new p8d();
                        p8dVar.readParams(serializedData, true);
                        arrayList2.addAll(p8dVar.a);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    bm.f3(new Runnable() { // from class: o8d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            eb4 eb4Var2 = eb4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        q8d q8dVar2 = (q8d) arrayList22.get(i);
                                        ((HashMap) eb4Var2.d).put(q8dVar2.b, q8dVar2);
                                    }
                                    eb4Var2.a = true;
                                    eb4Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(uf4.A(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            zf4.g(e2, true);
                                            eb4Var2.c = false;
                                            return;
                                        }
                                    }
                                    p8d p8dVar2 = new p8d();
                                    p8dVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(p8dVar2.getObjectSize());
                                    p8dVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        zf4.g(e22, true);
                                    }
                                    bm.f3(new n8d(eb4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    eb4Var.a = true;
                    break;
                }
            default:
                eb4Var.c = false;
                break;
        }
    }
}
