// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ay6 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final ti8 b;
    public String c;
    public final qh7 d;
    public final Bundle e;
    public final Bundle f;
    public ll0 g;
    public final da9 h;
    public final da9 i;
    public final da9 j;
    public boolean k;

    public ay6(LaunchActivity launchActivity, ti8 ti8Var) {
        qh7 qh7Var = new qh7((byte) 23);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = ti8Var;
        d7i.f(ti8Var.N());
        this.c = "";
        this.d = qh7Var;
        this.e = new Bundle();
        this.f = new Bundle();
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        this.h = da9Var;
        this.i = da9Var;
        this.j = da9Var;
    }

    public final gy6 a() {
        d7i.q(!this.k);
        this.k = true;
        Object obj = gy6.c;
        int intValue = ((Integer) gz6.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        ll0 ll0Var = this.g;
        if (ll0Var == null) {
            gti gtiVar = new gti(context);
            gtiVar.a = (intValue << 1) - 1;
            r63 r63Var = new r63(gtiVar);
            this.g = r63Var;
            ll0Var = r63Var;
        }
        ll0 peVar = new pe(ll0Var, intValue, (byte) 17);
        this.g = peVar;
        if (i == 29) {
            AtomicReference atomicReference = l;
            up5 up5Var = (up5) atomicReference.get();
            if (up5Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                up5 up5Var2 = new up5(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(up5Var2);
                up5Var = up5Var2;
            }
            ll0 lq8Var = new lq8(peVar, up5Var, (byte) 11);
            this.g = lq8Var;
            peVar = lq8Var;
        }
        this.g = new yg2(peVar, (byte) 11);
        return new gy6(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
