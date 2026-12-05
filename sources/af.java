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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ af(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e Q;
        wq3 wq3Var;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList == null || (Q = LaunchActivity.Q()) == null) {
                    return;
                }
                zg0 zg0Var = new zg0();
                zg0Var.a = true;
                Q.showAsSheet(new PrivacyControlActivity(11, false), zg0Var);
                return;
            case 1:
                break;
            case 2:
                Utilities.e.b(new af(arrayList, b2));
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
                xq3 xq3Var = xq3.k;
                xq3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!xq3Var.c.isEmpty() && (xq3Var.g / 2 <= xq3Var.c.size() || (xq3Var.a.isEmpty() && xq3Var.e >= xq3Var.d))) {
                            wq3Var = (wq3) xq3Var.c.remove(0);
                        } else if (xq3Var.a.isEmpty()) {
                            wq3Var = new wq3("DispatchQueuePoolThreadSafety_" + xq3Var.f + "_" + Utilities.b.nextInt(), true);
                            wq3Var.setPriority(10);
                            xq3Var.e = xq3Var.e + 1;
                        } else {
                            wq3Var = (wq3) xq3Var.a.remove(0);
                        }
                        if (!xq3Var.h) {
                            Utilities.e.c(xq3Var.i, 30000L);
                            xq3Var.h = true;
                        }
                        xq3Var.g++;
                        xq3Var.c.add(wq3Var);
                        xq3Var.b.put(wq3Var.index, xq3Var.b.get(wq3Var.index, 0) + 1);
                        if (um5.b) {
                            wq3Var.setPriority(1);
                        } else if (wq3Var.getPriority() != 10) {
                            wq3Var.setPriority(10);
                        }
                        wq3Var.postRunnable(new dx2(xq3Var, runnable, wq3Var, (byte) 12));
                    }
                }
                arrayList.clear();
                pl.e3(new af(arrayList, (byte) 5));
                return;
            case 5:
                xq3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), R.id.list_view);
                    i++;
                }
                return;
            case 7:
                rt7.e().k(rt7.j4, arrayList);
                return;
            case 8:
                b28.h = arrayList;
                b28.i = false;
                rt7.e().k(rt7.H5, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof ld2) {
                        ((ld2) arrayList.get(i3)).m3(false, false);
                        ((ld2) arrayList.get(i3)).o3(false, false, false);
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
                    ef4.g(e, true);
                }
            }
            i++;
        }
    }
}
