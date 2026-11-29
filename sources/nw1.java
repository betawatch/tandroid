// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw1 implements rfc {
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

    public /* synthetic */ nw1(qz1 qz1Var, Object obj, lq6 lq6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = qz1Var;
        this.b = obj;
        this.i = lq6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i = ChatActivityEnterView.f8;
                ww1 ww1Var = new ww1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (o67) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.i2(ww1Var)) {
                    ww1Var.run();
                    break;
                }
                break;
            default:
                qz1 qz1Var = (qz1) obj3;
                ww1 ww1Var2 = new ww1(qz1Var, this.b, (lq6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!qz1Var.a.i2(ww1Var2)) {
                    ww1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, o67 o67Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = o67Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
