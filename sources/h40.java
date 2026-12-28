// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h40 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ i40 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ h40(i40 i40Var, String str, ArrayList arrayList) {
        this.b = i40Var;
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
        i40 i40Var = this.b;
        switch (b) {
            case 0:
                i40Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new h40(i40Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = ki6.D0().S0(lowerCase, true, false);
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
                        xa7 xa7Var = (xa7) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String M0 = xa7Var.M0();
                                if (M0 != null && M0.length() != 0) {
                                    if (M0.toLowerCase().contains(str4)) {
                                        arrayList2.add(xa7Var);
                                    } else {
                                        int i4 = xa7Var.D;
                                        TLRPC.Message message = xa7Var.k;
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
                                            arrayList2.add(xa7Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    nm.h3(new h40(i40Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                j40 j40Var = i40Var.n;
                if (j40Var.p1) {
                    j40Var.o1 = true;
                    i40Var.d = arrayList;
                    i40Var.e = str3;
                    i40Var.f();
                    j40Var.r1.m0(0);
                    g59.q(null, null, 2131747809, new Object[]{str3}, j40Var.v1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ h40(i40 i40Var, ArrayList arrayList, String str) {
        this.b = i40Var;
        this.c = arrayList;
        this.d = str;
    }
}
