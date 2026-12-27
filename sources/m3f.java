// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m3f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qf4 b;

    public /* synthetic */ m3f(qf4 qf4Var, byte b) {
        this.a = b;
        this.b = qf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final qf4 qf4Var = this.b;
        switch (b) {
            case 0:
                if (!qf4Var.c) {
                    qf4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (p3f p3fVar : ((HashMap) qf4Var.d).values()) {
                        if (!TextUtils.isEmpty(p3fVar.b) && currentTimeMillis - p3fVar.a <= 604800000) {
                            arrayList.add(0, p3fVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() { // from class: n3f
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        qf4 qf4Var2 = qf4Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    p3f p3fVar2 = (p3f) arrayList2.get(i);
                                                    ((HashMap) qf4Var2.d).put(p3fVar2.b, p3fVar2);
                                                }
                                                qf4Var2.a = true;
                                                qf4Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(gk4.B(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        lk4.g(e, true);
                                                        qf4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                o3f o3fVar = new o3f();
                                                o3fVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(o3fVar.getObjectSize());
                                                o3fVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    lk4.g(e2, true);
                                                }
                                                an.h3(new m3f(qf4Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() { // from class: n3f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            qf4 qf4Var2 = qf4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        p3f p3fVar2 = (p3f) arrayList2.get(i);
                                        ((HashMap) qf4Var2.d).put(p3fVar2.b, p3fVar2);
                                    }
                                    qf4Var2.a = true;
                                    qf4Var2.b = false;
                                    break;
                                default:
                                    File file = new File(gk4.B(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            lk4.g(e, true);
                                            qf4Var2.c = false;
                                            return;
                                        }
                                    }
                                    o3f o3fVar = new o3f();
                                    o3fVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(o3fVar.getObjectSize());
                                    o3fVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        lk4.g(e2, true);
                                    }
                                    an.h3(new m3f(qf4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(gk4.B(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        o3f o3fVar = new o3f();
                        o3fVar.readParams(serializedData, true);
                        arrayList2.addAll(o3fVar.a);
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                    an.h3(new Runnable() { // from class: n3f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            qf4 qf4Var2 = qf4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        p3f p3fVar2 = (p3f) arrayList22.get(i);
                                        ((HashMap) qf4Var2.d).put(p3fVar2.b, p3fVar2);
                                    }
                                    qf4Var2.a = true;
                                    qf4Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(gk4.B(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            lk4.g(e2, true);
                                            qf4Var2.c = false;
                                            return;
                                        }
                                    }
                                    o3f o3fVar2 = new o3f();
                                    o3fVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(o3fVar2.getObjectSize());
                                    o3fVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        lk4.g(e22, true);
                                    }
                                    an.h3(new m3f(qf4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    qf4Var.a = true;
                    break;
                }
            default:
                qf4Var.c = false;
                break;
        }
    }
}
