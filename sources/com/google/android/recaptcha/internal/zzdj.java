package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final hm7 zzb = new jm7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [hm7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, kx2 kx2Var) {
        zzdg zzdgVar;
        int i;
        jm7 jm7Var;
        try {
            if (kx2Var instanceof zzdg) {
                zzdgVar = (zzdg) kx2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        e2f.b(obj2);
                        hm7 hm7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = hm7Var;
                        zzdgVar.zzd = 1;
                        jm7Var = (jm7) hm7Var;
                        Object d = jm7Var.d(zzdgVar);
                        gy2 gy2Var = gy2.a;
                        if (d == gy2Var) {
                            return gy2Var;
                        }
                    } else {
                        if (i != 1) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (hm7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        e2f.b(obj2);
                        jm7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(xt5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(xt5.a(this.zza, obj));
        } finally {
            jm7Var.f(null);
        }
        zzdgVar = new zzdg(this, kx2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [hm7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, kx2 kx2Var) {
        zzdh zzdhVar;
        int i;
        jm7 jm7Var;
        try {
            if (kx2Var instanceof zzdh) {
                zzdhVar = (zzdh) kx2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        e2f.b(obj);
                        hm7 hm7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = hm7Var;
                        zzdhVar.zzd = 1;
                        jm7Var = (jm7) hm7Var;
                        Object d = jm7Var.d(zzdhVar);
                        gy2 gy2Var = gy2.a;
                        if (d == gy2Var) {
                            return gy2Var;
                        }
                    } else {
                        if (i != 1) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (hm7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        e2f.b(obj);
                        jm7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(ss.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(ss.a(objArr, this.zza));
        } finally {
            jm7Var.f(null);
        }
        zzdhVar = new zzdh(this, kx2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [hm7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, kx2 kx2Var) {
        zzdi zzdiVar;
        int i;
        jm7 jm7Var;
        try {
            if (kx2Var instanceof zzdi) {
                zzdiVar = (zzdi) kx2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        e2f.b(obj2);
                        hm7 hm7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = hm7Var;
                        zzdiVar.zzd = 1;
                        jm7Var = (jm7) hm7Var;
                        Object d = jm7Var.d(zzdiVar);
                        gy2 gy2Var = gy2.a;
                        if (d == gy2Var) {
                            return gy2Var;
                        }
                    } else {
                        if (i != 1) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (hm7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        e2f.b(obj2);
                        jm7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    jm7Var.f(null);
                    return edc.a;
                }
            }
            this.zza = obj;
            jm7Var.f(null);
            return edc.a;
        } catch (Throwable th) {
            jm7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, kx2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
