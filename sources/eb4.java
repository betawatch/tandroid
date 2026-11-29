// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class eb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cg b;

    public /* synthetic */ eb4(cg cgVar, byte b) {
        this.a = b;
        this.b = cgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cg cgVar = this.b;
        switch (b) {
            case 0:
                ((mb4) cgVar.c).a(cgVar.b, -4, (ArrayList) cgVar.d);
                break;
            case 1:
                ((mb4) cgVar.c).a(cgVar.b, -3, (ArrayList) cgVar.d);
                break;
            default:
                ((mb4) cgVar.c).a(cgVar.b, -4, (ArrayList) cgVar.d);
                break;
        }
    }
}
