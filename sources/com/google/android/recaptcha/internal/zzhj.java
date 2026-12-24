package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, ow4 ow4Var, nz2 nz2Var) {
        return ow4Var.invoke(new zzhk(zzhhVar), nz2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, nz2 nz2Var) {
        zzhi zzhiVar;
        int i;
        if (nz2Var instanceof zzhi) {
            zzhiVar = (zzhi) nz2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                emc emcVar = emc.a;
                if (i != 0) {
                    icf.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = j03.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    icf.b(obj);
                }
                return emcVar;
            }
        }
        zzhiVar = new zzhi(nz2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        emc emcVar2 = emc.a;
        if (i != 0) {
        }
        return emcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, nz2 nz2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), nz2Var);
        return zza == j03.a ? zza : emc.a;
    }

    public static final Object zzd(int i, int i2, ow4 ow4Var, nz2 nz2Var) {
        return new zzhf(i, ow4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, ow4 ow4Var, nz2 nz2Var) {
        return new zzhf(i, ow4Var, null).zza(zzhkVar, nz2Var);
    }
}
