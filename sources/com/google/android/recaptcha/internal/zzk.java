package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzk extends pnb implements ov4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, bz2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        i6f.b(obj);
        if (i == 0) {
            wz2 wz2Var = (wz2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(e3e.a(wz2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            xf3[] xf3VarArr = (xf3[]) arrayList.toArray(new xf3[0]);
            xf3[] xf3VarArr2 = (xf3[]) Arrays.copyOf(xf3VarArr, xf3VarArr.length);
            this.zza = 1;
            obj = y0e.a(xf3VarArr2, this);
            xz2 xz2Var = xz2.a;
            if (obj == xz2Var) {
                return xz2Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((jl9) it.next()).a;
            if (!(obj2 instanceof il9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
