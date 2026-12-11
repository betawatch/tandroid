package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzk extends hob implements rv4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, dz2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w6f.b(obj);
        if (i == 0) {
            yz2 yz2Var = (yz2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(q3e.a(yz2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            ag3[] ag3VarArr = (ag3[]) arrayList.toArray(new ag3[0]);
            ag3[] ag3VarArr2 = (ag3[]) Arrays.copyOf(ag3VarArr, ag3VarArr.length);
            this.zza = 1;
            obj = k1e.a(ag3VarArr2, this);
            zz2 zz2Var = zz2.a;
            if (obj == zz2Var) {
                return zz2Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((vl9) it.next()).a;
            if (!(obj2 instanceof ul9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
