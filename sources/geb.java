// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
