// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eq9 {
    public final RenderNode a;
    public final n51 b;
    public final xwb c = new xwb();
    public long d = 0;
    public int e;
    public int f;

    public eq9(RenderNode renderNode, n51 n51Var) {
        this.a = renderNode;
        this.b = n51Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        xwb xwbVar = this.c;
        xwbVar.a = 0L;
        int i = 0;
        xwbVar.b = false;
        n51 n51Var = this.b;
        boolean z = n51Var.b;
        iv6 iv6Var = (iv6) n51Var.c;
        int themedColor = iv6Var.getThemedColor(j6c.X5);
        RectF rectF = iv6Var.c0;
        xwbVar.a(themedColor);
        xwbVar.b(hwa.f());
        SparseArray sparseArray = iv6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((a3d) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && s3d.c(view, iv6Var.b, rectF) && rectF.right > 0.0f && rectF.left < iv6Var.fragmentView.getMeasuredWidth()) {
                hv6 hv6Var = (hv6) eVar;
                if ((z ? hv6Var.k() : hv6Var.E()) != null) {
                    xwbVar.c(rectF.left);
                    xwbVar.c(rectF.top);
                    xwbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = xwbVar.b ? -1L : xwbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = iv6Var.fragmentView;
            SparseArray sparseArray2 = iv6Var.a;
            RectF rectF2 = iv6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = iv6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(iv6Var.getThemedColor(j6c.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((a3d) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && s3d.c(view3, iv6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < iv6Var.fragmentView.getMeasuredWidth()) {
                    hv6 hv6Var2 = (hv6) eVar2;
                    ca5 k = z ? hv6Var2.k() : hv6Var2.E();
                    if (k != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        k.t(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
