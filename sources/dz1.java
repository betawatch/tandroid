// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dz1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ViewGroup c;

    public dz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        az1 az1Var;
        gw1 gw1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (az1Var = chatActivityEnterView.F0) != null && az1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (gw1Var = chatActivityEnterView.E3) != null && !gw1Var.z() && !chatActivityEnterView.k6 && chatActivityEnterView.l() != 0 && qc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    bm.g3(new hp1(this, (byte) 15), 250L);
                    break;
                }
                break;
            case 1:
                cm6 cm6Var = (cm6) viewGroup;
                ImageView imageView = cm6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (cm6Var.E) {
                            imageView.callOnClick();
                        }
                        bm.W3(imageView, true, 0.1f, true, true);
                        break;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.W3(imageView, false, 0.1f, true, true);
                        break;
                    }
                }
                break;
            default:
                wvb wvbVar = (wvb) viewGroup;
                uvb uvbVar = wvbVar.s0;
                if (this.b && wvbVar.y0 > 0 && wvbVar.z0 > 0 && !wvbVar.B0 && uvbVar.getLayout() != null) {
                    int height = uvbVar.getLayout().getHeight();
                    float f = bm.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * wvbVar.getBaseFontSize()), wvbVar.z0, wvbVar.y0)) != wvbVar.getBaseFontSize()) {
                        wvbVar.setBaseFontSize(j);
                        Runnable runnable = wvbVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                wvbVar.t();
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

    public dz1(cm6 cm6Var, boolean z) {
        this.a = (byte) 1;
        this.c = cm6Var;
        this.b = z;
    }

    public dz1(wvb wvbVar) {
        this.a = (byte) 2;
        this.c = wvbVar;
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
