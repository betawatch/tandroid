// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class t4c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u4c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ t4c(u4c u4cVar, String str, int i, byte b) {
        this.a = b;
        this.b = u4cVar;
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
                u4c u4cVar = this.b;
                String str = this.c;
                int i = this.d;
                u4cVar.getClass();
                Utilities.g.b(new t4c(u4cVar, str, i, (byte) 1));
                break;
            default:
                u4c u4cVar2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                v4c v4cVar = u4cVar2.h;
                ArrayList arrayList = v4cVar.f;
                String lowerCase = str2.trim().toLowerCase();
                String str3 = null;
                if (lowerCase.length() == 0) {
                    ul.e3(new xla((Object) u4cVar2, i2, (Object) str3, (Object) str3, (byte) 14));
                    break;
                } else {
                    boolean z = false;
                    String S0 = fg6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str3 = S0;
                    }
                    int i3 = (str3 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i3];
                    strArr[0] = lowerCase;
                    if (str3 != null) {
                        strArr[1] = str3;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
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
                            String K = i5 == 0 ? chat.title : se2.K(chat, z2);
                            if (K != null) {
                                String lowerCase2 = K.toLowerCase();
                                for (int i7 = z2; i7 < i3; i7++) {
                                    String str4 = strArr[i7];
                                    if (lowerCase2.startsWith(str4) || to9.t(" ", str4, lowerCase2)) {
                                        i6 = 1;
                                        if (i6 == 0) {
                                            arrayList2.add(chat);
                                            arrayList3.add((String) v4cVar.h.get(i4));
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
                    ul.e3(new xla((Object) u4cVar2, i2, (Object) arrayList2, (Object) arrayList3, (byte) 14));
                    break;
                }
                break;
        }
    }
}
