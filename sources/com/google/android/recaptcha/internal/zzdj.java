package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final am7 zzb = new cm7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [am7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, fy2 fy2Var) {
        zzdg zzdgVar;
        int i;
        cm7 cm7Var;
        try {
            if (fy2Var instanceof zzdg) {
                zzdgVar = (zzdg) fy2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        w0f.b(obj2);
                        am7 am7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = am7Var;
                        zzdgVar.zzd = 1;
                        cm7Var = (cm7) am7Var;
                        Object d = cm7Var.d(zzdgVar);
                        bz2 bz2Var = bz2.a;
                        if (d == bz2Var) {
                            return bz2Var;
                        }
                    } else {
                        if (i != 1) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (am7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        w0f.b(obj2);
                        cm7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(pt5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(pt5.a(this.zza, obj));
        } finally {
            cm7Var.f(null);
        }
        zzdgVar = new zzdg(this, fy2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [am7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, fy2 fy2Var) {
        zzdh zzdhVar;
        int i;
        cm7 cm7Var;
        try {
            if (fy2Var instanceof zzdh) {
                zzdhVar = (zzdh) fy2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        w0f.b(obj);
                        am7 am7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = am7Var;
                        zzdhVar.zzd = 1;
                        cm7Var = (cm7) am7Var;
                        Object d = cm7Var.d(zzdhVar);
                        bz2 bz2Var = bz2.a;
                        if (d == bz2Var) {
                            return bz2Var;
                        }
                    } else {
                        if (i != 1) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (am7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        w0f.b(obj);
                        cm7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(tt.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(tt.a(objArr, this.zza));
        } finally {
            cm7Var.f(null);
        }
        zzdhVar = new zzdh(this, fy2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [am7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, fy2 fy2Var) {
        zzdi zzdiVar;
        int i;
        cm7 cm7Var;
        try {
            if (fy2Var instanceof zzdi) {
                zzdiVar = (zzdi) fy2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        w0f.b(obj2);
                        am7 am7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = am7Var;
                        zzdiVar.zzd = 1;
                        cm7Var = (cm7) am7Var;
                        Object d = cm7Var.d(zzdiVar);
                        bz2 bz2Var = bz2.a;
                        if (d == bz2Var) {
                            return bz2Var;
                        }
                    } else {
                        if (i != 1) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (am7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        w0f.b(obj2);
                        cm7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    cm7Var.f(null);
                    return icc.a;
                }
            }
            this.zza = obj;
            cm7Var.f(null);
            return icc.a;
        } catch (Throwable th) {
            cm7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, fy2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
