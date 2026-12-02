// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ly1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ View c;

    public ly1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        iy1 iy1Var;
        ov1 ov1Var;
        int j;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) view;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (iy1Var = chatActivityEnterView.F0) != null && iy1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (ov1Var = chatActivityEnterView.E3) != null && !ov1Var.y() && !chatActivityEnterView.k6 && chatActivityEnterView.l() != 0 && ec.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    gl.e3(new no1(this, (byte) 15), 250L);
                    break;
                }
                break;
            case 1:
                pi6 pi6Var = (pi6) view;
                ImageView imageView = pi6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (pi6Var.E) {
                            imageView.callOnClick();
                        }
                        gl.U3(imageView, true, 0.1f, true, true);
                        break;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        gl.U3(imageView, false, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 2:
                iy8 iy8Var = (iy8) view;
                if (!this.b && editable.length() > 12) {
                    this.b = true;
                    editable.delete(12, editable.length());
                    gl.A3(iy8Var);
                    try {
                        iy8Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                xqb xqbVar = (xqb) view;
                vqb vqbVar = xqbVar.s0;
                if (this.b && xqbVar.y0 > 0 && xqbVar.z0 > 0 && !xqbVar.B0 && vqbVar.getLayout() != null) {
                    int height = vqbVar.getLayout().getHeight();
                    float f = gl.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * xqbVar.getBaseFontSize()), xqbVar.z0, xqbVar.y0)) != xqbVar.getBaseFontSize()) {
                        xqbVar.setBaseFontSize(j);
                        Runnable runnable = xqbVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                xqbVar.t();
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
            case 2:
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

    public ly1(pi6 pi6Var, boolean z) {
        this.a = (byte) 1;
        this.c = pi6Var;
        this.b = z;
    }

    public /* synthetic */ ly1(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
