// default package

import android.appwidget.AppWidgetManager;
import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ ng(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e R;
        kv3 kv3Var;
        byte b = this.a;
        byte b2 = 11;
        byte b3 = 1;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList == null || (R = LaunchActivity.R()) == null) {
                    return;
                }
                ti0 ti0Var = new ti0();
                ti0Var.a = true;
                R.showAsSheet(new PrivacyControlActivity(11, false), ti0Var);
                return;
            case 1:
                break;
            case 2:
                Utilities.e.b(new ng(arrayList, b3));
                return;
            case 3:
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Bitmap) obj).recycle();
                }
                return;
            case 4:
                lv3 lv3Var = lv3.k;
                lv3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!lv3Var.c.isEmpty() && (lv3Var.g / 2 <= lv3Var.c.size() || (lv3Var.a.isEmpty() && lv3Var.e >= lv3Var.d))) {
                            kv3Var = (kv3) lv3Var.c.remove(0);
                        } else if (lv3Var.a.isEmpty()) {
                            kv3Var = new kv3("DispatchQueuePoolThreadSafety_" + lv3Var.f + "_" + Utilities.b.nextInt(), true);
                            kv3Var.setPriority(10);
                            lv3Var.e = lv3Var.e + 1;
                        } else {
                            kv3Var = (kv3) lv3Var.a.remove(0);
                        }
                        if (!lv3Var.h) {
                            Utilities.e.c(lv3Var.i, 30000L);
                            lv3Var.h = true;
                        }
                        lv3Var.g++;
                        lv3Var.c.add(kv3Var);
                        lv3Var.b.put(kv3Var.index, lv3Var.b.get(kv3Var.index, 0) + 1);
                        if (tu5.b) {
                            kv3Var.setPriority(1);
                        } else if (kv3Var.getPriority() != 10) {
                            kv3Var.setPriority(10);
                        }
                        kv3Var.postRunnable(new p33(lv3Var, runnable, kv3Var, b2));
                    }
                }
                arrayList.clear();
                an.h3(new ng(arrayList, (byte) 5));
                return;
            case 5:
                lv3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), R.id.list_view);
                    i++;
                }
                return;
            case 7:
                e38.e().k(e38.n4, arrayList);
                return;
            case 8:
                jc8.h = arrayList;
                jc8.i = false;
                e38.e().k(e38.L5, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof wf2) {
                        ((wf2) arrayList.get(i3)).z3(false, false);
                        ((wf2) arrayList.get(i3)).B3(false, false, false);
                    }
                }
                return;
        }
        while (i < arrayList.size()) {
            Bitmap bitmap = (Bitmap) ((WeakReference) arrayList.get(i)).get();
            ((WeakReference) arrayList.get(i)).clear();
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    bitmap.recycle();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
            i++;
        }
    }
}
