// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.text.Layout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kbc {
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
    public final /* synthetic */ lbc m;

    public kbc(lbc lbcVar) {
        this.m = lbcVar;
        for (int i = 0; i < 10; i++) {
            this.a[i] = ay1.t();
            this.b[i] = new RectF();
        }
    }

    public final void a(eg2 eg2Var) {
        int width = eg2Var.getWidth();
        int height = eg2Var.getHeight();
        this.h = eg2Var.getLeft();
        this.i = eg2Var.getTop();
        this.l = !yxa.B0 || eg2Var.getMessageObject().a4();
        for (int i = 0; i < 10; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            eg2Var.P6 = this.m.a[i];
            if (i == 0 || i == 7) {
                eg2Var.N0(beginRecording, true, false);
            } else {
                try {
                    eg2Var.draw(beginRecording);
                } catch (Throwable th) {
                    eg2Var.P6 = 511;
                    renderNode.endRecording();
                    throw th;
                }
            }
            eg2Var.P6 = 511;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (eg2Var.R1(false) != null) {
                        rectF.set(eg2Var.R1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set(eg2Var.Q6.a);
                    break;
                case 2:
                    rectF.set(eg2Var.Q6.b);
                    this.e = eg2Var.Q6.h;
                    break;
                case 3:
                    rectF.set(eg2Var.Q6.c);
                    break;
                case 4:
                    rectF.set(eg2Var.Q6.d);
                    break;
                case 5:
                    this.j = Float.isNaN(eg2Var.Q6.i.x) ? eg2Var.r0 : eg2Var.Q6.i.x;
                    this.k = Float.isNaN(eg2Var.Q6.i.y) ? eg2Var.x0 : eg2Var.Q6.i.y;
                    break;
                case 6:
                    rectF.set(eg2Var.Q6.e);
                    break;
                case 8:
                    this.c.set(eg2Var.Q6.f);
                    this.d = eg2Var.Q6.g;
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
