// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny1 implements vvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ long c;

    public /* synthetic */ ny1(ChatActivityEnterView chatActivityEnterView, long j, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = j;
    }

    @Override // vvc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        long j = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                float f = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView = this.b;
                chatActivityEnterView.E1((TL_iv.RichMessage) obj);
                if (!chatActivityEnterView.d() || num.intValue() != 0) {
                    chatActivityEnterView.H1(bool.booleanValue(), num.intValue(), num2.intValue(), 0L, true);
                    break;
                } else {
                    ek.I(chatActivityEnterView.G3, j, new nz1(chatActivityEnterView), chatActivityEnterView.N4);
                    break;
                }
                break;
            default:
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                float f2 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.I0.setText((CharSequence) obj);
                if (chatActivityEnterView2.R2 == null) {
                    if (!chatActivityEnterView2.d() || num3.intValue() != 0) {
                        chatActivityEnterView2.H1(bool2.booleanValue(), num3.intValue(), num4.intValue(), 0L, true);
                        break;
                    } else {
                        ek.I(chatActivityEnterView2.G3, j, new kz1(chatActivityEnterView2, (byte) 2), chatActivityEnterView2.N4);
                        break;
                    }
                } else {
                    chatActivityEnterView2.v0();
                    break;
                }
                break;
        }
    }
}
