package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final cx7 zzb = new ex7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [cx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, o13 o13Var) {
        zzdg zzdgVar;
        int i;
        ex7 ex7Var;
        try {
            if (o13Var instanceof zzdg) {
                zzdgVar = (zzdg) o13Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        c4h.b(obj2);
                        cx7 cx7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = cx7Var;
                        zzdgVar.zzd = 1;
                        ex7Var = (ex7) cx7Var;
                        Object d = ex7Var.d(zzdgVar);
                        k23 k23Var = k23.a;
                        if (d == k23Var) {
                            return k23Var;
                        }
                    } else {
                        if (i != 1) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (cx7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        c4h.b(obj2);
                        ex7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(g46.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(g46.a(this.zza, obj));
        } finally {
            ex7Var.f(null);
        }
        zzdgVar = new zzdg(this, o13Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [cx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, o13 o13Var) {
        zzdh zzdhVar;
        int i;
        ex7 ex7Var;
        try {
            if (o13Var instanceof zzdh) {
                zzdhVar = (zzdh) o13Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        c4h.b(obj);
                        cx7 cx7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = cx7Var;
                        zzdhVar.zzd = 1;
                        ex7Var = (ex7) cx7Var;
                        Object d = ex7Var.d(zzdhVar);
                        k23 k23Var = k23.a;
                        if (d == k23Var) {
                            return k23Var;
                        }
                    } else {
                        if (i != 1) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (cx7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        c4h.b(obj);
                        ex7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(su.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(su.a(objArr, this.zza));
        } finally {
            ex7Var.f(null);
        }
        zzdhVar = new zzdh(this, o13Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [cx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, o13 o13Var) {
        zzdi zzdiVar;
        int i;
        ex7 ex7Var;
        try {
            if (o13Var instanceof zzdi) {
                zzdiVar = (zzdi) o13Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        c4h.b(obj2);
                        cx7 cx7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = cx7Var;
                        zzdiVar.zzd = 1;
                        ex7Var = (ex7) cx7Var;
                        Object d = ex7Var.d(zzdiVar);
                        k23 k23Var = k23.a;
                        if (d == k23Var) {
                            return k23Var;
                        }
                    } else {
                        if (i != 1) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (cx7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        c4h.b(obj2);
                        ex7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    ex7Var.f(null);
                    return fce.a;
                }
            }
            this.zza = obj;
            ex7Var.f(null);
            return fce.a;
        } catch (Throwable th) {
            ex7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, o13Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
