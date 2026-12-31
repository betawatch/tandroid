// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.text.Layout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nxe {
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
    public final /* synthetic */ oxe m;

    public nxe(oxe oxeVar) {
        this.m = oxeVar;
        for (int i = 0; i < 10; i++) {
            this.a[i] = yu1.t();
            this.b[i] = new RectF();
        }
    }

    public final void a(hc2 hc2Var) {
        int width = hc2Var.getWidth();
        int height = hc2Var.getHeight();
        this.h = hc2Var.getLeft();
        this.i = hc2Var.getTop();
        this.l = !oia.B0 || hc2Var.getMessageObject().c4();
        for (int i = 0; i < 10; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            hc2Var.P6 = this.m.a[i];
            if (i == 0 || i == 7) {
                hc2Var.N0(beginRecording, true, false);
            } else {
                try {
                    hc2Var.draw(beginRecording);
                } catch (Throwable th) {
                    hc2Var.P6 = 511;
                    renderNode.endRecording();
                    throw th;
                }
            }
            hc2Var.P6 = 511;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (hc2Var.U1(false) != null) {
                        rectF.set(hc2Var.U1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set(hc2Var.Q6.a);
                    break;
                case 2:
                    rectF.set(hc2Var.Q6.b);
                    this.e = hc2Var.Q6.h;
                    break;
                case 3:
                    rectF.set(hc2Var.Q6.c);
                    break;
                case 4:
                    rectF.set(hc2Var.Q6.d);
                    break;
                case 5:
                    this.j = Float.isNaN(hc2Var.Q6.i.x) ? hc2Var.r0 : hc2Var.Q6.i.x;
                    this.k = Float.isNaN(hc2Var.Q6.i.y) ? hc2Var.x0 : hc2Var.Q6.i.y;
                    break;
                case 6:
                    rectF.set(hc2Var.Q6.e);
                    break;
                case 8:
                    this.c.set(hc2Var.Q6.f);
                    this.d = hc2Var.Q6.g;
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
