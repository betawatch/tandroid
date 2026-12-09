// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class it3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ glc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ it3(glc glcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(arrayList);
                break;
            default:
                if (glcVar != null) {
                    glcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
