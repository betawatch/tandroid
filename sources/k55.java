// default package

import android.graphics.Canvas;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class k55 {
    public final RenderNode a = tx1.o();

    public final Canvas a(int i, int i2) {
        this.a.setPosition(0, 0, i, i2);
        return this.a.beginRecording(i, i2);
    }

    public final void b() {
        this.a.endRecording();
    }
}
