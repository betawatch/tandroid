// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy1 implements ege {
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

    public /* synthetic */ gy1(m12 m12Var, Object obj, f17 f17Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = m12Var;
        this.b = obj;
        this.i = f17Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                ry1 ry1Var = new ry1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (dh7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.m2(ry1Var)) {
                    ry1Var.run();
                    break;
                }
                break;
            default:
                m12 m12Var = (m12) obj3;
                ry1 ry1Var2 = new ry1(m12Var, this.b, (f17) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!m12Var.a.m2(ry1Var2)) {
                    ry1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, dh7 dh7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = dh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
