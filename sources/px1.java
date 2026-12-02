// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class px1 implements qic {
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

    public /* synthetic */ px1(sz1 sz1Var, Object obj, ls6 ls6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = sz1Var;
        this.b = obj;
        this.i = ls6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i = ChatActivityEnterView.Y7;
                uw1 uw1Var = new uw1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (p87) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.g2(uw1Var)) {
                    uw1Var.run();
                    break;
                }
                break;
            default:
                sz1 sz1Var = (sz1) obj3;
                uw1 uw1Var2 = new uw1(sz1Var, this.b, (ls6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!sz1Var.a.g2(uw1Var2)) {
                    uw1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ px1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, p87 p87Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = p87Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
