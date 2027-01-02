// default package

import android.graphics.Canvas;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ax4 {
    public final RenderNode a = mu1.o();

    public final Canvas a(int i, int i2) {
        this.a.setPosition(0, 0, i, i2);
        return this.a.beginRecording(i, i2);
    }

    public final void b() {
        this.a.endRecording();
    }
}
