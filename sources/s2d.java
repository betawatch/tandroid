// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class s2d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x2d b;

    public /* synthetic */ s2d(x2d x2dVar, byte b) {
        this.a = b;
        this.b = x2dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        x2d x2dVar = this.b;
        switch (b) {
            case 0:
                if (x2dVar.y != null) {
                    am.w1(x2dVar.O);
                    x2dVar.n0(x2dVar.y, null);
                    break;
                }
                break;
            case 1:
                if (x2dVar.y != null) {
                    am.w1(x2dVar.O);
                    x2dVar.n0(x2dVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) x2dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(x2dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            x2dVar.O.setText(coerceToText.toString().trim());
                            n7 n7Var = x2dVar.O;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            x2dVar.T = false;
                            x2dVar.q0(true);
                            break;
                        }
                    } else {
                        x2dVar.T = false;
                        x2dVar.q0(true);
                        break;
                    }
                } else {
                    x2dVar.T = false;
                    x2dVar.q0(true);
                    break;
                }
                break;
            default:
                x2dVar.j0();
                break;
        }
    }
}
