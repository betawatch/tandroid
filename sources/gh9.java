// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gh9 {
    public final RenderNode a;
    public final r41 b;
    public final imb c = new imb();
    public long d = 0;
    public int e;
    public int f;

    public gh9(RenderNode renderNode, r41 r41Var) {
        this.a = renderNode;
        this.b = r41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        imb imbVar = this.c;
        imbVar.a = 0L;
        int i = 0;
        imbVar.b = false;
        r41 r41Var = this.b;
        boolean z = r41Var.b;
        wn6 wn6Var = (wn6) r41Var.c;
        int themedColor = wn6Var.getThemedColor(svb.d6);
        RectF rectF = wn6Var.Z;
        imbVar.a(themedColor);
        imbVar.b(fma.f());
        SparseArray sparseArray = wn6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((dqc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && wqc.c(view, wn6Var.b, rectF) && rectF.right > 0.0f && rectF.left < wn6Var.fragmentView.getMeasuredWidth()) {
                vn6 vn6Var = (vn6) eVar;
                if ((z ? vn6Var.j() : vn6Var.B()) != null) {
                    imbVar.c(rectF.left);
                    imbVar.c(rectF.top);
                    imbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = imbVar.b ? -1L : imbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = wn6Var.fragmentView;
            SparseArray sparseArray2 = wn6Var.a;
            RectF rectF2 = wn6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = wn6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(wn6Var.getThemedColor(svb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((dqc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && wqc.c(view3, wn6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < wn6Var.fragmentView.getMeasuredWidth()) {
                    vn6 vn6Var2 = (vn6) eVar2;
                    q35 j2 = z ? vn6Var2.j() : vn6Var2.B();
                    if (j2 != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        j2.B(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
