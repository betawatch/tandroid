// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s6f implements xjf {
    public final /* synthetic */ byte a;

    public /* synthetic */ s6f(byte b) {
        this.a = b;
    }

    @Override // xjf
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                if (view instanceof b7f) {
                    ((b7f) view).a(true);
                    break;
                }
                break;
            default:
                break;
        }
    }
}
