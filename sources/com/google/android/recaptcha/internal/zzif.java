package com.google.android.recaptcha.internal;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zzif {
    private final w86 zza;

    public zzif() {
        int i = zzby.zza;
        this.zza = i3f.b(zzie.zza);
    }

    public static final /* synthetic */ zzhm zza(zzif zzifVar) {
        return (zzhm) zzifVar.zza.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object zzc(zzif zzifVar, zzcy zzcyVar, zzye zzyeVar, qz2 qz2Var) {
        zzic zzicVar;
        int i;
        if (qz2Var instanceof zzic) {
            zzicVar = (zzic) qz2Var;
            int i2 = zzicVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzicVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzicVar.zza;
                i = zzicVar.zzc;
                if (i == 0) {
                    if (i == 1) {
                        a9f.b(obj);
                        return obj;
                    }
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a9f.b(obj);
                zzid zzidVar = new zzid(zzifVar, zzcyVar, zzyeVar, null);
                zzicVar.zzc = 1;
                Object b = vpe.b(zzidVar, zzicVar);
                m03 m03Var = m03.a;
                return b == m03Var ? m03Var : b;
            }
        }
        zzicVar = new zzic(zzifVar, qz2Var);
        Object obj2 = zzicVar.zza;
        i = zzicVar.zzc;
        if (i == 0) {
        }
    }

    public final Object zzb(zzcy zzcyVar, zzye zzyeVar, qz2 qz2Var) {
        return zzc(this, zzcyVar, zzyeVar, qz2Var);
    }
}
