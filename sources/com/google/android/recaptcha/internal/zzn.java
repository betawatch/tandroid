package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzn extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, o13Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i == 0) {
            j23 j23Var = (j23) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(z0g.a(j23Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            wj3[] wj3VarArr = (wj3[]) arrayList.toArray(new wj3[0]);
            wj3[] wj3VarArr2 = (wj3[]) Arrays.copyOf(wj3VarArr, wj3VarArr.length);
            this.zza = 1;
            obj = vyf.a(wj3VarArr2, this);
            k23 k23Var = k23.a;
            if (obj == k23Var) {
                return k23Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((qu9) it2.next()).a instanceof pu9)) {
                    return fce.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
