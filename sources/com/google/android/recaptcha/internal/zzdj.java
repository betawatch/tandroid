package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final qx7 zzb = new sx7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [qx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, p13 p13Var) {
        zzdg zzdgVar;
        int i;
        sx7 sx7Var;
        try {
            if (p13Var instanceof zzdg) {
                zzdgVar = (zzdg) p13Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        q5h.b(obj2);
                        qx7 qx7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = qx7Var;
                        zzdgVar.zzd = 1;
                        sx7Var = (sx7) qx7Var;
                        Object d = sx7Var.d(zzdgVar);
                        l23 l23Var = l23.a;
                        if (d == l23Var) {
                            return l23Var;
                        }
                    } else {
                        if (i != 1) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (qx7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        q5h.b(obj2);
                        sx7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(i46.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(i46.a(this.zza, obj));
        } finally {
            sx7Var.f(null);
        }
        zzdgVar = new zzdg(this, p13Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [qx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, p13 p13Var) {
        zzdh zzdhVar;
        int i;
        sx7 sx7Var;
        try {
            if (p13Var instanceof zzdh) {
                zzdhVar = (zzdh) p13Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        q5h.b(obj);
                        qx7 qx7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = qx7Var;
                        zzdhVar.zzd = 1;
                        sx7Var = (sx7) qx7Var;
                        Object d = sx7Var.d(zzdhVar);
                        l23 l23Var = l23.a;
                        if (d == l23Var) {
                            return l23Var;
                        }
                    } else {
                        if (i != 1) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (qx7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        q5h.b(obj);
                        sx7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(su.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(su.a(objArr, this.zza));
        } finally {
            sx7Var.f(null);
        }
        zzdhVar = new zzdh(this, p13Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [qx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, p13 p13Var) {
        zzdi zzdiVar;
        int i;
        sx7 sx7Var;
        try {
            if (p13Var instanceof zzdi) {
                zzdiVar = (zzdi) p13Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        q5h.b(obj2);
                        qx7 qx7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = qx7Var;
                        zzdiVar.zzd = 1;
                        sx7Var = (sx7) qx7Var;
                        Object d = sx7Var.d(zzdiVar);
                        l23 l23Var = l23.a;
                        if (d == l23Var) {
                            return l23Var;
                        }
                    } else {
                        if (i != 1) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (qx7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        q5h.b(obj2);
                        sx7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    sx7Var.f(null);
                    return rde.a;
                }
            }
            this.zza = obj;
            sx7Var.f(null);
            return rde.a;
        } catch (Throwable th) {
            sx7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, p13Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
