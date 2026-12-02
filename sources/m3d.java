// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p94 b;

    public /* synthetic */ m3d(p94 p94Var, byte b) {
        this.a = b;
        this.b = p94Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final p94 p94Var = this.b;
        switch (b) {
            case 0:
                if (!p94Var.c) {
                    p94Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (p3d p3dVar : ((HashMap) p94Var.d).values()) {
                        if (!TextUtils.isEmpty(p3dVar.b) && currentTimeMillis - p3dVar.a <= 604800000) {
                            arrayList.add(0, p3dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.c(new Runnable() { // from class: n3d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        p94 p94Var2 = p94Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    p3d p3dVar2 = (p3d) arrayList2.get(i);
                                                    ((HashMap) p94Var2.d).put(p3dVar2.b, p3dVar2);
                                                }
                                                p94Var2.a = true;
                                                p94Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(ud4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        zd4.g(e, true);
                                                        p94Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                o3d o3dVar = new o3d();
                                                o3dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(o3dVar.getObjectSize());
                                                o3dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    zd4.g(e2, true);
                                                }
                                                gl.d3(new m3d(p94Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.c(new Runnable() { // from class: n3d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            p94 p94Var2 = p94Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        p3d p3dVar2 = (p3d) arrayList2.get(i);
                                        ((HashMap) p94Var2.d).put(p3dVar2.b, p3dVar2);
                                    }
                                    p94Var2.a = true;
                                    p94Var2.b = false;
                                    break;
                                default:
                                    File file = new File(ud4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                            p94Var2.c = false;
                                            return;
                                        }
                                    }
                                    o3d o3dVar = new o3d();
                                    o3dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(o3dVar.getObjectSize());
                                    o3dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        zd4.g(e2, true);
                                    }
                                    gl.d3(new m3d(p94Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(ud4.A(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        o3d o3dVar = new o3d();
                        o3dVar.readParams(serializedData, true);
                        arrayList2.addAll(o3dVar.a);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                    gl.d3(new Runnable() { // from class: n3d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            p94 p94Var2 = p94Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        p3d p3dVar2 = (p3d) arrayList22.get(i);
                                        ((HashMap) p94Var2.d).put(p3dVar2.b, p3dVar2);
                                    }
                                    p94Var2.a = true;
                                    p94Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(ud4.A(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            zd4.g(e2, true);
                                            p94Var2.c = false;
                                            return;
                                        }
                                    }
                                    o3d o3dVar2 = new o3d();
                                    o3dVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(o3dVar2.getObjectSize());
                                    o3dVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        zd4.g(e22, true);
                                    }
                                    gl.d3(new m3d(p94Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    p94Var.a = true;
                    break;
                }
            default:
                p94Var.c = false;
                break;
        }
    }
}
