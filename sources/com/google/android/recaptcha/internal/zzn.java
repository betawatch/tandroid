package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzn extends lsb implements ow4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, nz2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        icf.b(obj);
        if (i == 0) {
            i03 i03Var = (i03) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(y8e.a(i03Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            kg3[] kg3VarArr = (kg3[]) arrayList.toArray(new kg3[0]);
            kg3[] kg3VarArr2 = (kg3[]) Arrays.copyOf(kg3VarArr, kg3VarArr.length);
            this.zza = 1;
            obj = y6e.a(kg3VarArr2, this);
            j03 j03Var = j03.a;
            if (obj == j03Var) {
                return j03Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((bp9) it2.next()).a instanceof ap9)) {
                    return emc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
