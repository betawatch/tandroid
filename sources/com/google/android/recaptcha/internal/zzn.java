package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzn extends ajb implements vu4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, hx2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        x7i.b(obj);
        if (i == 0) {
            cy2 cy2Var = (cy2) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(w4h.a(cy2Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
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
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((pi9) it2.next()).a instanceof oi9)) {
                    return fgf.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
