// default package

import java.nio.charset.Charset;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nhi extends tri {
    private static final nhi zzb;
    private int zzd;
    private iji zze;
    private long zzf;
    private int zzg;
    private bsi zzh;
    private bsi zzi;
    private bsi zzj;
    private bsi zzk;

    static {
        nhi nhiVar = new nhi();
        zzb = nhiVar;
        tri.e(nhi.class, nhiVar);
    }

    public nhi() {
        pti ptiVar = pti.d;
        this.zzh = ptiVar;
        this.zzi = ptiVar;
        this.zzj = ptiVar;
        this.zzk = ptiVar;
    }

    public static lhi l() {
        return (lhi) zzb.j();
    }

    public static /* synthetic */ void m(nhi nhiVar, iji ijiVar) {
        nhiVar.zze = ijiVar;
        nhiVar.zzd |= 1;
    }

    public static /* synthetic */ void n(nhi nhiVar, long j) {
        nhiVar.zzd |= 2;
        nhiVar.zzf = j;
    }

    public static void o(nhi nhiVar, ArrayList arrayList) {
        bsi bsiVar = nhiVar.zzh;
        if (!((jqi) bsiVar).a) {
            bsiVar = tri.b(bsiVar);
            nhiVar.zzh = bsiVar;
        }
        Charset charset = csi.a;
        if (bsiVar instanceof ArrayList) {
            ((ArrayList) bsiVar).ensureCapacity(arrayList.size() + bsiVar.size());
        }
        int size = bsiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String q = vd4.q(bsiVar.size() - size, "Element at index ", " is null.");
                int size3 = bsiVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        tag.j(q);
                        return;
                    }
                    bsiVar.remove(size3);
                }
            } else {
                bsiVar.add(obj);
            }
        }
    }

    public static void p(nhi nhiVar, ArrayList arrayList) {
        bsi bsiVar = nhiVar.zzi;
        if (!((jqi) bsiVar).a) {
            bsiVar = tri.b(bsiVar);
            nhiVar.zzi = bsiVar;
        }
        Charset charset = csi.a;
        if (bsiVar instanceof ArrayList) {
            ((ArrayList) bsiVar).ensureCapacity(arrayList.size() + bsiVar.size());
        }
        int size = bsiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String q = vd4.q(bsiVar.size() - size, "Element at index ", " is null.");
                int size3 = bsiVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        tag.j(q);
                        return;
                    }
                    bsiVar.remove(size3);
                }
            } else {
                bsiVar.add(obj);
            }
        }
    }

    public static void q(nhi nhiVar, ArrayList arrayList) {
        bsi bsiVar = nhiVar.zzj;
        if (!((jqi) bsiVar).a) {
            bsiVar = tri.b(bsiVar);
            nhiVar.zzj = bsiVar;
        }
        Charset charset = csi.a;
        if (bsiVar instanceof ArrayList) {
            ((ArrayList) bsiVar).ensureCapacity(arrayList.size() + bsiVar.size());
        }
        int size = bsiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String q = vd4.q(bsiVar.size() - size, "Element at index ", " is null.");
                int size3 = bsiVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        tag.j(q);
                        return;
                    }
                    bsiVar.remove(size3);
                }
            } else {
                bsiVar.add(obj);
            }
        }
    }

    public static void r(nhi nhiVar, ArrayList arrayList) {
        bsi bsiVar = nhiVar.zzk;
        if (!((jqi) bsiVar).a) {
            bsiVar = tri.b(bsiVar);
            nhiVar.zzk = bsiVar;
        }
        Charset charset = csi.a;
        if (bsiVar instanceof ArrayList) {
            ((ArrayList) bsiVar).ensureCapacity(arrayList.size() + bsiVar.size());
        }
        int size = bsiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String q = vd4.q(bsiVar.size() - size, "Element at index ", " is null.");
                int size3 = bsiVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        tag.j(q);
                        return;
                    }
                    bsiVar.remove(size3);
                }
            } else {
                bsiVar.add(obj);
            }
        }
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", cri.y, "zzh", jhi.class, "zzi", fhi.class, "zzj", whi.class, "zzk", rhi.class});
        }
        if (i2 == 3) {
            return new nhi();
        }
        if (i2 == 4) {
            return new lhi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
