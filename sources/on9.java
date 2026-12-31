// default package

import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class on9 {
    public static ColorMatrixColorFilter f;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public Bitmap c;
    public final RadialProgress2 d;
    public f47 e;

    public on9(ln9 ln9Var, wue wueVar) {
        this.a = new ImageReceiver(ln9Var);
        this.b = new ImageReceiver(ln9Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(ln9Var, wueVar);
        this.d = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        radialProgress2.setIcon(3, false, false);
    }

    public final void a() {
        String sb;
        TLRPC.Photo photo;
        TLRPC.Document document;
        TLRPC.PhotoSize photoSize;
        int abs;
        f47 f47Var = this.e;
        TLRPC.PhotoSize photoSize2 = null;
        ImageReceiver imageReceiver = this.a;
        if (f47Var == null) {
            imageReceiver.e0(null);
            return;
        }
        int i = pm.q.x;
        String p = of4.p(i, i, "_");
        StringBuilder sb2 = new StringBuilder();
        f47 f47Var2 = this.e;
        if (f47Var2 == null) {
            sb = "null";
        } else {
            String str = f47Var2.b ? "v" : f47Var2.c ? "a" : "p";
            if (f47Var2.e != null) {
                StringBuilder l = c50.l(str, ":local:");
                l.append(this.e.e);
                sb = l.toString();
            } else {
                long j = 0;
                if (f47Var2.b()) {
                    f47 f47Var3 = this.e;
                    TLRPC.Document document2 = f47Var3.h;
                    if (document2 != null) {
                        j = document2.id;
                    } else {
                        TLRPC.Photo photo2 = f47Var3.g;
                        if (photo2 != null) {
                            j = photo2.id;
                        }
                    }
                }
                StringBuilder l2 = c50.l(str, ":");
                l2.append((int) this.e.a);
                l2.append(":");
                l2.append(j);
                sb = l2.toString();
            }
        }
        sb2.append(sb);
        sb2.append("@");
        sb2.append(p);
        if (sb2.toString().equals(null)) {
            return;
        }
        this.e.getClass();
        f47 f47Var4 = this.e;
        boolean z = f47Var4.b;
        String str2 = f47Var4.e;
        if (!z) {
            if (str2 != null) {
                imageReceiver.m0(f47Var4.l, f47Var4.m, true);
                imageReceiver.b0(tq5.g(this.e.e), p, null, null, null, 0);
                return;
            } else {
                if (!f47Var4.b() || (photo = this.e.g) == null) {
                    imageReceiver.e0(null);
                    return;
                }
                TLRPC.PhotoSize y = le4.y(photo.sizes, pm.b1(false), false, null, false);
                TLRPC.PhotoSize y2 = le4.y(this.e.g.sizes, 100, false, null, false);
                imageReceiver.m0(0, 0, false);
                imageReceiver.X(tq5.j(y, this.e.g), p, tq5.j(y2, this.e.g), p, null, 0L, null, this.e.g, 0);
                return;
            }
        }
        if (str2 != null) {
            imageReceiver.m0(0, 0, false);
            imageReceiver.W(tq5.o(this.e.e), "g", null, p, null, p, null, 0L, null, null, 0);
            return;
        }
        if (!f47Var4.b() || (document = this.e.h) == null) {
            imageReceiver.e0(null);
            return;
        }
        ArrayList<TLRPC.PhotoSize> arrayList = document.thumbs;
        int b1 = pm.b1(false);
        if (arrayList == null) {
            photoSize = null;
        } else {
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            photoSize = null;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.PhotoSize photoSize3 = arrayList.get(i3);
                if (!(photoSize3 instanceof TLRPC.TL_photoStrippedSize) && !(photoSize3 instanceof TLRPC.TL_photoPathSize) && (abs = Math.abs(Math.max(photoSize3.w, photoSize3.h) - b1)) < i2) {
                    photoSize = photoSize3;
                    i2 = abs;
                }
            }
        }
        ArrayList<TLRPC.PhotoSize> arrayList2 = this.e.h.thumbs;
        if (arrayList2 != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList2.size()) {
                    break;
                }
                if (arrayList2.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                    photoSize2 = arrayList2.get(i4);
                    break;
                }
                i4++;
            }
        }
        imageReceiver.m0(0, 0, false);
        imageReceiver.W(tq5.c(this.e.h), "g", tq5.d(photoSize, this.e.h), p, tq5.d(photoSize2, this.e.h), p, null, 0L, null, this.e.h, 0);
    }

    public final boolean b() {
        ImageReceiver imageReceiver;
        Bitmap m;
        if (c() && (m = (imageReceiver = this.a).m()) != null && !m.isRecycled()) {
            ImageReceiver imageReceiver2 = this.b;
            if ((imageReceiver2.m() == null || imageReceiver.l() == null) && (m != this.c || imageReceiver2.m() == null)) {
                this.c = m;
                imageReceiver2.d0(Utilities.E(m, false));
                ColorMatrixColorFilter colorMatrixColorFilter = f;
                if (colorMatrixColorFilter == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    pm.p2(colorMatrix, 0.9f);
                    pm.i(colorMatrix, 0.6f);
                    ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                    f = colorMatrixColorFilter2;
                    colorMatrixColorFilter = colorMatrixColorFilter2;
                }
                imageReceiver2.r1 = colorMatrixColorFilter;
            }
            if (imageReceiver2.m() != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        f47 f47Var = this.e;
        if (f47Var != null) {
            return f47Var.e != null || f47Var.b();
        }
        return false;
    }

    public final boolean d() {
        f47 f47Var = this.e;
        if (f47Var == null || f47Var.b || f47Var.b()) {
            return false;
        }
        int i = this.e.l;
        return i == 90 || i == 270;
    }
}
