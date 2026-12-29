// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dve implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tha b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ dve(tha thaVar, String str, int i, byte b) {
        this.a = b;
        this.b = thaVar;
        this.c = str;
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        switch (this.a) {
            case 0:
                tha thaVar = this.b;
                String str = this.c;
                int i = this.d;
                thaVar.getClass();
                Utilities.g.b(new dve(thaVar, str, i, (byte) 1));
                break;
            default:
                tha thaVar2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                eve eveVar = (eve) thaVar2.n;
                ArrayList arrayList = eveVar.f;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList2 = null;
                if (lowerCase.length() == 0) {
                    nm.h3(new xma((bh9) thaVar2, i2, arrayList2, (Serializable) arrayList2, (byte) 17));
                    break;
                } else {
                    boolean z = false;
                    String S0 = fj6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        arrayList2 = S0;
                    }
                    int i3 = (arrayList2 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i3];
                    strArr[0] = lowerCase;
                    if (arrayList2 != null) {
                        strArr[1] = arrayList2;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    int i4 = 0;
                    while (i4 < arrayList.size()) {
                        bxb bxbVar = (bxb) arrayList.get(i4);
                        int i5 = z ? 1 : 0;
                        int i6 = i5;
                        boolean z2 = z;
                        while (true) {
                            if (i5 >= 2) {
                                break;
                            }
                            String K = i5 == 0 ? bxbVar.title : qe2.K(bxbVar, z2);
                            if (K != null) {
                                String lowerCase2 = K.toLowerCase();
                                for (int i7 = z2; i7 < i3; i7++) {
                                    String str3 = strArr[i7];
                                    if (lowerCase2.startsWith(str3) || y69.s(" ", str3, lowerCase2)) {
                                        i6 = 1;
                                        if (i6 == 0) {
                                            arrayList3.add(bxbVar);
                                            arrayList4.add((String) eveVar.h.get(i4));
                                        }
                                    }
                                }
                                if (i6 == 0) {
                                }
                            }
                            i5++;
                            z2 = 0;
                        }
                        i4++;
                        z = false;
                    }
                    nm.h3(new xma((bh9) thaVar2, i2, arrayList3, (Serializable) arrayList4, (byte) 17));
                    break;
                }
                break;
        }
    }
}
