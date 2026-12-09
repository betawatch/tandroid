// default package

import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ glc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ tg(glc glcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(hashMap);
                break;
            default:
                glcVar.a(hashMap);
                break;
        }
    }
}
