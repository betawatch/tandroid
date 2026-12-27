// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.text.Layout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mud {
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
    public final /* synthetic */ nud m;

    public mud(nud nudVar) {
        this.m = nudVar;
        for (int i = 0; i < 10; i++) {
            this.a[i] = tx1.t();
            this.b[i] = new RectF();
        }
    }

    public final void a(wf2 wf2Var) {
        int width = wf2Var.getWidth();
        int height = wf2Var.getHeight();
        this.h = wf2Var.getLeft();
        this.i = wf2Var.getTop();
        this.l = !pxa.B0 || wf2Var.getMessageObject().a4();
        for (int i = 0; i < 10; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            wf2Var.P6 = this.m.a[i];
            if (i == 0 || i == 7) {
                wf2Var.N0(beginRecording, true, false);
            } else {
                try {
                    wf2Var.draw(beginRecording);
                } catch (Throwable th) {
                    wf2Var.P6 = 511;
                    renderNode.endRecording();
                    throw th;
                }
            }
            wf2Var.P6 = 511;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (wf2Var.S1(false) != null) {
                        rectF.set(wf2Var.S1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set(wf2Var.Q6.a);
                    break;
                case 2:
                    rectF.set(wf2Var.Q6.b);
                    this.e = wf2Var.Q6.h;
                    break;
                case 3:
                    rectF.set(wf2Var.Q6.c);
                    break;
                case 4:
                    rectF.set(wf2Var.Q6.d);
                    break;
                case 5:
                    this.j = Float.isNaN(wf2Var.Q6.i.x) ? wf2Var.r0 : wf2Var.Q6.i.x;
                    this.k = Float.isNaN(wf2Var.Q6.i.y) ? wf2Var.x0 : wf2Var.Q6.i.y;
                    break;
                case 6:
                    rectF.set(wf2Var.Q6.e);
                    break;
                case 8:
                    this.c.set(wf2Var.Q6.f);
                    this.d = wf2Var.Q6.g;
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
