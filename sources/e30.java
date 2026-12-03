// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e30 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ f30 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ e30(f30 f30Var, String str, ArrayList arrayList) {
        this.b = f30Var;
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
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                f30Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pl.e3(new e30(f30Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = qf6.D0().S0(lowerCase, true, false);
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
                        u87 u87Var = (u87) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String J0 = u87Var.J0();
                                if (J0 != null && J0.length() != 0) {
                                    if (J0.toLowerCase().contains(str4)) {
                                        arrayList2.add(u87Var);
                                    } else {
                                        int i4 = u87Var.D;
                                        TLRPC.Message message = u87Var.k;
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
                                            arrayList2.add(u87Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    pl.e3(new e30(f30Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                g30 g30Var = f30Var.n;
                if (g30Var.m1) {
                    g30Var.l1 = true;
                    f30Var.d = arrayList;
                    f30Var.e = str3;
                    f30Var.f();
                    g30Var.o1.m0(0);
                    ep9.q(null, null, 2131747958, new Object[]{str3}, g30Var.s1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e30(f30 f30Var, ArrayList arrayList, String str) {
        this.b = f30Var;
        this.c = arrayList;
        this.d = str;
    }
}
