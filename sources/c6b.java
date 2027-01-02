// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class c6b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6b b;

    public /* synthetic */ c6b(h6b h6bVar, byte b) {
        this.a = b;
        this.b = h6bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h6b h6bVar = this.b;
        switch (b) {
            case 0:
                h6bVar.V0();
                break;
            default:
                h6bVar.Y0();
                break;
        }
    }
}
