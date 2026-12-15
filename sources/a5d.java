// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a5d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f5d b;

    public /* synthetic */ a5d(f5d f5dVar, byte b) {
        this.a = b;
        this.b = f5dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        f5d f5dVar = this.b;
        switch (b) {
            case 0:
                if (f5dVar.y != null) {
                    bm.w1(f5dVar.O);
                    f5dVar.n0(f5dVar.y, null);
                    break;
                }
                break;
            case 1:
                if (f5dVar.y != null) {
                    bm.w1(f5dVar.O);
                    f5dVar.n0(f5dVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) f5dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(f5dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            f5dVar.O.setText(coerceToText.toString().trim());
                            n7 n7Var = f5dVar.O;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            f5dVar.T = false;
                            f5dVar.q0(true);
                            break;
                        }
                    } else {
                        f5dVar.T = false;
                        f5dVar.q0(true);
                        break;
                    }
                } else {
                    f5dVar.T = false;
                    f5dVar.q0(true);
                    break;
                }
                break;
            default:
                f5dVar.j0();
                break;
        }
    }
}
