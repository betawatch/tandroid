// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class s6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qa4 b;

    public /* synthetic */ s6d(qa4 qa4Var, byte b) {
        this.a = b;
        this.b = qa4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final qa4 qa4Var = this.b;
        switch (b) {
            case 0:
                if (!qa4Var.c) {
                    qa4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (v6d v6dVar : ((HashMap) qa4Var.d).values()) {
                        if (!TextUtils.isEmpty(v6dVar.b) && currentTimeMillis - v6dVar.a <= 604800000) {
                            arrayList.add(0, v6dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() { // from class: t6d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        qa4 qa4Var2 = qa4Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    v6d v6dVar2 = (v6d) arrayList2.get(i);
                                                    ((HashMap) qa4Var2.d).put(v6dVar2.b, v6dVar2);
                                                }
                                                qa4Var2.a = true;
                                                qa4Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(gf4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        lf4.g(e, true);
                                                        qa4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                u6d u6dVar = new u6d();
                                                u6dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(u6dVar.getObjectSize());
                                                u6dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    lf4.g(e2, true);
                                                }
                                                am.f3(new s6d(qa4Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() { // from class: t6d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            qa4 qa4Var2 = qa4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        v6d v6dVar2 = (v6d) arrayList2.get(i);
                                        ((HashMap) qa4Var2.d).put(v6dVar2.b, v6dVar2);
                                    }
                                    qa4Var2.a = true;
                                    qa4Var2.b = false;
                                    break;
                                default:
                                    File file = new File(gf4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            lf4.g(e, true);
                                            qa4Var2.c = false;
                                            return;
                                        }
                                    }
                                    u6d u6dVar = new u6d();
                                    u6dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(u6dVar.getObjectSize());
                                    u6dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        lf4.g(e2, true);
                                    }
                                    am.f3(new s6d(qa4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(gf4.A(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        u6d u6dVar = new u6d();
                        u6dVar.readParams(serializedData, true);
                        arrayList2.addAll(u6dVar.a);
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                    am.f3(new Runnable() { // from class: t6d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            qa4 qa4Var2 = qa4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        v6d v6dVar2 = (v6d) arrayList22.get(i);
                                        ((HashMap) qa4Var2.d).put(v6dVar2.b, v6dVar2);
                                    }
                                    qa4Var2.a = true;
                                    qa4Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(gf4.A(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            lf4.g(e2, true);
                                            qa4Var2.c = false;
                                            return;
                                        }
                                    }
                                    u6d u6dVar2 = new u6d();
                                    u6dVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(u6dVar2.getObjectSize());
                                    u6dVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        lf4.g(e22, true);
                                    }
                                    am.f3(new s6d(qa4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    qa4Var.a = true;
                    break;
                }
            default:
                qa4Var.c = false;
                break;
        }
    }
}
