// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja4 b;

    public /* synthetic */ a6d(ja4 ja4Var, byte b) {
        this.a = b;
        this.b = ja4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final ja4 ja4Var = this.b;
        switch (b) {
            case 0:
                if (!ja4Var.c) {
                    ja4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (d6d d6dVar : ((HashMap) ja4Var.d).values()) {
                        if (!TextUtils.isEmpty(d6dVar.b) && currentTimeMillis - d6dVar.a <= 604800000) {
                            arrayList.add(0, d6dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() { // from class: b6d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        ja4 ja4Var2 = ja4Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    d6d d6dVar2 = (d6d) arrayList2.get(i);
                                                    ((HashMap) ja4Var2.d).put(d6dVar2.b, d6dVar2);
                                                }
                                                ja4Var2.a = true;
                                                ja4Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(ze4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        ef4.g(e, true);
                                                        ja4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                c6d c6dVar = new c6d();
                                                c6dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(c6dVar.getObjectSize());
                                                c6dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    ef4.g(e2, true);
                                                }
                                                pl.e3(new a6d(ja4Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() { // from class: b6d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            ja4 ja4Var2 = ja4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        d6d d6dVar2 = (d6d) arrayList2.get(i);
                                        ((HashMap) ja4Var2.d).put(d6dVar2.b, d6dVar2);
                                    }
                                    ja4Var2.a = true;
                                    ja4Var2.b = false;
                                    break;
                                default:
                                    File file = new File(ze4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            ef4.g(e, true);
                                            ja4Var2.c = false;
                                            return;
                                        }
                                    }
                                    c6d c6dVar = new c6d();
                                    c6dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(c6dVar.getObjectSize());
                                    c6dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        ef4.g(e2, true);
                                    }
                                    pl.e3(new a6d(ja4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(ze4.A(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        c6d c6dVar = new c6d();
                        c6dVar.readParams(serializedData, true);
                        arrayList2.addAll(c6dVar.a);
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    pl.e3(new Runnable() { // from class: b6d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            ja4 ja4Var2 = ja4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        d6d d6dVar2 = (d6d) arrayList22.get(i);
                                        ((HashMap) ja4Var2.d).put(d6dVar2.b, d6dVar2);
                                    }
                                    ja4Var2.a = true;
                                    ja4Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(ze4.A(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            ef4.g(e2, true);
                                            ja4Var2.c = false;
                                            return;
                                        }
                                    }
                                    c6d c6dVar2 = new c6d();
                                    c6dVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(c6dVar2.getObjectSize());
                                    c6dVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        ef4.g(e22, true);
                                    }
                                    pl.e3(new a6d(ja4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ja4Var.a = true;
                    break;
                }
            default:
                ja4Var.c = false;
                break;
        }
    }
}
