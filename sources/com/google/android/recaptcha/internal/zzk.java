package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzk extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, xy2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i == 0) {
            sz2 sz2Var = (sz2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(j1e.a(sz2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            sf3[] sf3VarArr = (sf3[]) arrayList.toArray(new sf3[0]);
            sf3[] sf3VarArr2 = (sf3[]) Arrays.copyOf(sf3VarArr, sf3VarArr.length);
            this.zza = 1;
            obj = ezd.a(sf3VarArr2, this);
            tz2 tz2Var = tz2.a;
            if (obj == tz2Var) {
                return tz2Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((sj9) it.next()).a;
            if (!(obj2 instanceof rj9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
