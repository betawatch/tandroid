// default package

import android.graphics.Outline;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class n6 extends ViewOutlineProvider {
    private final Path a = new Path();

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        float M = bm.M(29.0f);
        float M2 = bm.M(12.0f);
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
