package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzn extends pnb implements ov4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, bz2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        i6f.b(obj);
        if (i == 0) {
            wz2 wz2Var = (wz2) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(e3e.a(wz2Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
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
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((jl9) it2.next()).a instanceof il9)) {
                    return chc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
