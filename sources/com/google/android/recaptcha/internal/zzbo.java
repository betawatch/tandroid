package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zzbo {
    public kr2 zza;
    private final d66 zzb;
    private zzbp zzc;
    private final d66 zzd;
    private long zze;
    private final wn7 zzf;
    private boolean zzg;

    public zzbo(long j) {
        int i = zzby.zza;
        this.zzb = vye.b(zzbk.zza);
        this.zzc = zzbp.zza;
        this.zzd = vye.b(zzbl.zza);
        this.zzf = new yn7();
    }

    public static final /* synthetic */ zzcr zzb(zzbo zzboVar) {
        return (zzcr) zzboVar.zzb.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(wy2 wy2Var) {
        zzbc zzbcVar;
        int i;
        if (wy2Var instanceof zzbc) {
            zzbcVar = (zzbc) wy2Var;
            int i2 = zzbcVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzbcVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzbcVar.zza;
                i = zzbcVar.zzc;
                if (i == 0) {
                    if (i == 1) {
                        j4f.b(obj);
                        return obj;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                rf3 zza = zzdf.zza(((StandardIntegrityManager) this.zzd.getValue()).prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zze).build()));
                zzbcVar.zzc = 1;
                Object await = zza.await(zzbcVar);
                sz2 sz2Var = sz2.a;
                return await == sz2Var ? sz2Var : await;
            }
        }
        zzbcVar = new zzbc(this, wy2Var);
        Object obj2 = zzbcVar.zza;
        i = zzbcVar.zzc;
        if (i == 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r8 == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (r8 != r5) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(String str, wy2 wy2Var) {
        zzbg zzbgVar;
        int i;
        if (wy2Var instanceof zzbg) {
            zzbgVar = (zzbg) wy2Var;
            int i2 = zzbgVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzbgVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzbgVar.zza;
                i = zzbgVar.zzc;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    kr2 zzf = zzf();
                    zzbgVar.zzd = str;
                    zzbgVar.zzc = 1;
                    obj = ((lr2) zzf).h(zzbgVar);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            j4f.b(obj);
                            return ((StandardIntegrityManager.StandardIntegrityToken) obj).token();
                        }
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = zzbgVar.zzd;
                    j4f.b(obj);
                }
                rf3 zza = zzdf.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
                zzbgVar.zzd = null;
                zzbgVar.zzc = 2;
                obj = zza.await(zzbgVar);
            }
        }
        zzbgVar = new zzbg(this, wy2Var);
        Object obj2 = zzbgVar.zza;
        i = zzbgVar.zzc;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
        rf3 zza2 = zzdf.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj2).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
        zzbgVar.zzd = null;
        zzbgVar.zzc = 2;
        obj2 = zza2.await(zzbgVar);
    }

    public final Object zze(wy2 wy2Var) {
        return new zzhg(new zzbn(this, null));
    }

    public final kr2 zzf() {
        kr2 kr2Var = this.zza;
        if (kr2Var != null) {
            return kr2Var;
        }
        return null;
    }

    public final void zzj(long j) {
        this.zze = j;
    }

    public zzbo() {
        this(28800000L);
    }
}
