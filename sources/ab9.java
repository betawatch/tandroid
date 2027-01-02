// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ab9 {
    public final RenderNode a;
    public final n41 b;
    public final lcb c = new lcb();
    public long d = 0;
    public int e;
    public int f;

    public ab9(RenderNode renderNode, n41 n41Var) {
        this.a = renderNode;
        this.b = n41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        lcb lcbVar = this.c;
        lcbVar.a = 0L;
        int i = 0;
        lcbVar.b = false;
        n41 n41Var = this.b;
        boolean z = n41Var.b;
        dl6 dl6Var = (dl6) n41Var.c;
        int themedColor = dl6Var.getThemedColor(eve.X5);
        RectF rectF = dl6Var.c0;
        lcbVar.a(themedColor);
        lcbVar.b(yda.f());
        SparseArray sparseArray = dl6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((erf) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && vrf.c(view, dl6Var.b, rectF) && rectF.right > 0.0f && rectF.left < dl6Var.fragmentView.getMeasuredWidth()) {
                cl6 cl6Var = (cl6) eVar;
                if ((z ? cl6Var.e() : cl6Var.E()) != null) {
                    lcbVar.c(rectF.left);
                    lcbVar.c(rectF.top);
                    lcbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = lcbVar.b ? -1L : lcbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = dl6Var.fragmentView;
            SparseArray sparseArray2 = dl6Var.a;
            RectF rectF2 = dl6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = dl6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(dl6Var.getThemedColor(eve.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((erf) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && vrf.c(view3, dl6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < dl6Var.fragmentView.getMeasuredWidth()) {
                    cl6 cl6Var2 = (cl6) eVar2;
                    o25 e = z ? cl6Var2.e() : cl6Var2.E();
                    if (e != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        e.f(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
