// default package

import java.util.HashMap;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm3 implements ym3 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ float[] c;
    public final /* synthetic */ zm3 d;
    public final /* synthetic */ wm3 e;

    public /* synthetic */ sm3(boolean[] zArr, zm3 zm3Var, j5c j5cVar, float[] fArr) {
        this.b = zArr;
        this.d = zm3Var;
        this.e = j5cVar;
        this.c = fArr;
    }

    @Override // ym3
    public final void a(boolean z) {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                zm3 zm3Var = this.d;
                j5c j5cVar = (j5c) this.e;
                float[] fArr = this.c;
                xm3[] xm3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (!z) {
                        xm3 xm3Var = (xm3) zm3Var.b;
                        if (xm3Var != null && xm3Var.f == 0 && !DictationAsr.z(xm3Var) && !ao3.b()) {
                            HashMap hashMap = l5c.T;
                            Integer num = j5cVar.a;
                            hashMap.remove(num);
                            l5c.S.remove(num);
                            l5c.p(j5cVar.b);
                            break;
                        } else {
                            j5cVar.a(null, null, true);
                            break;
                        }
                    } else {
                        new Thread(new pm3(fArr, zm3Var, j5cVar, zArr), "DictationAsrFile").start();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                y9b y9bVar = (y9b) this.e;
                float[] fArr2 = this.c;
                zm3 zm3Var2 = this.d;
                xm3[] xm3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    if (!z) {
                        y9bVar.a(null, null, true);
                        break;
                    } else {
                        new Thread(new co1(fArr2, zm3Var2, y9bVar, zArr2, (byte) 13), "DictationAsrFile").start();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sm3(boolean[] zArr, y9b y9bVar, float[] fArr, zm3 zm3Var) {
        this.b = zArr;
        this.e = y9bVar;
        this.c = fArr;
        this.d = zm3Var;
    }
}
