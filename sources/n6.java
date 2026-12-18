// default package

import android.graphics.Outline;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n6 extends ViewOutlineProvider {
    private final Path a = new Path();

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        float M = cm.M(29.0f);
        float M2 = cm.M(12.0f);
        this.a.rewind();
        this.a.addRoundRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), new float[]{M, M, M, M, M2, M2, M2, M2}, Path.Direction.CW);
        int i = Build.VERSION.SDK_INT;
        Path path = this.a;
        if (i >= 30) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }
}
