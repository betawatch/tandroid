// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fbf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gbf b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ fbf(gbf gbfVar, String str, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = gbfVar;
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
                gbf gbfVar = this.b;
                String str2 = this.c;
                boolean z3 = this.d;
                boolean z4 = this.e;
                gbfVar.getClass();
                nm.h3(new fbf(gbfVar, str2, z3, z4, (byte) 1));
                break;
            case 1:
                gbf gbfVar2 = this.b;
                String str3 = this.c;
                boolean z5 = this.d;
                boolean z6 = this.e;
                gbfVar2.f.g(str3, true, z5, z6, gbfVar2.w.K, 0L, false, 0, 0);
                js3 js3Var = Utilities.g;
                fbf fbfVar = new fbf(gbfVar2, str3, z6, z5, (byte) 2);
                gbfVar2.h = fbfVar;
                js3Var.b(fbfVar);
                break;
            default:
                gbf gbfVar3 = this.b;
                String str4 = this.c;
                boolean z7 = this.d;
                boolean z8 = this.e;
                ArrayList arrayList = gbfVar3.r;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new bfb(gbfVar3, new ArrayList(), new ArrayList(), (byte) 24));
                    break;
                } else {
                    boolean z9 = false;
                    String S0 = fj6.D0().S0(lowerCase, true, false);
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
                        boolean z10 = tLObject instanceof k2d;
                        if (!z10) {
                            bxb bxbVar = (bxb) tLObject;
                            strArr2[z9 ? 1 : 0] = bxbVar.title.toLowerCase();
                            str = bxbVar.username;
                            break;
                        } else {
                            k2d k2dVar = (k2d) tLObject;
                            strArr2[z9 ? 1 : 0] = jx2.m(z9 ? 1 : 0, k2dVar.first_name, k2dVar.last_name).toLowerCase();
                            str = faf.p(k2dVar);
                            if (faf.B(k2dVar)) {
                                strArr2[2] = fj6.M0(2131745795, null).toLowerCase();
                            } else if (faf.D(k2dVar)) {
                                if (gbfVar3.w.K) {
                                    strArr2[2] = fj6.M0(2131745430, null).toLowerCase();
                                }
                                z = z8;
                                z2 = z7;
                            } else if (k2dVar.bot) {
                            }
                            z = z8;
                            String S02 = fj6.D0().S0(strArr2[z9 ? 1 : 0], true, z9);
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
                                            if (y69.s(" ", str5, str6)) {
                                            }
                                        }
                                        i3 = 1;
                                        if (i3 == 0 && str != null && str.toLowerCase().startsWith(str5)) {
                                            i3 = 2;
                                        }
                                        if (i3 == 0) {
                                            if (i3 != 1) {
                                                arrayList3.add(nm.s0(h50.i("@", str), null, "@" + str5));
                                            } else if (z10) {
                                                k2d k2dVar2 = (k2d) tLObject;
                                                arrayList3.add(nm.s0(k2dVar2.first_name, k2dVar2.last_name, str5));
                                            } else {
                                                arrayList3.add(nm.s0(((bxb) tLObject).title, null, str5));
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
                    nm.h3(new bfb(gbfVar3, arrayList2, arrayList3, (byte) 24));
                    break;
                }
        }
    }
}
