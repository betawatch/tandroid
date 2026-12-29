package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, lx4 lx4Var, wy2 wy2Var) {
        return lx4Var.invoke(new zzhk(zzhhVar), wy2Var);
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
                a8f a8fVar = a8f.a;
                if (i != 0) {
                    wzh.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = sz2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wzh.b(obj);
                }
                return a8fVar;
            }
        }
        zzhiVar = new zzhi(wy2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        a8f a8fVar2 = a8f.a;
        if (i != 0) {
        }
        return a8fVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, wy2 wy2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), wy2Var);
        return zza == sz2.a ? zza : a8f.a;
    }

    public static final Object zzd(int i, int i2, lx4 lx4Var, wy2 wy2Var) {
        return new zzhf(i, lx4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, lx4 lx4Var, wy2 wy2Var) {
        return new zzhf(i, lx4Var, null).zza(zzhkVar, wy2Var);
    }
}
