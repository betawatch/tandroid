// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qf9 {
    public final RenderNode a;
    public final m41 b;
    public final nkb c = new nkb();
    public long d = 0;
    public int e;
    public int f;

    public qf9(RenderNode renderNode, m41 m41Var) {
        this.a = renderNode;
        this.b = m41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        nkb nkbVar = this.c;
        nkbVar.a = 0L;
        int i = 0;
        nkbVar.b = false;
        m41 m41Var = this.b;
        boolean z = m41Var.b;
        gn6 gn6Var = (gn6) m41Var.c;
        int themedColor = gn6Var.getThemedColor(wtb.d6);
        RectF rectF = gn6Var.Z;
        nkbVar.a(themedColor);
        nkbVar.b(mka.f());
        SparseArray sparseArray = gn6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((hoc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && zoc.c(view, gn6Var.b, rectF) && rectF.right > 0.0f && rectF.left < gn6Var.fragmentView.getMeasuredWidth()) {
                fn6 fn6Var = (fn6) eVar;
                if ((z ? fn6Var.j() : fn6Var.A()) != null) {
                    nkbVar.c(rectF.left);
                    nkbVar.c(rectF.top);
                    nkbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = nkbVar.b ? -1L : nkbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = gn6Var.fragmentView;
            SparseArray sparseArray2 = gn6Var.a;
            RectF rectF2 = gn6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = gn6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(gn6Var.getThemedColor(wtb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((hoc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && zoc.c(view3, gn6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < gn6Var.fragmentView.getMeasuredWidth()) {
                    fn6 fn6Var2 = (fn6) eVar2;
                    c35 j2 = z ? fn6Var2.j() : fn6Var2.A();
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
