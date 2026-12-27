// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f1f implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k1f b;

    public /* synthetic */ f1f(k1f k1fVar, byte b) {
        this.a = b;
        this.b = k1fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        k1f k1fVar = this.b;
        switch (b) {
            case 0:
                if (k1fVar.y != null) {
                    an.x1(k1fVar.R);
                    k1fVar.u0(k1fVar.y, null);
                    break;
                }
                break;
            case 1:
                if (k1fVar.y != null) {
                    an.x1(k1fVar.R);
                    k1fVar.u0(k1fVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) k1fVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(k1fVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            k1fVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = k1fVar.R;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            k1fVar.W = false;
                            k1fVar.x0(true);
                            break;
                        }
                    } else {
                        k1fVar.W = false;
                        k1fVar.x0(true);
                        break;
                    }
                } else {
                    k1fVar.W = false;
                    k1fVar.x0(true);
                    break;
                }
                break;
            default:
                k1fVar.q0();
                break;
        }
    }
}
