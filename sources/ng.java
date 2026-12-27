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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        jv3 jv3Var;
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
                kv3 kv3Var = kv3.k;
                kv3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!kv3Var.c.isEmpty() && (kv3Var.g / 2 <= kv3Var.c.size() || (kv3Var.a.isEmpty() && kv3Var.e >= kv3Var.d))) {
                            jv3Var = (jv3) kv3Var.c.remove(0);
                        } else if (kv3Var.a.isEmpty()) {
                            jv3Var = new jv3("DispatchQueuePoolThreadSafety_" + kv3Var.f + "_" + Utilities.b.nextInt(), true);
                            jv3Var.setPriority(10);
                            kv3Var.e = kv3Var.e + 1;
                        } else {
                            jv3Var = (jv3) kv3Var.a.remove(0);
                        }
                        if (!kv3Var.h) {
                            Utilities.e.c(kv3Var.i, 30000L);
                            kv3Var.h = true;
                        }
                        kv3Var.g++;
                        kv3Var.c.add(jv3Var);
                        kv3Var.b.put(jv3Var.index, kv3Var.b.get(jv3Var.index, 0) + 1);
                        if (ru5.b) {
                            jv3Var.setPriority(1);
                        } else if (jv3Var.getPriority() != 10) {
                            jv3Var.setPriority(10);
                        }
                        jv3Var.postRunnable(new o33(kv3Var, runnable, jv3Var, b2));
                    }
                }
                arrayList.clear();
                an.h3(new ng(arrayList, (byte) 5));
                return;
            case 5:
                kv3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), R.id.list_view);
                    i++;
                }
                return;
            case 7:
                q28.e().k(q28.n4, arrayList);
                return;
            case 8:
                jb8.h = arrayList;
                jb8.i = false;
                q28.e().k(q28.L5, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof vf2) {
                        ((vf2) arrayList.get(i3)).z3(false, false);
                        ((vf2) arrayList.get(i3)).B3(false, false, false);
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
                    lk4.g(e, true);
                }
            }
            i++;
        }
    }
}
