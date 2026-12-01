package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, gu4 gu4Var, dy2 dy2Var) {
        return gu4Var.invoke(new zzhk(zzhhVar), dy2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, dy2 dy2Var) {
        zzhi zzhiVar;
        int i;
        if (dy2Var instanceof zzhi) {
            zzhiVar = (zzhi) dy2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                lec lecVar = lec.a;
                if (i != 0) {
                    m3f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = zy2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    m3f.b(obj);
                }
                return lecVar;
            }
        }
        zzhiVar = new zzhi(dy2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        lec lecVar2 = lec.a;
        if (i != 0) {
        }
        return lecVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, dy2 dy2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), dy2Var);
        return zza == zy2.a ? zza : lec.a;
    }

    public static final Object zzd(int i, int i2, gu4 gu4Var, dy2 dy2Var) {
        return new zzhf(i, gu4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, gu4 gu4Var, dy2 dy2Var) {
        return new zzhf(i, gu4Var, null).zza(zzhkVar, dy2Var);
    }
}
