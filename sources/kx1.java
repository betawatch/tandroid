// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kx1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ViewGroup c;

    public kx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        hx1 hx1Var;
        ku1 ku1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.J3 && chatActivityEnterView.K3 <= 0 && (hx1Var = chatActivityEnterView.I0) != null && hx1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (ku1Var = chatActivityEnterView.H3) != null && !ku1Var.B() && !chatActivityEnterView.n6 && chatActivityEnterView.m() != 0 && qd.b(chatActivityEnterView.U, chatActivityEnterView.m()) != null) {
                    pm.i3(new ko1(this, (byte) 16), 250L);
                    break;
                }
                break;
            case 1:
                eh6 eh6Var = (eh6) viewGroup;
                ImageView imageView = eh6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (eh6Var.H) {
                            imageView.callOnClick();
                        }
                        pm.Y3(imageView, true, 0.1f, true, true);
                        break;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pm.Y3(imageView, false, 0.1f, true, true);
                        break;
                    }
                }
                break;
            default:
                wse wseVar = (wse) viewGroup;
                use useVar = wseVar.v0;
                if (this.b && wseVar.B0 > 0 && wseVar.C0 > 0 && !wseVar.E0 && useVar.getLayout() != null) {
                    int height = useVar.getLayout().getHeight();
                    float f = pm.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * wseVar.getBaseFontSize()), wseVar.C0, wseVar.B0)) != wseVar.getBaseFontSize()) {
                        wseVar.setBaseFontSize(j);
                        Runnable runnable = wseVar.D0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                wseVar.t();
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

    public kx1(eh6 eh6Var, boolean z) {
        this.a = (byte) 1;
        this.c = eh6Var;
        this.b = z;
    }

    public kx1(wse wseVar) {
        this.a = (byte) 2;
        this.c = wseVar;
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
