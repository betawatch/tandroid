// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class my1 implements cxc {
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

    public /* synthetic */ my1(s12 s12Var, Object obj, l17 l17Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = s12Var;
        this.b = obj;
        this.i = l17Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                xy1 xy1Var = new xy1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (mh7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.m2(xy1Var)) {
                    xy1Var.run();
                    break;
                }
                break;
            default:
                s12 s12Var = (s12) obj3;
                xy1 xy1Var2 = new xy1(s12Var, this.b, (l17) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!s12Var.a.m2(xy1Var2)) {
                    xy1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ my1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, mh7 mh7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = mh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
