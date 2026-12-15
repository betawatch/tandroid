// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cj9 {
    public final RenderNode a;
    public final w41 b;
    public final lob c = new lob();
    public long d = 0;
    public int e;
    public int f;

    public cj9(RenderNode renderNode, w41 w41Var) {
        this.a = renderNode;
        this.b = w41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        lob lobVar = this.c;
        lobVar.a = 0L;
        int i = 0;
        lobVar.b = false;
        w41 w41Var = this.b;
        boolean z = w41Var.b;
        wp6 wp6Var = (wp6) w41Var.c;
        int themedColor = wp6Var.getThemedColor(vxb.X5);
        RectF rectF = wp6Var.Z;
        lobVar.a(themedColor);
        lobVar.b(doa.f());
        SparseArray sparseArray = wp6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((gsc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && ysc.c(view, wp6Var.b, rectF) && rectF.right > 0.0f && rectF.left < wp6Var.fragmentView.getMeasuredWidth()) {
                vp6 vp6Var = (vp6) eVar;
                if ((z ? vp6Var.j() : vp6Var.B()) != null) {
                    lobVar.c(rectF.left);
                    lobVar.c(rectF.top);
                    lobVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = lobVar.b ? -1L : lobVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = wp6Var.fragmentView;
            SparseArray sparseArray2 = wp6Var.a;
            RectF rectF2 = wp6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = wp6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(wp6Var.getThemedColor(vxb.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((gsc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && ysc.c(view3, wp6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < wp6Var.fragmentView.getMeasuredWidth()) {
                    vp6 vp6Var2 = (vp6) eVar2;
                    k55 j2 = z ? vp6Var2.j() : vp6Var2.B();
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
