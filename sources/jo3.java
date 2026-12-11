// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ yac c;

    public /* synthetic */ jo3(boolean[] zArr, yac yacVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = yacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                yac yacVar = this.c;
                uo3[] uo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    yacVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                yac yacVar2 = this.c;
                uo3[] uo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    yacVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
