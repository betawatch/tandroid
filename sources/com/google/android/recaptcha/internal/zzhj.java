package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, hw4 hw4Var, qz2 qz2Var) {
        return hw4Var.invoke(new zzhk(zzhhVar), qz2Var);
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
                ojc ojcVar = ojc.a;
                if (i != 0) {
                    c9f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = m03.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c9f.b(obj);
                }
                return ojcVar;
            }
        }
        zzhiVar = new zzhi(qz2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        ojc ojcVar2 = ojc.a;
        if (i != 0) {
        }
        return ojcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, qz2 qz2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), qz2Var);
        return zza == m03.a ? zza : ojc.a;
    }

    public static final Object zzd(int i, int i2, hw4 hw4Var, qz2 qz2Var) {
        return new zzhf(i, hw4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, hw4 hw4Var, qz2 qz2Var) {
        return new zzhf(i, hw4Var, null).zza(zzhkVar, qz2Var);
    }
}
