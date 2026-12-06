// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class epd implements rg9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ fsd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ vg9 d;

    public /* synthetic */ epd(fsd fsdVar, vg9 vg9Var, String str) {
        this.b = fsdVar;
        this.d = vg9Var;
        this.c = str;
    }

    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        vg9 vg9Var = this.d;
        String str = this.c;
        fsd fsdVar = this.b;
        ouf oufVar = (ouf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                r4f.j("Not active connection", fsdVar.G != 1);
                if (vg9Var != null) {
                    ckd ckdVar = (ckd) oufVar.k();
                    Parcel R = ckdVar.R();
                    R.writeString(str);
                    ckdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                r4f.j("Not active connection", fsdVar.G != 1);
                ckd ckdVar2 = (ckd) oufVar.k();
                Parcel R2 = ckdVar2.R();
                R2.writeString(str);
                ckdVar2.W(R2, 12);
                if (vg9Var != null) {
                    ckd ckdVar3 = (ckd) oufVar.k();
                    Parcel R3 = ckdVar3.R();
                    R3.writeString(str);
                    ckdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ epd(fsd fsdVar, String str, vg9 vg9Var) {
        this.b = fsdVar;
        this.c = str;
        this.d = vg9Var;
    }
}
