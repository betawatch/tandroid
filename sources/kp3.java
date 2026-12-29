// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ y0f c;

    public /* synthetic */ kp3(boolean[] zArr, y0f y0fVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = y0fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                y0f y0fVar = this.c;
                yp3[] yp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    y0fVar.a(null, null, true);
                    break;
                }
                break;
            case 1:
                boolean[] zArr2 = this.b;
                y0f y0fVar2 = this.c;
                yp3[] yp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    y0fVar2.a(null, null, true);
                    break;
                }
                break;
            case 2:
                boolean[] zArr3 = this.b;
                y0f y0fVar3 = this.c;
                yp3[] yp3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    y0fVar3.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr4 = this.b;
                y0f y0fVar4 = this.c;
                yp3[] yp3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    y0fVar4.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
