// default package

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class axc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ axc(Object obj, int i, byte b) {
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
                bxc bxcVar = (bxc) obj;
                pl.e3(new jhc(bxcVar, i, bxc.k(bxcVar.R, i), (byte) 3));
                break;
            case 1:
                fyc fycVar = (fyc) obj;
                if (fycVar.r && !fycVar.y && i == fycVar.l0) {
                    fycVar.postDelayed(fycVar.m0, 500L);
                    break;
                }
                break;
            case 2:
                hzc hzcVar = (hzc) obj;
                ArrayList arrayList = hzcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) hzcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((l1d) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        hzcVar.d0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 3:
                s0d s0dVar = (s0d) obj;
                if (!s0dVar.r && i == s0dVar.K) {
                    s0dVar.M = false;
                    s0dVar.a.g3.O(true);
                    break;
                }
                break;
            case 4:
                z4d z4dVar = (z4d) obj;
                mlc mlcVar = z4dVar.a;
                if (i == -1) {
                    if (mlcVar.c0()) {
                        mlcVar.f0();
                        z4dVar.n();
                    }
                    z4dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (z4dVar.L) {
                        z4dVar.L = false;
                        mlcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && mlcVar.c0()) {
                    z4dVar.L = true;
                    mlcVar.f0();
                    z4dVar.n();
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
