// default package

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gxc(Object obj, int i, byte b) {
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
                hxc hxcVar = (hxc) obj;
                ArrayList arrayList = hxcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) hxcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((mzc) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        hxcVar.c0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                syc sycVar = (syc) obj;
                if (!sycVar.r && i == sycVar.K) {
                    sycVar.M = false;
                    sycVar.a.g3.O(true);
                    break;
                }
                break;
            case 2:
                w2d w2dVar = (w2d) obj;
                jjc jjcVar = w2dVar.a;
                if (i == -1) {
                    if (jjcVar.c0()) {
                        jjcVar.f0();
                        w2dVar.n();
                    }
                    w2dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (w2dVar.L) {
                        w2dVar.L = false;
                        jjcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && jjcVar.c0()) {
                    w2dVar.L = true;
                    jjcVar.f0();
                    w2dVar.n();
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
