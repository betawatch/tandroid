package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaTasksClient;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zzeq implements RecaptchaClient, RecaptchaTasksClient {
    private static final ro9 zza = new ro9("^[a-zA-Z0-9/_]{1,100}$");
    private final zzdw zzb;
    private final String zzc;
    private final zzhh zzd;
    private final de6 zze;

    public zzeq(zzdw zzdwVar, String str, zzhh zzhhVar) {
        this.zzb = zzdwVar;
        this.zzc = str;
        this.zzd = zzhhVar;
        int i = zzby.zza;
        this.zze = aef.b(zzep.zza);
    }

    public static final void zzd(zzeq zzeqVar, long j, RecaptchaAction recaptchaAction) {
        ro9 ro9Var = zza;
        String action = recaptchaAction.getAction();
        ro9Var.getClass();
        action.getClass();
        zzcg zzcgVar = !ro9Var.a.matcher(action).matches() ? new zzcg(zzce.zzg, zzcd.zzh, null, null, 12, null) : null;
        if (j < 5000) {
            zzcgVar = new zzcg(zzce.zzb, zzcd.zzI, null, null, 12, null);
        }
        if (zzcgVar != null) {
            throw zzcgVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(RecaptchaAction recaptchaAction, long j, v03 v03Var) {
        zzek zzekVar;
        int i;
        if (v03Var instanceof zzek) {
            zzekVar = (zzek) v03Var;
            int i2 = zzekVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzekVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzekVar.zza;
                i = zzekVar.zzc;
                if (i != 0) {
                    wjf.b(obj);
                    zzhh zzhhVar = this.zzd;
                    zzem zzemVar = new zzem(this, j, recaptchaAction, null);
                    zzekVar.zzc = 1;
                    obj = zzemVar.invoke(zzhhVar, zzekVar);
                    r13 r13Var = r13.a;
                    if (obj == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wjf.b(obj);
                }
                return ((du9) obj).a;
            }
        }
        zzekVar = new zzek(this, v03Var);
        Object obj2 = zzekVar.zza;
        i = zzekVar.zzc;
        if (i != 0) {
        }
        return ((du9) obj2).a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object execute-0E7RQCE(RecaptchaAction recaptchaAction, long j, v03 v03Var) {
        zzei zzeiVar;
        int i;
        if (v03Var instanceof zzei) {
            zzeiVar = (zzei) v03Var;
            int i2 = zzeiVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzeiVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzeiVar.zza;
                i = zzeiVar.zzc;
                if (i == 0) {
                    if (i == 1) {
                        wjf.b(obj);
                        return ((du9) obj).a;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                zzeiVar.zzc = 1;
                Object zze = zze(recaptchaAction, j, zzeiVar);
                Object obj2 = r13.a;
                return zze == obj2 ? obj2 : zze;
            }
        }
        zzeiVar = new zzei(this, v03Var);
        Object obj3 = zzeiVar.zza;
        i = zzeiVar.zzc;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object execute-gIAlu-s(RecaptchaAction recaptchaAction, v03 v03Var) {
        zzej zzejVar;
        int i;
        if (v03Var instanceof zzej) {
            zzejVar = (zzej) v03Var;
            int i2 = zzejVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzejVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzejVar.zza;
                i = zzejVar.zzc;
                if (i == 0) {
                    if (i == 1) {
                        wjf.b(obj);
                        return ((du9) obj).a;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                zzejVar.zzc = 1;
                Object obj2 = execute-0E7RQCE(recaptchaAction, 10000L, zzejVar);
                Object obj3 = r13.a;
                return obj2 == obj3 ? obj3 : obj2;
            }
        }
        zzejVar = new zzej(this, v03Var);
        Object obj4 = zzejVar.zza;
        i = zzejVar.zzc;
        if (i == 0) {
        }
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction) {
        return zzbv.zza(lge.a(((zzcr) this.zze.getValue()).zzb(), new zzen(this, recaptchaAction, 10000L, null)));
    }

    public final String zzc() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction, long j) {
        return zzbv.zza(lge.a(((zzcr) this.zze.getValue()).zzb(), new zzen(this, recaptchaAction, j, null)));
    }
}
