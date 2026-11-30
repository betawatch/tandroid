// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nyc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ syc b;

    public /* synthetic */ nyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                if (sycVar.y != null) {
                    hl.u1(sycVar.O);
                    sycVar.l0(sycVar.y, null);
                    break;
                }
                break;
            case 1:
                if (sycVar.y != null) {
                    hl.u1(sycVar.O);
                    sycVar.l0(sycVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) sycVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(sycVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            sycVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = sycVar.O;
                            l7Var.setSelection(l7Var.length());
                            break;
                        } else {
                            sycVar.T = false;
                            sycVar.o0(true);
                            break;
                        }
                    } else {
                        sycVar.T = false;
                        sycVar.o0(true);
                        break;
                    }
                } else {
                    sycVar.T = false;
                    sycVar.o0(true);
                    break;
                }
                break;
            default:
                sycVar.h0();
                break;
        }
    }
}
