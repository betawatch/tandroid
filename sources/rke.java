// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rke implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ske b;

    public /* synthetic */ rke(ske skeVar, byte b) {
        this.a = b;
        this.b = skeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ske skeVar = this.b;
        switch (b) {
            case 0:
                skeVar.l0();
                break;
            default:
                for (y3f y3fVar : skeVar.f) {
                    y3fVar.e();
                }
                xa xaVar = skeVar.a;
                if (xaVar != null && xaVar.j3 != null) {
                    if (skeVar.r != qi6.c() || !TextUtils.equals(skeVar.s, ske.n0())) {
                        skeVar.a.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
