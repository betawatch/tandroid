package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final io7 zzb = new ko7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [io7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, wy2 wy2Var) {
        zzdg zzdgVar;
        int i;
        ko7 ko7Var;
        try {
            if (wy2Var instanceof zzdg) {
                zzdgVar = (zzdg) wy2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        e6f.b(obj2);
                        io7 io7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = io7Var;
                        zzdgVar.zzd = 1;
                        ko7Var = (ko7) io7Var;
                        Object d = ko7Var.d(zzdgVar);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (io7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        e6f.b(obj2);
                        ko7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(yv5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(yv5.a(this.zza, obj));
        } finally {
            ko7Var.f(null);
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
    /* JADX WARN: Type inference failed for: r5v3, types: [io7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, wy2 wy2Var) {
        zzdh zzdhVar;
        int i;
        ko7 ko7Var;
        try {
            if (wy2Var instanceof zzdh) {
                zzdhVar = (zzdh) wy2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        e6f.b(obj);
                        io7 io7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = io7Var;
                        zzdhVar.zzd = 1;
                        ko7Var = (ko7) io7Var;
                        Object d = ko7Var.d(zzdhVar);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (io7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        e6f.b(obj);
                        ko7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(ft.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(ft.a(objArr, this.zza));
        } finally {
            ko7Var.f(null);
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
    /* JADX WARN: Type inference failed for: r5v3, types: [io7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, wy2 wy2Var) {
        zzdi zzdiVar;
        int i;
        ko7 ko7Var;
        try {
            if (wy2Var instanceof zzdi) {
                zzdiVar = (zzdi) wy2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        e6f.b(obj2);
                        io7 io7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = io7Var;
                        zzdiVar.zzd = 1;
                        ko7Var = (ko7) io7Var;
                        Object d = ko7Var.d(zzdiVar);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (io7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        e6f.b(obj2);
                        ko7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    ko7Var.f(null);
                    return vgc.a;
                }
            }
            this.zza = obj;
            ko7Var.f(null);
            return vgc.a;
        } catch (Throwable th) {
            ko7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, wy2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
