// default package

import java.nio.charset.Charset;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rjf extends buf {
    private static final rjf zzb;
    private int zzd;
    private nlf zze;
    private long zzf;
    private int zzg;
    private juf zzh;
    private juf zzi;
    private juf zzj;
    private juf zzk;

    static {
        rjf rjfVar = new rjf();
        zzb = rjfVar;
        buf.e(rjf.class, rjfVar);
    }

    public rjf() {
        xvf xvfVar = xvf.d;
        this.zzh = xvfVar;
        this.zzi = xvfVar;
        this.zzj = xvfVar;
        this.zzk = xvfVar;
    }

    public static pjf l() {
        return (pjf) zzb.j();
    }

    public static /* synthetic */ void m(rjf rjfVar, nlf nlfVar) {
        rjfVar.zze = nlfVar;
        rjfVar.zzd |= 1;
    }

    public static /* synthetic */ void n(rjf rjfVar, long j) {
        rjfVar.zzd |= 2;
        rjfVar.zzf = j;
    }

    public static void o(rjf rjfVar, ArrayList arrayList) {
        juf jufVar = rjfVar.zzh;
        if (!((rsf) jufVar).a) {
            jufVar = buf.b(jufVar);
            rjfVar.zzh = jufVar;
        }
        Charset charset = kuf.a;
        if (jufVar instanceof ArrayList) {
            ((ArrayList) jufVar).ensureCapacity(arrayList.size() + jufVar.size());
        }
        int size = jufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = go4.n(jufVar.size() - size, "Element at index ", " is null.");
                int size3 = jufVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        oad.f(n);
                        return;
                    }
                    jufVar.remove(size3);
                }
            } else {
                jufVar.add(obj);
            }
        }
    }

    public static void p(rjf rjfVar, ArrayList arrayList) {
        juf jufVar = rjfVar.zzi;
        if (!((rsf) jufVar).a) {
            jufVar = buf.b(jufVar);
            rjfVar.zzi = jufVar;
        }
        Charset charset = kuf.a;
        if (jufVar instanceof ArrayList) {
            ((ArrayList) jufVar).ensureCapacity(arrayList.size() + jufVar.size());
        }
        int size = jufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = go4.n(jufVar.size() - size, "Element at index ", " is null.");
                int size3 = jufVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        oad.f(n);
                        return;
                    }
                    jufVar.remove(size3);
                }
            } else {
                jufVar.add(obj);
            }
        }
    }

    public static void q(rjf rjfVar, ArrayList arrayList) {
        juf jufVar = rjfVar.zzj;
        if (!((rsf) jufVar).a) {
            jufVar = buf.b(jufVar);
            rjfVar.zzj = jufVar;
        }
        Charset charset = kuf.a;
        if (jufVar instanceof ArrayList) {
            ((ArrayList) jufVar).ensureCapacity(arrayList.size() + jufVar.size());
        }
        int size = jufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = go4.n(jufVar.size() - size, "Element at index ", " is null.");
                int size3 = jufVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        oad.f(n);
                        return;
                    }
                    jufVar.remove(size3);
                }
            } else {
                jufVar.add(obj);
            }
        }
    }

    public static void r(rjf rjfVar, ArrayList arrayList) {
        juf jufVar = rjfVar.zzk;
        if (!((rsf) jufVar).a) {
            jufVar = buf.b(jufVar);
            rjfVar.zzk = jufVar;
        }
        Charset charset = kuf.a;
        if (jufVar instanceof ArrayList) {
            ((ArrayList) jufVar).ensureCapacity(arrayList.size() + jufVar.size());
        }
        int size = jufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = go4.n(jufVar.size() - size, "Element at index ", " is null.");
                int size3 = jufVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        oad.f(n);
                        return;
                    }
                    jufVar.remove(size3);
                }
            } else {
                jufVar.add(obj);
            }
        }
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", ohf.y, "zzh", njf.class, "zzi", kjf.class, "zzj", akf.class, "zzk", vjf.class});
        }
        if (i2 == 3) {
            return new rjf();
        }
        if (i2 == 4) {
            return new pjf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
