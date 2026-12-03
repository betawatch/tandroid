package com.google.android.recaptcha.internal;

import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzlk extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzly zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlk(zzly zzlyVar, String str, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzlyVar;
        this.zzc = str;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzlk zzlkVar = new zzlk(this.zzb, this.zzc, xy2Var);
        zzlkVar.zzd = obj;
        return zzlkVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlk) create((zzhk) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0107, code lost:
    
        if (r0 != r8) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0171, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c4, code lost:
    
        if (((mr2) r0).h(r16) == r8) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r4).zza(r0, r16) != r8) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
    
        if (r4 != r8) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        if (r5 != r8) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005f, code lost:
    
        if (r6 != r8) goto L18;
     */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map map;
        Object a;
        zzhk zzhkVar;
        Object zza;
        Object zza2;
        Object zzu;
        Map map2;
        zzcr zzD;
        Object h;
        int i = this.zza;
        tz2 tz2Var = tz2.a;
        try {
        } catch (Exception e) {
            zzcg zza3 = zzh.zza(e, new zzcg(zzce.zzb, zzcd.zzW, e.getMessage(), null, 8, null));
            zzly zzlyVar = this.zzb;
            String str = this.zzc;
            map = zzlyVar.zzd;
            lr2 lr2Var = (lr2) map.remove(str);
            if (lr2Var != null) {
                ((mr2) lr2Var).P(zza3);
            }
            a = j4f.a(zza3);
        }
        if (i == 0) {
            j4f.b(obj);
            zzhkVar = (zzhk) this.zzd;
            zzdj zzn = this.zzb.zzn();
            zzmc zzmcVar = zzmc.zzd;
            this.zzd = zzhkVar;
            this.zza = 1;
            zza = zzn.zza(zzmcVar, this);
        } else if (i == 1) {
            zzhkVar = (zzhk) this.zzd;
            j4f.b(obj);
            zza = obj;
        } else if (i == 2) {
            zzhkVar = (zzhk) this.zzd;
            j4f.b(obj);
            zza2 = obj;
            if (!((Boolean) zza2).booleanValue()) {
                zzly zzlyVar2 = this.zzb;
                this.zzd = zzhkVar;
                this.zza = 3;
                zzu = zzly.zzu(zzlyVar2, this);
            }
            lr2 zzz = this.zzb.zzz();
            this.zzd = null;
            this.zza = 5;
        } else if (i == 3) {
            zzhkVar = (zzhk) this.zzd;
            j4f.b(obj);
            zzu = obj;
            this.zzd = null;
            this.zza = 4;
        } else if (i == 4) {
            j4f.b(obj);
            lr2 zzz2 = this.zzb.zzz();
            this.zzd = null;
            this.zza = 5;
        } else {
            if (i != 5) {
                j4f.b(obj);
                h = obj;
                zzxx zzxxVar = (zzxx) h;
                zzxw zzf = zzxx.zzf();
                zzf.zze(this.zzc);
                zzya zzf2 = zzyb.zzf();
                zzf2.zze(zzxxVar.zzl());
                zzf.zzr(zzf2);
                zzxy zzf3 = zzxz.zzf();
                zzf3.zze(zzxxVar.zzj());
                zzf3.zzf(zzxxVar.zzM());
                zzf.zzs(zzf3);
                a = zzf.zzk();
                return new sj9(a);
            }
            j4f.b(obj);
            mr2 a2 = f5e.a();
            zzly zzlyVar3 = this.zzb;
            map2 = zzlyVar3.zzd;
            String str2 = this.zzc;
            map2.put(str2, a2);
            zzze zzf4 = zzzf.zzf();
            zzf4.zze(str2);
            byte[] zzd = ((zzzf) zzf4.zzk()).zzd();
            String zzi = zzpp.zzh().zzi(zzd, 0, zzd.length);
            zzD = zzlyVar3.zzD();
            j1e.b(zzD.zzb(), new zzlj(zzlyVar3, zzi, null));
            this.zza = 6;
            h = a2.h(this);
        }
        if (((Boolean) zza).booleanValue()) {
            return new sj9(new rj9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null)));
        }
        zzdj zzn2 = this.zzb.zzn();
        zzmc zzmcVar2 = zzmc.zzc;
        this.zzd = zzhkVar;
        this.zza = 2;
        zza2 = zzn2.zza(zzmcVar2, this);
    }
}
