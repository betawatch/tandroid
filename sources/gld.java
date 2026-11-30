// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gld implements hd9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ god b;
    public final /* synthetic */ String c;
    public final /* synthetic */ kd9 d;

    public /* synthetic */ gld(god godVar, kd9 kd9Var, String str) {
        this.b = godVar;
        this.d = kd9Var;
        this.c = str;
    }

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        kd9 kd9Var = this.d;
        String str = this.c;
        god godVar = this.b;
        qqf qqfVar = (qqf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                r0f.j("Not active connection", godVar.G != 1);
                if (kd9Var != null) {
                    fgd fgdVar = (fgd) qqfVar.k();
                    Parcel R = fgdVar.R();
                    R.writeString(str);
                    fgdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                r0f.j("Not active connection", godVar.G != 1);
                fgd fgdVar2 = (fgd) qqfVar.k();
                Parcel R2 = fgdVar2.R();
                R2.writeString(str);
                fgdVar2.W(R2, 12);
                if (kd9Var != null) {
                    fgd fgdVar3 = (fgd) qqfVar.k();
                    Parcel R3 = fgdVar3.R();
                    R3.writeString(str);
                    fgdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ gld(god godVar, String str, kd9 kd9Var) {
        this.b = godVar;
        this.c = str;
        this.d = kd9Var;
    }
}
