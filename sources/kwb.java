// default package

import android.graphics.Path;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class kwb extends Path {
    private Path a;

    public kwb(Path path) {
        this.a = path;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        this.a.addRect(f, f2, f3, f4, direction);
    }
}
