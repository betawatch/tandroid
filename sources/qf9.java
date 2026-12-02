// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qf9 {
    public final RenderNode a;
    public final l41 b;
    public final nkb c = new nkb();
    public long d = 0;
    public int e;
    public int f;

    public qf9(RenderNode renderNode, l41 l41Var) {
        this.a = renderNode;
        this.b = l41Var;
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
        l41 l41Var = this.b;
        boolean z = l41Var.b;
        fn6 fn6Var = (fn6) l41Var.c;
        int themedColor = fn6Var.getThemedColor(xtb.d6);
        RectF rectF = fn6Var.Z;
        nkbVar.a(themedColor);
        nkbVar.b(mka.f());
        SparseArray sparseArray = fn6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((hoc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && zoc.c(view, fn6Var.b, rectF) && rectF.right > 0.0f && rectF.left < fn6Var.fragmentView.getMeasuredWidth()) {
                en6 en6Var = (en6) eVar;
                if ((z ? en6Var.j() : en6Var.A()) != null) {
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
            View view2 = fn6Var.fragmentView;
            SparseArray sparseArray2 = fn6Var.a;
            RectF rectF2 = fn6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = fn6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(fn6Var.getThemedColor(xtb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((hoc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && zoc.c(view3, fn6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < fn6Var.fragmentView.getMeasuredWidth()) {
                    en6 en6Var2 = (en6) eVar2;
                    b35 j2 = z ? en6Var2.j() : en6Var2.A();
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
