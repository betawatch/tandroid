// default package

import java.nio.charset.Charset;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tff extends cqf {
    private static final tff zzb;
    private int zzd;
    private phf zze;
    private long zzf;
    private int zzg;
    private kqf zzh;
    private kqf zzi;
    private kqf zzj;
    private kqf zzk;

    static {
        tff tffVar = new tff();
        zzb = tffVar;
        cqf.e(tff.class, tffVar);
    }

    public tff() {
        yrf yrfVar = yrf.d;
        this.zzh = yrfVar;
        this.zzi = yrfVar;
        this.zzj = yrfVar;
        this.zzk = yrfVar;
    }

    public static rff l() {
        return (rff) zzb.j();
    }

    public static /* synthetic */ void m(tff tffVar, phf phfVar) {
        tffVar.zze = phfVar;
        tffVar.zzd |= 1;
    }

    public static /* synthetic */ void n(tff tffVar, long j) {
        tffVar.zzd |= 2;
        tffVar.zzf = j;
    }

    public static void o(tff tffVar, ArrayList arrayList) {
        kqf kqfVar = tffVar.zzh;
        if (!((sof) kqfVar).a) {
            kqfVar = cqf.b(kqfVar);
            tffVar.zzh = kqfVar;
        }
        Charset charset = lqf.a;
        if (kqfVar instanceof ArrayList) {
            ((ArrayList) kqfVar).ensureCapacity(arrayList.size() + kqfVar.size());
        }
        int size = kqfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ig4.n(kqfVar.size() - size, "Element at index ", " is null.");
                int size3 = kqfVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        g7d.j(n);
                        return;
                    }
                    kqfVar.remove(size3);
                }
            } else {
                kqfVar.add(obj);
            }
        }
    }

    public static void p(tff tffVar, ArrayList arrayList) {
        kqf kqfVar = tffVar.zzi;
        if (!((sof) kqfVar).a) {
            kqfVar = cqf.b(kqfVar);
            tffVar.zzi = kqfVar;
        }
        Charset charset = lqf.a;
        if (kqfVar instanceof ArrayList) {
            ((ArrayList) kqfVar).ensureCapacity(arrayList.size() + kqfVar.size());
        }
        int size = kqfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ig4.n(kqfVar.size() - size, "Element at index ", " is null.");
                int size3 = kqfVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        g7d.j(n);
                        return;
                    }
                    kqfVar.remove(size3);
                }
            } else {
                kqfVar.add(obj);
            }
        }
    }

    public static void q(tff tffVar, ArrayList arrayList) {
        kqf kqfVar = tffVar.zzj;
        if (!((sof) kqfVar).a) {
            kqfVar = cqf.b(kqfVar);
            tffVar.zzj = kqfVar;
        }
        Charset charset = lqf.a;
        if (kqfVar instanceof ArrayList) {
            ((ArrayList) kqfVar).ensureCapacity(arrayList.size() + kqfVar.size());
        }
        int size = kqfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ig4.n(kqfVar.size() - size, "Element at index ", " is null.");
                int size3 = kqfVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        g7d.j(n);
                        return;
                    }
                    kqfVar.remove(size3);
                }
            } else {
                kqfVar.add(obj);
            }
        }
    }

    public static void r(tff tffVar, ArrayList arrayList) {
        kqf kqfVar = tffVar.zzk;
        if (!((sof) kqfVar).a) {
            kqfVar = cqf.b(kqfVar);
            tffVar.zzk = kqfVar;
        }
        Charset charset = lqf.a;
        if (kqfVar instanceof ArrayList) {
            ((ArrayList) kqfVar).ensureCapacity(arrayList.size() + kqfVar.size());
        }
        int size = kqfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ig4.n(kqfVar.size() - size, "Element at index ", " is null.");
                int size3 = kqfVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        g7d.j(n);
                        return;
                    }
                    kqfVar.remove(size3);
                }
            } else {
                kqfVar.add(obj);
            }
        }
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", qdf.y, "zzh", pff.class, "zzi", lff.class, "zzj", cgf.class, "zzk", xff.class});
        }
        if (i2 == 3) {
            return new tff();
        }
        if (i2 == 4) {
            return new rff(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
