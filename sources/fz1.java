// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz1 implements bge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ long c;

    public /* synthetic */ fz1(ChatActivityEnterView chatActivityEnterView, long j, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = j;
    }

    @Override // bge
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
                chatActivityEnterView.I1((j6c) obj);
                if (!chatActivityEnterView.d() || num.intValue() != 0) {
                    chatActivityEnterView.L1(bool.booleanValue(), num.intValue(), num2.intValue(), 0L, true);
                    break;
                } else {
                    dl.I(chatActivityEnterView.G3, j, new d02(chatActivityEnterView), chatActivityEnterView.N4);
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
                        dl.I(chatActivityEnterView2.G3, j, new a02(chatActivityEnterView2, (byte) 2), chatActivityEnterView2.N4);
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
