// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u84 b;

    public /* synthetic */ i2d(u84 u84Var, byte b) {
        this.a = b;
        this.b = u84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final u84 u84Var = this.b;
        switch (b) {
            case 0:
                if (!u84Var.c) {
                    u84Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (l2d l2dVar : ((HashMap) u84Var.d).values()) {
                        if (!TextUtils.isEmpty(l2dVar.b) && currentTimeMillis - l2dVar.a <= 604800000) {
                            arrayList.add(0, l2dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.c(new Runnable() { // from class: j2d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        u84 u84Var2 = u84Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    l2d l2dVar2 = (l2d) arrayList2.get(i);
                                                    ((HashMap) u84Var2.d).put(l2dVar2.b, l2dVar2);
                                                }
                                                u84Var2.a = true;
                                                u84Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(zc4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        ed4.g(e, true);
                                                        u84Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                k2d k2dVar = new k2d();
                                                k2dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(k2dVar.getObjectSize());
                                                k2dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    ed4.g(e2, true);
                                                }
                                                hl.d3(new i2d(u84Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.c(new Runnable() { // from class: j2d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            u84 u84Var2 = u84Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        l2d l2dVar2 = (l2d) arrayList2.get(i);
                                        ((HashMap) u84Var2.d).put(l2dVar2.b, l2dVar2);
                                    }
                                    u84Var2.a = true;
                                    u84Var2.b = false;
                                    break;
                                default:
                                    File file = new File(zc4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                            u84Var2.c = false;
                                            return;
                                        }
                                    }
                                    k2d k2dVar = new k2d();
                                    k2dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(k2dVar.getObjectSize());
                                    k2dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        ed4.g(e2, true);
                                    }
                                    hl.d3(new i2d(u84Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(zc4.A(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        k2d k2dVar = new k2d();
                        k2dVar.readParams(serializedData, true);
                        arrayList2.addAll(k2dVar.a);
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                    hl.d3(new Runnable() { // from class: j2d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            u84 u84Var2 = u84Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        l2d l2dVar2 = (l2d) arrayList22.get(i);
                                        ((HashMap) u84Var2.d).put(l2dVar2.b, l2dVar2);
                                    }
                                    u84Var2.a = true;
                                    u84Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(zc4.A(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            ed4.g(e2, true);
                                            u84Var2.c = false;
                                            return;
                                        }
                                    }
                                    k2d k2dVar2 = new k2d();
                                    k2dVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(k2dVar2.getObjectSize());
                                    k2dVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        ed4.g(e22, true);
                                    }
                                    hl.d3(new i2d(u84Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    u84Var.a = true;
                    break;
                }
            default:
                u84Var.c = false;
                break;
        }
    }
}
