package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final jw7 zzb = new lw7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [jw7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, v03 v03Var) {
        zzdg zzdgVar;
        int i;
        lw7 lw7Var;
        try {
            if (v03Var instanceof zzdg) {
                zzdgVar = (zzdg) v03Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        wjf.b(obj2);
                        jw7 jw7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = jw7Var;
                        zzdgVar.zzd = 1;
                        lw7Var = (lw7) jw7Var;
                        Object d = lw7Var.d(zzdgVar);
                        r13 r13Var = r13.a;
                        if (d == r13Var) {
                            return r13Var;
                        }
                    } else {
                        if (i != 1) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (jw7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        wjf.b(obj2);
                        lw7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(j36.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(j36.a(this.zza, obj));
        } finally {
            lw7Var.f(null);
        }
        zzdgVar = new zzdg(this, v03Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [jw7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, v03 v03Var) {
        zzdh zzdhVar;
        int i;
        lw7 lw7Var;
        try {
            if (v03Var instanceof zzdh) {
                zzdhVar = (zzdh) v03Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        wjf.b(obj);
                        jw7 jw7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = jw7Var;
                        zzdhVar.zzd = 1;
                        lw7Var = (lw7) jw7Var;
                        Object d = lw7Var.d(zzdhVar);
                        r13 r13Var = r13.a;
                        if (d == r13Var) {
                            return r13Var;
                        }
                    } else {
                        if (i != 1) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (jw7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        wjf.b(obj);
                        lw7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(ut.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(ut.a(objArr, this.zza));
        } finally {
            lw7Var.f(null);
        }
        zzdhVar = new zzdh(this, v03Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [jw7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, v03 v03Var) {
        zzdi zzdiVar;
        int i;
        lw7 lw7Var;
        try {
            if (v03Var instanceof zzdi) {
                zzdiVar = (zzdi) v03Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        wjf.b(obj2);
                        jw7 jw7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = jw7Var;
                        zzdiVar.zzd = 1;
                        lw7Var = (lw7) jw7Var;
                        Object d = lw7Var.d(zzdiVar);
                        r13 r13Var = r13.a;
                        if (d == r13Var) {
                            return r13Var;
                        }
                    } else {
                        if (i != 1) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (jw7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        wjf.b(obj2);
                        lw7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    lw7Var.f(null);
                    return fsc.a;
                }
            }
            this.zza = obj;
            lw7Var.f(null);
            return fsc.a;
        } catch (Throwable th) {
            lw7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, v03Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
