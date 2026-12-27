// default package

import java.nio.charset.Charset;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fgh extends oqh {
    private static final fgh zzb;
    private int zzd;
    private aih zze;
    private long zzf;
    private int zzg;
    private wqh zzh;
    private wqh zzi;
    private wqh zzj;
    private wqh zzk;

    static {
        fgh fghVar = new fgh();
        zzb = fghVar;
        oqh.e(fgh.class, fghVar);
    }

    public fgh() {
        ksh kshVar = ksh.d;
        this.zzh = kshVar;
        this.zzi = kshVar;
        this.zzj = kshVar;
        this.zzk = kshVar;
    }

    public static dgh l() {
        return (dgh) zzb.j();
    }

    public static /* synthetic */ void m(fgh fghVar, aih aihVar) {
        fghVar.zze = aihVar;
        fghVar.zzd |= 1;
    }

    public static /* synthetic */ void n(fgh fghVar, long j) {
        fghVar.zzd |= 2;
        fghVar.zzf = j;
    }

    public static void o(fgh fghVar, ArrayList arrayList) {
        wqh wqhVar = fghVar.zzh;
        if (!((dph) wqhVar).a) {
            wqhVar = oqh.b(wqhVar);
            fghVar.zzh = wqhVar;
        }
        Charset charset = xqh.a;
        if (wqhVar instanceof ArrayList) {
            ((ArrayList) wqhVar).ensureCapacity(arrayList.size() + wqhVar.size());
        }
        int size = wqhVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = kl4.p(wqhVar.size() - size, "Element at index ", " is null.");
                int size3 = wqhVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        yaf.i(p);
                        return;
                    }
                    wqhVar.remove(size3);
                }
            } else {
                wqhVar.add(obj);
            }
        }
    }

    public static void p(fgh fghVar, ArrayList arrayList) {
        wqh wqhVar = fghVar.zzi;
        if (!((dph) wqhVar).a) {
            wqhVar = oqh.b(wqhVar);
            fghVar.zzi = wqhVar;
        }
        Charset charset = xqh.a;
        if (wqhVar instanceof ArrayList) {
            ((ArrayList) wqhVar).ensureCapacity(arrayList.size() + wqhVar.size());
        }
        int size = wqhVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = kl4.p(wqhVar.size() - size, "Element at index ", " is null.");
                int size3 = wqhVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        yaf.i(p);
                        return;
                    }
                    wqhVar.remove(size3);
                }
            } else {
                wqhVar.add(obj);
            }
        }
    }

    public static void q(fgh fghVar, ArrayList arrayList) {
        wqh wqhVar = fghVar.zzj;
        if (!((dph) wqhVar).a) {
            wqhVar = oqh.b(wqhVar);
            fghVar.zzj = wqhVar;
        }
        Charset charset = xqh.a;
        if (wqhVar instanceof ArrayList) {
            ((ArrayList) wqhVar).ensureCapacity(arrayList.size() + wqhVar.size());
        }
        int size = wqhVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = kl4.p(wqhVar.size() - size, "Element at index ", " is null.");
                int size3 = wqhVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        yaf.i(p);
                        return;
                    }
                    wqhVar.remove(size3);
                }
            } else {
                wqhVar.add(obj);
            }
        }
    }

    public static void r(fgh fghVar, ArrayList arrayList) {
        wqh wqhVar = fghVar.zzk;
        if (!((dph) wqhVar).a) {
            wqhVar = oqh.b(wqhVar);
            fghVar.zzk = wqhVar;
        }
        Charset charset = xqh.a;
        if (wqhVar instanceof ArrayList) {
            ((ArrayList) wqhVar).ensureCapacity(arrayList.size() + wqhVar.size());
        }
        int size = wqhVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = kl4.p(wqhVar.size() - size, "Element at index ", " is null.");
                int size3 = wqhVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        yaf.i(p);
                        return;
                    }
                    wqhVar.remove(size3);
                }
            } else {
                wqhVar.add(obj);
            }
        }
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", wph.y, "zzh", bgh.class, "zzi", xfh.class, "zzj", ogh.class, "zzk", jgh.class});
        }
        if (i2 == 3) {
            return new fgh();
        }
        if (i2 == 4) {
            return new dgh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
