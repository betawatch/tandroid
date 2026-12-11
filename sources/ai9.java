// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ai9 {
    public final RenderNode a;
    public final w41 b;
    public final anb c = new anb();
    public long d = 0;
    public int e;
    public int f;

    public ai9(RenderNode renderNode, w41 w41Var) {
        this.a = renderNode;
        this.b = w41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        anb anbVar = this.c;
        anbVar.a = 0L;
        int i = 0;
        anbVar.b = false;
        w41 w41Var = this.b;
        boolean z = w41Var.b;
        bp6 bp6Var = (bp6) w41Var.c;
        int themedColor = bp6Var.getThemedColor(jwb.d6);
        RectF rectF = bp6Var.Z;
        anbVar.a(themedColor);
        anbVar.b(uma.f());
        SparseArray sparseArray = bp6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((nqc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && frc.c(view, bp6Var.b, rectF) && rectF.right > 0.0f && rectF.left < bp6Var.fragmentView.getMeasuredWidth()) {
                ap6 ap6Var = (ap6) eVar;
                if ((z ? ap6Var.j() : ap6Var.B()) != null) {
                    anbVar.c(rectF.left);
                    anbVar.c(rectF.top);
                    anbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = anbVar.b ? -1L : anbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = bp6Var.fragmentView;
            SparseArray sparseArray2 = bp6Var.a;
            RectF rectF2 = bp6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = bp6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(bp6Var.getThemedColor(jwb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((nqc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && frc.c(view3, bp6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < bp6Var.fragmentView.getMeasuredWidth()) {
                    ap6 ap6Var2 = (ap6) eVar2;
                    v45 j2 = z ? ap6Var2.j() : ap6Var2.B();
                    if (j2 != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        j2.P(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
