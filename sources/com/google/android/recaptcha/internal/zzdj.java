package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final mq7 zzb = new oq7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [mq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, uy2 uy2Var) {
        zzdg zzdgVar;
        int i;
        oq7 oq7Var;
        try {
            if (uy2Var instanceof zzdg) {
                zzdgVar = (zzdg) uy2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        gwh.b(obj2);
                        mq7 mq7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = mq7Var;
                        zzdgVar.zzd = 1;
                        oq7Var = (oq7) mq7Var;
                        Object d = oq7Var.d(zzdgVar);
                        qz2 qz2Var = qz2.a;
                        if (d == qz2Var) {
                            return qz2Var;
                        }
                    } else {
                        if (i != 1) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (mq7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        gwh.b(obj2);
                        oq7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(uy5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(uy5.a(this.zza, obj));
        } finally {
            oq7Var.f(null);
        }
        zzdgVar = new zzdg(this, uy2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [mq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, uy2 uy2Var) {
        zzdh zzdhVar;
        int i;
        oq7 oq7Var;
        try {
            if (uy2Var instanceof zzdh) {
                zzdhVar = (zzdh) uy2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        gwh.b(obj);
                        mq7 mq7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = mq7Var;
                        zzdhVar.zzd = 1;
                        oq7Var = (oq7) mq7Var;
                        Object d = oq7Var.d(zzdhVar);
                        qz2 qz2Var = qz2.a;
                        if (d == qz2Var) {
                            return qz2Var;
                        }
                    } else {
                        if (i != 1) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (mq7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        gwh.b(obj);
                        oq7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(eu.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(eu.a(objArr, this.zza));
        } finally {
            oq7Var.f(null);
        }
        zzdhVar = new zzdh(this, uy2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [mq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, uy2 uy2Var) {
        zzdi zzdiVar;
        int i;
        oq7 oq7Var;
        try {
            if (uy2Var instanceof zzdi) {
                zzdiVar = (zzdi) uy2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        gwh.b(obj2);
                        mq7 mq7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = mq7Var;
                        zzdiVar.zzd = 1;
                        oq7Var = (oq7) mq7Var;
                        Object d = oq7Var.d(zzdiVar);
                        qz2 qz2Var = qz2.a;
                        if (d == qz2Var) {
                            return qz2Var;
                        }
                    } else {
                        if (i != 1) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (mq7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        gwh.b(obj2);
                        oq7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    oq7Var.f(null);
                    return j4f.a;
                }
            }
            this.zza = obj;
            oq7Var.f(null);
            return j4f.a;
        } catch (Throwable th) {
            oq7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, uy2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
