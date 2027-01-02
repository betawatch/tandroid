package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zzbo {
    public fp2 zza;
    private final q36 zzb;
    private zzbp zzc;
    private final q36 zzd;
    private long zze;
    private final xk7 zzf;
    private boolean zzg;

    public zzbo(long j) {
        int i = zzby.zza;
        this.zzb = g2i.b(zzbk.zza);
        this.zzc = zzbp.zza;
        this.zzd = g2i.b(zzbl.zza);
        this.zzf = new zk7();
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
    public final Object zzl(iw2 iw2Var) {
        zzbc zzbcVar;
        int i;
        if (iw2Var instanceof zzbc) {
            zzbcVar = (zzbc) iw2Var;
            int i2 = zzbcVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzbcVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzbcVar.zza;
                i = zzbcVar.zzc;
                if (i == 0) {
                    if (i == 1) {
                        d8i.b(obj);
                        return obj;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                ie3 zza = zzdf.zza(((StandardIntegrityManager) this.zzd.getValue()).prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zze).build()));
                zzbcVar.zzc = 1;
                Object await = zza.await(zzbcVar);
                dx2 dx2Var = dx2.a;
                return await == dx2Var ? dx2Var : await;
            }
        }
        zzbcVar = new zzbc(this, iw2Var);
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
    public final Object zzm(String str, iw2 iw2Var) {
        zzbg zzbgVar;
        int i;
        if (iw2Var instanceof zzbg) {
            zzbgVar = (zzbg) iw2Var;
            int i2 = zzbgVar.zzc;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zzbgVar.zzc = i2 - TLObject.FLAG_31;
                Object obj = zzbgVar.zza;
                i = zzbgVar.zzc;
                dx2 dx2Var = dx2.a;
                if (i != 0) {
                    d8i.b(obj);
                    fp2 zzf = zzf();
                    zzbgVar.zzd = str;
                    zzbgVar.zzc = 1;
                    obj = ((gp2) zzf).h(zzbgVar);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            d8i.b(obj);
                            return ((StandardIntegrityManager.StandardIntegrityToken) obj).token();
                        }
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = zzbgVar.zzd;
                    d8i.b(obj);
                }
                ie3 zza = zzdf.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
                zzbgVar.zzd = null;
                zzbgVar.zzc = 2;
                obj = zza.await(zzbgVar);
            }
        }
        zzbgVar = new zzbg(this, iw2Var);
        Object obj2 = zzbgVar.zza;
        i = zzbgVar.zzc;
        dx2 dx2Var2 = dx2.a;
        if (i != 0) {
        }
        ie3 zza2 = zzdf.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) obj2).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
        zzbgVar.zzd = null;
        zzbgVar.zzc = 2;
        obj2 = zza2.await(zzbgVar);
    }

    public final Object zze(iw2 iw2Var) {
        return new zzhg(new zzbn(this, null));
    }

    public final fp2 zzf() {
        fp2 fp2Var = this.zza;
        if (fp2Var != null) {
            return fp2Var;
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
