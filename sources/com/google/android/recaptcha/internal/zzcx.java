package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzcx {
    public static final zzcx zza = new zzcx();

    private zzcx() {
    }

    public static final Object zzc(long j, int i, long j2, long j3, double d, w05 w05Var, p13 p13Var) {
        return k9h.a(j, new zzcw(20, 100L, 1000L, 2.0d, w05Var, null), p13Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bb, code lost:
    
        if (eqg.a(r3, r1) != r7) goto L18;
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
    public final Object zza(int i, long j, long j2, double d, w05 w05Var, p13 p13Var) {
        zzcu zzcuVar;
        int i2;
        yp9 yp9Var;
        zzcu zzcuVar2;
        int i3;
        int i4;
        long j3;
        double d2;
        w05 w05Var2;
        w05 w05Var3;
        yp9 yp9Var2;
        long j4;
        double d3;
        int i5;
        int i6;
        long j5;
        if (p13Var instanceof zzcu) {
            zzcuVar = (zzcu) p13Var;
            int i7 = zzcuVar.zzh;
            if ((i7 & TLObject.FLAG_31) != 0) {
                zzcuVar.zzh = i7 - TLObject.FLAG_31;
                Object obj = zzcuVar.zzf;
                i2 = zzcuVar.zzh;
                yp9 yp9Var3 = null;
                l23 l23Var = l23.a;
                if (i2 != 0) {
                    q5h.b(obj);
                    yp9 yp9Var4 = new yp9();
                    yp9Var4.a = j;
                    yp9Var = yp9Var4;
                    zzcuVar2 = zzcuVar;
                    i3 = i - 1;
                    i4 = 0;
                    j3 = j2;
                    d2 = d;
                    w05Var2 = w05Var;
                    if (i4 >= i3) {
                    }
                    return l23Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            q5h.b(obj);
                            return obj;
                        }
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6 = zzcuVar.zze;
                    i5 = zzcuVar.zzd;
                    d3 = zzcuVar.zzb;
                    j4 = zzcuVar.zza;
                    yp9Var2 = zzcuVar.zzi;
                    w05Var3 = (w05) zzcuVar.zzc;
                    q5h.b(obj);
                    long j6 = j4;
                    zzcuVar2 = zzcuVar;
                    j3 = j6;
                    int i8 = i6;
                    i3 = i5;
                    d2 = d3;
                    yp9Var = yp9Var2;
                    w05Var2 = w05Var3;
                    i4 = i8 + 1;
                    yp9Var3 = null;
                    if (i4 >= i3) {
                        try {
                        } catch (Exception unused) {
                            w05Var3 = w05Var2;
                            i6 = i4;
                            yp9Var2 = yp9Var;
                            d3 = d2;
                            i5 = i3;
                            zzcuVar = zzcuVar2;
                            j4 = j3;
                            j5 = (long) (yp9Var2.a * d3);
                            if (j5 > j4) {
                            }
                            yp9Var2.a = j5;
                            zzcuVar.zzc = w05Var3;
                            zzcuVar.zzi = yp9Var2;
                            zzcuVar.zza = j4;
                            zzcuVar.zzb = d3;
                            zzcuVar.zzd = i5;
                            zzcuVar.zze = i6;
                            zzcuVar.zzh = 2;
                        }
                        zzcuVar2.zzc = w05Var2;
                        zzcuVar2.zzi = yp9Var;
                        zzcuVar2.zza = j3;
                        zzcuVar2.zzb = d2;
                        zzcuVar2.zzd = i3;
                        zzcuVar2.zze = i4;
                        zzcuVar2.zzh = 1;
                        Object invoke = w05Var2.invoke(zzcuVar2);
                        if (invoke != l23Var) {
                            return invoke;
                        }
                    } else {
                        yp9 yp9Var5 = yp9Var3;
                        zzcuVar2.zzc = yp9Var5;
                        zzcuVar2.zzi = yp9Var5;
                        zzcuVar2.zzh = 3;
                        Object invoke2 = w05Var2.invoke(zzcuVar2);
                        if (invoke2 != l23Var) {
                            return invoke2;
                        }
                    }
                    return l23Var;
                }
                i6 = zzcuVar.zze;
                i5 = zzcuVar.zzd;
                d3 = zzcuVar.zzb;
                j4 = zzcuVar.zza;
                yp9Var2 = zzcuVar.zzi;
                w05Var3 = (w05) zzcuVar.zzc;
                try {
                    q5h.b(obj);
                    return obj;
                } catch (Exception unused2) {
                    j5 = (long) (yp9Var2.a * d3);
                    if (j5 > j4) {
                        j5 = j4;
                    }
                    yp9Var2.a = j5;
                    zzcuVar.zzc = w05Var3;
                    zzcuVar.zzi = yp9Var2;
                    zzcuVar.zza = j4;
                    zzcuVar.zzb = d3;
                    zzcuVar.zzd = i5;
                    zzcuVar.zze = i6;
                    zzcuVar.zzh = 2;
                }
            }
        }
        zzcuVar = new zzcu(this, p13Var);
        Object obj2 = zzcuVar.zzf;
        i2 = zzcuVar.zzh;
        yp9 yp9Var32 = null;
        l23 l23Var2 = l23.a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a9, code lost:
    
        if (eqg.a(r6, r1) == r5) goto L34;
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
    public final Object zzb(w05 w05Var, long j, long j2, double d, w05 w05Var2, p13 p13Var) {
        zzcv zzcvVar;
        int i;
        long j3;
        long j4;
        double d2;
        w05 w05Var3;
        zzcv zzcvVar2;
        w05 w05Var4;
        w05 w05Var5;
        long j5;
        double d3;
        Exception e;
        if (p13Var instanceof zzcv) {
            zzcvVar = (zzcv) p13Var;
            int i2 = zzcvVar.zzh;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzcvVar.zzh = i2 - TLObject.FLAG_31;
                Object obj = zzcvVar.zzf;
                i = zzcvVar.zzh;
                l23 l23Var = l23.a;
                if (i != 0) {
                    q5h.b(obj);
                    j3 = j;
                    j4 = j2;
                    d2 = d;
                    w05Var3 = w05Var2;
                    zzcvVar2 = zzcvVar;
                    w05Var4 = w05Var;
                    zzcvVar2.zza = w05Var4;
                    zzcvVar2.zzb = w05Var3;
                    zzcvVar2.zzc = j4;
                    zzcvVar2.zze = d2;
                    zzcvVar2.zzd = j3;
                    zzcvVar2.zzh = 1;
                    Object invoke = w05Var3.invoke(zzcvVar2);
                    if (invoke == l23Var) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j3 = zzcvVar.zzd;
                        d3 = zzcvVar.zze;
                        j5 = zzcvVar.zzc;
                        w05Var3 = (w05) zzcvVar.zzb;
                        w05Var5 = (w05) zzcvVar.zza;
                        q5h.b(obj);
                        w05 w05Var6 = w05Var5;
                        zzcvVar2 = zzcvVar;
                        w05Var4 = w05Var6;
                        long j6 = j5;
                        d2 = d3;
                        j4 = j6;
                        try {
                        } catch (Exception e2) {
                            e = e2;
                            zzcv zzcvVar3 = zzcvVar2;
                            w05Var5 = w05Var4;
                            zzcvVar = zzcvVar3;
                            double d4 = d2;
                            j5 = j4;
                            d3 = d4;
                            if (((Boolean) w05Var5.invoke(e)).booleanValue()) {
                                throw e;
                            }
                            j3 = (long) (j3 * d3);
                            if (j3 > j5) {
                                j3 = j5;
                            }
                            zzcvVar.zza = w05Var5;
                            zzcvVar.zzb = w05Var3;
                            zzcvVar.zzc = j5;
                            zzcvVar.zze = d3;
                            zzcvVar.zzd = j3;
                            zzcvVar.zzh = 2;
                        }
                        zzcvVar2.zza = w05Var4;
                        zzcvVar2.zzb = w05Var3;
                        zzcvVar2.zzc = j4;
                        zzcvVar2.zze = d2;
                        zzcvVar2.zzd = j3;
                        zzcvVar2.zzh = 1;
                        Object invoke2 = w05Var3.invoke(zzcvVar2);
                        return invoke2 == l23Var ? invoke2 : l23Var;
                    }
                    j3 = zzcvVar.zzd;
                    d3 = zzcvVar.zze;
                    j5 = zzcvVar.zzc;
                    w05Var3 = (w05) zzcvVar.zzb;
                    w05Var5 = (w05) zzcvVar.zza;
                    try {
                        q5h.b(obj);
                        return obj;
                    } catch (Exception e3) {
                        e = e3;
                        if (((Boolean) w05Var5.invoke(e)).booleanValue()) {
                        }
                    }
                }
            }
        }
        zzcvVar = new zzcv(this, p13Var);
        Object obj2 = zzcvVar.zzf;
        i = zzcvVar.zzh;
        l23 l23Var2 = l23.a;
        if (i != 0) {
        }
    }
}
