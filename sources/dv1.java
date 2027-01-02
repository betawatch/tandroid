// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv1 implements xjf {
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

    public /* synthetic */ dv1(ey1 ey1Var, Object obj, vp6 vp6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = ey1Var;
        this.b = obj;
        this.i = vp6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                mv1 mv1Var = new mv1(chatActivityEnterView, (dsb) obj2, this.g, (j57) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.n2(mv1Var)) {
                    mv1Var.run();
                    break;
                }
                break;
            default:
                ey1 ey1Var = (ey1) obj3;
                mv1 mv1Var2 = new mv1(ey1Var, this.b, (vp6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!ey1Var.a.n2(mv1Var2)) {
                    mv1Var2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dv1(ChatActivityEnterView chatActivityEnterView, dsb dsbVar, String str, j57 j57Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = dsbVar;
        this.g = str;
        this.j = j57Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
