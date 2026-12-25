package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final gx7 zzb = new ix7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [gx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, v13 v13Var) {
        zzdg zzdgVar;
        int i;
        ix7 ix7Var;
        try {
            if (v13Var instanceof zzdg) {
                zzdgVar = (zzdg) v13Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        blf.b(obj2);
                        gx7 gx7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = gx7Var;
                        zzdgVar.zzd = 1;
                        ix7Var = (ix7) gx7Var;
                        Object d = ix7Var.d(zzdgVar);
                        r23 r23Var = r23.a;
                        if (d == r23Var) {
                            return r23Var;
                        }
                    } else {
                        if (i != 1) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (gx7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        blf.b(obj2);
                        ix7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(n46.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(n46.a(this.zza, obj));
        } finally {
            ix7Var.f(null);
        }
        zzdgVar = new zzdg(this, v13Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [gx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, v13 v13Var) {
        zzdh zzdhVar;
        int i;
        ix7 ix7Var;
        try {
            if (v13Var instanceof zzdh) {
                zzdhVar = (zzdh) v13Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        blf.b(obj);
                        gx7 gx7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = gx7Var;
                        zzdhVar.zzd = 1;
                        ix7Var = (ix7) gx7Var;
                        Object d = ix7Var.d(zzdhVar);
                        r23 r23Var = r23.a;
                        if (d == r23Var) {
                            return r23Var;
                        }
                    } else {
                        if (i != 1) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (gx7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        blf.b(obj);
                        ix7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(uu.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(uu.a(objArr, this.zza));
        } finally {
            ix7Var.f(null);
        }
        zzdhVar = new zzdh(this, v13Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [gx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, v13 v13Var) {
        zzdi zzdiVar;
        int i;
        ix7 ix7Var;
        try {
            if (v13Var instanceof zzdi) {
                zzdiVar = (zzdi) v13Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        blf.b(obj2);
                        gx7 gx7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = gx7Var;
                        zzdiVar.zzd = 1;
                        ix7Var = (ix7) gx7Var;
                        Object d = ix7Var.d(zzdiVar);
                        r23 r23Var = r23.a;
                        if (d == r23Var) {
                            return r23Var;
                        }
                    } else {
                        if (i != 1) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (gx7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        blf.b(obj2);
                        ix7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    ix7Var.f(null);
                    return etc.a;
                }
            }
            this.zza = obj;
            ix7Var.f(null);
            return etc.a;
        } catch (Throwable th) {
            ix7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, v13Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
