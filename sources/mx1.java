// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx1 implements rbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ long c;

    public /* synthetic */ mx1(ChatActivityEnterView chatActivityEnterView, long j, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = j;
    }

    @Override // rbf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        long j = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                float f = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView = this.b;
                chatActivityEnterView.I1((qoc) obj);
                if (!chatActivityEnterView.e() || num.intValue() != 0) {
                    chatActivityEnterView.L1(bool.booleanValue(), num.intValue(), num2.intValue(), 0L, true);
                    break;
                } else {
                    qk.I(chatActivityEnterView.G3, j, new ky1(chatActivityEnterView), chatActivityEnterView.N4);
                    break;
                }
                break;
            default:
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                float f2 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.I0.setText((CharSequence) obj);
                if (chatActivityEnterView2.R2 == null) {
                    if (!chatActivityEnterView2.e() || num3.intValue() != 0) {
                        chatActivityEnterView2.L1(bool2.booleanValue(), num3.intValue(), num4.intValue(), 0L, true);
                        break;
                    } else {
                        qk.I(chatActivityEnterView2.G3, j, new hy1(chatActivityEnterView2, (byte) 2), chatActivityEnterView2.N4);
                        break;
                    }
                } else {
                    chatActivityEnterView2.x0();
                    break;
                }
                break;
        }
    }
}
