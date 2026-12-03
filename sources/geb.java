// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class geb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ geb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.U0();
                break;
            default:
                mebVar.X0();
                break;
        }
    }
}
