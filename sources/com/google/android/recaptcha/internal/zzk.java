package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class zzk extends dqb implements hw4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, qz2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // hw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((l03) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c9f.b(obj);
        if (i == 0) {
            l03 l03Var = (l03) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(u5e.a(l03Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            ng3[] ng3VarArr = (ng3[]) arrayList.toArray(new ng3[0]);
            ng3[] ng3VarArr2 = (ng3[]) Arrays.copyOf(ng3VarArr, ng3VarArr.length);
            this.zza = 1;
            obj = o3e.a(ng3VarArr2, this);
            m03 m03Var = m03.a;
            if (obj == m03Var) {
                return m03Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((dn9) it.next()).a;
            if (!(obj2 instanceof bn9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
