// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jw3 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final byte d;
    public boolean e;
    public final RenderNode[] f;
    public long g;
    public final RectF h = new RectF();
    public final xwb i = new xwb();
    public final ArrayList j = new ArrayList();
    public int k;
    public int l;
    public Rect m;

    public jw3(boolean z) {
        boolean e = fk6.e(262144);
        this.a = e;
        this.c = true;
        this.d = (e || z) ? (byte) 1 : (byte) 8;
        this.b = z;
        this.f = new RenderNode[e ? 2 : 1];
        int i = 0;
        while (true) {
            RenderNode[] renderNodeArr = this.f;
            if (i >= renderNodeArr.length) {
                return;
            }
            renderNodeArr[i] = bx1.k();
            i++;
        }
    }

    public static float a(float f, float f2) {
        float f3 = (f > 0.0f ? (f * 0.57735f) + 0.5f : 0.0f) / f2;
        return Math.max(1.0f, f3 > 0.5f ? (f3 - 0.5f) / 0.57735f : 0.0f);
    }

    public final void b(Canvas canvas, int i) {
        if (!canvas.isHardwareAccelerated()) {
            wzb.a();
            return;
        }
        boolean z = this.a;
        if (!z && this.c) {
            canvas.drawRenderNode(this.f[0]);
            return;
        }
        if (i == -2) {
            canvas.drawRenderNode(this.f[!z ? 1 : 0]);
        } else if (i == -4) {
            canvas.drawRenderNode(this.f[0]);
        } else if (i == -3) {
            canvas.drawRenderNode(this.f[1]);
        }
    }

    public final void c(Canvas canvas, int i) {
        int i2;
        boolean z = this.a;
        if (!z && this.c) {
            i2 = 0;
        } else if (i == -2) {
            i2 = !z ? 1 : 0;
        } else if (i == -4) {
            i2 = 3;
        } else if (i != -3) {
            return;
        } else {
            i2 = 1;
        }
        for (int i3 = 0; i3 < this.k; i3++) {
            iw3 iw3Var = (iw3) this.j.get(i3);
            Rect rect = iw3Var.d;
            if (!canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom)) {
                canvas.save();
                Rect rect2 = iw3Var.d;
                canvas.translate(rect2.left, rect2.top);
                RenderNode d = d(i2, i3);
                if (!d.hasDisplayList()) {
                    this.e = true;
                }
                canvas.drawRenderNode(d);
                canvas.restore();
            }
        }
    }

    public final RenderNode d(int i, int i2) {
        hw3 hw3Var;
        iw3 iw3Var = (iw3) this.j.get(i2);
        if (!this.a || (hw3Var = iw3Var.c) == null) {
            return iw3Var.b.c[Math.min(i, r2.length - 1)];
        }
        if (i == 3) {
            return hw3Var.c[0];
        }
        if (i != 0) {
            return iw3Var.b.c[0];
        }
        return hw3Var.c[r2.length - 1];
    }

    public final void e(cu5 cu5Var, int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.k;
            ArrayList arrayList = this.j;
            if (i3 < i5) {
                iw3 iw3Var = (iw3) arrayList.get(i3);
                Rect rect = iw3Var.d;
                RectF rectF = this.h;
                rectF.set(rect);
                xwb xwbVar = this.i;
                xwbVar.a = 0L;
                xwbVar.b = false;
                cu5Var.a(xwbVar, rectF);
                boolean z = xwbVar.b;
                long j = z ? -1L : xwbVar.a;
                if (z || iw3Var.e != j || !iw3Var.a.hasDisplayList()) {
                    iw3Var.e = j;
                    if (this.m != null) {
                        wzb.a();
                        return;
                    }
                    iw3 iw3Var2 = (iw3) arrayList.get(i3);
                    Rect rect2 = iw3Var2.d;
                    this.m = rect2;
                    this.l = i3;
                    int width = rect2.width();
                    byte b = this.d;
                    int i6 = width / b;
                    int height = rect2.height() / b;
                    iw3Var2.a.setPosition(0, 0, i6, height);
                    RecordingCanvas beginRecording = iw3Var2.a.beginRecording(i6, height);
                    float f = 1.0f / b;
                    beginRecording.scale(f, f);
                    beginRecording.save();
                    beginRecording.translate(-rect.left, -rect.top);
                    cu5Var.e(beginRecording, rectF);
                    beginRecording.restore();
                    if (this.m == null) {
                        wzb.a();
                        return;
                    }
                    iw3 iw3Var3 = (iw3) arrayList.get(this.l);
                    iw3Var3.a.endRecording();
                    hw3 hw3Var = iw3Var3.b;
                    hw3 hw3Var2 = iw3Var3.c;
                    RenderNode renderNode = iw3Var3.a;
                    if (hw3Var2 != null) {
                        hw3Var2.a(renderNode);
                        hw3Var.a(hw3Var2.c[0]);
                    } else {
                        hw3Var.a(renderNode);
                    }
                    this.m = null;
                    i4++;
                }
                i3++;
            } else {
                if (i4 <= 0) {
                    return;
                }
                long r = l47.r(l47.r(0L, i), i2);
                int i7 = 0;
                boolean z2 = false;
                while (true) {
                    RenderNode[] renderNodeArr = this.f;
                    if (i7 >= renderNodeArr.length) {
                        break;
                    }
                    RenderNode renderNode2 = renderNodeArr[i7];
                    r = l47.r(r, renderNode2.getUniqueId());
                    for (int i8 = 0; i8 < this.k; i8++) {
                        iw3 iw3Var4 = (iw3) arrayList.get(i8);
                        RenderNode d = d(i7, i8);
                        Rect rect3 = iw3Var4.d;
                        r = l47.r(l47.r(l47.r(l47.r(l47.r(r, rect3.left), rect3.top), rect3.right), rect3.bottom), d.getUniqueId());
                    }
                    if (!renderNode2.hasDisplayList()) {
                        z2 = true;
                    }
                    i7++;
                }
                if (r == this.g && !z2) {
                    return;
                }
                this.g = r;
                int i9 = 0;
                while (true) {
                    RenderNode[] renderNodeArr2 = this.f;
                    if (i9 >= renderNodeArr2.length) {
                        return;
                    }
                    RenderNode renderNode3 = renderNodeArr2[i9];
                    renderNode3.setPosition(0, 0, i, i2);
                    RecordingCanvas beginRecording2 = renderNode3.beginRecording(i, i2);
                    for (int i10 = 0; i10 < this.k; i10++) {
                        iw3 iw3Var5 = (iw3) arrayList.get(i10);
                        beginRecording2.save();
                        Rect rect4 = iw3Var5.d;
                        beginRecording2.translate(rect4.left, rect4.top);
                        beginRecording2.drawRenderNode(d(i9, i10));
                        beginRecording2.restore();
                    }
                    renderNode3.endRecording();
                    i9++;
                }
            }
        }
    }

    public final void f(float f, float f2) {
        for (int i = 0; i < this.k; i++) {
            iw3 iw3Var = (iw3) this.j.get(i);
            iw3Var.b.b(f, f2);
            hw3 hw3Var = iw3Var.c;
            if (hw3Var != null) {
                hw3Var.b(f, f2);
            }
        }
    }

    public final void g(int i, ArrayList arrayList) {
        ArrayList arrayList2;
        this.k = i;
        while (true) {
            int i2 = this.k;
            arrayList2 = this.j;
            if (i2 <= arrayList2.size()) {
                break;
            } else {
                arrayList2.add(new iw3(this));
            }
        }
        for (int i3 = 0; i3 < this.k; i3++) {
            ((iw3) arrayList2.get(i3)).a((RectF) arrayList.get(i3));
        }
    }

    public final void h(l95 l95Var) {
        ArrayList arrayList;
        this.k = l95Var.b;
        while (true) {
            int i = this.k;
            arrayList = this.j;
            if (i <= arrayList.size()) {
                break;
            } else {
                arrayList.add(new iw3(this));
            }
        }
        for (int i2 = 0; i2 < this.k; i2++) {
            ((iw3) arrayList.get(i2)).a(l95Var.c(i2));
        }
    }
}
