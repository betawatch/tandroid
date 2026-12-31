package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, vu4 vu4Var, hx2 hx2Var) {
        return vu4Var.invoke(new zzhk(zzhhVar), hx2Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(4:17|18|19|(1:21))|11|12))|23|6|7|(0)(0)|11|12) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, hx2 hx2Var) {
        zzhi zzhiVar;
        int i;
        if (hx2Var instanceof zzhi) {
            zzhiVar = (zzhi) hx2Var;
            int i2 = zzhiVar.zzb;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzhiVar.zzb = i2 - TLObject.FLAG_31;
                Object obj = zzhiVar.zza;
                i = zzhiVar.zzb;
                fgf fgfVar = fgf.a;
                if (i != 0) {
                    x7i.b(obj);
                    zzhiVar.zzb = 1;
                    Object zza = zzhfVar.zza(zzhkVar, zzhiVar);
                    Object obj2 = dy2.a;
                    if (zza == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                return fgfVar;
            }
        }
        zzhiVar = new zzhi(hx2Var);
        Object obj3 = zzhiVar.zza;
        i = zzhiVar.zzb;
        fgf fgfVar2 = fgf.a;
        if (i != 0) {
        }
        return fgfVar2;
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, hx2 hx2Var) {
        Object zza = zzhgVar.zza(zzgrVar.zza(), hx2Var);
        return zza == dy2.a ? zza : fgf.a;
    }

    public static final Object zzd(int i, int i2, vu4 vu4Var, hx2 hx2Var) {
        return new zzhf(i, vu4Var, new Integer(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, vu4 vu4Var, hx2 hx2Var) {
        return new zzhf(i, vu4Var, null).zza(zzhkVar, hx2Var);
    }
}
