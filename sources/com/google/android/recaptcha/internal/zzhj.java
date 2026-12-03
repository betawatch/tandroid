package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, bv4 bv4Var, xy2 xy2Var) {
        return bv4Var.invoke(new zzhk(zzhhVar), xy2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, xy2 xy2Var) {
        zzhi zzhiVar;
        int i;
        if (xy2Var instanceof zzhi) {
            zzhiVar = (zzhi) xy2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                gfc gfcVar = gfc.a;
                if (i != 0) {
                    j4f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = tz2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return gfcVar;
            }
        }
        zzhiVar = new zzhi(xy2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        gfc gfcVar2 = gfc.a;
        if (i != 0) {
        }
        return gfcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, xy2 xy2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), xy2Var);
        return zza == tz2.a ? zza : gfc.a;
    }

    public static final Object zzd(int i, int i2, bv4 bv4Var, xy2 xy2Var) {
        return new zzhf(i, bv4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, bv4 bv4Var, xy2 xy2Var) {
        return new zzhf(i, bv4Var, null).zza(zzhkVar, xy2Var);
    }
}
