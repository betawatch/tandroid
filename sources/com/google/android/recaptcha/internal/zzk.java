package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzk extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, o13Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i == 0) {
            j23 j23Var = (j23) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(z0g.a(j23Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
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
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((qu9) it.next()).a;
            if (!(obj2 instanceof pu9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
