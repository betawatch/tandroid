// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class i3g implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m3g b;

    public /* synthetic */ i3g(m3g m3gVar, byte b) {
        this.a = b;
        this.b = m3gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        m3g m3gVar = this.b;
        switch (b) {
            case 0:
                if (m3gVar.y != null) {
                    pm.x1(m3gVar.R);
                    m3gVar.t0(null, m3gVar.y);
                    break;
                }
                break;
            case 1:
                if (m3gVar.y != null) {
                    pm.x1(m3gVar.R);
                    m3gVar.t0(null, m3gVar.y);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) m3gVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(m3gVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            m3gVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = m3gVar.R;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            m3gVar.W = false;
                            m3gVar.w0(true);
                            break;
                        }
                    } else {
                        m3gVar.W = false;
                        m3gVar.w0(true);
                        break;
                    }
                } else {
                    m3gVar.W = false;
                    m3gVar.w0(true);
                    break;
                }
                break;
            default:
                m3gVar.p0();
                break;
        }
    }
}
