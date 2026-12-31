// default package

import java.nio.charset.Charset;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class thi extends asi {
    private static final thi zzb;
    private int zzd;
    private pji zze;
    private long zzf;
    private int zzg;
    private isi zzh;
    private isi zzi;
    private isi zzj;
    private isi zzk;

    static {
        thi thiVar = new thi();
        zzb = thiVar;
        asi.e(thi.class, thiVar);
    }

    public thi() {
        wti wtiVar = wti.d;
        this.zzh = wtiVar;
        this.zzi = wtiVar;
        this.zzj = wtiVar;
        this.zzk = wtiVar;
    }

    public static rhi l() {
        return (rhi) zzb.j();
    }

    public static /* synthetic */ void m(thi thiVar, pji pjiVar) {
        thiVar.zze = pjiVar;
        thiVar.zzd |= 1;
    }

    public static /* synthetic */ void n(thi thiVar, long j) {
        thiVar.zzd |= 2;
        thiVar.zzf = j;
    }

    public static void o(thi thiVar, ArrayList arrayList) {
        isi isiVar = thiVar.zzh;
        if (!((qqi) isiVar).a) {
            isiVar = asi.b(isiVar);
            thiVar.zzh = isiVar;
        }
        Charset charset = jsi.a;
        if (isiVar instanceof ArrayList) {
            ((ArrayList) isiVar).ensureCapacity(arrayList.size() + isiVar.size());
        }
        int size = isiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String q = of4.q(isiVar.size() - size, "Element at index ", " is null.");
                int size3 = isiVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        scg.i(q);
                        return;
                    }
                    isiVar.remove(size3);
                }
            } else {
                isiVar.add(obj);
            }
        }
    }

    public static void p(thi thiVar, ArrayList arrayList) {
        isi isiVar = thiVar.zzi;
        if (!((qqi) isiVar).a) {
            isiVar = asi.b(isiVar);
            thiVar.zzi = isiVar;
        }
        Charset charset = jsi.a;
        if (isiVar instanceof ArrayList) {
            ((ArrayList) isiVar).ensureCapacity(arrayList.size() + isiVar.size());
        }
        int size = isiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String q = of4.q(isiVar.size() - size, "Element at index ", " is null.");
                int size3 = isiVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        scg.i(q);
                        return;
                    }
                    isiVar.remove(size3);
                }
            } else {
                isiVar.add(obj);
            }
        }
    }

    public static void q(thi thiVar, ArrayList arrayList) {
        isi isiVar = thiVar.zzj;
        if (!((qqi) isiVar).a) {
            isiVar = asi.b(isiVar);
            thiVar.zzj = isiVar;
        }
        Charset charset = jsi.a;
        if (isiVar instanceof ArrayList) {
            ((ArrayList) isiVar).ensureCapacity(arrayList.size() + isiVar.size());
        }
        int size = isiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String q = of4.q(isiVar.size() - size, "Element at index ", " is null.");
                int size3 = isiVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        scg.i(q);
                        return;
                    }
                    isiVar.remove(size3);
                }
            } else {
                isiVar.add(obj);
            }
        }
    }

    public static void r(thi thiVar, ArrayList arrayList) {
        isi isiVar = thiVar.zzk;
        if (!((qqi) isiVar).a) {
            isiVar = asi.b(isiVar);
            thiVar.zzk = isiVar;
        }
        Charset charset = jsi.a;
        if (isiVar instanceof ArrayList) {
            ((ArrayList) isiVar).ensureCapacity(arrayList.size() + isiVar.size());
        }
        int size = isiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String q = of4.q(isiVar.size() - size, "Element at index ", " is null.");
                int size3 = isiVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        scg.i(q);
                        return;
                    }
                    isiVar.remove(size3);
                }
            } else {
                isiVar.add(obj);
            }
        }
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", jri.y, "zzh", phi.class, "zzi", lhi.class, "zzj", cii.class, "zzk", xhi.class});
        }
        if (i2 == 3) {
            return new thi();
        }
        if (i2 == 4) {
            return new rhi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
