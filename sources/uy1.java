// default package

import android.util.Property;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uy1 extends Property {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        super(Float.class, "attach_scale");
        this.a = b;
        switch (b) {
            case 1:
                this.b = chatActivityEnterView;
                super(Float.class, "emoji_button_alpha");
                break;
            case 2:
                this.b = chatActivityEnterView;
                super(Float.class, "attach_layout_translation_x");
                break;
            case 3:
                this.b = chatActivityEnterView;
                super(Float.class, "message_text_translation_x");
                break;
            case 4:
                this.b = chatActivityEnterView;
                super(Float.class, "emoji_button_scale");
                break;
            default:
                this.b = chatActivityEnterView;
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                return Float.valueOf(chatActivityEnterView.I);
            case 1:
                return Float.valueOf(chatActivityEnterView.n);
            case 2:
                return Float.valueOf(chatActivityEnterView.y);
            case 3:
                return Float.valueOf(chatActivityEnterView.K);
            default:
                return Float.valueOf(chatActivityEnterView.h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                chatActivityEnterView.I = ((Float) obj2).floatValue();
                chatActivityEnterView.t2();
                break;
            case 1:
                chatActivityEnterView.n = ((Float) obj2).floatValue();
                chatActivityEnterView.y2();
                break;
            case 2:
                chatActivityEnterView.y = ((Float) obj2).floatValue();
                chatActivityEnterView.t2();
                break;
            case 3:
                chatActivityEnterView.K = ((Float) obj2).floatValue();
                chatActivityEnterView.C2();
                break;
            default:
                chatActivityEnterView.h = ((Float) obj2).floatValue();
                chatActivityEnterView.y2();
                break;
        }
    }
}
