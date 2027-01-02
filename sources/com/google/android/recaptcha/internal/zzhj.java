package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, bt4 bt4Var, iw2 iw2Var) {
        return bt4Var.invoke(new zzhk(zzhhVar), iw2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, iw2 iw2Var) {
        zzhi zzhiVar;
        int i;
        if (iw2Var instanceof zzhi) {
            zzhiVar = (zzhi) iw2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                egf egfVar = egf.a;
                if (i != 0) {
                    d8i.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = dx2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                return egfVar;
            }
        }
        zzhiVar = new zzhi(iw2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        egf egfVar2 = egf.a;
        if (i != 0) {
        }
        return egfVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, iw2 iw2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), iw2Var);
        return zza == dx2.a ? zza : egf.a;
    }

    public static final Object zzd(int i, int i2, bt4 bt4Var, iw2 iw2Var) {
        return new zzhf(i, bt4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, bt4 bt4Var, iw2 iw2Var) {
        return new zzhf(i, bt4Var, null).zza(zzhkVar, iw2Var);
    }
}
