// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r02 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ViewGroup c;

    public r02(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        o02 o02Var;
        qx1 qx1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.J3 && chatActivityEnterView.K3 <= 0 && (o02Var = chatActivityEnterView.I0) != null && o02Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (qx1Var = chatActivityEnterView.H3) != null && !qx1Var.B() && !chatActivityEnterView.n6 && chatActivityEnterView.n() != 0 && sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null) {
                    an.i3(new sq1(this, (byte) 16), 250L);
                    break;
                }
                break;
            case 1:
                ms6 ms6Var = (ms6) viewGroup;
                ImageView imageView = ms6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (ms6Var.H) {
                            imageView.callOnClick();
                        }
                        an.Y3(imageView, true, 0.1f, true, true);
                        break;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        an.Y3(imageView, false, 0.1f, true, true);
                        break;
                    }
                }
                break;
            default:
                ynd yndVar = (ynd) viewGroup;
                wnd wndVar = yndVar.v0;
                if (this.b && yndVar.B0 > 0 && yndVar.C0 > 0 && !yndVar.E0 && wndVar.getLayout() != null) {
                    int height = wndVar.getLayout().getHeight();
                    float f = an.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * yndVar.getBaseFontSize()), yndVar.C0, yndVar.B0)) != yndVar.getBaseFontSize()) {
                        yndVar.setBaseFontSize(j);
                        Runnable runnable = yndVar.D0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                yndVar.t();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                this.b = charSequence == null || TextUtils.isEmpty(charSequence.toString().trim());
                break;
            case 1:
                break;
            default:
                this.b = i3 > 3;
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    public r02(ms6 ms6Var, boolean z) {
        this.a = (byte) 1;
        this.c = ms6Var;
        this.b = z;
    }

    public r02(ynd yndVar) {
        this.a = (byte) 2;
        this.c = yndVar;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
