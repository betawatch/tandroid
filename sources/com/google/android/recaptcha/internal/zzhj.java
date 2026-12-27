package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, j15 j15Var, o13 o13Var) {
        return j15Var.invoke(new zzhk(zzhhVar), o13Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, o13 o13Var) {
        zzhi zzhiVar;
        int i;
        if (o13Var instanceof zzhi) {
            zzhiVar = (zzhi) o13Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                fce fceVar = fce.a;
                if (i != 0) {
                    c4h.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = k23.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                return fceVar;
            }
        }
        zzhiVar = new zzhi(o13Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        fce fceVar2 = fce.a;
        if (i != 0) {
        }
        return fceVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, o13 o13Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), o13Var);
        return zza == k23.a ? zza : fce.a;
    }

    public static final Object zzd(int i, int i2, j15 j15Var, o13 o13Var) {
        return new zzhf(i, j15Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, j15 j15Var, o13 o13Var) {
        return new zzhf(i, j15Var, null).zza(zzhkVar, o13Var);
    }
}
