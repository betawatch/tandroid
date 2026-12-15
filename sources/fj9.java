// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fj9 {
    public final RenderNode a;
    public final w41 b;
    public final sob c = new sob();
    public long d = 0;
    public int e;
    public int f;

    public fj9(RenderNode renderNode, w41 w41Var) {
        this.a = renderNode;
        this.b = w41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        sob sobVar = this.c;
        sobVar.a = 0L;
        int i = 0;
        sobVar.b = false;
        w41 w41Var = this.b;
        boolean z = w41Var.b;
        yp6 yp6Var = (yp6) w41Var.c;
        int themedColor = yp6Var.getThemedColor(cyb.X5);
        RectF rectF = yp6Var.Z;
        sobVar.a(themedColor);
        sobVar.b(goa.f());
        SparseArray sparseArray = yp6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((osc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && gtc.c(view, yp6Var.b, rectF) && rectF.right > 0.0f && rectF.left < yp6Var.fragmentView.getMeasuredWidth()) {
                xp6 xp6Var = (xp6) eVar;
                if ((z ? xp6Var.j() : xp6Var.B()) != null) {
                    sobVar.c(rectF.left);
                    sobVar.c(rectF.top);
                    sobVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = sobVar.b ? -1L : sobVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = yp6Var.fragmentView;
            SparseArray sparseArray2 = yp6Var.a;
            RectF rectF2 = yp6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = yp6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(yp6Var.getThemedColor(cyb.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((osc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && gtc.c(view3, yp6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < yp6Var.fragmentView.getMeasuredWidth()) {
                    xp6 xp6Var2 = (xp6) eVar2;
                    m55 j2 = z ? xp6Var2.j() : xp6Var2.B();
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
