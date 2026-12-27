package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzn extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, p13Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i == 0) {
            k23 k23Var = (k23) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(i2g.a(k23Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            xj3[] xj3VarArr = (xj3[]) arrayList.toArray(new xj3[0]);
            xj3[] xj3VarArr2 = (xj3[]) Arrays.copyOf(xj3VarArr, xj3VarArr.length);
            this.zza = 1;
            obj = j0g.a(xj3VarArr2, this);
            l23 l23Var = l23.a;
            if (obj == l23Var) {
                return l23Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((pv9) it2.next()).a instanceof ov9)) {
                    return rde.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
