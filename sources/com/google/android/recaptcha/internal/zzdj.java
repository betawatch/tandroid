package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final ux7 zzb = new wx7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [ux7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, x13 x13Var) {
        zzdg zzdgVar;
        int i;
        wx7 wx7Var;
        try {
            if (x13Var instanceof zzdg) {
                zzdgVar = (zzdg) x13Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        jmf.b(obj2);
                        ux7 ux7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = ux7Var;
                        zzdgVar.zzd = 1;
                        wx7Var = (wx7) ux7Var;
                        Object d = wx7Var.d(zzdgVar);
                        t23 t23Var = t23.a;
                        if (d == t23Var) {
                            return t23Var;
                        }
                    } else {
                        if (i != 1) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (ux7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        jmf.b(obj2);
                        wx7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(q46.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(q46.a(this.zza, obj));
        } finally {
            wx7Var.f(null);
        }
        zzdgVar = new zzdg(this, x13Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [ux7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, x13 x13Var) {
        zzdh zzdhVar;
        int i;
        wx7 wx7Var;
        try {
            if (x13Var instanceof zzdh) {
                zzdhVar = (zzdh) x13Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        jmf.b(obj);
                        ux7 ux7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = ux7Var;
                        zzdhVar.zzd = 1;
                        wx7Var = (wx7) ux7Var;
                        Object d = wx7Var.d(zzdhVar);
                        t23 t23Var = t23.a;
                        if (d == t23Var) {
                            return t23Var;
                        }
                    } else {
                        if (i != 1) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (ux7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        jmf.b(obj);
                        wx7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(uu.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(uu.a(objArr, this.zza));
        } finally {
            wx7Var.f(null);
        }
        zzdhVar = new zzdh(this, x13Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [ux7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, x13 x13Var) {
        zzdi zzdiVar;
        int i;
        wx7 wx7Var;
        try {
            if (x13Var instanceof zzdi) {
                zzdiVar = (zzdi) x13Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        jmf.b(obj2);
                        ux7 ux7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = ux7Var;
                        zzdiVar.zzd = 1;
                        wx7Var = (wx7) ux7Var;
                        Object d = wx7Var.d(zzdiVar);
                        t23 t23Var = t23.a;
                        if (d == t23Var) {
                            return t23Var;
                        }
                    } else {
                        if (i != 1) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (ux7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        jmf.b(obj2);
                        wx7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    wx7Var.f(null);
                    return nuc.a;
                }
            }
            this.zza = obj;
            wx7Var.f(null);
            return nuc.a;
        } catch (Throwable th) {
            wx7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, x13Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
