// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class px2 extends zmd {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ px2(String str, tmd tmdVar, int i, byte b) {
        super(str, tmdVar, i);
        this.b = b;
    }

    @Override // zmd
    public final void a() {
        byte b = this.b;
        tmd tmdVar = this.a;
        switch (b) {
            case 0:
                try {
                    tmdVar.b();
                    break;
                } catch (umd e) {
                    vq4 vq4Var = tmdVar.d;
                    vq4Var.d(e);
                    ArrayList arrayList = (ArrayList) vq4Var.r();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        yf5 yf5Var = (yf5) obj;
                        try {
                            try {
                                cn.g3(new u27((Object) yf5Var.c, vq4Var.b, yf5Var.a, (Object) "connect error: ".concat(zf5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            yf5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                tmdVar.d();
                break;
        }
    }
}
