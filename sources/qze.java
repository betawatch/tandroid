// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qze implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vze b;

    public /* synthetic */ qze(vze vzeVar, byte b) {
        this.a = b;
        this.b = vzeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vze vzeVar = this.b;
        switch (b) {
            case 0:
                if (vzeVar.y != null) {
                    an.x1(vzeVar.R);
                    vzeVar.u0(vzeVar.y, null);
                    break;
                }
                break;
            case 1:
                if (vzeVar.y != null) {
                    an.x1(vzeVar.R);
                    vzeVar.u0(vzeVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) vzeVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(vzeVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            vzeVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = vzeVar.R;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            vzeVar.W = false;
                            vzeVar.x0(true);
                            break;
                        }
                    } else {
                        vzeVar.W = false;
                        vzeVar.x0(true);
                        break;
                    }
                } else {
                    vzeVar.W = false;
                    vzeVar.x0(true);
                    break;
                }
                break;
            default:
                vzeVar.q0();
                break;
        }
    }
}
