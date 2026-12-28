// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw1 implements d8f {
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

    public /* synthetic */ nw1(sz1 sz1Var, Object obj, uu6 uu6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = sz1Var;
        this.b = obj;
        this.i = uu6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                yw1 yw1Var = new yw1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (sa7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.m2(yw1Var)) {
                    yw1Var.run();
                    break;
                }
                break;
            default:
                sz1 sz1Var = (sz1) obj3;
                yw1 yw1Var2 = new yw1(sz1Var, this.b, (uu6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!sz1Var.a.m2(yw1Var2)) {
                    yw1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, sa7 sa7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = sa7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
