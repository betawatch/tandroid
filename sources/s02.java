// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s02 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ViewGroup c;

    public s02(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        p02 p02Var;
        rx1 rx1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.J3 && chatActivityEnterView.K3 <= 0 && (p02Var = chatActivityEnterView.I0) != null && p02Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (rx1Var = chatActivityEnterView.H3) != null && !rx1Var.B() && !chatActivityEnterView.n6 && chatActivityEnterView.n() != 0 && sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null) {
                    an.i3(new tq1(this, (byte) 16), 250L);
                    break;
                }
                break;
            case 1:
                os6 os6Var = (os6) viewGroup;
                ImageView imageView = os6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (os6Var.H) {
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
                hpd hpdVar = (hpd) viewGroup;
                fpd fpdVar = hpdVar.v0;
                if (this.b && hpdVar.B0 > 0 && hpdVar.C0 > 0 && !hpdVar.E0 && fpdVar.getLayout() != null) {
                    int height = fpdVar.getLayout().getHeight();
                    float f = an.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * hpdVar.getBaseFontSize()), hpdVar.C0, hpdVar.B0)) != hpdVar.getBaseFontSize()) {
                        hpdVar.setBaseFontSize(j);
                        Runnable runnable = hpdVar.D0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                hpdVar.t();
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

    public s02(os6 os6Var, boolean z) {
        this.a = (byte) 1;
        this.c = os6Var;
        this.b = z;
    }

    public s02(hpd hpdVar) {
        this.a = (byte) 2;
        this.c = hpdVar;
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
