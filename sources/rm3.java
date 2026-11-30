// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ q6c c;

    public /* synthetic */ rm3(boolean[] zArr, q6c q6cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = q6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                q6c q6cVar = this.c;
                an3[] an3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    q6cVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                q6c q6cVar2 = this.c;
                an3[] an3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    q6cVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
