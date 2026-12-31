// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg9 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh9 b;

    public /* synthetic */ pg9(uh9 uh9Var, byte b) {
        this.a = b;
        this.b = uh9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0160  */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        boolean z2;
        int k0;
        boolean z3;
        HashSet hashSet;
        boolean z4;
        HashSet hashSet2;
        boolean z5;
        byte b = this.a;
        uh9 uh9Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                kh9 kh9Var = uh9Var.d;
                if (!uh9Var.Q) {
                    c27 c27Var = uh9Var.O;
                    if (c27Var != null) {
                        boolean z6 = kh9Var.A;
                        ArrayList arrayList = kh9Var.j;
                        ArrayList arrayList2 = kh9Var.i;
                        ArrayList arrayList3 = kh9Var.h;
                        if (!z6 && (!arrayList3.isEmpty() || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                            uh9Var.O = null;
                            if (!kh9Var.n()) {
                                HashSet hashSet3 = (HashSet) c27Var.b;
                                HashSet hashSet4 = kh9Var.m;
                                if (!hashSet3.isEmpty()) {
                                    ArrayList arrayList4 = new ArrayList();
                                    int size = arrayList3.size();
                                    int i = 0;
                                    while (i < size) {
                                        Object obj2 = arrayList3.get(i);
                                        i++;
                                        vwc vwcVar = (vwc) obj2;
                                        TLRPC.Document document = vwcVar.document;
                                        Long valueOf = document == null ? null : Long.valueOf(document.id);
                                        String str = vwcVar.name;
                                        if (valueOf != null && str != null && hashSet3.contains(uh9.q0(str))) {
                                            arrayList4.add(valueOf);
                                        }
                                    }
                                    z = true;
                                    if (!arrayList4.isEmpty()) {
                                        hashSet4.clear();
                                        hashSet4.addAll(arrayList4);
                                        z3 = true;
                                        hashSet = (HashSet) c27Var.c;
                                        HashSet hashSet5 = kh9Var.n;
                                        if (!hashSet.isEmpty()) {
                                            ArrayList arrayList5 = new ArrayList();
                                            int size2 = arrayList2.size();
                                            int i2 = 0;
                                            while (i2 < size2) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                twc twcVar = (twc) obj3;
                                                Integer valueOf2 = Integer.valueOf(twcVar.backdrop_id);
                                                String str2 = twcVar.name;
                                                if (str2 != null && hashSet.contains(uh9.q0(str2))) {
                                                    arrayList5.add(valueOf2);
                                                }
                                            }
                                            if (!arrayList5.isEmpty()) {
                                                hashSet5.clear();
                                                hashSet5.addAll(arrayList5);
                                                z4 = z;
                                                boolean z7 = z3 | z4;
                                                hashSet2 = (HashSet) c27Var.d;
                                                HashSet hashSet6 = kh9Var.o;
                                                if (!hashSet2.isEmpty()) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    int size3 = arrayList.size();
                                                    int i3 = 0;
                                                    while (i3 < size3) {
                                                        Object obj4 = arrayList.get(i3);
                                                        i3++;
                                                        zwc zwcVar = (zwc) obj4;
                                                        TLRPC.Document document2 = zwcVar.document;
                                                        Long valueOf3 = document2 == null ? null : Long.valueOf(document2.id);
                                                        String str3 = zwcVar.name;
                                                        if (valueOf3 != null && str3 != null && hashSet2.contains(uh9.q0(str3))) {
                                                            arrayList6.add(valueOf3);
                                                        }
                                                    }
                                                    if (!arrayList6.isEmpty()) {
                                                        hashSet6.clear();
                                                        hashSet6.addAll(arrayList6);
                                                        z5 = z;
                                                        z2 = z5 | z7;
                                                        if (z2) {
                                                            kh9Var.s();
                                                        }
                                                        if (!z2) {
                                                            uh9Var.D0();
                                                            break;
                                                        } else {
                                                            za zaVar = uh9Var.h;
                                                            if (zaVar != null && zaVar.j3 != null) {
                                                                boolean z8 = (uh9Var.R || kh9Var.e.isEmpty()) ? false : z;
                                                                uh9Var.R = !kh9Var.e.isEmpty();
                                                                uh9Var.h.j3.O(z);
                                                                if (booleanValue || z8) {
                                                                    uh9Var.h.B0(0);
                                                                }
                                                            }
                                                            uh9Var.D0();
                                                            if (uh9Var.M != null && (k0 = uh9Var.k0()) != uh9Var.N) {
                                                                uh9Var.N = k0;
                                                                uh9Var.M.run();
                                                            }
                                                            if (uh9Var.h != null && uh9Var.n0()) {
                                                                kh9Var.r(false);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                z5 = false;
                                                z2 = z5 | z7;
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                            }
                                        }
                                        z4 = false;
                                        boolean z72 = z3 | z4;
                                        hashSet2 = (HashSet) c27Var.d;
                                        HashSet hashSet62 = kh9Var.o;
                                        if (!hashSet2.isEmpty()) {
                                        }
                                        z5 = false;
                                        z2 = z5 | z72;
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                    }
                                    z3 = false;
                                    hashSet = (HashSet) c27Var.c;
                                    HashSet hashSet52 = kh9Var.n;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z4 = false;
                                    boolean z722 = z3 | z4;
                                    hashSet2 = (HashSet) c27Var.d;
                                    HashSet hashSet622 = kh9Var.o;
                                    if (!hashSet2.isEmpty()) {
                                    }
                                    z5 = false;
                                    z2 = z5 | z722;
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                }
                            }
                            z = true;
                            z3 = false;
                            hashSet = (HashSet) c27Var.c;
                            HashSet hashSet522 = kh9Var.n;
                            if (!hashSet.isEmpty()) {
                            }
                            z4 = false;
                            boolean z7222 = z3 | z4;
                            hashSet2 = (HashSet) c27Var.d;
                            HashSet hashSet6222 = kh9Var.o;
                            if (!hashSet2.isEmpty()) {
                            }
                            z5 = false;
                            z2 = z5 | z7222;
                            if (z2) {
                            }
                            if (!z2) {
                            }
                        }
                    }
                    z = true;
                    z2 = false;
                    if (!z2) {
                    }
                }
                break;
            case 1:
                HashSet hashSet7 = (HashSet) obj;
                kh9 kh9Var2 = uh9Var.d;
                if (!hashSet7.equals(new HashSet(uh9Var.d.m))) {
                    uh9Var.O = null;
                    kh9Var2.m.clear();
                    kh9Var2.m.addAll(hashSet7);
                    kh9Var2.s();
                    uh9Var.D0();
                    break;
                }
                break;
            default:
                uh9Var.p0((HashSet) obj);
                break;
        }
    }
}
