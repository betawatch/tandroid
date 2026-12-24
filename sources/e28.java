// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j28 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ e28(j28 j28Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = j28Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        j28 j28Var = this.b;
        switch (b) {
            case 0:
                if (!j28Var.e(message, j28.l(j28Var.a))) {
                    j28Var.b(message, new e28(j28Var, message, (byte) 3));
                    break;
                } else {
                    j28Var.b.a(message);
                    break;
                }
            case 1:
                j28Var.getClass();
                j28Var.b(message, new e28(j28Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = j28Var.i;
                HashSet hashSet = j28Var.e;
                d08 d08Var = j28Var.b;
                String l = j28.l(j28Var.a);
                if (!j28Var.e(message, l)) {
                    String a = j28.a(message, l);
                    if (j28Var.m((String) j28Var.c.get(j28.g(message)), l) && !j28Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        d08Var.a(message);
                        j28Var.k = message.message.length() + j28Var.k;
                        if (arrayList.size() < 20 && j28Var.k < 32000) {
                            if (j28Var.j == null) {
                                j57 j57Var = new j57(j28Var, (byte) 28);
                                j28Var.j = j57Var;
                                cn.h3(j57Var, 80L);
                                break;
                            }
                        } else {
                            j57 j57Var2 = j28Var.j;
                            if (j57Var2 != null) {
                                cn.r(j57Var2);
                            }
                            j28Var.c();
                            break;
                        }
                    }
                } else {
                    d08Var.a(message);
                    break;
                }
                break;
            default:
                j28Var.b.a(message);
                break;
        }
    }
}
