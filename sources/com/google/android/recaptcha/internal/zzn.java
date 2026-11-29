package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzn extends yib implements kt4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, fy2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w0f.b(obj);
        if (i == 0) {
            az2 az2Var = (az2) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(vxd.a(az2Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            bf3[] bf3VarArr = (bf3[]) arrayList.toArray(new bf3[0]);
            bf3[] bf3VarArr2 = (bf3[]) Arrays.copyOf(bf3VarArr, bf3VarArr.length);
            this.zza = 1;
            obj = uvd.a(bf3VarArr2, this);
            bz2 bz2Var = bz2.a;
            if (obj == bz2Var) {
                return bz2Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((bh9) it2.next()).a instanceof ah9)) {
                    return icc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
