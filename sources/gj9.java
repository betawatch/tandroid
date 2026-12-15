// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gj9 {
    public final RenderNode a;
    public final w41 b;
    public final vob c = new vob();
    public long d = 0;
    public int e;
    public int f;

    public gj9(RenderNode renderNode, w41 w41Var) {
        this.a = renderNode;
        this.b = w41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        vob vobVar = this.c;
        vobVar.a = 0L;
        int i = 0;
        vobVar.b = false;
        w41 w41Var = this.b;
        boolean z = w41Var.b;
        zp6 zp6Var = (zp6) w41Var.c;
        int themedColor = zp6Var.getThemedColor(eyb.X5);
        RectF rectF = zp6Var.Z;
        vobVar.a(themedColor);
        vobVar.b(hoa.f());
        SparseArray sparseArray = zp6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((qsc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && itc.c(view, zp6Var.b, rectF) && rectF.right > 0.0f && rectF.left < zp6Var.fragmentView.getMeasuredWidth()) {
                yp6 yp6Var = (yp6) eVar;
                if ((z ? yp6Var.j() : yp6Var.B()) != null) {
                    vobVar.c(rectF.left);
                    vobVar.c(rectF.top);
                    vobVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = vobVar.b ? -1L : vobVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = zp6Var.fragmentView;
            SparseArray sparseArray2 = zp6Var.a;
            RectF rectF2 = zp6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = zp6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(zp6Var.getThemedColor(eyb.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((qsc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && itc.c(view3, zp6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < zp6Var.fragmentView.getMeasuredWidth()) {
                    yp6 yp6Var2 = (yp6) eVar2;
                    n55 j2 = z ? yp6Var2.j() : yp6Var2.B();
                    if (j2 != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        j2.J(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
