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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ nf(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e Q;
        rr3 rr3Var;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList == null || (Q = LaunchActivity.Q()) == null) {
                    return;
                }
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                Q.showAsSheet(new PrivacyControlActivity(11, false), kh0Var);
                return;
            case 1:
                break;
            case 2:
                Utilities.e.b(new nf(arrayList, b2));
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
                sr3 sr3Var = sr3.k;
                sr3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        byte b3 = 10;
                        if (!sr3Var.c.isEmpty() && (sr3Var.g / 2 <= sr3Var.c.size() || (sr3Var.a.isEmpty() && sr3Var.e >= sr3Var.d))) {
                            rr3Var = (rr3) sr3Var.c.remove(0);
                        } else if (sr3Var.a.isEmpty()) {
                            rr3Var = new rr3("DispatchQueuePoolThreadSafety_" + sr3Var.f + "_" + Utilities.b.nextInt(), true);
                            rr3Var.setPriority(10);
                            sr3Var.e = sr3Var.e + 1;
                        } else {
                            rr3Var = (rr3) sr3Var.a.remove(0);
                        }
                        if (!sr3Var.h) {
                            Utilities.e.c(sr3Var.i, 30000L);
                            sr3Var.h = true;
                        }
                        sr3Var.g++;
                        sr3Var.c.add(rr3Var);
                        sr3Var.b.put(rr3Var.index, sr3Var.b.get(rr3Var.index, 0) + 1);
                        if (yo5.b) {
                            rr3Var.setPriority(1);
                        } else if (rr3Var.getPriority() != 10) {
                            rr3Var.setPriority(10);
                        }
                        rr3Var.postRunnable(new g33(sr3Var, runnable, rr3Var, b3));
                    }
                }
                arrayList.clear();
                bm.f3(new nf(arrayList, (byte) 5));
                return;
            case 5:
                sr3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), R.id.list_view);
                    i++;
                }
                return;
            case 7:
                ov7.e().k(ov7.j4, arrayList);
                return;
            case 8:
                f48.h = arrayList;
                f48.i = false;
                ov7.e().k(ov7.H5, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).n3(false, false);
                        ((yd2) arrayList.get(i3)).p3(false, false, false);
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
                    zf4.g(e, true);
                }
            }
            i++;
        }
    }
}
