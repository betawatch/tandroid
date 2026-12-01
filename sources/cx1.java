// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx1 implements shc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ cx1(fz1 fz1Var, Object obj, sr6 sr6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = fz1Var;
        this.b = obj;
        this.i = sr6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i = ChatActivityEnterView.X7;
                hw1 hw1Var = new hw1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (w77) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.g2(hw1Var)) {
                    hw1Var.run();
                    break;
                }
                break;
            default:
                fz1 fz1Var = (fz1) obj3;
                hw1 hw1Var2 = new hw1(fz1Var, this.b, (sr6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!fz1Var.a.g2(hw1Var2)) {
                    hw1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, w77 w77Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = w77Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
