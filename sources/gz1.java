// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz1 implements nhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ long c;

    public /* synthetic */ gz1(ChatActivityEnterView chatActivityEnterView, long j, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = j;
    }

    @Override // nhe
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
                chatActivityEnterView.I1((r7c) obj);
                if (!chatActivityEnterView.d() || num.intValue() != 0) {
                    chatActivityEnterView.L1(bool.booleanValue(), num.intValue(), num2.intValue(), 0L, true);
                    break;
                } else {
                    dl.I(chatActivityEnterView.G3, j, new e02(chatActivityEnterView), chatActivityEnterView.N4);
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
                    if (!chatActivityEnterView2.d() || num3.intValue() != 0) {
                        chatActivityEnterView2.L1(bool2.booleanValue(), num3.intValue(), num4.intValue(), 0L, true);
                        break;
                    } else {
                        dl.I(chatActivityEnterView2.G3, j, new b02(chatActivityEnterView2, (byte) 2), chatActivityEnterView2.N4);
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
