package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zzif {
    private final l96 zza;

    public zzif() {
        int i = zzby.zza;
        this.zza = r6f.b(zzie.zza);
    }

    public static final /* synthetic */ zzhm zza(zzif zzifVar) {
        return (zzhm) zzifVar.zza.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object zzc(zzif zzifVar, zzcy zzcyVar, zzye zzyeVar, nz2 nz2Var) {
        zzic zzicVar;
        int i;
        if (nz2Var instanceof zzic) {
            zzicVar = (zzic) nz2Var;
            int i2 = zzicVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzicVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzicVar.zza;
                i = zzicVar.zzc;
                if (i == 0) {
                    if (i == 1) {
                        jcf.b(obj);
                        return obj;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jcf.b(obj);
                zzid zzidVar = new zzid(zzifVar, zzcyVar, zzyeVar, null);
                zzicVar.zzc = 1;
                Object b = use.b(zzidVar, zzicVar);
                j03 j03Var = j03.a;
                return b == j03Var ? j03Var : b;
            }
        }
        zzicVar = new zzic(zzifVar, nz2Var);
        Object obj2 = zzicVar.zza;
        i = zzicVar.zzc;
        if (i == 0) {
        }
    }

    public final Object zzb(zzcy zzcyVar, zzye zzyeVar, nz2 nz2Var) {
        return zzc(this, zzcyVar, zzyeVar, nz2Var);
    }
}
