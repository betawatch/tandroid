// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class az9 implements q45, rm0 {
    public final RenderNode a;
    public final qj9 b;
    public boolean c;

    public az9(qj9 qj9Var) {
        RenderNode renderNode = new RenderNode("rtmpStreamGlass");
        this.a = renderNode;
        this.b = qj9Var;
        float max = Math.max(0.0f, ((((bm.O(9.0f) * 0.57735f) + 0.5f) / 5.0f) - 0.5f) / 0.57735f);
        renderNode.setRenderEffect(RenderEffect.createBlurEffect(max, max, Shader.TileMode.CLAMP));
        renderNode.setPivotX(0.0f);
        renderNode.setPivotY(0.0f);
        renderNode.setScaleX(5.0f);
        renderNode.setScaleY(5.0f);
    }

    @Override // q45
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        if (y35.f().a && canvas.isHardwareAccelerated()) {
            canvas.drawRenderNode(this.a);
        } else {
            canvas.drawColor(-14933463);
        }
        canvas.restore();
    }

    public final void a(int i, int i2) {
        if (this.c || i <= 0 || i2 <= 0 || !y35.f().a) {
            return;
        }
        int i3 = (i + 4) / 5;
        int i4 = (i2 + 4) / 5;
        this.a.setPosition(0, 0, i3, i4);
        this.c = true;
        RecordingCanvas beginRecording = this.a.beginRecording(i3, i4);
        try {
            beginRecording.scale(0.2f, 0.2f);
            this.b.j(beginRecording);
        } finally {
            this.a.endRecording();
            this.c = false;
        }
    }

    @Override // rm0
    public final qm0 b() {
        return new zy9(this);
    }

    @Override // rm0
    public final void c(qm0 qm0Var) {
    }
}
