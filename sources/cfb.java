// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class cfb implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfb b;

    public /* synthetic */ cfb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                pfb pfbVar = (pfb) obj;
                HashMap hashMap = xfbVar.H;
                byte b2 = pfbVar.e;
                int i = pfbVar.f;
                long j = pfbVar.d;
                if (b2 == 0 && i > 0) {
                    HashMap hashMap2 = (HashMap) hashMap.get(Long.valueOf(j));
                    if (hashMap2 != null) {
                        hashMap2.remove(Integer.valueOf(i));
                        if (hashMap2.isEmpty()) {
                            hashMap.remove(Long.valueOf(j));
                            break;
                        }
                    }
                } else {
                    HashMap hashMap3 = xfbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                xfbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                jkd jkdVar = (jkd) obj;
                xfbVar.n = false;
                if (jkdVar == null) {
                    xfbVar.p();
                    xfbVar.V();
                    break;
                } else {
                    xfbVar.a0(jkdVar, false, true, false);
                    xfbVar.S(false);
                    xfbVar.S(true);
                    break;
                }
        }
    }
}
