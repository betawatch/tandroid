// default package

import java.util.HashMap;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn3 implements vn3 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ float[] c;
    public final /* synthetic */ wn3 d;
    public final /* synthetic */ tn3 e;

    public /* synthetic */ pn3(boolean[] zArr, wn3 wn3Var, t5c t5cVar, float[] fArr) {
        this.b = zArr;
        this.d = wn3Var;
        this.e = t5cVar;
        this.c = fArr;
    }

    @Override // vn3
    public final void a(boolean z) {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                wn3 wn3Var = this.d;
                t5c t5cVar = (t5c) this.e;
                float[] fArr = this.c;
                un3[] un3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (!z) {
                        un3 un3Var = (un3) wn3Var.b;
                        if (un3Var != null && un3Var.f == 0 && !DictationAsr.z(un3Var) && !xo3.b()) {
                            HashMap hashMap = v5c.T;
                            Integer num = t5cVar.a;
                            hashMap.remove(num);
                            v5c.S.remove(num);
                            v5c.p(t5cVar.b);
                            break;
                        } else {
                            t5cVar.a(null, null, true);
                            break;
                        }
                    } else {
                        new Thread(new mn3(fArr, wn3Var, t5cVar, zArr), "DictationAsrFile").start();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                hab habVar = (hab) this.e;
                float[] fArr2 = this.c;
                wn3 wn3Var2 = this.d;
                un3[] un3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    if (!z) {
                        habVar.a(null, null, true);
                        break;
                    } else {
                        new Thread(new bp1(fArr2, wn3Var2, habVar, zArr2, (byte) 13), "DictationAsrFile").start();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ pn3(boolean[] zArr, hab habVar, float[] fArr, wn3 wn3Var) {
        this.b = zArr;
        this.e = habVar;
        this.c = fArr;
        this.d = wn3Var;
    }
}
