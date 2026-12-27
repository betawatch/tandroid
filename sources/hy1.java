// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy1 implements qhe {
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

    public /* synthetic */ hy1(n12 n12Var, Object obj, t17 t17Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = n12Var;
        this.b = obj;
        this.i = t17Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                sy1 sy1Var = new sy1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (rh7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.m2(sy1Var)) {
                    sy1Var.run();
                    break;
                }
                break;
            default:
                n12 n12Var = (n12) obj3;
                sy1 sy1Var2 = new sy1(n12Var, this.b, (t17) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!n12Var.a.m2(sy1Var2)) {
                    sy1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, rh7 rh7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = rh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
