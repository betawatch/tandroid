// default package

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fwc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CharSequence text;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                gwc gwcVar = (gwc) obj;
                ArrayList arrayList = gwcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) gwcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((eyc) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        gwcVar.d0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                rxc rxcVar = (rxc) obj;
                if (!rxcVar.r && i == rxcVar.K) {
                    rxcVar.M = false;
                    rxcVar.a.g3.O(true);
                    break;
                }
                break;
            case 2:
                p1d p1dVar = (p1d) obj;
                mic micVar = p1dVar.a;
                if (i == -1) {
                    if (micVar.c0()) {
                        micVar.f0();
                        p1dVar.n();
                    }
                    p1dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (p1dVar.L) {
                        p1dVar.L = false;
                        micVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && micVar.c0()) {
                    p1dVar.L = true;
                    micVar.f0();
                    p1dVar.n();
                    break;
                }
                break;
            default:
                try {
                    ((z) obj).h(i);
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
