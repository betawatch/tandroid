package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final ip7 zzb = new kp7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [ip7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, dz2 dz2Var) {
        zzdg zzdgVar;
        int i;
        kp7 kp7Var;
        try {
            if (dz2Var instanceof zzdg) {
                zzdgVar = (zzdg) dz2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        w6f.b(obj2);
                        ip7 ip7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = ip7Var;
                        zzdgVar.zzd = 1;
                        kp7Var = (kp7) ip7Var;
                        Object d = kp7Var.d(zzdgVar);
                        zz2 zz2Var = zz2.a;
                        if (d == zz2Var) {
                            return zz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (ip7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        w6f.b(obj2);
                        kp7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(fx5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(fx5.a(this.zza, obj));
        } finally {
            kp7Var.f(null);
        }
        zzdgVar = new zzdg(this, dz2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [ip7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, dz2 dz2Var) {
        zzdh zzdhVar;
        int i;
        kp7 kp7Var;
        try {
            if (dz2Var instanceof zzdh) {
                zzdhVar = (zzdh) dz2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        w6f.b(obj);
                        ip7 ip7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = ip7Var;
                        zzdhVar.zzd = 1;
                        kp7Var = (kp7) ip7Var;
                        Object d = kp7Var.d(zzdhVar);
                        zz2 zz2Var = zz2.a;
                        if (d == zz2Var) {
                            return zz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (ip7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        w6f.b(obj);
                        kp7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(rt.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(rt.a(objArr, this.zza));
        } finally {
            kp7Var.f(null);
        }
        zzdhVar = new zzdh(this, dz2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [ip7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, dz2 dz2Var) {
        zzdi zzdiVar;
        int i;
        kp7 kp7Var;
        try {
            if (dz2Var instanceof zzdi) {
                zzdiVar = (zzdi) dz2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        w6f.b(obj2);
                        ip7 ip7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = ip7Var;
                        zzdiVar.zzd = 1;
                        kp7Var = (kp7) ip7Var;
                        Object d = kp7Var.d(zzdiVar);
                        zz2 zz2Var = zz2.a;
                        if (d == zz2Var) {
                            return zz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (ip7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        w6f.b(obj2);
                        kp7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    kp7Var.f(null);
                    return mhc.a;
                }
            }
            this.zza = obj;
            kp7Var.f(null);
            return mhc.a;
        } catch (Throwable th) {
            kp7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, dz2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
