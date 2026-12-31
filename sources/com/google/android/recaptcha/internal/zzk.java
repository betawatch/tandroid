package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzk extends ajb implements vu4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, hx2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        x7i.b(obj);
        if (i == 0) {
            cy2 cy2Var = (cy2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(w4h.a(cy2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            mf3[] mf3VarArr = (mf3[]) arrayList.toArray(new mf3[0]);
            mf3[] mf3VarArr2 = (mf3[]) Arrays.copyOf(mf3VarArr, mf3VarArr.length);
            this.zza = 1;
            obj = i2h.a(mf3VarArr2, this);
            dy2 dy2Var = dy2.a;
            if (obj == dy2Var) {
                return dy2Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((pi9) it.next()).a;
            if (!(obj2 instanceof oi9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
