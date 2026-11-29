package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, kt4 kt4Var, fy2 fy2Var) {
        return kt4Var.invoke(new zzhk(zzhhVar), fy2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, fy2 fy2Var) {
        zzhi zzhiVar;
        int i;
        if (fy2Var instanceof zzhi) {
            zzhiVar = (zzhi) fy2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                icc iccVar = icc.a;
                if (i != 0) {
                    w0f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = bz2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                return iccVar;
            }
        }
        zzhiVar = new zzhi(fy2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        icc iccVar2 = icc.a;
        if (i != 0) {
        }
        return iccVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, fy2 fy2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), fy2Var);
        return zza == bz2.a ? zza : icc.a;
    }

    public static final Object zzd(int i, int i2, kt4 kt4Var, fy2 fy2Var) {
        return new zzhf(i, kt4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, kt4 kt4Var, fy2 fy2Var) {
        return new zzhf(i, kt4Var, null).zza(zzhkVar, fy2Var);
    }
}
