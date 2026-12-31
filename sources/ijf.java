// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ijf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jjf b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ ijf(jjf jjfVar, String str, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = jjfVar;
        this.c = str;
        this.d = z;
        this.e = z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c3, code lost:
    
        if (r3 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00d3, code lost:
    
        if (r0 == false) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0177 A[LOOP:1: B:29:0x00f8->B:47:0x0177, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v8, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                jjf jjfVar = this.b;
                String str2 = this.c;
                boolean z3 = this.d;
                boolean z4 = this.e;
                jjfVar.getClass();
                pm.h3(new ijf(jjfVar, str2, z3, z4, (byte) 1));
                break;
            case 1:
                jjf jjfVar2 = this.b;
                String str3 = this.c;
                boolean z5 = this.d;
                boolean z6 = this.e;
                jjfVar2.f.g(str3, true, z5, z6, jjfVar2.w.K, 0L, false, 0, 0);
                tq3 tq3Var = Utilities.g;
                ijf ijfVar = new ijf(jjfVar2, str3, z6, z5, (byte) 2);
                jjfVar2.h = ijfVar;
                tq3Var.b(ijfVar);
                break;
            default:
                jjf jjfVar3 = this.b;
                String str4 = this.c;
                boolean z7 = this.d;
                boolean z8 = this.e;
                ArrayList arrayList = jjfVar3.r;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new w7b(jjfVar3, new ArrayList(), new ArrayList(), (byte) 24));
                    break;
                } else {
                    boolean z9 = false;
                    String S0 = rf6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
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
                        String[] strArr2 = new String[3];
                        boolean z10 = tLObject instanceof s8d;
                        if (!z10) {
                            iqb iqbVar = (iqb) tLObject;
                            strArr2[z9 ? 1 : 0] = iqbVar.title.toLowerCase();
                            str = iqbVar.username;
                            break;
                        } else {
                            s8d s8dVar = (s8d) tLObject;
                            strArr2[z9 ? 1 : 0] = uv2.m(z9 ? 1 : 0, s8dVar.first_name, s8dVar.last_name).toLowerCase();
                            str = iif.p(s8dVar);
                            if (iif.B(s8dVar)) {
                                strArr2[2] = rf6.M0(2131745795, null).toLowerCase();
                            } else if (iif.D(s8dVar)) {
                                if (jjfVar3.w.K) {
                                    strArr2[2] = rf6.M0(2131745430, null).toLowerCase();
                                }
                                z = z8;
                                z2 = z7;
                            } else if (s8dVar.bot) {
                            }
                            z = z8;
                            String S02 = rf6.D0().S0(strArr2[z9 ? 1 : 0], true, z9);
                            strArr2[1] = S02;
                            if (strArr2[z9 ? 1 : 0].equals(S02)) {
                                strArr2[1] = null;
                            }
                            int i3 = z9 ? 1 : 0;
                            int i4 = i3;
                            boolean z11 = z9;
                            while (i4 < i) {
                                String str5 = strArr[i4];
                                int i5 = i3;
                                for (?? r8 = z11; r8 < 3; r8++) {
                                    String str6 = strArr2[r8];
                                    if (str6 != null) {
                                        if (str6.startsWith(str5)) {
                                            z2 = z7;
                                        } else {
                                            z2 = z7;
                                            if (dd8.t(" ", str5, str6)) {
                                            }
                                        }
                                        i3 = 1;
                                        if (i3 == 0 && str != null && str.toLowerCase().startsWith(str5)) {
                                            i3 = 2;
                                        }
                                        if (i3 == 0) {
                                            if (i3 != 1) {
                                                arrayList3.add(pm.s0(c50.i("@", str), null, "@" + str5));
                                            } else if (z10) {
                                                s8d s8dVar2 = (s8d) tLObject;
                                                arrayList3.add(pm.s0(s8dVar2.first_name, s8dVar2.last_name, str5));
                                            } else {
                                                arrayList3.add(pm.s0(((iqb) tLObject).title, null, str5));
                                            }
                                            arrayList2.add(tLObject);
                                        } else {
                                            i4++;
                                            z7 = z2;
                                            z11 = false;
                                        }
                                    } else {
                                        z2 = z7;
                                    }
                                    z7 = z2;
                                }
                                z2 = z7;
                                i3 = i5;
                                if (i3 == 0) {
                                    i3 = 2;
                                }
                                if (i3 == 0) {
                                }
                            }
                            z2 = z7;
                        }
                        i2++;
                        z8 = z;
                        z7 = z2;
                        z9 = false;
                    }
                    pm.h3(new w7b(jjfVar3, arrayList2, arrayList3, (byte) 24));
                    break;
                }
        }
    }
}
