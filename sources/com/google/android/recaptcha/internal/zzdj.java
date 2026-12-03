package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final wn7 zzb = new yn7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [wn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, wy2 wy2Var) {
        zzdg zzdgVar;
        int i;
        yn7 yn7Var;
        try {
            if (wy2Var instanceof zzdg) {
                zzdgVar = (zzdg) wy2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        j4f.b(obj2);
                        wn7 wn7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = wn7Var;
                        zzdgVar.zzd = 1;
                        yn7Var = (yn7) wn7Var;
                        Object d = yn7Var.d(zzdgVar);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (wn7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        j4f.b(obj2);
                        yn7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(ov5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(ov5.a(this.zza, obj));
        } finally {
            yn7Var.f(null);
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
    /* JADX WARN: Type inference failed for: r5v3, types: [wn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, wy2 wy2Var) {
        zzdh zzdhVar;
        int i;
        yn7 yn7Var;
        try {
            if (wy2Var instanceof zzdh) {
                zzdhVar = (zzdh) wy2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        j4f.b(obj);
                        wn7 wn7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = wn7Var;
                        zzdhVar.zzd = 1;
                        yn7Var = (yn7) wn7Var;
                        Object d = yn7Var.d(zzdhVar);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (wn7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        j4f.b(obj);
                        yn7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(et.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(et.a(objArr, this.zza));
        } finally {
            yn7Var.f(null);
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
    /* JADX WARN: Type inference failed for: r5v3, types: [wn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, wy2 wy2Var) {
        zzdi zzdiVar;
        int i;
        yn7 yn7Var;
        try {
            if (wy2Var instanceof zzdi) {
                zzdiVar = (zzdi) wy2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        j4f.b(obj2);
                        wn7 wn7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = wn7Var;
                        zzdiVar.zzd = 1;
                        yn7Var = (yn7) wn7Var;
                        Object d = yn7Var.d(zzdiVar);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (wn7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        j4f.b(obj2);
                        yn7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    yn7Var.f(null);
                    return ffc.a;
                }
            }
            this.zza = obj;
            yn7Var.f(null);
            return ffc.a;
        } catch (Throwable th) {
            yn7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, wy2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
