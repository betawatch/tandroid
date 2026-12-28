// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class li9 {
    public final RenderNode a;
    public final e51 b;
    public final wmb c = new wmb();
    public long d = 0;
    public int e;
    public int f;

    public li9(RenderNode renderNode, e51 e51Var) {
        this.a = renderNode;
        this.b = e51Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        wmb wmbVar = this.c;
        wmbVar.a = 0L;
        int i = 0;
        wmbVar.b = false;
        e51 e51Var = this.b;
        boolean z = e51Var.b;
        dq6 dq6Var = (dq6) e51Var.c;
        int themedColor = dq6Var.getThemedColor(aje.X5);
        RectF rectF = dq6Var.c0;
        wmbVar.a(themedColor);
        wmbVar.b(fna.f());
        SparseArray sparseArray = dq6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((eff) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && wff.c(view, dq6Var.b, rectF) && rectF.right > 0.0f && rectF.left < dq6Var.fragmentView.getMeasuredWidth()) {
                cq6 cq6Var = (cq6) eVar;
                if ((z ? cq6Var.k() : cq6Var.F()) != null) {
                    wmbVar.c(rectF.left);
                    wmbVar.c(rectF.top);
                    wmbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = wmbVar.b ? -1L : wmbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = dq6Var.fragmentView;
            SparseArray sparseArray2 = dq6Var.a;
            RectF rectF2 = dq6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = dq6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(dq6Var.getThemedColor(aje.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((eff) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && wff.c(view3, dq6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < dq6Var.fragmentView.getMeasuredWidth()) {
                    cq6 cq6Var2 = (cq6) eVar2;
                    d75 k = z ? cq6Var2.k() : cq6Var2.F();
                    if (k != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        k.n(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
