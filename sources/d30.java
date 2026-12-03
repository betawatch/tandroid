// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d30 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ e30 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ d30(e30 e30Var, String str, ArrayList arrayList) {
        this.b = e30Var;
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
        e30 e30Var = this.b;
        switch (b) {
            case 0:
                e30Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    ol.d3(new d30(e30Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = of6.D0().S0(lowerCase, true, false);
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
                        s87 s87Var = (s87) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String I0 = s87Var.I0();
                                if (I0 != null && I0.length() != 0) {
                                    if (I0.toLowerCase().contains(str4)) {
                                        arrayList2.add(s87Var);
                                    } else {
                                        int i4 = s87Var.D;
                                        TLRPC.Message message = s87Var.k;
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
                                            arrayList2.add(s87Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    ol.d3(new d30(e30Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                f30 f30Var = e30Var.n;
                if (f30Var.m1) {
                    f30Var.l1 = true;
                    e30Var.d = arrayList;
                    e30Var.e = str3;
                    e30Var.f();
                    f30Var.o1.m0(0);
                    cn9.r(null, null, 2131747958, new Object[]{str3}, f30Var.s1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ d30(e30 e30Var, ArrayList arrayList, String str) {
        this.b = e30Var;
        this.c = arrayList;
        this.d = str;
    }
}
