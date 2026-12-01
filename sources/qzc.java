// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qzc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vzc b;

    public /* synthetic */ qzc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                if (vzcVar.y != null) {
                    gl.u1(vzcVar.O);
                    vzcVar.l0(vzcVar.y, null);
                    break;
                }
                break;
            case 1:
                if (vzcVar.y != null) {
                    gl.u1(vzcVar.O);
                    vzcVar.l0(vzcVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) vzcVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(vzcVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            vzcVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = vzcVar.O;
                            l7Var.setSelection(l7Var.length());
                            break;
                        } else {
                            vzcVar.T = false;
                            vzcVar.o0(true);
                            break;
                        }
                    } else {
                        vzcVar.T = false;
                        vzcVar.o0(true);
                        break;
                    }
                } else {
                    vzcVar.T = false;
                    vzcVar.o0(true);
                    break;
                }
                break;
            default:
                vzcVar.h0();
                break;
        }
    }
}
