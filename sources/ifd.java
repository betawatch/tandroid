// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ifd implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nfd b;

    public /* synthetic */ ifd(nfd nfdVar, byte b) {
        this.a = b;
        this.b = nfdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nfd nfdVar = this.b;
        switch (b) {
            case 0:
                if (nfdVar.y != null) {
                    cm.w1(nfdVar.R);
                    nfdVar.t0(nfdVar.y, null);
                    break;
                }
                break;
            case 1:
                if (nfdVar.y != null) {
                    cm.w1(nfdVar.R);
                    nfdVar.t0(nfdVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) nfdVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(nfdVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            nfdVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = nfdVar.R;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            nfdVar.W = false;
                            nfdVar.w0(true);
                            break;
                        }
                    } else {
                        nfdVar.W = false;
                        nfdVar.w0(true);
                        break;
                    }
                } else {
                    nfdVar.W = false;
                    nfdVar.w0(true);
                    break;
                }
                break;
            default:
                nfdVar.p0();
                break;
        }
    }
}
