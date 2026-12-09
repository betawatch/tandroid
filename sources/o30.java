// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o30 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ o30(p30 p30Var, String str, ArrayList arrayList) {
        this.b = p30Var;
        this.d = str;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        String str2 = null;
        String str3 = this.d;
        ArrayList arrayList = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.f3(new o30(p30Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = kh6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str2 = S0;
                    }
                    int i = (str2 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i];
                    strArr[0] = lowerCase;
                    if (str2 != null) {
                        strArr[1] = str2;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        pa7 pa7Var = (pa7) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String J0 = pa7Var.J0();
                                if (J0 != null && J0.length() != 0) {
                                    if (J0.toLowerCase().contains(str4)) {
                                        arrayList2.add(pa7Var);
                                    } else {
                                        int i4 = pa7Var.D;
                                        TLRPC.Message message = pa7Var.k;
                                        TLRPC.Document document = i4 == 0 ? message.media.webpage.document : message.media.document;
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 < document.attributes.size()) {
                                                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i5);
                                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                    String str5 = documentAttribute.performer;
                                                    z = str5 != null ? str5.toLowerCase().contains(str4) : false;
                                                    if (!z && (str = documentAttribute.title) != null) {
                                                        z = str.toLowerCase().contains(str4);
                                                    }
                                                } else {
                                                    i5++;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                        if (z) {
                                            arrayList2.add(pa7Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    bm.f3(new o30(p30Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                q30 q30Var = p30Var.n;
                if (q30Var.m1) {
                    q30Var.l1 = true;
                    p30Var.d = arrayList;
                    p30Var.e = str3;
                    p30Var.f();
                    q30Var.o1.m0(0);
                    op9.r(null, null, 2131747910, new Object[]{str3}, q30Var.s1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o30(p30 p30Var, ArrayList arrayList, String str) {
        this.b = p30Var;
        this.c = arrayList;
        this.d = str;
    }
}
