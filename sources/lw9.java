// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lw9 implements w25, hm0 {
    public final RenderNode a;
    public final jk9 b;
    public boolean c;

    public lw9(jk9 jk9Var) {
        RenderNode renderNode = new RenderNode("rtmpStreamGlass");
        this.a = renderNode;
        this.b = jk9Var;
        float max = Math.max(0.0f, ((((ol.O(9.0f) * 0.57735f) + 0.5f) / 5.0f) - 0.5f) / 0.57735f);
        renderNode.setRenderEffect(RenderEffect.createBlurEffect(max, max, Shader.TileMode.CLAMP));
        renderNode.setPivotX(0.0f);
        renderNode.setPivotY(0.0f);
        renderNode.setScaleX(5.0f);
        renderNode.setScaleY(5.0f);
    }

    public final void a(int i, int i2) {
        if (this.c || i <= 0 || i2 <= 0 || !e25.f().a) {
            return;
        }
        int i3 = (i + 4) / 5;
        int i4 = (i2 + 4) / 5;
        this.a.setPosition(0, 0, i3, i4);
        this.c = true;
        RecordingCanvas beginRecording = this.a.beginRecording(i3, i4);
        try {
            beginRecording.scale(0.2f, 0.2f);
            this.b.k(beginRecording);
        } finally {
            this.a.endRecording();
            this.c = false;
        }
    }

    @Override // hm0
    public final gm0 b() {
        return new kw9(this);
    }

    @Override // w25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        if (e25.f().a && canvas.isHardwareAccelerated()) {
            canvas.drawRenderNode(this.a);
        } else {
            canvas.drawColor(-14933463);
        }
        canvas.restore();
    }

    @Override // hm0
    public final void c(gm0 gm0Var) {
    }
}
