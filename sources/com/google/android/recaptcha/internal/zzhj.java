package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, gw4 gw4Var, qz2 qz2Var) {
        return gw4Var.invoke(new zzhk(zzhhVar), qz2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, qz2 qz2Var) {
        zzhi zzhiVar;
        int i;
        if (qz2Var instanceof zzhi) {
            zzhiVar = (zzhi) qz2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                mjc mjcVar = mjc.a;
                if (i != 0) {
                    a9f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = m03.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a9f.b(obj);
                }
                return mjcVar;
            }
        }
        zzhiVar = new zzhi(qz2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        mjc mjcVar2 = mjc.a;
        if (i != 0) {
        }
        return mjcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, qz2 qz2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), qz2Var);
        return zza == m03.a ? zza : mjc.a;
    }

    public static final Object zzd(int i, int i2, gw4 gw4Var, qz2 qz2Var) {
        return new zzhf(i, gw4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, gw4 gw4Var, qz2 qz2Var) {
        return new zzhf(i, gw4Var, null).zza(zzhkVar, qz2Var);
    }
}
