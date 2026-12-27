package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, k15 k15Var, p13 p13Var) {
        return k15Var.invoke(new zzhk(zzhhVar), p13Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, p13 p13Var) {
        zzhi zzhiVar;
        int i;
        if (p13Var instanceof zzhi) {
            zzhiVar = (zzhi) p13Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                rde rdeVar = rde.a;
                if (i != 0) {
                    q5h.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = l23.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q5h.b(obj);
                }
                return rdeVar;
            }
        }
        zzhiVar = new zzhi(p13Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        rde rdeVar2 = rde.a;
        if (i != 0) {
        }
        return rdeVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, p13 p13Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), p13Var);
        return zza == l23.a ? zza : rde.a;
    }

    public static final Object zzd(int i, int i2, k15 k15Var, p13 p13Var) {
        return new zzhf(i, k15Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, k15 k15Var, p13 p13Var) {
        return new zzhf(i, k15Var, null).zza(zzhkVar, p13Var);
    }
}
