// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b40 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ c40 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ b40(c40 c40Var, String str, ArrayList arrayList) {
        this.b = c40Var;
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
        c40 c40Var = this.b;
        switch (b) {
            case 0:
                c40Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new b40(c40Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = md6.D0().S0(lowerCase, true, false);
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
                        n57 n57Var = (n57) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String M0 = n57Var.M0();
                                if (M0 != null && M0.length() != 0) {
                                    if (M0.toLowerCase().contains(str4)) {
                                        arrayList2.add(n57Var);
                                    } else {
                                        int i4 = n57Var.D;
                                        a9c a9cVar = n57Var.k;
                                        dsb dsbVar = i4 == 0 ? a9cVar.media.webpage.document : a9cVar.media.document;
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 < dsbVar.attributes.size()) {
                                                esb esbVar = dsbVar.attributes.get(i5);
                                                if (esbVar instanceof gsb) {
                                                    String str5 = esbVar.performer;
                                                    z = str5 != null ? str5.toLowerCase().contains(str4) : false;
                                                    if (!z && (str = esbVar.title) != null) {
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
                                            arrayList2.add(n57Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    pm.h3(new b40(c40Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                d40 d40Var = (d40) c40Var.r;
                if (d40Var.p1) {
                    d40Var.o1 = true;
                    c40Var.d = arrayList;
                    c40Var.h = str3;
                    c40Var.f();
                    d40Var.r1.m0(0);
                    s98.p(null, null, 2131747776, new Object[]{str3}, d40Var.v1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ b40(c40 c40Var, ArrayList arrayList, String str) {
        this.b = c40Var;
        this.c = arrayList;
        this.d = str;
    }
}
