// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hz9 implements u65, jn0 {
    public final RenderNode a;
    public final tb9 b;
    public boolean c;

    public hz9(tb9 tb9Var) {
        RenderNode renderNode = new RenderNode("rtmpStreamGlass");
        this.a = renderNode;
        this.b = tb9Var;
        float max = Math.max(0.0f, ((((nm.O(9.0f) * 0.57735f) + 0.5f) / 5.0f) - 0.5f) / 0.57735f);
        renderNode.setRenderEffect(RenderEffect.createBlurEffect(max, max, Shader.TileMode.CLAMP));
        renderNode.setPivotX(0.0f);
        renderNode.setPivotY(0.0f);
        renderNode.setScaleX(5.0f);
        renderNode.setScaleY(5.0f);
    }

    public final void a(int i, int i2) {
        if (this.c || i <= 0 || i2 <= 0 || !c65.f().a) {
            return;
        }
        int i3 = (i + 4) / 5;
        int i4 = (i2 + 4) / 5;
        this.a.setPosition(0, 0, i3, i4);
        this.c = true;
        RecordingCanvas beginRecording = this.a.beginRecording(i3, i4);
        try {
            beginRecording.scale(0.2f, 0.2f);
            this.b.c(beginRecording);
        } finally {
            this.a.endRecording();
            this.c = false;
        }
    }

    @Override // jn0
    public final in0 b() {
        return new gz9(this);
    }

    @Override // u65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        if (c65.f().a && canvas.isHardwareAccelerated()) {
            canvas.drawRenderNode(this.a);
        } else {
            canvas.drawColor(-14933463);
        }
        canvas.restore();
    }

    @Override // jn0
    public final void c(in0 in0Var) {
    }
}
