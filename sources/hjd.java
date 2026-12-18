// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hjd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue4 b;

    public /* synthetic */ hjd(ue4 ue4Var, byte b) {
        this.a = b;
        this.b = ue4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final ue4 ue4Var = this.b;
        switch (b) {
            case 0:
                if (!ue4Var.c) {
                    ue4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (kjd kjdVar : ((HashMap) ue4Var.d).values()) {
                        if (!TextUtils.isEmpty(kjdVar.b) && currentTimeMillis - kjdVar.a <= 604800000) {
                            arrayList.add(0, kjdVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() { // from class: ijd
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        ue4 ue4Var2 = ue4Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    kjd kjdVar2 = (kjd) arrayList2.get(i);
                                                    ((HashMap) ue4Var2.d).put(kjdVar2.b, kjdVar2);
                                                }
                                                ue4Var2.a = true;
                                                ue4Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(kj4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        pj4.g(e, true);
                                                        ue4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                jjd jjdVar = new jjd();
                                                jjdVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(jjdVar.getObjectSize());
                                                jjdVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    pj4.g(e2, true);
                                                }
                                                cm.f3(new hjd(ue4Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() { // from class: ijd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            ue4 ue4Var2 = ue4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        kjd kjdVar2 = (kjd) arrayList2.get(i);
                                        ((HashMap) ue4Var2.d).put(kjdVar2.b, kjdVar2);
                                    }
                                    ue4Var2.a = true;
                                    ue4Var2.b = false;
                                    break;
                                default:
                                    File file = new File(kj4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                            ue4Var2.c = false;
                                            return;
                                        }
                                    }
                                    jjd jjdVar = new jjd();
                                    jjdVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(jjdVar.getObjectSize());
                                    jjdVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        pj4.g(e2, true);
                                    }
                                    cm.f3(new hjd(ue4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(kj4.A(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        jjd jjdVar = new jjd();
                        jjdVar.readParams(serializedData, true);
                        arrayList2.addAll(jjdVar.a);
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    cm.f3(new Runnable() { // from class: ijd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            ue4 ue4Var2 = ue4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        kjd kjdVar2 = (kjd) arrayList22.get(i);
                                        ((HashMap) ue4Var2.d).put(kjdVar2.b, kjdVar2);
                                    }
                                    ue4Var2.a = true;
                                    ue4Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(kj4.A(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            pj4.g(e2, true);
                                            ue4Var2.c = false;
                                            return;
                                        }
                                    }
                                    jjd jjdVar2 = new jjd();
                                    jjdVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(jjdVar2.getObjectSize());
                                    jjdVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        pj4.g(e22, true);
                                    }
                                    cm.f3(new hjd(ue4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ue4Var.a = true;
                    break;
                }
            default:
                ue4Var.c = false;
                break;
        }
    }
}
