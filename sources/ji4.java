// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg b;

    public /* synthetic */ ji4(wg wgVar, byte b) {
        this.a = b;
        this.b = wgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wg wgVar = this.b;
        switch (b) {
            case 0:
                ((ri4) wgVar.c).a(wgVar.b, -4, (ArrayList) wgVar.d);
                break;
            case 1:
                ((ri4) wgVar.c).a(wgVar.b, -3, (ArrayList) wgVar.d);
                break;
            default:
                ((ri4) wgVar.c).a(wgVar.b, -4, (ArrayList) wgVar.d);
                break;
        }
    }
}
