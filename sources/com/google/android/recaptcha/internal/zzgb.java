package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzgb implements zzdw {
    private final zzfp zza;
    private fu2 zzb = blg.a();
    private final ef6 zzc;
    private zzcg zzd;
    private zzxn zze;
    private zzdv zzf;

    public zzgb(zzfp zzfpVar, zzct zzctVar) {
        zzdu zzduVar;
        this.zza = zzfpVar;
        int i = zzby.zza;
        this.zzc = wzg.b(zzfv.zza);
        zzduVar = zzdv.zza;
        this.zzf = zzduVar;
    }

    public static final /* synthetic */ zzcr zzd(zzgb zzgbVar) {
        return (zzcr) zzgbVar.zzc.getValue();
    }

    public static final /* synthetic */ boolean zzo(zzgb zzgbVar, Exception exc) {
        if (!(exc instanceof zzcg)) {
            return true;
        }
        zzcg zzcgVar = (zzcg) exc;
        return (i46.a(zzcgVar.zzb(), zzce.zzd) || i46.a(zzcgVar.zzb(), zzce.zze) || i46.a(zzcgVar.zzb(), zzce.zzf)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzp(w05 w05Var, p13 p13Var) {
        zzfr zzfrVar;
        int i;
        zzcs zzcsVar;
        if (p13Var instanceof zzfr) {
            zzfrVar = (zzfr) p13Var;
            int i2 = zzfrVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzfrVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzfrVar.zza;
                i = zzfrVar.zzc;
                if (i != 0) {
                    q5h.b(obj);
                    zzcs zzcsVar2 = new zzcs();
                    zzfrVar.zzd = zzcsVar2;
                    zzfrVar.zzc = 1;
                    Object invoke = w05Var.invoke(zzfrVar);
                    Object obj2 = l23.a;
                    if (invoke == obj2) {
                        return obj2;
                    }
                    zzcsVar = zzcsVar2;
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zzcsVar = zzfrVar.zzd;
                    q5h.b(obj);
                }
                zzcsVar.zzc();
                return new Long(zzcsVar.zza(TimeUnit.MILLISECONDS));
            }
        }
        zzfrVar = new zzfr(this, p13Var);
        Object obj3 = zzfrVar.zza;
        i = zzfrVar.zzc;
        if (i != 0) {
        }
        zzcsVar.zzc();
        return new Long(zzcsVar.zza(TimeUnit.MILLISECONDS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzq(long j, p13 p13Var) {
        return new zzhg(new zzga(this, j, null));
    }

    @Override // com.google.android.recaptcha.internal.zzdw
    public final Object zza(String str, RecaptchaAction recaptchaAction, long j, p13 p13Var) {
        return new zzhg(new zzfq(this, j, str, recaptchaAction, null));
    }

    @Override // com.google.android.recaptcha.internal.zzdw
    public final Object zzb(long j, p13 p13Var) {
        return zzq(j, p13Var);
    }

    public final zzdv zze() {
        return this.zzf;
    }
}
