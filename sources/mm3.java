// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ j9f c;

    public /* synthetic */ mm3(boolean[] zArr, j9f j9fVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = j9fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                j9f j9fVar = this.c;
                ym3[] ym3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    j9fVar.a(null, null, true);
                    break;
                }
                break;
            case 1:
                boolean[] zArr2 = this.b;
                j9f j9fVar2 = this.c;
                ym3[] ym3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    j9fVar2.a(null, null, true);
                    break;
                }
                break;
            case 2:
                boolean[] zArr3 = this.b;
                j9f j9fVar3 = this.c;
                ym3[] ym3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    j9fVar3.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr4 = this.b;
                j9f j9fVar4 = this.c;
                ym3[] ym3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    j9fVar4.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
