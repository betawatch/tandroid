// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ig5(kg5 kg5Var, String str, byte b) {
        this.a = b;
        this.b = kg5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [rf6] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // java.lang.Runnable
    public final void run() {
        String K;
        String str;
        ?? r3 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                kg5 kg5Var = this.b;
                String str2 = this.c;
                kg5Var.getClass();
                pm.h3(new ig5(kg5Var, str2, b));
                break;
            case 1:
                kg5 kg5Var2 = this.b;
                String str3 = this.c;
                sz9 sz9Var = kg5Var2.f;
                mg5 mg5Var = kg5Var2.M;
                sz9Var.g(str3, true, mg5Var.S || mg5Var.T, true, false, 0L, false, 0, 0);
                tq3 tq3Var = Utilities.g;
                ig5 ig5Var = new ig5(kg5Var2, str3, (byte) 2);
                kg5Var2.h = ig5Var;
                tq3Var.b(ig5Var);
                break;
            default:
                kg5 kg5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = kg5Var3.r;
                String lowerCase = str4.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    String S0 = rf6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.isEmpty()) {
                        S0 = null;
                    }
                    int i = (S0 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i];
                    strArr[0] = lowerCase;
                    if (S0 != null) {
                        strArr[1] = S0;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        TLObject tLObject = (TLObject) arrayList.get(i2);
                        boolean z = tLObject instanceof s8d;
                        if (z) {
                            s8d s8dVar = (s8d) tLObject;
                            str = uv2.m(r3, s8dVar.first_name, s8dVar.last_name).toLowerCase();
                            K = iif.p(s8dVar);
                        } else if (tLObject instanceof iqb) {
                            iqb iqbVar = (iqb) tLObject;
                            String str5 = iqbVar.title;
                            K = gd2.K(r3, iqbVar);
                            str = str5;
                        } else {
                            i2++;
                            r3 = 0;
                        }
                        String S02 = rf6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str6 = strArr[i3];
                                ?? r9 = (str.startsWith(str6) || dd8.t(" ", str6, str) || (S02 != null && (S02.startsWith(str6) || dd8.t(" ", str6, S02)))) ? 1 : (K == null || !K.startsWith(str6)) ? z2 : 2;
                                if (r9 != 0) {
                                    if (r9 != 1) {
                                        arrayList3.add(pm.s0(c50.i("@", K), null, "@" + str6));
                                    } else if (z) {
                                        s8d s8dVar2 = (s8d) tLObject;
                                        arrayList3.add(pm.s0(s8dVar2.first_name, s8dVar2.last_name, str6));
                                    } else if (tLObject instanceof iqb) {
                                        arrayList3.add(pm.s0(((iqb) tLObject).title, null, str6));
                                    }
                                    arrayList2.add(tLObject);
                                } else {
                                    z2 = r9;
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r3 = 0;
                    }
                    pm.h3(new ih4(kg5Var3, arrayList2, arrayList3, (byte) 24));
                    break;
                } else {
                    pm.h3(new ih4(kg5Var3, new ArrayList(), new ArrayList(), (byte) 24));
                    break;
                }
        }
    }
}
