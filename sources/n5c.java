// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o5c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ n5c(o5c o5cVar, String str, int i, byte b) {
        this.a = b;
        this.b = o5cVar;
        this.c = str;
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        switch (this.a) {
            case 0:
                o5c o5cVar = this.b;
                String str = this.c;
                int i = this.d;
                o5cVar.getClass();
                Utilities.g.b(new n5c(o5cVar, str, i, (byte) 1));
                break;
            default:
                o5c o5cVar2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                p5c p5cVar = o5cVar2.h;
                ArrayList arrayList = p5cVar.f;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList2 = null;
                if (lowerCase.length() == 0) {
                    bm.f3(new wka((gf9) o5cVar2, i2, arrayList2, (Serializable) arrayList2, (byte) 15));
                    break;
                } else {
                    boolean z = false;
                    String S0 = kh6.D0().S0(lowerCase, true, false);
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
                        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i4);
                        int i5 = z ? 1 : 0;
                        int i6 = i5;
                        boolean z2 = z;
                        while (true) {
                            if (i5 >= 2) {
                                break;
                            }
                            String K = i5 == 0 ? chat.title : we2.K(chat, z2);
                            if (K != null) {
                                String lowerCase2 = K.toLowerCase();
                                for (int i7 = z2; i7 < i3; i7++) {
                                    String str3 = strArr[i7];
                                    if (lowerCase2.startsWith(str3) || op9.t(" ", str3, lowerCase2)) {
                                        i6 = 1;
                                        if (i6 == 0) {
                                            arrayList3.add(chat);
                                            arrayList4.add((String) p5cVar.h.get(i4));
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
                    bm.f3(new wka((gf9) o5cVar2, i2, arrayList3, (Serializable) arrayList4, (byte) 15));
                    break;
                }
                break;
        }
    }
}
