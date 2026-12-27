// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qr9 {
    public final RenderNode a;
    public final h61 b;
    public final tyb c = new tyb();
    public long d = 0;
    public int e;
    public int f;

    public qr9(RenderNode renderNode, h61 h61Var) {
        this.a = renderNode;
        this.b = h61Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        tyb tybVar = this.c;
        tybVar.a = 0L;
        int i = 0;
        tybVar.b = false;
        h61 h61Var = this.b;
        boolean z = h61Var.b;
        lw6 lw6Var = (lw6) h61Var.c;
        int themedColor = lw6Var.getThemedColor(ord.X5);
        RectF rectF = lw6Var.c0;
        tybVar.a(themedColor);
        tybVar.b(pxa.f());
        SparseArray sparseArray = lw6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((qoe) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && ipe.c(view, lw6Var.b, rectF) && rectF.right > 0.0f && rectF.left < lw6Var.fragmentView.getMeasuredWidth()) {
                kw6 kw6Var = (kw6) eVar;
                if ((z ? kw6Var.k() : kw6Var.E()) != null) {
                    tybVar.c(rectF.left);
                    tybVar.c(rectF.top);
                    tybVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = tybVar.b ? -1L : tybVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = lw6Var.fragmentView;
            SparseArray sparseArray2 = lw6Var.a;
            RectF rectF2 = lw6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = lw6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(lw6Var.getThemedColor(ord.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((qoe) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && ipe.c(view3, lw6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < lw6Var.fragmentView.getMeasuredWidth()) {
                    kw6 kw6Var2 = (kw6) eVar2;
                    fb5 k = z ? kw6Var2.k() : kw6Var2.E();
                    if (k != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        k.h(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
                        recordingCanvas.restore();
                        i++;
                        beginRecording = recordingCanvas;
                    }
                }
                recordingCanvas = beginRecording;
                i++;
                beginRecording = recordingCanvas;
            }
            this.a.endRecording();
        }
    }
}
