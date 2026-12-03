// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ sya(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.Y1();
                break;
            case 1:
                q0bVar.onBackPressed();
                break;
            case 2:
                q0bVar.O1(false);
                break;
            case 3:
                q0bVar.a2();
                break;
            case 4:
                q0bVar.onBackPressed();
                break;
            default:
                q0bVar.S1();
                break;
        }
    }
}
