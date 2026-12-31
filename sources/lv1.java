// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv1 implements yjf {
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

    public /* synthetic */ lv1(ry1 ry1Var, Object obj, ds6 ds6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = ry1Var;
        this.b = obj;
        this.i = ds6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                wv1 wv1Var = new wv1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (v77) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.n2(wv1Var)) {
                    wv1Var.run();
                    break;
                }
                break;
            default:
                ry1 ry1Var = (ry1) obj3;
                wv1 wv1Var2 = new wv1(ry1Var, this.b, (ds6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!ry1Var.a.n2(wv1Var2)) {
                    wv1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lv1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, v77 v77Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = v77Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
