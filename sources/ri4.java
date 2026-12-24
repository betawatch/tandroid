// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg b;

    public /* synthetic */ ri4(xg xgVar, byte b) {
        this.a = b;
        this.b = xgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg xgVar = this.b;
        switch (b) {
            case 0:
                ((zi4) xgVar.c).a(xgVar.b, -4, (ArrayList) xgVar.d);
                break;
            case 1:
                ((zi4) xgVar.c).a(xgVar.b, -3, (ArrayList) xgVar.d);
                break;
            default:
                ((zi4) xgVar.c).a(xgVar.b, -4, (ArrayList) xgVar.d);
                break;
        }
    }
}
