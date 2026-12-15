package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzn extends fqb implements jw4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, qz2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((l03) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e9f.b(obj);
        if (i == 0) {
            l03 l03Var = (l03) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(w5e.a(l03Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            ng3[] ng3VarArr = (ng3[]) arrayList.toArray(new ng3[0]);
            ng3[] ng3VarArr2 = (ng3[]) Arrays.copyOf(ng3VarArr, ng3VarArr.length);
            this.zza = 1;
            obj = q3e.a(ng3VarArr2, this);
            m03 m03Var = m03.a;
            if (obj == m03Var) {
                return m03Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((fn9) it2.next()).a instanceof dn9)) {
                    return qjc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
