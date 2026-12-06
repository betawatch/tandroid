package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, ov4 ov4Var, bz2 bz2Var) {
        return ov4Var.invoke(new zzhk(zzhhVar), bz2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, bz2 bz2Var) {
        zzhi zzhiVar;
        int i;
        if (bz2Var instanceof zzhi) {
            zzhiVar = (zzhi) bz2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                chc chcVar = chc.a;
                if (i != 0) {
                    i6f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = xz2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6f.b(obj);
                }
                return chcVar;
            }
        }
        zzhiVar = new zzhi(bz2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        chc chcVar2 = chc.a;
        if (i != 0) {
        }
        return chcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, bz2 bz2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), bz2Var);
        return zza == xz2.a ? zza : chc.a;
    }

    public static final Object zzd(int i, int i2, ov4 ov4Var, bz2 bz2Var) {
        return new zzhf(i, ov4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, ov4 ov4Var, bz2 bz2Var) {
        return new zzhf(i, ov4Var, null).zza(zzhkVar, bz2Var);
    }
}
