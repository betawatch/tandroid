package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzn extends alb implements hu4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, dy2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((yy2) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        l3f.b(obj);
        if (i == 0) {
            yy2 yy2Var = (yy2) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(j0e.a(yy2Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            ye3[] ye3VarArr = (ye3[]) arrayList.toArray(new ye3[0]);
            ye3[] ye3VarArr2 = (ye3[]) Arrays.copyOf(ye3VarArr, ye3VarArr.length);
            this.zza = 1;
            obj = eyd.a(ye3VarArr2, this);
            zy2 zy2Var = zy2.a;
            if (obj == zy2Var) {
                return zy2Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((cj9) it2.next()).a instanceof bj9)) {
                    return jec.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
