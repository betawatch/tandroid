// default package

import android.graphics.Canvas;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez1 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ez1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.y0((Canvas) obj, false);
                break;
            case 1:
                chatActivityEnterView.I1((j6c) obj);
                break;
            default:
                CharSequence charSequence = (CharSequence) obj;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.I0.setText(charSequence);
                chatActivityEnterView.I0.setSelection(charSequence.length(), charSequence.length());
                break;
        }
    }
}
