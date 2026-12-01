// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;
    public final /* synthetic */ int c;

    public /* synthetic */ gwa(wza wzaVar, int i, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.L2 = i;
                fya fyaVar = wzaVar.Q1;
                fyaVar.E(fyaVar.getCurrentPosition() + (i > wzaVar.r1() ? 1 : -1));
                break;
            case 1:
                wzaVar.L2 = i;
                fya fyaVar2 = wzaVar.Q1;
                fyaVar2.E(fyaVar2.getCurrentPosition() + (i > wzaVar.r1() ? 1 : -1));
                break;
            case 2:
                wzaVar.L2 = i;
                fya fyaVar3 = wzaVar.Q1;
                fyaVar3.E(fyaVar3.getCurrentPosition() + (i > wzaVar.r1() ? 1 : -1));
                break;
            default:
                wzaVar.L2 = i;
                fya fyaVar4 = wzaVar.Q1;
                fyaVar4.E(fyaVar4.getCurrentPosition() + (i > wzaVar.r1() ? 1 : -1));
                break;
        }
    }
}
