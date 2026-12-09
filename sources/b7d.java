// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra4 b;

    public /* synthetic */ b7d(ra4 ra4Var, byte b) {
        this.a = b;
        this.b = ra4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final ra4 ra4Var = this.b;
        switch (b) {
            case 0:
                if (!ra4Var.c) {
                    ra4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (e7d e7dVar : ((HashMap) ra4Var.d).values()) {
                        if (!TextUtils.isEmpty(e7dVar.b) && currentTimeMillis - e7dVar.a <= 604800000) {
                            arrayList.add(0, e7dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() { // from class: c7d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        ra4 ra4Var2 = ra4Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    e7d e7dVar2 = (e7d) arrayList2.get(i);
                                                    ((HashMap) ra4Var2.d).put(e7dVar2.b, e7dVar2);
                                                }
                                                ra4Var2.a = true;
                                                ra4Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(hf4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        mf4.g(e, true);
                                                        ra4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                d7d d7dVar = new d7d();
                                                d7dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(d7dVar.getObjectSize());
                                                d7dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    mf4.g(e2, true);
                                                }
                                                bm.f3(new b7d(ra4Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() { // from class: c7d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            ra4 ra4Var2 = ra4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        e7d e7dVar2 = (e7d) arrayList2.get(i);
                                        ((HashMap) ra4Var2.d).put(e7dVar2.b, e7dVar2);
                                    }
                                    ra4Var2.a = true;
                                    ra4Var2.b = false;
                                    break;
                                default:
                                    File file = new File(hf4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                            ra4Var2.c = false;
                                            return;
                                        }
                                    }
                                    d7d d7dVar = new d7d();
                                    d7dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(d7dVar.getObjectSize());
                                    d7dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        mf4.g(e2, true);
                                    }
                                    bm.f3(new b7d(ra4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(hf4.A(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        d7d d7dVar = new d7d();
                        d7dVar.readParams(serializedData, true);
                        arrayList2.addAll(d7dVar.a);
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                    bm.f3(new Runnable() { // from class: c7d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            ra4 ra4Var2 = ra4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        e7d e7dVar2 = (e7d) arrayList22.get(i);
                                        ((HashMap) ra4Var2.d).put(e7dVar2.b, e7dVar2);
                                    }
                                    ra4Var2.a = true;
                                    ra4Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(hf4.A(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            mf4.g(e2, true);
                                            ra4Var2.c = false;
                                            return;
                                        }
                                    }
                                    d7d d7dVar2 = new d7d();
                                    d7dVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(d7dVar2.getObjectSize());
                                    d7dVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        mf4.g(e22, true);
                                    }
                                    bm.f3(new b7d(ra4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ra4Var.a = true;
                    break;
                }
            default:
                ra4Var.c = false;
                break;
        }
    }
}
