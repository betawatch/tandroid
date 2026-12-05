package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzaf extends hnb implements jv4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, wy2Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        e6f.b(obj);
        if (i == 0) {
            rz2 rz2Var = (rz2) this.zze;
            ArrayList arrayList = new ArrayList();
            zzaj zzajVar = this.zzb;
            String str = this.zzc;
            zzajVar.zzn().put(str, arrayList);
            ArrayList arrayList2 = new ArrayList();
            list = zzajVar.zza;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzar) obj2).zzi()) {
                    arrayList3.add(obj2);
                }
            }
            int size = arrayList3.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList2.add(z2e.b(rz2Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            mz5[] mz5VarArr = (mz5[]) arrayList2.toArray(new mz5[0]);
            mz5[] mz5VarArr2 = (mz5[]) Arrays.copyOf(mz5VarArr, mz5VarArr.length);
            this.zza = 1;
            Object c = u0e.c(mz5VarArr2, this);
            sz2 sz2Var = sz2.a;
            if (c == sz2Var) {
                return sz2Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new yk9(zzp);
    }
}
