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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class hu9 {
    public static ColorMatrixColorFilter f;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public Bitmap c;
    public final RadialProgress2 d;
    public a87 e;

    public hu9(eu9 eu9Var, k0c k0cVar) {
        this.a = new ImageReceiver(eu9Var);
        this.b = new ImageReceiver(eu9Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(eu9Var, k0cVar);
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
        a87 a87Var = this.e;
        TLRPC.PhotoSize photoSize2 = null;
        ImageReceiver imageReceiver = this.a;
        if (a87Var == null) {
            imageReceiver.e0(null);
            return;
        }
        int i = bm.q.x;
        String m = ho4.m(i, i, "_");
        StringBuilder sb2 = new StringBuilder();
        a87 a87Var2 = this.e;
        if (a87Var2 == null) {
            sb = "null";
        } else {
            String str = a87Var2.b ? "v" : a87Var2.c ? "a" : "p";
            if (a87Var2.e != null) {
                StringBuilder m2 = o40.m(str, ":local:");
                m2.append(this.e.e);
                sb = m2.toString();
            } else {
                long j = 0;
                if (a87Var2.b()) {
                    a87 a87Var3 = this.e;
                    TLRPC.Document document2 = a87Var3.h;
                    if (document2 != null) {
                        j = document2.id;
                    } else {
                        TLRPC.Photo photo2 = a87Var3.g;
                        if (photo2 != null) {
                            j = photo2.id;
                        }
                    }
                }
                StringBuilder m3 = o40.m(str, ":");
                m3.append((int) this.e.a);
                m3.append(":");
                m3.append(j);
                sb = m3.toString();
            }
        }
        sb2.append(sb);
        sb2.append("@");
        sb2.append(m);
        if (sb2.toString().equals(null)) {
            return;
        }
        this.e.getClass();
        a87 a87Var4 = this.e;
        boolean z = a87Var4.b;
        String str2 = a87Var4.e;
        if (!z) {
            if (str2 != null) {
                imageReceiver.m0(a87Var4.l, a87Var4.m, true);
                imageReceiver.b0(gu5.g(this.e.e), m, null, null, null, 0);
                return;
            } else {
                if (!a87Var4.b() || (photo = this.e.g) == null) {
                    imageReceiver.e0(null);
                    return;
                }
                TLRPC.PhotoSize y = uf4.y(photo.sizes, bm.b1(false), false, null, false);
                TLRPC.PhotoSize y2 = uf4.y(this.e.g.sizes, 100, false, null, false);
                imageReceiver.m0(0, 0, false);
                imageReceiver.X(gu5.i(y, this.e.g), m, gu5.i(y2, this.e.g), m, null, 0L, null, this.e.g, 0);
                return;
            }
        }
        if (str2 != null) {
            imageReceiver.m0(0, 0, false);
            imageReceiver.W(gu5.o(this.e.e), "g", null, m, null, m, null, 0L, null, null, 0);
            return;
        }
        if (!a87Var4.b() || (document = this.e.h) == null) {
            imageReceiver.e0(null);
            return;
        }
        ArrayList<TLRPC.PhotoSize> arrayList = document.thumbs;
        int b1 = bm.b1(false);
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
        imageReceiver.W(gu5.b(this.e.h), "g", gu5.c(photoSize, this.e.h), m, gu5.c(photoSize2, this.e.h), m, null, 0L, null, this.e.h, 0);
    }

    public final boolean b() {
        ImageReceiver imageReceiver;
        Bitmap m;
        if (c() && (m = (imageReceiver = this.a).m()) != null && !m.isRecycled()) {
            ImageReceiver imageReceiver2 = this.b;
            if ((imageReceiver2.m() == null || imageReceiver.l() == null) && (m != this.c || imageReceiver2.m() == null)) {
                this.c = m;
                imageReceiver2.d0(Utilities.D(m, false));
                ColorMatrixColorFilter colorMatrixColorFilter = f;
                if (colorMatrixColorFilter == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    bm.p2(colorMatrix, 0.9f);
                    bm.i(colorMatrix, 0.6f);
                    ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                    f = colorMatrixColorFilter2;
                    colorMatrixColorFilter = colorMatrixColorFilter2;
                }
                imageReceiver2.o1 = colorMatrixColorFilter;
            }
            if (imageReceiver2.m() != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        a87 a87Var = this.e;
        if (a87Var != null) {
            return a87Var.e != null || a87Var.b();
        }
        return false;
    }

    public final boolean d() {
        a87 a87Var = this.e;
        if (a87Var == null || a87Var.b || a87Var.b()) {
            return false;
        }
        int i = this.e.l;
        return i == 90 || i == 270;
    }
}
