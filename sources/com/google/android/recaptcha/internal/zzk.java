package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzk extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, v13Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i == 0) {
            q23 q23Var = (q23) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(the.a(q23Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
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
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((uu9) it.next()).a;
            if (!(obj2 instanceof tu9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
