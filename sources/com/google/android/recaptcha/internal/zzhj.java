package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, ft4 ft4Var, ix2 ix2Var) {
        return ft4Var.invoke(new zzhk(zzhhVar), ix2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, ix2 ix2Var) {
        zzhi zzhiVar;
        int i;
        if (ix2Var instanceof zzhi) {
            zzhiVar = (zzhi) ix2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                xbc xbcVar = xbc.a;
                if (i != 0) {
                    k0f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = ey2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k0f.b(obj);
                }
                return xbcVar;
            }
        }
        zzhiVar = new zzhi(ix2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        xbc xbcVar2 = xbc.a;
        if (i != 0) {
        }
        return xbcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, ix2 ix2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), ix2Var);
        return zza == ey2.a ? zza : xbc.a;
    }

    public static final Object zzd(int i, int i2, ft4 ft4Var, ix2 ix2Var) {
        return new zzhf(i, ft4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, ft4 ft4Var, ix2 ix2Var) {
        return new zzhf(i, ft4Var, null).zza(zzhkVar, ix2Var);
    }
}
