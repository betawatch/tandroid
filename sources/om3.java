// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ j5c c;

    public /* synthetic */ om3(boolean[] zArr, j5c j5cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = j5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                j5c j5cVar = this.c;
                xm3[] xm3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    j5cVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                j5c j5cVar2 = this.c;
                xm3[] xm3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    j5cVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
