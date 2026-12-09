package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzaf extends lob implements tv4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, gz2Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((b03) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        f7f.b(obj);
        if (i == 0) {
            b03 b03Var = (b03) this.zze;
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
                arrayList2.add(x3e.b(b03Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            v06[] v06VarArr = (v06[]) arrayList2.toArray(new v06[0]);
            v06[] v06VarArr2 = (v06[]) Arrays.copyOf(v06VarArr, v06VarArr.length);
            this.zza = 1;
            Object c = r1e.c(v06VarArr2, this);
            c03 c03Var = c03.a;
            if (c == c03Var) {
                return c03Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new dm9(zzp);
    }
}
