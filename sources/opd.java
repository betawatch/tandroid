// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class opd extends TextureView {
    public static Boolean f;
    public mpd a;
    public final np b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public opd(Context context, Runnable runnable) {
        super(context);
        this.b = new np(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new j46(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            an.h3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(wp7.g1().getBoolean("nothanos", false));
            f = bool;
        }
        return bool == null || !bool.booleanValue();
    }

    public final void a(View view) {
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i2 >= arrayList.size()) {
                break;
            }
            npd npdVar = (npd) arrayList.get(i2);
            if (npdVar.a == view) {
                Runnable runnable = npdVar.d;
                if (runnable != null) {
                    b(runnable);
                    npdVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (z) {
            return;
        }
        mpd mpdVar = this.a;
        ArrayList arrayList2 = mpdVar.a0;
        if (mpdVar.b.get()) {
            Handler handler = mpdVar.getHandler();
            if (handler != null) {
                handler.sendMessage(handler.obtainMessage(5, view));
                return;
            }
            while (i < arrayList2.size()) {
                lpd lpdVar = (lpd) arrayList2.get(i);
                if (lpdVar.a.contains(view)) {
                    Runnable runnable2 = lpdVar.f;
                    if (runnable2 != null) {
                        b(runnable2);
                        lpdVar.f = null;
                    }
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
        }
    }
}
