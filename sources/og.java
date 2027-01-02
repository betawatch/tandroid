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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class og implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ og(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e R;
        lp3 lp3Var;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList == null || (R = LaunchActivity.R()) == null) {
                    return;
                }
                th0 th0Var = new th0();
                th0Var.a = true;
                R.showAsSheet(new PrivacyControlActivity(11, false), th0Var);
                return;
            case 1:
                break;
            case 2:
                Utilities.e.b(new og(arrayList, b2));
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
                mp3 mp3Var = mp3.k;
                mp3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!mp3Var.c.isEmpty() && (mp3Var.g / 2 <= mp3Var.c.size() || (mp3Var.a.isEmpty() && mp3Var.e >= mp3Var.d))) {
                            lp3Var = (lp3) mp3Var.c.remove(0);
                        } else if (mp3Var.a.isEmpty()) {
                            lp3Var = new lp3("DispatchQueuePoolThreadSafety_" + mp3Var.f + "_" + Utilities.b.nextInt(), true);
                            lp3Var.setPriority(10);
                            mp3Var.e = mp3Var.e + 1;
                        } else {
                            lp3Var = (lp3) mp3Var.a.remove(0);
                        }
                        if (!mp3Var.h) {
                            Utilities.e.c(mp3Var.i, 30000L);
                            mp3Var.h = true;
                        }
                        mp3Var.g++;
                        mp3Var.c.add(lp3Var);
                        mp3Var.b.put(lp3Var.index, mp3Var.b.get(lp3Var.index, 0) + 1);
                        if (ek5.b) {
                            lp3Var.setPriority(1);
                        } else if (lp3Var.getPriority() != 10) {
                            lp3Var.setPriority(10);
                        }
                        lp3Var.postRunnable(new qu2(mp3Var, runnable, lp3Var, (byte) 12));
                    }
                }
                arrayList.clear();
                pm.h3(new og(arrayList, (byte) 5));
                return;
            case 5:
                mp3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), R.id.list_view);
                    i++;
                }
                return;
            case 7:
                jq7.e().k(jq7.n4, arrayList);
                return;
            case 8:
                iz7.h = arrayList;
                iz7.i = false;
                jq7.e().k(jq7.L5, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof nb2) {
                        ((nb2) arrayList.get(i3)).B3(false, false);
                        ((nb2) arrayList.get(i3)).D3(false, false, false);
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
                    xc4.g(e, true);
                }
            }
            i++;
        }
    }
}
