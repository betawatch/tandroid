package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, l05 l05Var, v03 v03Var) {
        return l05Var.invoke(new zzhk(zzhhVar), v03Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, v03 v03Var) {
        zzhi zzhiVar;
        int i;
        if (v03Var instanceof zzhi) {
            zzhiVar = (zzhi) v03Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                fsc fscVar = fsc.a;
                if (i != 0) {
                    wjf.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = r13.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wjf.b(obj);
                }
                return fscVar;
            }
        }
        zzhiVar = new zzhi(v03Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        fsc fscVar2 = fsc.a;
        if (i != 0) {
        }
        return fscVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, v03 v03Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), v03Var);
        return zza == r13.a ? zza : fsc.a;
    }

    public static final Object zzd(int i, int i2, l05 l05Var, v03 v03Var) {
        return new zzhf(i, l05Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, l05 l05Var, v03 v03Var) {
        return new zzhf(i, l05Var, null).zza(zzhkVar, v03Var);
    }
}
