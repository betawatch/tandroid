package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzn extends sdb implements bt4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, iw2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        d8i.b(obj);
        if (i == 0) {
            cx2 cx2Var = (cx2) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(v4h.a(cx2Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            ie3[] ie3VarArr = (ie3[]) arrayList.toArray(new ie3[0]);
            ie3[] ie3VarArr2 = (ie3[]) Arrays.copyOf(ie3VarArr, ie3VarArr.length);
            this.zza = 1;
            obj = b2h.a(ie3VarArr2, this);
            dx2 dx2Var = dx2.a;
            if (obj == dx2Var) {
                return dx2Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((ue9) it2.next()).a instanceof te9)) {
                    return egf.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
