package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, kx4 kx4Var, uy2 uy2Var) {
        return kx4Var.invoke(new zzhk(zzhhVar), uy2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, uy2 uy2Var) {
        zzhi zzhiVar;
        int i;
        if (uy2Var instanceof zzhi) {
            zzhiVar = (zzhi) uy2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                j4f j4fVar = j4f.a;
                if (i != 0) {
                    gwh.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = qz2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                return j4fVar;
            }
        }
        zzhiVar = new zzhi(uy2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        j4f j4fVar2 = j4f.a;
        if (i != 0) {
        }
        return j4fVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, uy2 uy2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), uy2Var);
        return zza == qz2.a ? zza : j4f.a;
    }

    public static final Object zzd(int i, int i2, kx4 kx4Var, uy2 uy2Var) {
        return new zzhf(i, kx4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, kx4 kx4Var, uy2 uy2Var) {
        return new zzhf(i, kx4Var, null).zza(zzhkVar, uy2Var);
    }
}
