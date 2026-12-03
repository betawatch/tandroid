// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class px1 implements pic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ px1(sz1 sz1Var, Object obj, ks6 ks6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = sz1Var;
        this.b = obj;
        this.i = ks6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i = ChatActivityEnterView.Y7;
                uw1 uw1Var = new uw1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (o87) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.g2(uw1Var)) {
                    uw1Var.run();
                    break;
                }
                break;
            default:
                sz1 sz1Var = (sz1) obj3;
                uw1 uw1Var2 = new uw1(sz1Var, this.b, (ks6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!sz1Var.a.g2(uw1Var2)) {
                    uw1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ px1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, o87 o87Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = o87Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
