// default package

import android.graphics.Canvas;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k15 {
    public final RenderNode a = aw1.o();

    public final Canvas a(int i, int i2) {
        this.a.setPosition(0, 0, i, i2);
        return this.a.beginRecording(i, i2);
    }

    public final void b() {
        this.a.endRecording();
    }
}
