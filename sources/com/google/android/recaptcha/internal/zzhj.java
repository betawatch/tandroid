package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, jv4 jv4Var, wy2 wy2Var) {
        return jv4Var.invoke(new zzhk(zzhhVar), wy2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, wy2 wy2Var) {
        zzhi zzhiVar;
        int i;
        if (wy2Var instanceof zzhi) {
            zzhiVar = (zzhi) wy2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                vgc vgcVar = vgc.a;
                if (i != 0) {
                    e6f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = sz2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6f.b(obj);
                }
                return vgcVar;
            }
        }
        zzhiVar = new zzhi(wy2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        vgc vgcVar2 = vgc.a;
        if (i != 0) {
        }
        return vgcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, wy2 wy2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), wy2Var);
        return zza == sz2.a ? zza : vgc.a;
    }

    public static final Object zzd(int i, int i2, jv4 jv4Var, wy2 wy2Var) {
        return new zzhf(i, jv4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, jv4 jv4Var, wy2 wy2Var) {
        return new zzhf(i, jv4Var, null).zza(zzhkVar, wy2Var);
    }
}
