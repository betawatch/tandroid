package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zzbo {
    public nu2 zza;
    private final mf6 zzb;
    private zzbp zzc;
    private final mf6 zzd;
    private long zze;
    private final ux7 zzf;
    private boolean zzg;

    public zzbo(long j) {
        int i = zzby.zza;
        this.zzb = ngf.b(zzbk.zza);
        this.zzc = zzbp.zza;
        this.zzd = ngf.b(zzbl.zza);
        this.zzf = new wx7();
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
    public final Object zzl(x13 x13Var) {
        zzbc zzbcVar;
        int i;
        if (x13Var instanceof zzbc) {
            zzbcVar = (zzbc) x13Var;
            int i2 = zzbcVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzbcVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzbcVar.zza;
                i = zzbcVar.zzc;
                if (i == 0) {
                    if (i == 1) {
                        jmf.b(obj);
                        return obj;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                gk3 zza = zzdf.zza(((StandardIntegrityManager) this.zzd.getValue()).prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zze).build()));
                zzbcVar.zzc = 1;
                Object await = zza.await(zzbcVar);
                t23 t23Var = t23.a;
                return await == t23Var ? t23Var : await;
            }
        }
        zzbcVar = new zzbc(this, x13Var);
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
    public final Object zzm(String str, x13 x13Var) {
        zzbg zzbgVar;
        int i;
        if (x13Var instanceof zzbg) {
            zzbgVar = (zzbg) x13Var;
            int i2 = zzbgVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzbgVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzbgVar.zza;
                i = zzbgVar.zzc;
                t23 t23Var = t23.a;
                if (i != 0) {
                    jmf.b(obj);
                    nu2 zzf = zzf();
                    zzbgVar.zzd = str;
                    zzbgVar.zzc = 1;
                    obj = ((ou2) zzf).h(zzbgVar);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            jmf.b(obj);
                            return ((StandardIntegrityManager.StandardIntegrityToken) obj).token();
                        }
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = zzbgVar.zzd;
                    jmf.b(obj);
                }
                gk3 zza = zzdf.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
                zzbgVar.zzd = null;
                zzbgVar.zzc = 2;
                obj = zza.await(zzbgVar);
            }
        }
        zzbgVar = new zzbg(this, x13Var);
        Object obj2 = zzbgVar.zza;
        i = zzbgVar.zzc;
        t23 t23Var2 = t23.a;
        if (i != 0) {
        }
        gk3 zza2 = zzdf.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj2).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
        zzbgVar.zzd = null;
        zzbgVar.zzc = 2;
        obj2 = zza2.await(zzbgVar);
    }

    public final Object zze(x13 x13Var) {
        return new zzhg(new zzbn(this, null));
    }

    public final nu2 zzf() {
        nu2 nu2Var = this.zza;
        if (nu2Var != null) {
            return nu2Var;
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
