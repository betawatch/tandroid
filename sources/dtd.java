// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.text.Layout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dtd {
    public final RenderNode[] a = new RenderNode[10];
    public final RectF[] b = new RectF[10];
    public final RectF c = new RectF();
    public int d;
    public Layout e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public boolean l;
    public final /* synthetic */ etd m;

    public dtd(etd etdVar) {
        this.m = etdVar;
        for (int i = 0; i < 10; i++) {
            this.a[i] = sx1.t();
            this.b[i] = new RectF();
        }
    }

    public final void a(vf2 vf2Var) {
        int width = vf2Var.getWidth();
        int height = vf2Var.getHeight();
        this.h = vf2Var.getLeft();
        this.i = vf2Var.getTop();
        this.l = !pwa.B0 || vf2Var.getMessageObject().a4();
        for (int i = 0; i < 10; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            vf2Var.P6 = this.m.a[i];
            if (i == 0 || i == 7) {
                vf2Var.N0(beginRecording, true, false);
            } else {
                try {
                    vf2Var.draw(beginRecording);
                } catch (Throwable th) {
                    vf2Var.P6 = 511;
                    renderNode.endRecording();
                    throw th;
                }
            }
            vf2Var.P6 = 511;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (vf2Var.S1(false) != null) {
                        rectF.set(vf2Var.S1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set(vf2Var.Q6.a);
                    break;
                case 2:
                    rectF.set(vf2Var.Q6.b);
                    this.e = vf2Var.Q6.h;
                    break;
                case 3:
                    rectF.set(vf2Var.Q6.c);
                    break;
                case 4:
                    rectF.set(vf2Var.Q6.d);
                    break;
                case 5:
                    this.j = Float.isNaN(vf2Var.Q6.i.x) ? vf2Var.r0 : vf2Var.Q6.i.x;
                    this.k = Float.isNaN(vf2Var.Q6.i.y) ? vf2Var.x0 : vf2Var.Q6.i.y;
                    break;
                case 6:
                    rectF.set(vf2Var.Q6.e);
                    break;
                case 8:
                    this.c.set(vf2Var.Q6.f);
                    this.d = vf2Var.Q6.g;
                    break;
            }
        }
    }

    public final void b(int i) {
        float primaryHorizontal = this.e.getPrimaryHorizontal(0);
        float primaryHorizontal2 = this.e.getPrimaryHorizontal(i);
        float lineLeft = this.b[2].left - this.e.getLineLeft(0);
        this.f = Math.min(primaryHorizontal, primaryHorizontal2) + lineLeft;
        this.g = Math.max(primaryHorizontal, primaryHorizontal2) + lineLeft;
    }
}
