// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class af9 {
    public final RenderNode a;
    public final z31 b;
    public final ujb c = new ujb();
    public long d = 0;
    public int e;
    public int f;

    public af9(RenderNode renderNode, z31 z31Var) {
        this.a = renderNode;
        this.b = z31Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        ujb ujbVar = this.c;
        ujbVar.a = 0L;
        int i = 0;
        ujbVar.b = false;
        z31 z31Var = this.b;
        boolean z = z31Var.b;
        lm6 lm6Var = (lm6) z31Var.c;
        int themedColor = lm6Var.getThemedColor(etb.d6);
        RectF rectF = lm6Var.Z;
        ujbVar.a(themedColor);
        ujbVar.b(wja.f());
        SparseArray sparseArray = lm6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((mnc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && eoc.c(view, lm6Var.b, rectF) && rectF.right > 0.0f && rectF.left < lm6Var.fragmentView.getMeasuredWidth()) {
                km6 km6Var = (km6) eVar;
                if ((z ? km6Var.j() : km6Var.A()) != null) {
                    ujbVar.c(rectF.left);
                    ujbVar.c(rectF.top);
                    ujbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = ujbVar.b ? -1L : ujbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = lm6Var.fragmentView;
            SparseArray sparseArray2 = lm6Var.a;
            RectF rectF2 = lm6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = lm6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(lm6Var.getThemedColor(etb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((mnc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && eoc.c(view3, lm6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < lm6Var.fragmentView.getMeasuredWidth()) {
                    km6 km6Var2 = (km6) eVar2;
                    g25 j2 = z ? km6Var2.j() : km6Var2.A();
                    if (j2 != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        j2.e(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
