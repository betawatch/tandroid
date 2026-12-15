package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final eq7 zzb = new gq7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [eq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, qz2 qz2Var) {
        zzdg zzdgVar;
        int i;
        gq7 gq7Var;
        try {
            if (qz2Var instanceof zzdg) {
                zzdgVar = (zzdg) qz2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        q8f.b(obj2);
                        eq7 eq7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = eq7Var;
                        zzdgVar.zzd = 1;
                        gq7Var = (gq7) eq7Var;
                        Object d = gq7Var.d(zzdgVar);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (eq7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        q8f.b(obj2);
                        gq7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(by5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(by5.a(this.zza, obj));
        } finally {
            gq7Var.f(null);
        }
        zzdgVar = new zzdg(this, qz2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [eq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, qz2 qz2Var) {
        zzdh zzdhVar;
        int i;
        gq7 gq7Var;
        try {
            if (qz2Var instanceof zzdh) {
                zzdhVar = (zzdh) qz2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        q8f.b(obj);
                        eq7 eq7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = eq7Var;
                        zzdhVar.zzd = 1;
                        gq7Var = (gq7) eq7Var;
                        Object d = gq7Var.d(zzdhVar);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (eq7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        q8f.b(obj);
                        gq7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(st.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(st.a(objArr, this.zza));
        } finally {
            gq7Var.f(null);
        }
        zzdhVar = new zzdh(this, qz2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [eq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, qz2 qz2Var) {
        zzdi zzdiVar;
        int i;
        gq7 gq7Var;
        try {
            if (qz2Var instanceof zzdi) {
                zzdiVar = (zzdi) qz2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        q8f.b(obj2);
                        eq7 eq7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = eq7Var;
                        zzdiVar.zzd = 1;
                        gq7Var = (gq7) eq7Var;
                        Object d = gq7Var.d(zzdiVar);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (eq7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        q8f.b(obj2);
                        gq7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    gq7Var.f(null);
                    return fjc.a;
                }
            }
            this.zza = obj;
            gq7Var.f(null);
            return fjc.a;
        } catch (Throwable th) {
            gq7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, qz2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
