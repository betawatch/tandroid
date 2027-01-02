// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fi3 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ long b;
    public final /* synthetic */ fq7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ fi3(dk3 dk3Var, bf bfVar, w8d w8dVar, jlb jlbVar, long j, t7e t7eVar) {
        this.c = dk3Var;
        this.d = bfVar;
        this.e = w8dVar;
        this.f = jlbVar;
        this.b = j;
        this.g = t7eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        fq7 fq7Var = this.c;
        switch (b) {
            case 0:
                pm.h3(new sh3((dk3) fq7Var, (bf) obj2, tLObject, (w8d) obj3, (jlb) tLObject2, this.b, bvbVar, (t7e) obj));
                break;
            case 1:
                rd7 rd7Var = (rd7) fq7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                v8e v8eVar = (v8e) tLObject2;
                dd7 dd7Var = (dd7) obj;
                if (bvbVar != null) {
                    pm.h3(new v97(rd7Var, bvbVar, eVar, v8eVar, (byte) 3));
                    if (dd7Var != null) {
                        pm.h3(new tb7(dd7Var, bvbVar, (byte) 1));
                        break;
                    }
                } else {
                    pm.i3(new rb7(rd7Var, this.b, runnable, (byte) 1), 1000L);
                    break;
                }
                break;
            default:
                bta btaVar = (bta) fq7Var;
                btaVar.getClass();
                pm.h3(new sh3(btaVar, (o11) obj3, (bf) obj2, tLObject, (kxc) tLObject2, bvbVar, this.b, (CharSequence) obj));
                break;
        }
    }

    public /* synthetic */ fi3(rd7 rd7Var, long j, Runnable runnable, e eVar, v8e v8eVar, dd7 dd7Var) {
        this.c = rd7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = v8eVar;
        this.g = dd7Var;
    }

    public /* synthetic */ fi3(bta btaVar, o11 o11Var, bf bfVar, kxc kxcVar, long j, CharSequence charSequence) {
        this.c = btaVar;
        this.e = o11Var;
        this.d = bfVar;
        this.f = kxcVar;
        this.b = j;
        this.g = charSequence;
    }
}
