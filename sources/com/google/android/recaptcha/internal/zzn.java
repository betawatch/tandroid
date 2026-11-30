package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzn extends oib implements ft4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, ix2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k0f.b(obj);
        if (i == 0) {
            dy2 dy2Var = (dy2) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(cxd.a(dy2Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            ae3[] ae3VarArr = (ae3[]) arrayList.toArray(new ae3[0]);
            ae3[] ae3VarArr2 = (ae3[]) Arrays.copyOf(ae3VarArr, ae3VarArr.length);
            this.zza = 1;
            obj = lud.a(ae3VarArr2, this);
            ey2 ey2Var = ey2.a;
            if (obj == ey2Var) {
                return ey2Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((rg9) it2.next()).a instanceof qg9)) {
                    return xbc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
