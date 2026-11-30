// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw1 implements gfc {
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

    public /* synthetic */ qw1(ty1 ty1Var, Object obj, rp6 rp6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = ty1Var;
        this.b = obj;
        this.i = rp6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i = ChatActivityEnterView.X7;
                vv1 vv1Var = new vv1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (u57) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.g2(vv1Var)) {
                    vv1Var.run();
                    break;
                }
                break;
            default:
                ty1 ty1Var = (ty1) obj3;
                vv1 vv1Var2 = new vv1(ty1Var, this.b, (rp6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!ty1Var.a.g2(vv1Var2)) {
                    vv1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, u57 u57Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = u57Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
