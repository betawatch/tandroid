package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzn extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, xy2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i == 0) {
            sz2 sz2Var = (sz2) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(j1e.a(sz2Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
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
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((sj9) it2.next()).a instanceof rj9)) {
                    return gfc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
