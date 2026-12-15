package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final hq7 zzb = new jq7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [hq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, qz2 qz2Var) {
        zzdg zzdgVar;
        int i;
        jq7 jq7Var;
        try {
            if (qz2Var instanceof zzdg) {
                zzdgVar = (zzdg) qz2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        a9f.b(obj2);
                        hq7 hq7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = hq7Var;
                        zzdgVar.zzd = 1;
                        jq7Var = (jq7) hq7Var;
                        Object d = jq7Var.d(zzdgVar);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (hq7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        a9f.b(obj2);
                        jq7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(dy5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(dy5.a(this.zza, obj));
        } finally {
            jq7Var.f(null);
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
    /* JADX WARN: Type inference failed for: r5v3, types: [hq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, qz2 qz2Var) {
        zzdh zzdhVar;
        int i;
        jq7 jq7Var;
        try {
            if (qz2Var instanceof zzdh) {
                zzdhVar = (zzdh) qz2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        a9f.b(obj);
                        hq7 hq7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = hq7Var;
                        zzdhVar.zzd = 1;
                        jq7Var = (jq7) hq7Var;
                        Object d = jq7Var.d(zzdhVar);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (hq7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        a9f.b(obj);
                        jq7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(st.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(st.a(objArr, this.zza));
        } finally {
            jq7Var.f(null);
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
    /* JADX WARN: Type inference failed for: r5v3, types: [hq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, qz2 qz2Var) {
        zzdi zzdiVar;
        int i;
        jq7 jq7Var;
        try {
            if (qz2Var instanceof zzdi) {
                zzdiVar = (zzdi) qz2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        a9f.b(obj2);
                        hq7 hq7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = hq7Var;
                        zzdiVar.zzd = 1;
                        jq7Var = (jq7) hq7Var;
                        Object d = jq7Var.d(zzdiVar);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (hq7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        a9f.b(obj2);
                        jq7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    jq7Var.f(null);
                    return mjc.a;
                }
            }
            this.zza = obj;
            jq7Var.f(null);
            return mjc.a;
        } catch (Throwable th) {
            jq7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, qz2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
