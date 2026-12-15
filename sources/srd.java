// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class srd implements ri9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sud b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ui9 d;

    public /* synthetic */ srd(sud sudVar, ui9 ui9Var, String str) {
        this.b = sudVar;
        this.d = ui9Var;
        this.c = str;
    }

    @Override // ri9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        ui9 ui9Var = this.d;
        String str = this.c;
        sud sudVar = this.b;
        bxf bxfVar = (bxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                j7f.j("Not active connection", sudVar.G != 1);
                if (ui9Var != null) {
                    qmd qmdVar = (qmd) bxfVar.k();
                    Parcel R = qmdVar.R();
                    R.writeString(str);
                    qmdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                j7f.j("Not active connection", sudVar.G != 1);
                qmd qmdVar2 = (qmd) bxfVar.k();
                Parcel R2 = qmdVar2.R();
                R2.writeString(str);
                qmdVar2.W(R2, 12);
                if (ui9Var != null) {
                    qmd qmdVar3 = (qmd) bxfVar.k();
                    Parcel R3 = qmdVar3.R();
                    R3.writeString(str);
                    qmdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ srd(sud sudVar, String str, ui9 ui9Var) {
        this.b = sudVar;
        this.c = str;
        this.d = ui9Var;
    }
}
