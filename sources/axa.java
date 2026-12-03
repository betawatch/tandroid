// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class axa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ int c;

    public /* synthetic */ axa(q0b q0bVar, int i, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.L2 = i;
                zya zyaVar = q0bVar.Q1;
                zyaVar.D(zyaVar.getCurrentPosition() + (i > q0bVar.r1() ? 1 : -1));
                break;
            case 1:
                q0bVar.L2 = i;
                zya zyaVar2 = q0bVar.Q1;
                zyaVar2.D(zyaVar2.getCurrentPosition() + (i > q0bVar.r1() ? 1 : -1));
                break;
            case 2:
                q0bVar.L2 = i;
                zya zyaVar3 = q0bVar.Q1;
                zyaVar3.D(zyaVar3.getCurrentPosition() + (i > q0bVar.r1() ? 1 : -1));
                break;
            default:
                q0bVar.L2 = i;
                zya zyaVar4 = q0bVar.Q1;
                zyaVar4.D(zyaVar4.getCurrentPosition() + (i > q0bVar.r1() ? 1 : -1));
                break;
        }
    }
}
