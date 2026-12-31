package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zzdj {
    private Object zza;
    private final mn7 zzb = new on7();

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [mn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Object obj, hx2 hx2Var) {
        zzdg zzdgVar;
        int i;
        on7 on7Var;
        try {
            if (hx2Var instanceof zzdg) {
                zzdgVar = (zzdg) hx2Var;
                int i2 = zzdgVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdgVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdgVar.zzb;
                    i = zzdgVar.zzd;
                    if (i != 0) {
                        x7i.b(obj2);
                        mn7 mn7Var = this.zzb;
                        zzdgVar.zze = (zzmc) obj;
                        zzdgVar.zza = mn7Var;
                        zzdgVar.zzd = 1;
                        on7Var = (on7) mn7Var;
                        Object d = on7Var.d(zzdgVar);
                        dy2 dy2Var = dy2.a;
                        if (d == dy2Var) {
                            return dy2Var;
                        }
                    } else {
                        if (i != 1) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (mn7) zzdgVar.zza;
                        zzmc zzmcVar = zzdgVar.zze;
                        x7i.b(obj2);
                        on7Var = r5;
                        obj = zzmcVar;
                    }
                    return Boolean.valueOf(lv5.a(this.zza, obj));
                }
            }
            return Boolean.valueOf(lv5.a(this.zza, obj));
        } finally {
            on7Var.f(null);
        }
        zzdgVar = new zzdg(this, hx2Var);
        Object obj22 = zzdgVar.zzb;
        i = zzdgVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [mn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Object[] objArr, hx2 hx2Var) {
        zzdh zzdhVar;
        int i;
        on7 on7Var;
        try {
            if (hx2Var instanceof zzdh) {
                zzdhVar = (zzdh) hx2Var;
                int i2 = zzdhVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdhVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj = zzdhVar.zzb;
                    i = zzdhVar.zzd;
                    if (i != 0) {
                        x7i.b(obj);
                        mn7 mn7Var = this.zzb;
                        zzdhVar.zze = (zzmc[]) objArr;
                        zzdhVar.zza = mn7Var;
                        zzdhVar.zzd = 1;
                        on7Var = (on7) mn7Var;
                        Object d = on7Var.d(zzdhVar);
                        dy2 dy2Var = dy2.a;
                        if (d == dy2Var) {
                            return dy2Var;
                        }
                    } else {
                        if (i != 1) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (mn7) zzdhVar.zza;
                        zzmc[] zzmcVarArr = zzdhVar.zze;
                        x7i.b(obj);
                        on7Var = r5;
                        objArr = zzmcVarArr;
                    }
                    return Boolean.valueOf(fu.a(objArr, this.zza));
                }
            }
            return Boolean.valueOf(fu.a(objArr, this.zza));
        } finally {
            on7Var.f(null);
        }
        zzdhVar = new zzdh(this, hx2Var);
        Object obj2 = zzdhVar.zzb;
        i = zzdhVar.zzd;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r5v3, types: [mn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Object obj, hx2 hx2Var) {
        zzdi zzdiVar;
        int i;
        on7 on7Var;
        try {
            if (hx2Var instanceof zzdi) {
                zzdiVar = (zzdi) hx2Var;
                int i2 = zzdiVar.zzd;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zzdiVar.zzd = i2 - TLObject.FLAG_31;
                    Object obj2 = zzdiVar.zzb;
                    i = zzdiVar.zzd;
                    if (i != 0) {
                        x7i.b(obj2);
                        mn7 mn7Var = this.zzb;
                        zzdiVar.zze = (zzmc) obj;
                        zzdiVar.zza = mn7Var;
                        zzdiVar.zzd = 1;
                        on7Var = (on7) mn7Var;
                        Object d = on7Var.d(zzdiVar);
                        dy2 dy2Var = dy2.a;
                        if (d == dy2Var) {
                            return dy2Var;
                        }
                    } else {
                        if (i != 1) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r5 = (mn7) zzdiVar.zza;
                        zzmc zzmcVar = zzdiVar.zze;
                        x7i.b(obj2);
                        on7Var = r5;
                        obj = zzmcVar;
                    }
                    this.zza = obj;
                    on7Var.f(null);
                    return fgf.a;
                }
            }
            this.zza = obj;
            on7Var.f(null);
            return fgf.a;
        } catch (Throwable th) {
            on7Var.f(null);
            throw th;
        }
        zzdiVar = new zzdi(this, hx2Var);
        Object obj22 = zzdiVar.zzb;
        i = zzdiVar.zzd;
        if (i != 0) {
        }
    }
}
