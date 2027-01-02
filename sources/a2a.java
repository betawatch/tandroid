// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a2a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e2a b;

    public /* synthetic */ a2a(e2a e2aVar, byte b) {
        this.a = b;
        this.b = e2aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e2a e2aVar = this.b;
        switch (b) {
            case 0:
                e2aVar.Y1.clear();
                e2aVar.S1.d.b(true);
                e2aVar.e1(true, false);
                break;
            default:
                e2aVar.Z0(false);
                break;
        }
    }
}
