package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, o15 o15Var, v13 v13Var) {
        return o15Var.invoke(new zzhk(zzhhVar), v13Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, v13 v13Var) {
        zzhi zzhiVar;
        int i;
        if (v13Var instanceof zzhi) {
            zzhiVar = (zzhi) v13Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                etc etcVar = etc.a;
                if (i != 0) {
                    blf.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = r23.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                return etcVar;
            }
        }
        zzhiVar = new zzhi(v13Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        etc etcVar2 = etc.a;
        if (i != 0) {
        }
        return etcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, v13 v13Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), v13Var);
        return zza == r23.a ? zza : etc.a;
    }

    public static final Object zzd(int i, int i2, o15 o15Var, v13 v13Var) {
        return new zzhf(i, o15Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, o15 o15Var, v13 v13Var) {
        return new zzhf(i, o15Var, null).zza(zzhkVar, v13Var);
    }
}
