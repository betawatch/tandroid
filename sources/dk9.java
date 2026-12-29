// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dk9 {
    public final RenderNode a;
    public final f51 b;
    public final epb c = new epb();
    public long d = 0;
    public int e;
    public int f;

    public dk9(RenderNode renderNode, f51 f51Var) {
        this.a = renderNode;
        this.b = f51Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        epb epbVar = this.c;
        epbVar.a = 0L;
        int i = 0;
        epbVar.b = false;
        f51 f51Var = this.b;
        boolean z = f51Var.b;
        yq6 yq6Var = (yq6) f51Var.c;
        int themedColor = yq6Var.getThemedColor(yle.X5);
        RectF rectF = yq6Var.c0;
        epbVar.a(themedColor);
        epbVar.b(apa.f());
        SparseArray sparseArray = yq6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((bjf) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && tjf.c(view, yq6Var.b, rectF) && rectF.right > 0.0f && rectF.left < yq6Var.fragmentView.getMeasuredWidth()) {
                xq6 xq6Var = (xq6) eVar;
                if ((z ? xq6Var.k() : xq6Var.F()) != null) {
                    epbVar.c(rectF.left);
                    epbVar.c(rectF.top);
                    epbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = epbVar.b ? -1L : epbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = yq6Var.fragmentView;
            SparseArray sparseArray2 = yq6Var.a;
            RectF rectF2 = yq6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = yq6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(yq6Var.getThemedColor(yle.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((bjf) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && tjf.c(view3, yq6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < yq6Var.fragmentView.getMeasuredWidth()) {
                    xq6 xq6Var2 = (xq6) eVar2;
                    e75 k = z ? xq6Var2.k() : xq6Var2.F();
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
