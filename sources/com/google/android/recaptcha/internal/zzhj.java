package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, rv4 rv4Var, dz2 dz2Var) {
        return rv4Var.invoke(new zzhk(zzhhVar), dz2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, dz2 dz2Var) {
        zzhi zzhiVar;
        int i;
        if (dz2Var instanceof zzhi) {
            zzhiVar = (zzhi) dz2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                mhc mhcVar = mhc.a;
                if (i != 0) {
                    w6f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = zz2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w6f.b(obj);
                }
                return mhcVar;
            }
        }
        zzhiVar = new zzhi(dz2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        mhc mhcVar2 = mhc.a;
        if (i != 0) {
        }
        return mhcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, dz2 dz2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), dz2Var);
        return zza == zz2.a ? zza : mhc.a;
    }

    public static final Object zzd(int i, int i2, rv4 rv4Var, dz2 dz2Var) {
        return new zzhf(i, rv4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, rv4 rv4Var, dz2 dz2Var) {
        return new zzhf(i, rv4Var, null).zza(zzhkVar, dz2Var);
    }
}
