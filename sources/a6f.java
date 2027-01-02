// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a6f implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6f b;

    public /* synthetic */ a6f(n6f n6fVar, byte b) {
        this.a = b;
        this.b = n6fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                n6f n6fVar = this.b;
                if (!n6fVar.Q) {
                    n6fVar.getMessagesController().k(n6fVar.a, n6fVar.getUserConfig().f(), null, n6fVar, false, new bp4(n6fVar, (byte) 3), new v5f(n6fVar));
                    jq7.e().k(jq7.R4, new Object[0]);
                    n6fVar.a1(false);
                    break;
                } else {
                    sk.g0(n6fVar, -n6fVar.a, null, n6fVar.k(), null, false, n6fVar.N, new vf1(this, (byte) 7), n6fVar.getResourceProvider());
                    break;
                }
            default:
                this.b.T0(true);
                break;
        }
    }
}
