package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final iq7 zzb = new kq7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [iq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, qz2 qz2Var) {
        zzdg zzdgVar;
        int i;
        kq7 kq7Var;
        try {
            if (qz2Var instanceof zzdg) {
                zzdgVar = (zzdg) qz2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        c9f.b(obj2);
                        iq7 iq7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = iq7Var;
                        zzdgVar.zzd = 1;
                        kq7Var = (kq7) iq7Var;
                        Object d = kq7Var.d(zzdgVar);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (iq7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        c9f.b(obj2);
                        kq7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(ey5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(ey5.a(this.zza, obj));
        } finally {
            kq7Var.f(null);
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
    /* JADX WARN: Type inference failed for: r5v3, types: [iq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, qz2 qz2Var) {
        zzdh zzdhVar;
        int i;
        kq7 kq7Var;
        try {
            if (qz2Var instanceof zzdh) {
                zzdhVar = (zzdh) qz2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        c9f.b(obj);
                        iq7 iq7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = iq7Var;
                        zzdhVar.zzd = 1;
                        kq7Var = (kq7) iq7Var;
                        Object d = kq7Var.d(zzdhVar);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (iq7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        c9f.b(obj);
                        kq7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(st.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(st.a(objArr, this.zza));
        } finally {
            kq7Var.f(null);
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
    /* JADX WARN: Type inference failed for: r5v3, types: [iq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, qz2 qz2Var) {
        zzdi zzdiVar;
        int i;
        kq7 kq7Var;
        try {
            if (qz2Var instanceof zzdi) {
                zzdiVar = (zzdi) qz2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        c9f.b(obj2);
                        iq7 iq7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = iq7Var;
                        zzdiVar.zzd = 1;
                        kq7Var = (kq7) iq7Var;
                        Object d = kq7Var.d(zzdiVar);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (iq7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        c9f.b(obj2);
                        kq7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    kq7Var.f(null);
                    return ojc.a;
                }
            }
            this.zza = obj;
            kq7Var.f(null);
            return ojc.a;
        } catch (Throwable th) {
            kq7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, qz2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
