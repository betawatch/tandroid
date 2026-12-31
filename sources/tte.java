// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tte implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ute b;

    public /* synthetic */ tte(ute uteVar, byte b) {
        this.a = b;
        this.b = uteVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ute uteVar = this.b;
        switch (b) {
            case 0:
                uteVar.k0();
                break;
            default:
                for (fcf fcfVar : uteVar.f) {
                    fcfVar.e();
                }
                za zaVar = uteVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    if (uteVar.r != cf6.c() || !TextUtils.equals(uteVar.s, ute.m0())) {
                        uteVar.a.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
