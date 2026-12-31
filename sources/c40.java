// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c40 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ d40 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ c40(d40 d40Var, String str, ArrayList arrayList) {
        this.b = d40Var;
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
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                d40Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new c40(d40Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = rf6.D0().S0(lowerCase, true, false);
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
                                String M0 = z77Var.M0();
                                if (M0 != null && M0.length() != 0) {
                                    if (M0.toLowerCase().contains(str4)) {
                                        arrayList2.add(z77Var);
                                    } else {
                                        int i4 = z77Var.D;
                                        fac facVar = z77Var.k;
                                        TLRPC.Document document = i4 == 0 ? facVar.media.webpage.document : facVar.media.document;
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 < document.attributes.size()) {
                                                jvb jvbVar = document.attributes.get(i5);
                                                if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                                                    String str5 = jvbVar.performer;
                                                    z = str5 != null ? str5.toLowerCase().contains(str4) : false;
                                                    if (!z && (str = jvbVar.title) != null) {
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
                    pm.h3(new c40(d40Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                e40 e40Var = d40Var.n;
                if (e40Var.p1) {
                    e40Var.o1 = true;
                    d40Var.d = arrayList;
                    d40Var.e = str3;
                    d40Var.f();
                    e40Var.r1.m0(0);
                    dd8.p(null, null, 2131747776, new Object[]{str3}, e40Var.v1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ c40(d40 d40Var, ArrayList arrayList, String str) {
        this.b = d40Var;
        this.c = arrayList;
        this.d = str;
    }
}
