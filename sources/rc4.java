// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug b;

    public /* synthetic */ rc4(ug ugVar, byte b) {
        this.a = b;
        this.b = ugVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ug ugVar = this.b;
        switch (b) {
            case 0:
                ((yc4) ugVar.c).a(ugVar.b, -4, (ArrayList) ugVar.d);
                break;
            case 1:
                ((yc4) ugVar.c).a(ugVar.b, -3, (ArrayList) ugVar.d);
                break;
            default:
                ((yc4) ugVar.c).a(ugVar.b, -4, (ArrayList) ugVar.d);
                break;
        }
    }
}
