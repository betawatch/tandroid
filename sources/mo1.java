// default package

import android.text.style.URLSpan;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo1 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ dc7 c;

    public /* synthetic */ mo1(yv1 yv1Var, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = dc7Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        dc7 dc7Var = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                zuc c = ((ne7) obj).c();
                if (dc7Var != null && dc7Var.k != null) {
                    yv1Var.getMessagesController().e(dc7Var, c);
                    break;
                }
                break;
            default:
                yv1Var.t6((URLSpan) obj, true, dc7Var, null);
                break;
        }
    }
}
