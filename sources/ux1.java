// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux1 implements mkc {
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

    public /* synthetic */ ux1(xz1 xz1Var, Object obj, ct6 ct6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = xz1Var;
        this.b = obj;
        this.i = ct6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i = ChatActivityEnterView.W7;
                zw1 zw1Var = new zw1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (g97) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.f2(zw1Var)) {
                    zw1Var.run();
                    break;
                }
                break;
            default:
                xz1 xz1Var = (xz1) obj3;
                zw1 zw1Var2 = new zw1(xz1Var, this.b, (ct6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!xz1Var.a.f2(zw1Var2)) {
                    zw1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ux1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, g97 g97Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = g97Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
