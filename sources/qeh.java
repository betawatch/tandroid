// default package

import java.nio.charset.Charset;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qeh extends zoh {
    private static final qeh zzb;
    private int zzd;
    private mgh zze;
    private long zzf;
    private int zzg;
    private hph zzh;
    private hph zzi;
    private hph zzj;
    private hph zzk;

    static {
        qeh qehVar = new qeh();
        zzb = qehVar;
        zoh.e(qeh.class, qehVar);
    }

    public qeh() {
        vqh vqhVar = vqh.d;
        this.zzh = vqhVar;
        this.zzi = vqhVar;
        this.zzj = vqhVar;
        this.zzk = vqhVar;
    }

    public static oeh l() {
        return (oeh) zzb.j();
    }

    public static /* synthetic */ void m(qeh qehVar, mgh mghVar) {
        qehVar.zze = mghVar;
        qehVar.zzd |= 1;
    }

    public static /* synthetic */ void n(qeh qehVar, long j) {
        qehVar.zzd |= 2;
        qehVar.zzf = j;
    }

    public static void o(qeh qehVar, ArrayList arrayList) {
        hph hphVar = qehVar.zzh;
        if (!((onh) hphVar).a) {
            hphVar = zoh.b(hphVar);
            qehVar.zzh = hphVar;
        }
        Charset charset = iph.a;
        if (hphVar instanceof ArrayList) {
            ((ArrayList) hphVar).ensureCapacity(arrayList.size() + hphVar.size());
        }
        int size = hphVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = jl4.p(hphVar.size() - size, "Element at index ", " is null.");
                int size3 = hphVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        j9f.i(p);
                        return;
                    }
                    hphVar.remove(size3);
                }
            } else {
                hphVar.add(obj);
            }
        }
    }

    public static void p(qeh qehVar, ArrayList arrayList) {
        hph hphVar = qehVar.zzi;
        if (!((onh) hphVar).a) {
            hphVar = zoh.b(hphVar);
            qehVar.zzi = hphVar;
        }
        Charset charset = iph.a;
        if (hphVar instanceof ArrayList) {
            ((ArrayList) hphVar).ensureCapacity(arrayList.size() + hphVar.size());
        }
        int size = hphVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = jl4.p(hphVar.size() - size, "Element at index ", " is null.");
                int size3 = hphVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        j9f.i(p);
                        return;
                    }
                    hphVar.remove(size3);
                }
            } else {
                hphVar.add(obj);
            }
        }
    }

    public static void q(qeh qehVar, ArrayList arrayList) {
        hph hphVar = qehVar.zzj;
        if (!((onh) hphVar).a) {
            hphVar = zoh.b(hphVar);
            qehVar.zzj = hphVar;
        }
        Charset charset = iph.a;
        if (hphVar instanceof ArrayList) {
            ((ArrayList) hphVar).ensureCapacity(arrayList.size() + hphVar.size());
        }
        int size = hphVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = jl4.p(hphVar.size() - size, "Element at index ", " is null.");
                int size3 = hphVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        j9f.i(p);
                        return;
                    }
                    hphVar.remove(size3);
                }
            } else {
                hphVar.add(obj);
            }
        }
    }

    public static void r(qeh qehVar, ArrayList arrayList) {
        hph hphVar = qehVar.zzk;
        if (!((onh) hphVar).a) {
            hphVar = zoh.b(hphVar);
            qehVar.zzk = hphVar;
        }
        Charset charset = iph.a;
        if (hphVar instanceof ArrayList) {
            ((ArrayList) hphVar).ensureCapacity(arrayList.size() + hphVar.size());
        }
        int size = hphVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = jl4.p(hphVar.size() - size, "Element at index ", " is null.");
                int size3 = hphVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        j9f.i(p);
                        return;
                    }
                    hphVar.remove(size3);
                }
            } else {
                hphVar.add(obj);
            }
        }
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", hoh.y, "zzh", meh.class, "zzi", ieh.class, "zzj", zeh.class, "zzk", ueh.class});
        }
        if (i2 == 3) {
            return new qeh();
        }
        if (i2 == 4) {
            return new oeh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
