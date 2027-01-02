// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.text.Layout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rxe {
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
    public final /* synthetic */ sxe m;

    public rxe(sxe sxeVar) {
        this.m = sxeVar;
        for (int i = 0; i < 10; i++) {
            this.a[i] = mu1.t();
            this.b[i] = new RectF();
        }
    }

    public final void a(nb2 nb2Var) {
        int width = nb2Var.getWidth();
        int height = nb2Var.getHeight();
        this.h = nb2Var.getLeft();
        this.i = nb2Var.getTop();
        this.l = !yda.B0 || nb2Var.getMessageObject().c4();
        for (int i = 0; i < 10; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            nb2Var.P6 = this.m.a[i];
            if (i == 0 || i == 7) {
                nb2Var.M0(beginRecording, true, false);
            } else {
                try {
                    nb2Var.draw(beginRecording);
                } catch (Throwable th) {
                    nb2Var.P6 = 511;
                    renderNode.endRecording();
                    throw th;
                }
            }
            nb2Var.P6 = 511;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (nb2Var.U1(false) != null) {
                        rectF.set(nb2Var.U1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set(nb2Var.Q6.a);
                    break;
                case 2:
                    rectF.set(nb2Var.Q6.b);
                    this.e = nb2Var.Q6.h;
                    break;
                case 3:
                    rectF.set(nb2Var.Q6.c);
                    break;
                case 4:
                    rectF.set(nb2Var.Q6.d);
                    break;
                case 5:
                    this.j = Float.isNaN(nb2Var.Q6.i.x) ? nb2Var.r0 : nb2Var.Q6.i.x;
                    this.k = Float.isNaN(nb2Var.Q6.i.y) ? nb2Var.x0 : nb2Var.Q6.i.y;
                    break;
                case 6:
                    rectF.set(nb2Var.Q6.e);
                    break;
                case 8:
                    this.c.set(nb2Var.Q6.f);
                    this.d = nb2Var.Q6.g;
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
