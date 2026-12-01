package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zzcx {
    public static final zzcx zza = new zzcx();

    private zzcx() {
    }

    public static final Object zzc(long j, int i, long j2, long j3, double d, tt4 tt4Var, dy2 dy2Var) {
        return c6f.a(j, new zzcw(20, 100L, 1000L, 2.0d, tt4Var, null), dy2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bb, code lost:
    
        if (zne.a(r3, r1) != r7) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00bb -> B:17:0x0049). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(int i, long j, long j2, double d, tt4 tt4Var, dy2 dy2Var) {
        zzcu zzcuVar;
        int i2;
        hd9 hd9Var;
        zzcu zzcuVar2;
        int i3;
        int i4;
        long j3;
        double d2;
        tt4 tt4Var2;
        tt4 tt4Var3;
        hd9 hd9Var2;
        long j4;
        double d3;
        int i5;
        int i6;
        long j5;
        if (dy2Var instanceof zzcu) {
            zzcuVar = (zzcu) dy2Var;
            int i7 = zzcuVar.zzh;
            if ((i7 & TLObject.FLAG_31) != 0) {
                zzcuVar.zzh = i7 - TLObject.FLAG_31;
                Object obj = zzcuVar.zzf;
                i2 = zzcuVar.zzh;
                hd9 hd9Var3 = null;
                zy2 zy2Var = zy2.a;
                if (i2 != 0) {
                    l3f.b(obj);
                    hd9 hd9Var4 = new hd9();
                    hd9Var4.a = j;
                    hd9Var = hd9Var4;
                    zzcuVar2 = zzcuVar;
                    i3 = i - 1;
                    i4 = 0;
                    j3 = j2;
                    d2 = d;
                    tt4Var2 = tt4Var;
                    if (i4 >= i3) {
                    }
                    return zy2Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            l3f.b(obj);
                            return obj;
                        }
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6 = zzcuVar.zze;
                    i5 = zzcuVar.zzd;
                    d3 = zzcuVar.zzb;
                    j4 = zzcuVar.zza;
                    hd9Var2 = zzcuVar.zzi;
                    tt4Var3 = (tt4) zzcuVar.zzc;
                    l3f.b(obj);
                    long j6 = j4;
                    zzcuVar2 = zzcuVar;
                    j3 = j6;
                    int i8 = i6;
                    i3 = i5;
                    d2 = d3;
                    hd9Var = hd9Var2;
                    tt4Var2 = tt4Var3;
                    i4 = i8 + 1;
                    hd9Var3 = null;
                    if (i4 >= i3) {
                        try {
                        } catch (Exception unused) {
                            tt4Var3 = tt4Var2;
                            i6 = i4;
                            hd9Var2 = hd9Var;
                            d3 = d2;
                            i5 = i3;
                            zzcuVar = zzcuVar2;
                            j4 = j3;
                            j5 = (long) (hd9Var2.a * d3);
                            if (j5 > j4) {
                            }
                            hd9Var2.a = j5;
                            zzcuVar.zzc = tt4Var3;
                            zzcuVar.zzi = hd9Var2;
                            zzcuVar.zza = j4;
                            zzcuVar.zzb = d3;
                            zzcuVar.zzd = i5;
                            zzcuVar.zze = i6;
                            zzcuVar.zzh = 2;
                        }
                        zzcuVar2.zzc = tt4Var2;
                        zzcuVar2.zzi = hd9Var;
                        zzcuVar2.zza = j3;
                        zzcuVar2.zzb = d2;
                        zzcuVar2.zzd = i3;
                        zzcuVar2.zze = i4;
                        zzcuVar2.zzh = 1;
                        Object invoke = tt4Var2.invoke(zzcuVar2);
                        if (invoke != zy2Var) {
                            return invoke;
                        }
                    } else {
                        hd9 hd9Var5 = hd9Var3;
                        zzcuVar2.zzc = hd9Var5;
                        zzcuVar2.zzi = hd9Var5;
                        zzcuVar2.zzh = 3;
                        Object invoke2 = tt4Var2.invoke(zzcuVar2);
                        if (invoke2 != zy2Var) {
                            return invoke2;
                        }
                    }
                    return zy2Var;
                }
                i6 = zzcuVar.zze;
                i5 = zzcuVar.zzd;
                d3 = zzcuVar.zzb;
                j4 = zzcuVar.zza;
                hd9Var2 = zzcuVar.zzi;
                tt4Var3 = (tt4) zzcuVar.zzc;
                try {
                    l3f.b(obj);
                    return obj;
                } catch (Exception unused2) {
                    j5 = (long) (hd9Var2.a * d3);
                    if (j5 > j4) {
                        j5 = j4;
                    }
                    hd9Var2.a = j5;
                    zzcuVar.zzc = tt4Var3;
                    zzcuVar.zzi = hd9Var2;
                    zzcuVar.zza = j4;
                    zzcuVar.zzb = d3;
                    zzcuVar.zzd = i5;
                    zzcuVar.zze = i6;
                    zzcuVar.zzh = 2;
                }
            }
        }
        zzcuVar = new zzcu(this, dy2Var);
        Object obj2 = zzcuVar.zzf;
        i2 = zzcuVar.zzh;
        hd9 hd9Var32 = null;
        zy2 zy2Var2 = zy2.a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a9, code lost:
    
        if (zne.a(r6, r1) == r5) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a9 -> B:11:0x003b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(tt4 tt4Var, long j, long j2, double d, tt4 tt4Var2, dy2 dy2Var) {
        zzcv zzcvVar;
        int i;
        long j3;
        long j4;
        double d2;
        tt4 tt4Var3;
        zzcv zzcvVar2;
        tt4 tt4Var4;
        tt4 tt4Var5;
        long j5;
        double d3;
        Exception e;
        if (dy2Var instanceof zzcv) {
            zzcvVar = (zzcv) dy2Var;
            int i2 = zzcvVar.zzh;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzcvVar.zzh = i2 - TLObject.FLAG_31;
                Object obj = zzcvVar.zzf;
                i = zzcvVar.zzh;
                zy2 zy2Var = zy2.a;
                if (i != 0) {
                    l3f.b(obj);
                    j3 = j;
                    j4 = j2;
                    d2 = d;
                    tt4Var3 = tt4Var2;
                    zzcvVar2 = zzcvVar;
                    tt4Var4 = tt4Var;
                    zzcvVar2.zza = tt4Var4;
                    zzcvVar2.zzb = tt4Var3;
                    zzcvVar2.zzc = j4;
                    zzcvVar2.zze = d2;
                    zzcvVar2.zzd = j3;
                    zzcvVar2.zzh = 1;
                    Object invoke = tt4Var3.invoke(zzcvVar2);
                    if (invoke == zy2Var) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j3 = zzcvVar.zzd;
                        d3 = zzcvVar.zze;
                        j5 = zzcvVar.zzc;
                        tt4Var3 = (tt4) zzcvVar.zzb;
                        tt4Var5 = (tt4) zzcvVar.zza;
                        l3f.b(obj);
                        tt4 tt4Var6 = tt4Var5;
                        zzcvVar2 = zzcvVar;
                        tt4Var4 = tt4Var6;
                        long j6 = j5;
                        d2 = d3;
                        j4 = j6;
                        try {
                        } catch (Exception e2) {
                            e = e2;
                            zzcv zzcvVar3 = zzcvVar2;
                            tt4Var5 = tt4Var4;
                            zzcvVar = zzcvVar3;
                            double d4 = d2;
                            j5 = j4;
                            d3 = d4;
                            if (((Boolean) tt4Var5.invoke(e)).booleanValue()) {
                                throw e;
                            }
                            j3 = (long) (j3 * d3);
                            if (j3 > j5) {
                                j3 = j5;
                            }
                            zzcvVar.zza = tt4Var5;
                            zzcvVar.zzb = tt4Var3;
                            zzcvVar.zzc = j5;
                            zzcvVar.zze = d3;
                            zzcvVar.zzd = j3;
                            zzcvVar.zzh = 2;
                        }
                        zzcvVar2.zza = tt4Var4;
                        zzcvVar2.zzb = tt4Var3;
                        zzcvVar2.zzc = j4;
                        zzcvVar2.zze = d2;
                        zzcvVar2.zzd = j3;
                        zzcvVar2.zzh = 1;
                        Object invoke2 = tt4Var3.invoke(zzcvVar2);
                        return invoke2 == zy2Var ? invoke2 : zy2Var;
                    }
                    j3 = zzcvVar.zzd;
                    d3 = zzcvVar.zze;
                    j5 = zzcvVar.zzc;
                    tt4Var3 = (tt4) zzcvVar.zzb;
                    tt4Var5 = (tt4) zzcvVar.zza;
                    try {
                        l3f.b(obj);
                        return obj;
                    } catch (Exception e3) {
                        e = e3;
                        if (((Boolean) tt4Var5.invoke(e)).booleanValue()) {
                        }
                    }
                }
            }
        }
        zzcvVar = new zzcv(this, dy2Var);
        Object obj2 = zzcvVar.zzf;
        i = zzcvVar.zzh;
        zy2 zy2Var2 = zy2.a;
        if (i != 0) {
        }
    }
}
