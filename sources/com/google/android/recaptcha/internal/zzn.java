package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzn extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, v13Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i == 0) {
            q23 q23Var = (q23) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(the.a(q23Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            ek3[] ek3VarArr = (ek3[]) arrayList.toArray(new ek3[0]);
            ek3[] ek3VarArr2 = (ek3[]) Arrays.copyOf(ek3VarArr, ek3VarArr.length);
            this.zza = 1;
            obj = ufe.a(ek3VarArr2, this);
            r23 r23Var = r23.a;
            if (obj == r23Var) {
                return r23Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((uu9) it2.next()).a instanceof tu9)) {
                    return etc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
