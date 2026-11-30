package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzk extends vjb implements kt4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, kx2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((fy2) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e2f.b(obj);
        if (i == 0) {
            fy2 fy2Var = (fy2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(czd.a(fy2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            de3[] de3VarArr = (de3[]) arrayList.toArray(new de3[0]);
            de3[] de3VarArr2 = (de3[]) Arrays.copyOf(de3VarArr, de3VarArr.length);
            this.zza = 1;
            obj = bxd.a(de3VarArr2, this);
            gy2 gy2Var = gy2.a;
            if (obj == gy2Var) {
                return gy2Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((yh9) it.next()).a;
            if (!(obj2 instanceof xh9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
