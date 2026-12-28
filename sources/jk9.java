// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk9 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol9 b;

    public /* synthetic */ jk9(ol9 ol9Var, byte b) {
        this.a = b;
        this.b = ol9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0153  */
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        boolean z2;
        int m0;
        dl9 dl9Var;
        boolean z3;
        HashSet hashSet;
        boolean z4;
        HashSet hashSet2;
        boolean z5;
        byte b = this.a;
        Long l = null;
        ol9 ol9Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                dl9 dl9Var2 = ol9Var.d;
                if (!ol9Var.S) {
                    wa7 wa7Var = ol9Var.Q;
                    if (wa7Var != null) {
                        boolean z6 = dl9Var2.z;
                        ArrayList arrayList = dl9Var2.j;
                        ArrayList arrayList2 = dl9Var2.i;
                        ArrayList arrayList3 = dl9Var2.h;
                        if (!z6 && (!arrayList3.isEmpty() || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                            ol9Var.Q = null;
                            if (!dl9Var2.m()) {
                                HashSet hashSet3 = (HashSet) wa7Var.b;
                                HashSet hashSet4 = dl9Var2.l;
                                if (!hashSet3.isEmpty()) {
                                    ArrayList arrayList4 = new ArrayList();
                                    int size = arrayList3.size();
                                    boolean z7 = false;
                                    int i = 0;
                                    while (i < size) {
                                        Object obj2 = arrayList3.get(i);
                                        i++;
                                        tpc tpcVar = (tpc) obj2;
                                        TLRPC.Document document = tpcVar.document;
                                        dl9 dl9Var3 = dl9Var2;
                                        if (document != null) {
                                            l = Long.valueOf(document.id);
                                        }
                                        if (l != null) {
                                            String str = tpcVar.name;
                                            if (str == null || !hashSet3.contains(ol9.s0(str))) {
                                                arrayList4.add(l);
                                            } else {
                                                z7 = true;
                                            }
                                        }
                                        dl9Var2 = dl9Var3;
                                        l = null;
                                    }
                                    dl9Var = dl9Var2;
                                    z = true;
                                    if (z7) {
                                        hashSet4.clear();
                                        hashSet4.addAll(arrayList4);
                                        z3 = true;
                                        hashSet = (HashSet) wa7Var.c;
                                        dl9Var2 = dl9Var;
                                        HashSet hashSet5 = dl9Var2.m;
                                        if (!hashSet.isEmpty()) {
                                            ArrayList arrayList5 = new ArrayList();
                                            int size2 = arrayList2.size();
                                            boolean z8 = false;
                                            int i2 = 0;
                                            while (i2 < size2) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                rpc rpcVar = (rpc) obj3;
                                                Integer valueOf = Integer.valueOf(rpcVar.backdrop_id);
                                                String str2 = rpcVar.name;
                                                if (str2 == null || !hashSet.contains(ol9.s0(str2))) {
                                                    arrayList5.add(valueOf);
                                                } else {
                                                    z8 = z;
                                                }
                                            }
                                            if (z8) {
                                                hashSet5.clear();
                                                hashSet5.addAll(arrayList5);
                                                z4 = z;
                                                boolean z9 = z3 | z4;
                                                hashSet2 = (HashSet) wa7Var.d;
                                                HashSet hashSet6 = dl9Var2.n;
                                                if (!hashSet2.isEmpty()) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    int size3 = arrayList.size();
                                                    boolean z10 = false;
                                                    int i3 = 0;
                                                    while (i3 < size3) {
                                                        Object obj4 = arrayList.get(i3);
                                                        i3++;
                                                        xpc xpcVar = (xpc) obj4;
                                                        TLRPC.Document document2 = xpcVar.document;
                                                        Long valueOf2 = document2 == null ? null : Long.valueOf(document2.id);
                                                        if (valueOf2 != null) {
                                                            String str3 = xpcVar.name;
                                                            if (str3 == null || !hashSet2.contains(ol9.s0(str3))) {
                                                                arrayList6.add(valueOf2);
                                                            } else {
                                                                z10 = z;
                                                            }
                                                        }
                                                    }
                                                    if (z10) {
                                                        hashSet6.clear();
                                                        hashSet6.addAll(arrayList6);
                                                        z5 = z;
                                                        z2 = z9 | z5;
                                                        if (z2) {
                                                            dl9Var2.r();
                                                        }
                                                        if (!z2) {
                                                            ol9Var.H0();
                                                            break;
                                                        } else {
                                                            fpc fpcVar = ol9Var.O;
                                                            if (fpcVar != null && !dl9Var2.z) {
                                                                ol9Var.O = null;
                                                                if (!dl9Var2.m() && dl9Var2.k(ol9Var.P) && ol9Var.i0(fpcVar)) {
                                                                    ol9Var.H0();
                                                                    break;
                                                                }
                                                            }
                                                            xa xaVar = ol9Var.h;
                                                            if (xaVar != null && xaVar.j3 != null) {
                                                                boolean z11 = (ol9Var.T || dl9Var2.e.isEmpty()) ? false : z;
                                                                ol9Var.T = !dl9Var2.e.isEmpty();
                                                                ol9Var.h.j3.O(z);
                                                                if (booleanValue || z11) {
                                                                    ol9Var.h.B0(0);
                                                                }
                                                            }
                                                            ol9Var.H0();
                                                            if (ol9Var.M != null && (m0 = ol9Var.m0()) != ol9Var.N) {
                                                                ol9Var.N = m0;
                                                                ol9Var.M.run();
                                                            }
                                                            if (ol9Var.h != null && ol9Var.p0()) {
                                                                dl9Var2.q(false);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                z5 = false;
                                                z2 = z9 | z5;
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                            }
                                        }
                                        z4 = false;
                                        boolean z92 = z3 | z4;
                                        hashSet2 = (HashSet) wa7Var.d;
                                        HashSet hashSet62 = dl9Var2.n;
                                        if (!hashSet2.isEmpty()) {
                                        }
                                        z5 = false;
                                        z2 = z92 | z5;
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                    }
                                    z3 = false;
                                    hashSet = (HashSet) wa7Var.c;
                                    dl9Var2 = dl9Var;
                                    HashSet hashSet52 = dl9Var2.m;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z4 = false;
                                    boolean z922 = z3 | z4;
                                    hashSet2 = (HashSet) wa7Var.d;
                                    HashSet hashSet622 = dl9Var2.n;
                                    if (!hashSet2.isEmpty()) {
                                    }
                                    z5 = false;
                                    z2 = z922 | z5;
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                }
                            }
                            dl9Var = dl9Var2;
                            z = true;
                            z3 = false;
                            hashSet = (HashSet) wa7Var.c;
                            dl9Var2 = dl9Var;
                            HashSet hashSet522 = dl9Var2.m;
                            if (!hashSet.isEmpty()) {
                            }
                            z4 = false;
                            boolean z9222 = z3 | z4;
                            hashSet2 = (HashSet) wa7Var.d;
                            HashSet hashSet6222 = dl9Var2.n;
                            if (!hashSet2.isEmpty()) {
                            }
                            z5 = false;
                            z2 = z9222 | z5;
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
                dl9 dl9Var4 = ol9Var.d;
                if (!hashSet7.equals(ol9Var.B0())) {
                    ol9Var.O = null;
                    ol9Var.Q = null;
                    dl9Var4.l.clear();
                    if (!hashSet7.isEmpty()) {
                        ArrayList arrayList7 = dl9Var4.h;
                        int size4 = arrayList7.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj5 = arrayList7.get(i4);
                            i4++;
                            tpc tpcVar2 = (tpc) obj5;
                            TLRPC.Document document3 = tpcVar2.document;
                            if (document3 != null && !hashSet7.contains(Long.valueOf(document3.id))) {
                                dl9Var4.l.add(Long.valueOf(tpcVar2.document.id));
                            }
                        }
                    }
                    dl9Var4.r();
                    ol9Var.H0();
                    break;
                }
                break;
            default:
                ol9Var.r0((HashSet) obj);
                break;
        }
    }
}
