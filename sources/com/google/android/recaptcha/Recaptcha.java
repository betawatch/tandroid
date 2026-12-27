package com.google.android.recaptcha;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.zzdz;
import com.google.android.recaptcha.internal.zzeq;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class Recaptcha {
    public static final Recaptcha INSTANCE = new Recaptcha();

    private Recaptcha() {
    }

    public static final Task<RecaptchaTasksClient> fetchTaskClient(Application application, String str) {
        return zzdz.zze(application, str);
    }

    public static /* synthetic */ Object getClient-BWLJW6A$default(Recaptcha recaptcha, Application application, String str, long j, o13 o13Var, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 10000;
        }
        return recaptcha.getClient-BWLJW6A(application, str, j, o13Var);
    }

    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String str) {
        return zzdz.zzc(application, str, 10000L);
    }

    public final Object fetchClient(Application application, String str, o13 o13Var) {
        return zzdz.zzd(application, str, o13Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getClient-BWLJW6A(Application application, String str, long j, o13 o13Var) {
        Recaptcha$getClient$1 recaptcha$getClient$1;
        int i;
        try {
            if (o13Var instanceof Recaptcha$getClient$1) {
                recaptcha$getClient$1 = (Recaptcha$getClient$1) o13Var;
                int i2 = recaptcha$getClient$1.zzc;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    recaptcha$getClient$1.zzc = i2 - TLObject.FLAG_31;
                    Object obj = recaptcha$getClient$1.zza;
                    i = recaptcha$getClient$1.zzc;
                    if (i != 0) {
                        c4h.b(obj);
                        recaptcha$getClient$1.zzc = 1;
                        obj = zzdz.zzb(application, str, j, recaptcha$getClient$1);
                        k23 k23Var = k23.a;
                        if (obj == k23Var) {
                            return k23Var;
                        }
                    } else {
                        if (i != 1) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c4h.b(obj);
                    }
                    return (zzeq) obj;
                }
            }
            if (i != 0) {
            }
            return (zzeq) obj;
        } catch (Throwable th) {
            return new pu9(th);
        }
        recaptcha$getClient$1 = new Recaptcha$getClient$1(this, o13Var);
        Object obj2 = recaptcha$getClient$1.zza;
        i = recaptcha$getClient$1.zzc;
    }

    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String str, long j) {
        return zzdz.zzc(application, str, j);
    }
}
