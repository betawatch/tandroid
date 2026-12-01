package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final hn7 zzb = new jn7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [hn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, dy2 dy2Var) {
        zzdg zzdgVar;
        int i;
        jn7 jn7Var;
        try {
            if (dy2Var instanceof zzdg) {
                zzdgVar = (zzdg) dy2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        l3f.b(obj2);
                        hn7 hn7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = hn7Var;
                        zzdgVar.zzd = 1;
                        jn7Var = (jn7) hn7Var;
                        Object d = jn7Var.d(zzdgVar);
                        zy2 zy2Var = zy2.a;
                        if (d == zy2Var) {
                            return zy2Var;
                        }
                    } else {
                        if (i != 1) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (hn7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        l3f.b(obj2);
                        jn7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(vu5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(vu5.a(this.zza, obj));
        } finally {
            jn7Var.f(null);
        }
        zzdgVar = new zzdg(this, dy2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [hn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, dy2 dy2Var) {
        zzdh zzdhVar;
        int i;
        jn7 jn7Var;
        try {
            if (dy2Var instanceof zzdh) {
                zzdhVar = (zzdh) dy2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        l3f.b(obj);
                        hn7 hn7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = hn7Var;
                        zzdhVar.zzd = 1;
                        jn7Var = (jn7) hn7Var;
                        Object d = jn7Var.d(zzdhVar);
                        zy2 zy2Var = zy2.a;
                        if (d == zy2Var) {
                            return zy2Var;
                        }
                    } else {
                        if (i != 1) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (hn7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        l3f.b(obj);
                        jn7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(rs.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(rs.a(objArr, this.zza));
        } finally {
            jn7Var.f(null);
        }
        zzdhVar = new zzdh(this, dy2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [hn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, dy2 dy2Var) {
        zzdi zzdiVar;
        int i;
        jn7 jn7Var;
        try {
            if (dy2Var instanceof zzdi) {
                zzdiVar = (zzdi) dy2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        l3f.b(obj2);
                        hn7 hn7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = hn7Var;
                        zzdiVar.zzd = 1;
                        jn7Var = (jn7) hn7Var;
                        Object d = jn7Var.d(zzdiVar);
                        zy2 zy2Var = zy2.a;
                        if (d == zy2Var) {
                            return zy2Var;
                        }
                    } else {
                        if (i != 1) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (hn7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        l3f.b(obj2);
                        jn7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    jn7Var.f(null);
                    return jec.a;
                }
            }
            this.zza = obj;
            jn7Var.f(null);
            return jec.a;
        } catch (Throwable th) {
            jn7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, dy2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
