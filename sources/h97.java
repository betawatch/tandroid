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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h97 {
    public static final AtomicReference l = new AtomicReference(null);
    public final Context a;
    public final zv8 b;
    public String c;
    public final hoh d;
    public final Bundle e;
    public final Bundle f;
    public qm0 g;
    public final up9 h;
    public final up9 i;
    public final up9 j;
    public boolean k;

    public h97(LaunchActivity launchActivity, zv8 zv8Var) {
        hoh hohVar = new hoh((byte) 22);
        Context applicationContext = launchActivity.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = zv8Var;
        v2h.f(zv8Var.N());
        this.c = "";
        this.d = hohVar;
        this.e = new Bundle();
        this.f = new Bundle();
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        this.h = up9Var;
        this.i = up9Var;
        this.j = up9Var;
    }

    public final n97 a() {
        v2h.q(!this.k);
        this.k = true;
        Object obj = n97.c;
        int intValue = ((Integer) ma7.C.get()).intValue();
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i < 27) {
            intValue = Math.max(intValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        qm0 qm0Var = this.g;
        if (qm0Var == null) {
            mqh mqhVar = new mqh(context);
            mqhVar.a = (intValue << 1) - 1;
            fc3 fc3Var = new fc3(mqhVar);
            this.g = fc3Var;
            qm0Var = fc3Var;
        }
        qm0 reVar = new re(qm0Var, intValue, (byte) 13);
        this.g = reVar;
        if (i == 29) {
            AtomicReference atomicReference = l;
            o06 o06Var = (o06) atomicReference.get();
            if (o06Var == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i2 = point2.y;
                int i3 = point2.x;
                Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                o06 o06Var2 = new o06(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)}, 2);
                atomicReference.set(o06Var2);
                o06Var = o06Var2;
            }
            qm0 y4bVar = new y4b(reVar, o06Var, (byte) 0);
            this.g = y4bVar;
            reVar = y4bVar;
        }
        this.g = new rl2(reVar, (byte) 11);
        return new n97(context, this.c, this.b, this.h, this.i, this.j, this.d, this.e, this.f, this.g);
    }
}
