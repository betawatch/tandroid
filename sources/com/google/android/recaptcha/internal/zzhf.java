package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zzhf {
    private final hu4 zza;
    private final Integer zzb;
    private final int zzc;

    public zzhf(int i, hu4 hu4Var, Integer num) {
        this.zzc = i;
        this.zza = hu4Var;
        this.zzb = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(zzhk zzhkVar, dy2 dy2Var) {
        zzhe zzheVar;
        int i;
        zzcg e;
        zzgr zzgrVar;
        if (dy2Var instanceof zzhe) {
            zzheVar = (zzhe) dy2Var;
            int i2 = zzheVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzheVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzheVar.zza;
                i = zzheVar.zzc;
                if (i != 0) {
                    l3f.b(obj);
                    zzgr zzgrVar2 = new zzgr(zzhkVar, this.zzc, this.zzb);
                    try {
                        hu4 hu4Var = this.zza;
                        zzheVar.zzd = zzgrVar2;
                        zzheVar.zzc = 1;
                        obj = hu4Var.invoke(zzgrVar2, zzheVar);
                        zy2 zy2Var = zy2.a;
                        if (obj == zy2Var) {
                            return zy2Var;
                        }
                        zzgrVar = zzgrVar2;
                    } catch (zzcg e2) {
                        e = e2;
                        zzgrVar = zzgrVar2;
                        zzgrVar.zzc(e);
                        throw e;
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zzgrVar = zzheVar.zzd;
                    try {
                        l3f.b(obj);
                    } catch (zzcg e3) {
                        e = e3;
                        zzgrVar.zzc(e);
                        throw e;
                    }
                }
                zzgrVar.zzb();
                return obj;
            }
        }
        zzheVar = new zzhe(this, dy2Var);
        Object obj2 = zzheVar.zza;
        i = zzheVar.zzc;
        if (i != 0) {
        }
        zzgrVar.zzb();
        return obj2;
    }
}
