// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm9 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn9 b;

    public /* synthetic */ bm9(hn9 hn9Var, byte b) {
        this.a = b;
        this.b = hn9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0160  */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        boolean z2;
        int l0;
        boolean z3;
        HashSet hashSet;
        boolean z4;
        HashSet hashSet2;
        boolean z5;
        byte b = this.a;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                xm9 xm9Var = hn9Var.d;
                if (!hn9Var.Q) {
                    cc7 cc7Var = hn9Var.O;
                    if (cc7Var != null) {
                        boolean z6 = xm9Var.A;
                        ArrayList arrayList = xm9Var.j;
                        ArrayList arrayList2 = xm9Var.i;
                        ArrayList arrayList3 = xm9Var.h;
                        if (!z6 && (!arrayList3.isEmpty() || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                            hn9Var.O = null;
                            if (!xm9Var.n()) {
                                HashSet hashSet3 = (HashSet) cc7Var.b;
                                HashSet hashSet4 = xm9Var.m;
                                if (!hashSet3.isEmpty()) {
                                    ArrayList arrayList4 = new ArrayList();
                                    int size = arrayList3.size();
                                    int i = 0;
                                    while (i < size) {
                                        Object obj2 = arrayList3.get(i);
                                        i++;
                                        lsc lscVar = (lsc) obj2;
                                        TLRPC.Document document = lscVar.document;
                                        Long valueOf = document == null ? null : Long.valueOf(document.id);
                                        String str = lscVar.name;
                                        if (valueOf != null && str != null && hashSet3.contains(hn9.r0(str))) {
                                            arrayList4.add(valueOf);
                                        }
                                    }
                                    z = true;
                                    if (!arrayList4.isEmpty()) {
                                        hashSet4.clear();
                                        hashSet4.addAll(arrayList4);
                                        z3 = true;
                                        hashSet = (HashSet) cc7Var.c;
                                        HashSet hashSet5 = xm9Var.n;
                                        if (!hashSet.isEmpty()) {
                                            ArrayList arrayList5 = new ArrayList();
                                            int size2 = arrayList2.size();
                                            int i2 = 0;
                                            while (i2 < size2) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                jsc jscVar = (jsc) obj3;
                                                Integer valueOf2 = Integer.valueOf(jscVar.backdrop_id);
                                                String str2 = jscVar.name;
                                                if (str2 != null && hashSet.contains(hn9.r0(str2))) {
                                                    arrayList5.add(valueOf2);
                                                }
                                            }
                                            if (!arrayList5.isEmpty()) {
                                                hashSet5.clear();
                                                hashSet5.addAll(arrayList5);
                                                z4 = z;
                                                boolean z7 = z3 | z4;
                                                hashSet2 = (HashSet) cc7Var.d;
                                                HashSet hashSet6 = xm9Var.o;
                                                if (!hashSet2.isEmpty()) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    int size3 = arrayList.size();
                                                    int i3 = 0;
                                                    while (i3 < size3) {
                                                        Object obj4 = arrayList.get(i3);
                                                        i3++;
                                                        psc pscVar = (psc) obj4;
                                                        TLRPC.Document document2 = pscVar.document;
                                                        Long valueOf3 = document2 == null ? null : Long.valueOf(document2.id);
                                                        String str3 = pscVar.name;
                                                        if (valueOf3 != null && str3 != null && hashSet2.contains(hn9.r0(str3))) {
                                                            arrayList6.add(valueOf3);
                                                        }
                                                    }
                                                    if (!arrayList6.isEmpty()) {
                                                        hashSet6.clear();
                                                        hashSet6.addAll(arrayList6);
                                                        z5 = z;
                                                        z2 = z5 | z7;
                                                        if (z2) {
                                                            xm9Var.s();
                                                        }
                                                        if (!z2) {
                                                            hn9Var.E0();
                                                            break;
                                                        } else {
                                                            xa xaVar = hn9Var.h;
                                                            if (xaVar != null && xaVar.j3 != null) {
                                                                boolean z8 = (hn9Var.R || xm9Var.e.isEmpty()) ? false : z;
                                                                hn9Var.R = !xm9Var.e.isEmpty();
                                                                hn9Var.h.j3.O(z);
                                                                if (booleanValue || z8) {
                                                                    hn9Var.h.B0(0);
                                                                }
                                                            }
                                                            hn9Var.E0();
                                                            if (hn9Var.M != null && (l0 = hn9Var.l0()) != hn9Var.N) {
                                                                hn9Var.N = l0;
                                                                hn9Var.M.run();
                                                            }
                                                            if (hn9Var.h != null && hn9Var.o0()) {
                                                                xm9Var.r(false);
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
                                        hashSet2 = (HashSet) cc7Var.d;
                                        HashSet hashSet62 = xm9Var.o;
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
                                    hashSet = (HashSet) cc7Var.c;
                                    HashSet hashSet52 = xm9Var.n;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z4 = false;
                                    boolean z722 = z3 | z4;
                                    hashSet2 = (HashSet) cc7Var.d;
                                    HashSet hashSet622 = xm9Var.o;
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
                            hashSet = (HashSet) cc7Var.c;
                            HashSet hashSet522 = xm9Var.n;
                            if (!hashSet.isEmpty()) {
                            }
                            z4 = false;
                            boolean z7222 = z3 | z4;
                            hashSet2 = (HashSet) cc7Var.d;
                            HashSet hashSet6222 = xm9Var.o;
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
                xm9 xm9Var2 = hn9Var.d;
                if (!hashSet7.equals(new HashSet(hn9Var.d.m))) {
                    hn9Var.O = null;
                    xm9Var2.m.clear();
                    xm9Var2.m.addAll(hashSet7);
                    xm9Var2.s();
                    hn9Var.E0();
                    break;
                }
                break;
            default:
                hn9Var.q0((HashSet) obj);
                break;
        }
    }
}
