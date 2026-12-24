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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        e R;
        xr3 xr3Var;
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
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                R.showAsSheet(new PrivacyControlActivity(11, false), kh0Var);
                return;
            case 1:
                break;
            case 2:
                Utilities.e.b(new nf(arrayList, b3));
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
                yr3 yr3Var = yr3.k;
                yr3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!yr3Var.c.isEmpty() && (yr3Var.g / 2 <= yr3Var.c.size() || (yr3Var.a.isEmpty() && yr3Var.e >= yr3Var.d))) {
                            xr3Var = (xr3) yr3Var.c.remove(0);
                        } else if (yr3Var.a.isEmpty()) {
                            xr3Var = new xr3("DispatchQueuePoolThreadSafety_" + yr3Var.f + "_" + Utilities.b.nextInt(), true);
                            xr3Var.setPriority(10);
                            yr3Var.e = yr3Var.e + 1;
                        } else {
                            xr3Var = (xr3) yr3Var.a.remove(0);
                        }
                        if (!yr3Var.h) {
                            Utilities.e.c(yr3Var.i, 30000L);
                            yr3Var.h = true;
                        }
                        yr3Var.g++;
                        yr3Var.c.add(xr3Var);
                        yr3Var.b.put(xr3Var.index, yr3Var.b.get(xr3Var.index, 0) + 1);
                        if (op5.b) {
                            xr3Var.setPriority(1);
                        } else if (xr3Var.getPriority() != 10) {
                            xr3Var.setPriority(10);
                        }
                        xr3Var.postRunnable(new n13(yr3Var, runnable, xr3Var, b2));
                    }
                }
                arrayList.clear();
                bm.g3(new nf(arrayList, (byte) 5));
                return;
            case 5:
                yr3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), R.id.list_view);
                    i++;
                }
                return;
            case 7:
                xw7.e().k(xw7.m4, arrayList);
                return;
            case 8:
                b68.h = arrayList;
                b68.i = false;
                xw7.e().k(xw7.K5, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).x3(false, false);
                        ((yd2) arrayList.get(i3)).z3(false, false, false);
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
