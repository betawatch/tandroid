package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzk extends sdb implements bt4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, iw2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        d8i.b(obj);
        if (i == 0) {
            cx2 cx2Var = (cx2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(v4h.a(cx2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            ie3[] ie3VarArr = (ie3[]) arrayList.toArray(new ie3[0]);
            ie3[] ie3VarArr2 = (ie3[]) Arrays.copyOf(ie3VarArr, ie3VarArr.length);
            this.zza = 1;
            obj = b2h.a(ie3VarArr2, this);
            dx2 dx2Var = dx2.a;
            if (obj == dx2Var) {
                return dx2Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((ue9) it.next()).a;
            if (!(obj2 instanceof te9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
