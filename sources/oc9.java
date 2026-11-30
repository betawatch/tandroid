// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oc9 {
    public final RenderNode a;
    public final o31 b;
    public final hhb c = new hhb();
    public long d = 0;
    public int e;
    public int f;

    public oc9(RenderNode renderNode, o31 o31Var) {
        this.a = renderNode;
        this.b = o31Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        hhb hhbVar = this.c;
        hhbVar.a = 0L;
        int i = 0;
        hhbVar.b = false;
        o31 o31Var = this.b;
        boolean z = o31Var.b;
        kk6 kk6Var = (kk6) o31Var.c;
        int themedColor = kk6Var.getThemedColor(pqb.d6);
        RectF rectF = kk6Var.Z;
        hhbVar.a(themedColor);
        hhbVar.b(kha.f());
        SparseArray sparseArray = kk6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((xkc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && plc.c(view, kk6Var.b, rectF) && rectF.right > 0.0f && rectF.left < kk6Var.fragmentView.getMeasuredWidth()) {
                jk6 jk6Var = (jk6) eVar;
                if ((z ? jk6Var.j() : jk6Var.A()) != null) {
                    hhbVar.c(rectF.left);
                    hhbVar.c(rectF.top);
                    hhbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = hhbVar.b ? -1L : hhbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = kk6Var.fragmentView;
            SparseArray sparseArray2 = kk6Var.a;
            RectF rectF2 = kk6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = kk6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(kk6Var.getThemedColor(pqb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((xkc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && plc.c(view3, kk6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < kk6Var.fragmentView.getMeasuredWidth()) {
                    jk6 jk6Var2 = (jk6) eVar2;
                    o05 j2 = z ? jk6Var2.j() : jk6Var2.A();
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
