package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, tv4 tv4Var, gz2 gz2Var) {
        return tv4Var.invoke(new zzhk(zzhhVar), gz2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, gz2 gz2Var) {
        zzhi zzhiVar;
        int i;
        if (gz2Var instanceof zzhi) {
            zzhiVar = (zzhi) gz2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                whc whcVar = whc.a;
                if (i != 0) {
                    f7f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = c03.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f7f.b(obj);
                }
                return whcVar;
            }
        }
        zzhiVar = new zzhi(gz2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        whc whcVar2 = whc.a;
        if (i != 0) {
        }
        return whcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, gz2 gz2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), gz2Var);
        return zza == c03.a ? zza : whc.a;
    }

    public static final Object zzd(int i, int i2, tv4 tv4Var, gz2 gz2Var) {
        return new zzhf(i, tv4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, tv4 tv4Var, gz2 gz2Var) {
        return new zzhf(i, tv4Var, null).zza(zzhkVar, gz2Var);
    }
}
