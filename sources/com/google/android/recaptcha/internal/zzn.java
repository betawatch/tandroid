package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzn extends hob implements rv4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, dz2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w6f.b(obj);
        if (i == 0) {
            yz2 yz2Var = (yz2) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(q3e.a(yz2Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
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
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((vl9) it2.next()).a instanceof ul9)) {
                    return mhc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
