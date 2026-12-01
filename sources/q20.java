// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q20 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ r20 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ q20(r20 r20Var, String str, ArrayList arrayList) {
        this.b = r20Var;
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
        r20 r20Var = this.b;
        switch (b) {
            case 0:
                r20Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    gl.d3(new q20(r20Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = ue6.D0().S0(lowerCase, true, false);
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
                        z77 z77Var = (z77) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String I0 = z77Var.I0();
                                if (I0 != null && I0.length() != 0) {
                                    if (I0.toLowerCase().contains(str4)) {
                                        arrayList2.add(z77Var);
                                    } else {
                                        int i4 = z77Var.D;
                                        TLRPC.Message message = z77Var.k;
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
                                            arrayList2.add(z77Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    gl.d3(new q20(r20Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                s20 s20Var = r20Var.n;
                if (s20Var.m1) {
                    s20Var.l1 = true;
                    r20Var.d = arrayList;
                    r20Var.e = str3;
                    r20Var.f();
                    s20Var.o1.m0(0);
                    nm9.q(null, null, 2131747961, new Object[]{str3}, s20Var.s1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q20(r20 r20Var, ArrayList arrayList, String str) {
        this.b = r20Var;
        this.c = arrayList;
        this.d = str;
    }
}
