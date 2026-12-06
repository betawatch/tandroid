package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final oo7 zzb = new qo7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [oo7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, bz2 bz2Var) {
        zzdg zzdgVar;
        int i;
        qo7 qo7Var;
        try {
            if (bz2Var instanceof zzdg) {
                zzdgVar = (zzdg) bz2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        i6f.b(obj2);
                        oo7 oo7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = oo7Var;
                        zzdgVar.zzd = 1;
                        qo7Var = (qo7) oo7Var;
                        Object d = qo7Var.d(zzdgVar);
                        xz2 xz2Var = xz2.a;
                        if (d == xz2Var) {
                            return xz2Var;
                        }
                    } else {
                        if (i != 1) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (oo7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        i6f.b(obj2);
                        qo7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(dw5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(dw5.a(this.zza, obj));
        } finally {
            qo7Var.f(null);
        }
        zzdgVar = new zzdg(this, bz2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [oo7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, bz2 bz2Var) {
        zzdh zzdhVar;
        int i;
        qo7 qo7Var;
        try {
            if (bz2Var instanceof zzdh) {
                zzdhVar = (zzdh) bz2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        i6f.b(obj);
                        oo7 oo7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = oo7Var;
                        zzdhVar.zzd = 1;
                        qo7Var = (qo7) oo7Var;
                        Object d = qo7Var.d(zzdhVar);
                        xz2 xz2Var = xz2.a;
                        if (d == xz2Var) {
                            return xz2Var;
                        }
                    } else {
                        if (i != 1) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (oo7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        i6f.b(obj);
                        qo7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(lt.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(lt.a(objArr, this.zza));
        } finally {
            qo7Var.f(null);
        }
        zzdhVar = new zzdh(this, bz2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [oo7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, bz2 bz2Var) {
        zzdi zzdiVar;
        int i;
        qo7 qo7Var;
        try {
            if (bz2Var instanceof zzdi) {
                zzdiVar = (zzdi) bz2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        i6f.b(obj2);
                        oo7 oo7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = oo7Var;
                        zzdiVar.zzd = 1;
                        qo7Var = (qo7) oo7Var;
                        Object d = qo7Var.d(zzdiVar);
                        xz2 xz2Var = xz2.a;
                        if (d == xz2Var) {
                            return xz2Var;
                        }
                    } else {
                        if (i != 1) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (oo7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        i6f.b(obj2);
                        qo7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    qo7Var.f(null);
                    return chc.a;
                }
            }
            this.zza = obj;
            qo7Var.f(null);
            return chc.a;
        } catch (Throwable th) {
            qo7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, bz2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
