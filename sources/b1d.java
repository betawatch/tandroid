// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m94 b;

    public /* synthetic */ b1d(m94 m94Var, byte b) {
        this.a = b;
        this.b = m94Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final m94 m94Var = this.b;
        switch (b) {
            case 0:
                if (!m94Var.c) {
                    m94Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (e1d e1dVar : ((HashMap) m94Var.d).values()) {
                        if (!TextUtils.isEmpty(e1dVar.b) && currentTimeMillis - e1dVar.a <= 604800000) {
                            arrayList.add(0, e1dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.c(new Runnable() { // from class: c1d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        m94 m94Var2 = m94Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    e1d e1dVar2 = (e1d) arrayList2.get(i);
                                                    ((HashMap) m94Var2.d).put(e1dVar2.b, e1dVar2);
                                                }
                                                m94Var2.a = true;
                                                m94Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(ad4.z(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        fd4.g(e, true);
                                                        m94Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                d1d d1dVar = new d1d();
                                                d1dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(d1dVar.getObjectSize());
                                                d1dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    fd4.g(e2, true);
                                                }
                                                hm.c3(new b1d(m94Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.c(new Runnable() { // from class: c1d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            m94 m94Var2 = m94Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        e1d e1dVar2 = (e1d) arrayList2.get(i);
                                        ((HashMap) m94Var2.d).put(e1dVar2.b, e1dVar2);
                                    }
                                    m94Var2.a = true;
                                    m94Var2.b = false;
                                    break;
                                default:
                                    File file = new File(ad4.z(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                            m94Var2.c = false;
                                            return;
                                        }
                                    }
                                    d1d d1dVar = new d1d();
                                    d1dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(d1dVar.getObjectSize());
                                    d1dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        fd4.g(e2, true);
                                    }
                                    hm.c3(new b1d(m94Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(ad4.z(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        d1d d1dVar = new d1d();
                        d1dVar.readParams(serializedData, true);
                        arrayList2.addAll(d1dVar.a);
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                    hm.c3(new Runnable() { // from class: c1d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            m94 m94Var2 = m94Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        e1d e1dVar2 = (e1d) arrayList22.get(i);
                                        ((HashMap) m94Var2.d).put(e1dVar2.b, e1dVar2);
                                    }
                                    m94Var2.a = true;
                                    m94Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(ad4.z(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            fd4.g(e2, true);
                                            m94Var2.c = false;
                                            return;
                                        }
                                    }
                                    d1d d1dVar2 = new d1d();
                                    d1dVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(d1dVar2.getObjectSize());
                                    d1dVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        fd4.g(e22, true);
                                    }
                                    hm.c3(new b1d(m94Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    m94Var.a = true;
                    break;
                }
            default:
                m94Var.c = false;
                break;
        }
    }
}
