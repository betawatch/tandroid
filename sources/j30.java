// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j30 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ k30 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ j30(k30 k30Var, String str, ArrayList arrayList) {
        this.b = k30Var;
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
        k30 k30Var = this.b;
        switch (b) {
            case 0:
                k30Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    ul.e3(new j30(k30Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = fg6.D0().S0(lowerCase, true, false);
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
                        k97 k97Var = (k97) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String J0 = k97Var.J0();
                                if (J0 != null && J0.length() != 0) {
                                    if (J0.toLowerCase().contains(str4)) {
                                        arrayList2.add(k97Var);
                                    } else {
                                        int i4 = k97Var.D;
                                        TLRPC.Message message = k97Var.k;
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
                                            arrayList2.add(k97Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    ul.e3(new j30(k30Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                l30 l30Var = k30Var.n;
                if (l30Var.m1) {
                    l30Var.l1 = true;
                    k30Var.d = arrayList;
                    k30Var.e = str3;
                    k30Var.f();
                    l30Var.o1.m0(0);
                    to9.r(null, null, 2131747919, new Object[]{str3}, l30Var.s1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j30(k30 k30Var, ArrayList arrayList, String str) {
        this.b = k30Var;
        this.c = arrayList;
        this.d = str;
    }
}
