package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final xn7 zzb = new zn7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [xn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, xy2 xy2Var) {
        zzdg zzdgVar;
        int i;
        zn7 zn7Var;
        try {
            if (xy2Var instanceof zzdg) {
                zzdgVar = (zzdg) xy2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        j4f.b(obj2);
                        xn7 xn7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = xn7Var;
                        zzdgVar.zzd = 1;
                        zn7Var = (zn7) xn7Var;
                        Object d = zn7Var.d(zzdgVar);
                        tz2 tz2Var = tz2.a;
                        if (d == tz2Var) {
                            return tz2Var;
                        }
                    } else {
                        if (i != 1) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (xn7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        j4f.b(obj2);
                        zn7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(qv5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(qv5.a(this.zza, obj));
        } finally {
            zn7Var.f(null);
        }
        zzdgVar = new zzdg(this, xy2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [xn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, xy2 xy2Var) {
        zzdh zzdhVar;
        int i;
        zn7 zn7Var;
        try {
            if (xy2Var instanceof zzdh) {
                zzdhVar = (zzdh) xy2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        j4f.b(obj);
                        xn7 xn7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = xn7Var;
                        zzdhVar.zzd = 1;
                        zn7Var = (zn7) xn7Var;
                        Object d = zn7Var.d(zzdhVar);
                        tz2 tz2Var = tz2.a;
                        if (d == tz2Var) {
                            return tz2Var;
                        }
                    } else {
                        if (i != 1) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (xn7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        j4f.b(obj);
                        zn7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(ft.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(ft.a(objArr, this.zza));
        } finally {
            zn7Var.f(null);
        }
        zzdhVar = new zzdh(this, xy2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [xn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, xy2 xy2Var) {
        zzdi zzdiVar;
        int i;
        zn7 zn7Var;
        try {
            if (xy2Var instanceof zzdi) {
                zzdiVar = (zzdi) xy2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        j4f.b(obj2);
                        xn7 xn7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = xn7Var;
                        zzdiVar.zzd = 1;
                        zn7Var = (zn7) xn7Var;
                        Object d = zn7Var.d(zzdiVar);
                        tz2 tz2Var = tz2.a;
                        if (d == tz2Var) {
                            return tz2Var;
                        }
                    } else {
                        if (i != 1) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (xn7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        j4f.b(obj2);
                        zn7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    zn7Var.f(null);
                    return gfc.a;
                }
            }
            this.zza = obj;
            zn7Var.f(null);
            return gfc.a;
        } catch (Throwable th) {
            zn7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, xy2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
