package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zzcx {
    public static final zzcx zza = new zzcx();

    private zzcx() {
    }

    public static final Object zzc(long j, int i, long j2, long j3, double d, mu4 mu4Var, wy2 wy2Var) {
        return c7f.a(j, new zzcw(20, 100L, 1000L, 2.0d, mu4Var, null), wy2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bb, code lost:
    
        if (zoe.a(r3, r1) != r7) goto L18;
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
    public final Object zza(int i, long j, long j2, double d, mu4 mu4Var, wy2 wy2Var) {
        zzcu zzcuVar;
        int i2;
        yd9 yd9Var;
        zzcu zzcuVar2;
        int i3;
        int i4;
        long j3;
        double d2;
        mu4 mu4Var2;
        mu4 mu4Var3;
        yd9 yd9Var2;
        long j4;
        double d3;
        int i5;
        int i6;
        long j5;
        if (wy2Var instanceof zzcu) {
            zzcuVar = (zzcu) wy2Var;
            int i7 = zzcuVar.zzh;
            if ((i7 & TLObject.FLAG_31) != 0) {
                zzcuVar.zzh = i7 - TLObject.FLAG_31;
                Object obj = zzcuVar.zzf;
                i2 = zzcuVar.zzh;
                yd9 yd9Var3 = null;
                sz2 sz2Var = sz2.a;
                if (i2 != 0) {
                    k4f.b(obj);
                    yd9 yd9Var4 = new yd9();
                    yd9Var4.a = j;
                    yd9Var = yd9Var4;
                    zzcuVar2 = zzcuVar;
                    i3 = i - 1;
                    i4 = 0;
                    j3 = j2;
                    d2 = d;
                    mu4Var2 = mu4Var;
                    if (i4 >= i3) {
                    }
                    return sz2Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            k4f.b(obj);
                            return obj;
                        }
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6 = zzcuVar.zze;
                    i5 = zzcuVar.zzd;
                    d3 = zzcuVar.zzb;
                    j4 = zzcuVar.zza;
                    yd9Var2 = zzcuVar.zzi;
                    mu4Var3 = (mu4) zzcuVar.zzc;
                    k4f.b(obj);
                    long j6 = j4;
                    zzcuVar2 = zzcuVar;
                    j3 = j6;
                    int i8 = i6;
                    i3 = i5;
                    d2 = d3;
                    yd9Var = yd9Var2;
                    mu4Var2 = mu4Var3;
                    i4 = i8 + 1;
                    yd9Var3 = null;
                    if (i4 >= i3) {
                        try {
                        } catch (Exception unused) {
                            mu4Var3 = mu4Var2;
                            i6 = i4;
                            yd9Var2 = yd9Var;
                            d3 = d2;
                            i5 = i3;
                            zzcuVar = zzcuVar2;
                            j4 = j3;
                            j5 = (long) (yd9Var2.a * d3);
                            if (j5 > j4) {
                            }
                            yd9Var2.a = j5;
                            zzcuVar.zzc = mu4Var3;
                            zzcuVar.zzi = yd9Var2;
                            zzcuVar.zza = j4;
                            zzcuVar.zzb = d3;
                            zzcuVar.zzd = i5;
                            zzcuVar.zze = i6;
                            zzcuVar.zzh = 2;
                        }
                        zzcuVar2.zzc = mu4Var2;
                        zzcuVar2.zzi = yd9Var;
                        zzcuVar2.zza = j3;
                        zzcuVar2.zzb = d2;
                        zzcuVar2.zzd = i3;
                        zzcuVar2.zze = i4;
                        zzcuVar2.zzh = 1;
                        Object invoke = mu4Var2.invoke(zzcuVar2);
                        if (invoke != sz2Var) {
                            return invoke;
                        }
                    } else {
                        yd9 yd9Var5 = yd9Var3;
                        zzcuVar2.zzc = yd9Var5;
                        zzcuVar2.zzi = yd9Var5;
                        zzcuVar2.zzh = 3;
                        Object invoke2 = mu4Var2.invoke(zzcuVar2);
                        if (invoke2 != sz2Var) {
                            return invoke2;
                        }
                    }
                    return sz2Var;
                }
                i6 = zzcuVar.zze;
                i5 = zzcuVar.zzd;
                d3 = zzcuVar.zzb;
                j4 = zzcuVar.zza;
                yd9Var2 = zzcuVar.zzi;
                mu4Var3 = (mu4) zzcuVar.zzc;
                try {
                    k4f.b(obj);
                    return obj;
                } catch (Exception unused2) {
                    j5 = (long) (yd9Var2.a * d3);
                    if (j5 > j4) {
                        j5 = j4;
                    }
                    yd9Var2.a = j5;
                    zzcuVar.zzc = mu4Var3;
                    zzcuVar.zzi = yd9Var2;
                    zzcuVar.zza = j4;
                    zzcuVar.zzb = d3;
                    zzcuVar.zzd = i5;
                    zzcuVar.zze = i6;
                    zzcuVar.zzh = 2;
                }
            }
        }
        zzcuVar = new zzcu(this, wy2Var);
        Object obj2 = zzcuVar.zzf;
        i2 = zzcuVar.zzh;
        yd9 yd9Var32 = null;
        sz2 sz2Var2 = sz2.a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a9, code lost:
    
        if (zoe.a(r6, r1) == r5) goto L34;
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
    public final Object zzb(mu4 mu4Var, long j, long j2, double d, mu4 mu4Var2, wy2 wy2Var) {
        zzcv zzcvVar;
        int i;
        long j3;
        long j4;
        double d2;
        mu4 mu4Var3;
        zzcv zzcvVar2;
        mu4 mu4Var4;
        mu4 mu4Var5;
        long j5;
        double d3;
        Exception e;
        if (wy2Var instanceof zzcv) {
            zzcvVar = (zzcv) wy2Var;
            int i2 = zzcvVar.zzh;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzcvVar.zzh = i2 - TLObject.FLAG_31;
                Object obj = zzcvVar.zzf;
                i = zzcvVar.zzh;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    k4f.b(obj);
                    j3 = j;
                    j4 = j2;
                    d2 = d;
                    mu4Var3 = mu4Var2;
                    zzcvVar2 = zzcvVar;
                    mu4Var4 = mu4Var;
                    zzcvVar2.zza = mu4Var4;
                    zzcvVar2.zzb = mu4Var3;
                    zzcvVar2.zzc = j4;
                    zzcvVar2.zze = d2;
                    zzcvVar2.zzd = j3;
                    zzcvVar2.zzh = 1;
                    Object invoke = mu4Var3.invoke(zzcvVar2);
                    if (invoke == sz2Var) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j3 = zzcvVar.zzd;
                        d3 = zzcvVar.zze;
                        j5 = zzcvVar.zzc;
                        mu4Var3 = (mu4) zzcvVar.zzb;
                        mu4Var5 = (mu4) zzcvVar.zza;
                        k4f.b(obj);
                        mu4 mu4Var6 = mu4Var5;
                        zzcvVar2 = zzcvVar;
                        mu4Var4 = mu4Var6;
                        long j6 = j5;
                        d2 = d3;
                        j4 = j6;
                        try {
                        } catch (Exception e2) {
                            e = e2;
                            zzcv zzcvVar3 = zzcvVar2;
                            mu4Var5 = mu4Var4;
                            zzcvVar = zzcvVar3;
                            double d4 = d2;
                            j5 = j4;
                            d3 = d4;
                            if (((Boolean) mu4Var5.invoke(e)).booleanValue()) {
                                throw e;
                            }
                            j3 = (long) (j3 * d3);
                            if (j3 > j5) {
                                j3 = j5;
                            }
                            zzcvVar.zza = mu4Var5;
                            zzcvVar.zzb = mu4Var3;
                            zzcvVar.zzc = j5;
                            zzcvVar.zze = d3;
                            zzcvVar.zzd = j3;
                            zzcvVar.zzh = 2;
                        }
                        zzcvVar2.zza = mu4Var4;
                        zzcvVar2.zzb = mu4Var3;
                        zzcvVar2.zzc = j4;
                        zzcvVar2.zze = d2;
                        zzcvVar2.zzd = j3;
                        zzcvVar2.zzh = 1;
                        Object invoke2 = mu4Var3.invoke(zzcvVar2);
                        return invoke2 == sz2Var ? invoke2 : sz2Var;
                    }
                    j3 = zzcvVar.zzd;
                    d3 = zzcvVar.zze;
                    j5 = zzcvVar.zzc;
                    mu4Var3 = (mu4) zzcvVar.zzb;
                    mu4Var5 = (mu4) zzcvVar.zza;
                    try {
                        k4f.b(obj);
                        return obj;
                    } catch (Exception e3) {
                        e = e3;
                        if (((Boolean) mu4Var5.invoke(e)).booleanValue()) {
                        }
                    }
                }
            }
        }
        zzcvVar = new zzcv(this, wy2Var);
        Object obj2 = zzcvVar.zzf;
        i = zzcvVar.zzh;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
    }
}
