package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final vp7 zzb = new xp7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [vp7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, gz2 gz2Var) {
        zzdg zzdgVar;
        int i;
        xp7 xp7Var;
        try {
            if (gz2Var instanceof zzdg) {
                zzdgVar = (zzdg) gz2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        f7f.b(obj2);
                        vp7 vp7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = vp7Var;
                        zzdgVar.zzd = 1;
                        xp7Var = (xp7) vp7Var;
                        Object d = xp7Var.d(zzdgVar);
                        c03 c03Var = c03.a;
                        if (d == c03Var) {
                            return c03Var;
                        }
                    } else {
                        if (i != 1) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (vp7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        f7f.b(obj2);
                        xp7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(hx5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(hx5.a(this.zza, obj));
        } finally {
            xp7Var.f(null);
        }
        zzdgVar = new zzdg(this, gz2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [vp7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, gz2 gz2Var) {
        zzdh zzdhVar;
        int i;
        xp7 xp7Var;
        try {
            if (gz2Var instanceof zzdh) {
                zzdhVar = (zzdh) gz2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        f7f.b(obj);
                        vp7 vp7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = vp7Var;
                        zzdhVar.zzd = 1;
                        xp7Var = (xp7) vp7Var;
                        Object d = xp7Var.d(zzdhVar);
                        c03 c03Var = c03.a;
                        if (d == c03Var) {
                            return c03Var;
                        }
                    } else {
                        if (i != 1) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (vp7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        f7f.b(obj);
                        xp7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(rt.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(rt.a(objArr, this.zza));
        } finally {
            xp7Var.f(null);
        }
        zzdhVar = new zzdh(this, gz2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [vp7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, gz2 gz2Var) {
        zzdi zzdiVar;
        int i;
        xp7 xp7Var;
        try {
            if (gz2Var instanceof zzdi) {
                zzdiVar = (zzdi) gz2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        f7f.b(obj2);
                        vp7 vp7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = vp7Var;
                        zzdiVar.zzd = 1;
                        xp7Var = (xp7) vp7Var;
                        Object d = xp7Var.d(zzdiVar);
                        c03 c03Var = c03.a;
                        if (d == c03Var) {
                            return c03Var;
                        }
                    } else {
                        if (i != 1) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (vp7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        f7f.b(obj2);
                        xp7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    xp7Var.f(null);
                    return whc.a;
                }
            }
            this.zza = obj;
            xp7Var.f(null);
            return whc.a;
        } catch (Throwable th) {
            xp7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, gz2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
