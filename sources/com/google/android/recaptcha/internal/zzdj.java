package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final xk7 zzb = new zk7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [xk7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, iw2 iw2Var) {
        zzdg zzdgVar;
        int i;
        zk7 zk7Var;
        try {
            if (iw2Var instanceof zzdg) {
                zzdgVar = (zzdg) iw2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        d8i.b(obj2);
                        xk7 xk7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = xk7Var;
                        zzdgVar.zzd = 1;
                        zk7Var = (zk7) xk7Var;
                        Object d = zk7Var.d(zzdgVar);
                        dx2 dx2Var = dx2.a;
                        if (d == dx2Var) {
                            return dx2Var;
                        }
                    } else {
                        if (i != 1) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (xk7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        d8i.b(obj2);
                        zk7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(mt5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(mt5.a(this.zza, obj));
        } finally {
            zk7Var.f(null);
        }
        zzdgVar = new zzdg(this, iw2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [xk7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, iw2 iw2Var) {
        zzdh zzdhVar;
        int i;
        zk7 zk7Var;
        try {
            if (iw2Var instanceof zzdh) {
                zzdhVar = (zzdh) iw2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        d8i.b(obj);
                        xk7 xk7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = xk7Var;
                        zzdhVar.zzd = 1;
                        zk7Var = (zk7) xk7Var;
                        Object d = zk7Var.d(zzdhVar);
                        dx2 dx2Var = dx2.a;
                        if (d == dx2Var) {
                            return dx2Var;
                        }
                    } else {
                        if (i != 1) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (xk7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        d8i.b(obj);
                        zk7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(fu.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(fu.a(objArr, this.zza));
        } finally {
            zk7Var.f(null);
        }
        zzdhVar = new zzdh(this, iw2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [xk7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, iw2 iw2Var) {
        zzdi zzdiVar;
        int i;
        zk7 zk7Var;
        try {
            if (iw2Var instanceof zzdi) {
                zzdiVar = (zzdi) iw2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        d8i.b(obj2);
                        xk7 xk7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = xk7Var;
                        zzdiVar.zzd = 1;
                        zk7Var = (zk7) xk7Var;
                        Object d = zk7Var.d(zzdiVar);
                        dx2 dx2Var = dx2.a;
                        if (d == dx2Var) {
                            return dx2Var;
                        }
                    } else {
                        if (i != 1) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (xk7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        d8i.b(obj2);
                        zk7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    zk7Var.f(null);
                    return egf.a;
                }
            }
            this.zza = obj;
            zk7Var.f(null);
            return egf.a;
        } catch (Throwable th) {
            zk7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, iw2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
