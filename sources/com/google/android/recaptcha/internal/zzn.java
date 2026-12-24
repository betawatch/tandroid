package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzn extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, x13Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jmf.b(obj);
        if (i == 0) {
            s23 s23Var = (s23) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(bje.a(s23Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            gk3[] gk3VarArr = (gk3[]) arrayList.toArray(new gk3[0]);
            gk3[] gk3VarArr2 = (gk3[]) Arrays.copyOf(gk3VarArr, gk3VarArr.length);
            this.zza = 1;
            obj = wge.a(gk3VarArr2, this);
            t23 t23Var = t23.a;
            if (obj == t23Var) {
                return t23Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((uv9) it2.next()).a instanceof tv9)) {
                    return nuc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
