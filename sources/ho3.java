// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ kac c;

    public /* synthetic */ ho3(boolean[] zArr, kac kacVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = kacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                kac kacVar = this.c;
                so3[] so3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    kacVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                kac kacVar2 = this.c;
                so3[] so3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    kacVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
