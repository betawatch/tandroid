package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, q15 q15Var, x13 x13Var) {
        return q15Var.invoke(new zzhk(zzhhVar), x13Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, x13 x13Var) {
        zzhi zzhiVar;
        int i;
        if (x13Var instanceof zzhi) {
            zzhiVar = (zzhi) x13Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                nuc nucVar = nuc.a;
                if (i != 0) {
                    jmf.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = t23.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                return nucVar;
            }
        }
        zzhiVar = new zzhi(x13Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        nuc nucVar2 = nuc.a;
        if (i != 0) {
        }
        return nucVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, x13 x13Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), x13Var);
        return zza == t23.a ? zza : nuc.a;
    }

    public static final Object zzd(int i, int i2, q15 q15Var, x13 x13Var) {
        return new zzhf(i, q15Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, q15 q15Var, x13 x13Var) {
        return new zzhf(i, q15Var, null).zza(zzhkVar, x13Var);
    }
}
