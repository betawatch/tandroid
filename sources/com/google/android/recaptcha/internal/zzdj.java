package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final rr7 zzb = new tr7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [rr7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, wy2 wy2Var) {
        zzdg zzdgVar;
        int i;
        tr7 tr7Var;
        try {
            if (wy2Var instanceof zzdg) {
                zzdgVar = (zzdg) wy2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        wzh.b(obj2);
                        rr7 rr7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = rr7Var;
                        zzdgVar.zzd = 1;
                        tr7Var = (tr7) rr7Var;
                        Object d = tr7Var.d(zzdgVar);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (rr7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        wzh.b(obj2);
                        tr7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(vy5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(vy5.a(this.zza, obj));
        } finally {
            tr7Var.f(null);
        }
        zzdgVar = new zzdg(this, wy2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [rr7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, wy2 wy2Var) {
        zzdh zzdhVar;
        int i;
        tr7 tr7Var;
        try {
            if (wy2Var instanceof zzdh) {
                zzdhVar = (zzdh) wy2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        wzh.b(obj);
                        rr7 rr7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = rr7Var;
                        zzdhVar.zzd = 1;
                        tr7Var = (tr7) rr7Var;
                        Object d = tr7Var.d(zzdhVar);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (rr7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        wzh.b(obj);
                        tr7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(eu.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(eu.a(objArr, this.zza));
        } finally {
            tr7Var.f(null);
        }
        zzdhVar = new zzdh(this, wy2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [rr7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, wy2 wy2Var) {
        zzdi zzdiVar;
        int i;
        tr7 tr7Var;
        try {
            if (wy2Var instanceof zzdi) {
                zzdiVar = (zzdi) wy2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        wzh.b(obj2);
                        rr7 rr7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = rr7Var;
                        zzdiVar.zzd = 1;
                        tr7Var = (tr7) rr7Var;
                        Object d = tr7Var.d(zzdiVar);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (rr7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        wzh.b(obj2);
                        tr7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    tr7Var.f(null);
                    return a8f.a;
                }
            }
            this.zza = obj;
            tr7Var.f(null);
            return a8f.a;
        } catch (Throwable th) {
            tr7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, wy2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
