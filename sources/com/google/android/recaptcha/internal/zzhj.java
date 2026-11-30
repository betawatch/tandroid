package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, kt4 kt4Var, kx2 kx2Var) {
        return kt4Var.invoke(new zzhk(zzhhVar), kx2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, kx2 kx2Var) {
        zzhi zzhiVar;
        int i;
        if (kx2Var instanceof zzhi) {
            zzhiVar = (zzhi) kx2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                edc edcVar = edc.a;
                if (i != 0) {
                    e2f.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = gy2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                return edcVar;
            }
        }
        zzhiVar = new zzhi(kx2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        edc edcVar2 = edc.a;
        if (i != 0) {
        }
        return edcVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, kx2 kx2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), kx2Var);
        return zza == gy2.a ? zza : edc.a;
    }

    public static final Object zzd(int i, int i2, kt4 kt4Var, kx2 kx2Var) {
        return new zzhf(i, kt4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, kt4 kt4Var, kx2 kx2Var) {
        return new zzhf(i, kt4Var, null).zza(zzhkVar, kx2Var);
    }
}
