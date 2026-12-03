// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pf9 {
    public final RenderNode a;
    public final l41 b;
    public final mkb c = new mkb();
    public long d = 0;
    public int e;
    public int f;

    public pf9(RenderNode renderNode, l41 l41Var) {
        this.a = renderNode;
        this.b = l41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        mkb mkbVar = this.c;
        mkbVar.a = 0L;
        int i = 0;
        mkbVar.b = false;
        l41 l41Var = this.b;
        boolean z = l41Var.b;
        en6 en6Var = (en6) l41Var.c;
        int themedColor = en6Var.getThemedColor(wtb.d6);
        RectF rectF = en6Var.Z;
        mkbVar.a(themedColor);
        mkbVar.b(lka.f());
        SparseArray sparseArray = en6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((goc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && yoc.c(view, en6Var.b, rectF) && rectF.right > 0.0f && rectF.left < en6Var.fragmentView.getMeasuredWidth()) {
                dn6 dn6Var = (dn6) eVar;
                if ((z ? dn6Var.j() : dn6Var.A()) != null) {
                    mkbVar.c(rectF.left);
                    mkbVar.c(rectF.top);
                    mkbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = mkbVar.b ? -1L : mkbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = en6Var.fragmentView;
            SparseArray sparseArray2 = en6Var.a;
            RectF rectF2 = en6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = en6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(en6Var.getThemedColor(wtb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((goc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && yoc.c(view3, en6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < en6Var.fragmentView.getMeasuredWidth()) {
                    dn6 dn6Var2 = (dn6) eVar2;
                    a35 j2 = z ? dn6Var2.j() : dn6Var2.A();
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
