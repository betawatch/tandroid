// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rq9 {
    public final RenderNode a;
    public final g61 b;
    public final mxb c = new mxb();
    public long d = 0;
    public int e;
    public int f;

    public rq9(RenderNode renderNode, g61 g61Var) {
        this.a = renderNode;
        this.b = g61Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        mxb mxbVar = this.c;
        mxbVar.a = 0L;
        int i = 0;
        mxbVar.b = false;
        g61 g61Var = this.b;
        boolean z = g61Var.b;
        jw6 jw6Var = (jw6) g61Var.c;
        int themedColor = jw6Var.getThemedColor(fqd.X5);
        RectF rectF = jw6Var.c0;
        mxbVar.a(themedColor);
        mxbVar.b(pwa.f());
        SparseArray sparseArray = jw6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((bne) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && tne.c(view, jw6Var.b, rectF) && rectF.right > 0.0f && rectF.left < jw6Var.fragmentView.getMeasuredWidth()) {
                iw6 iw6Var = (iw6) eVar;
                if ((z ? iw6Var.k() : iw6Var.E()) != null) {
                    mxbVar.c(rectF.left);
                    mxbVar.c(rectF.top);
                    mxbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = mxbVar.b ? -1L : mxbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = jw6Var.fragmentView;
            SparseArray sparseArray2 = jw6Var.a;
            RectF rectF2 = jw6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = jw6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(jw6Var.getThemedColor(fqd.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((bne) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && tne.c(view3, jw6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < jw6Var.fragmentView.getMeasuredWidth()) {
                    iw6 iw6Var2 = (iw6) eVar2;
                    eb5 k = z ? iw6Var2.k() : iw6Var2.E();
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
