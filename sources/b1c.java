// default package

import android.graphics.PointF;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b1c {
    public final RenderNode[] a = new RenderNode[8];
    public final RectF[] b = new RectF[8];
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public final /* synthetic */ c1c h;

    public b1c(c1c c1cVar) {
        this.h = c1cVar;
        for (int i = 0; i < 8; i++) {
            this.a[i] = iw1.r();
            this.b[i] = new RectF();
        }
    }

    public final void a(yd2 yd2Var) {
        int width = yd2Var.getWidth();
        int height = yd2Var.getHeight();
        this.c = yd2Var.getLeft();
        this.d = yd2Var.getTop();
        this.g = !hoa.C0 || yd2Var.getMessageObject().Q3();
        for (int i = 0; i < 8; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            yd2Var.M6 = this.h.a[i];
            if (i == 0 || i == 7) {
                yd2Var.L0(beginRecording, true, false);
            } else {
                try {
                    yd2Var.draw(beginRecording);
                } catch (Throwable th) {
                    yd2Var.M6 = sv7.d4;
                    renderNode.endRecording();
                    throw th;
                }
            }
            yd2Var.M6 = sv7.d4;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (yd2Var.N1(false) != null) {
                        rectF.set(yd2Var.N1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set((RectF) yd2Var.N6.a);
                    break;
                case 2:
                    rectF.set((RectF) yd2Var.N6.b);
                    break;
                case 3:
                    rectF.set((RectF) yd2Var.N6.c);
                    break;
                case 4:
                    rectF.set((RectF) yd2Var.N6.d);
                    break;
                case 5:
                    this.e = Float.isNaN(((PointF) yd2Var.N6.f).x) ? yd2Var.o0 : ((PointF) yd2Var.N6.f).x;
                    this.f = Float.isNaN(((PointF) yd2Var.N6.f).y) ? yd2Var.u0 : ((PointF) yd2Var.N6.f).y;
                    break;
                case 6:
                    rectF.set((RectF) yd2Var.N6.e);
                    break;
            }
        }
    }
}
