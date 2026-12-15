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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class gs9 {
    public static ColorMatrixColorFilter f;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public Bitmap c;
    public final RadialProgress2 d;
    public r67 e;

    public gs9(ds9 ds9Var, rxb rxbVar) {
        this.a = new ImageReceiver(ds9Var);
        this.b = new ImageReceiver(ds9Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(ds9Var, rxbVar);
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
        r67 r67Var = this.e;
        TLRPC.PhotoSize photoSize2 = null;
        ImageReceiver imageReceiver = this.a;
        if (r67Var == null) {
            imageReceiver.g0(null);
            return;
        }
        int i = bm.q.x;
        String m = go4.m(i, i, "_");
        StringBuilder sb2 = new StringBuilder();
        r67 r67Var2 = this.e;
        if (r67Var2 == null) {
            sb = "null";
        } else {
            String str = r67Var2.b ? "v" : r67Var2.c ? "a" : "p";
            if (r67Var2.e != null) {
                StringBuilder m2 = o40.m(str, ":local:");
                m2.append(this.e.e);
                sb = m2.toString();
            } else {
                long j = 0;
                if (r67Var2.b()) {
                    r67 r67Var3 = this.e;
                    TLRPC.Document document2 = r67Var3.h;
                    if (document2 != null) {
                        j = document2.id;
                    } else {
                        TLRPC.Photo photo2 = r67Var3.g;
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
        r67 r67Var4 = this.e;
        boolean z = r67Var4.b;
        String str2 = r67Var4.e;
        if (!z) {
            if (str2 != null) {
                imageReceiver.o0(r67Var4.l, r67Var4.m, true);
                imageReceiver.d0(qt5.g(this.e.e), m, null, null, null, 0);
                return;
            } else {
                if (!r67Var4.b() || (photo = this.e.g) == null) {
                    imageReceiver.g0(null);
                    return;
                }
                TLRPC.PhotoSize x = uf4.x(photo.sizes, bm.a1(false), false, null, false);
                TLRPC.PhotoSize x2 = uf4.x(this.e.g.sizes, 100, false, null, false);
                imageReceiver.o0(0, 0, false);
                imageReceiver.Z(qt5.i(x, this.e.g), m, qt5.i(x2, this.e.g), m, null, 0L, null, this.e.g, 0);
                return;
            }
        }
        if (str2 != null) {
            imageReceiver.o0(0, 0, false);
            imageReceiver.Y(qt5.o(this.e.e), "g", null, m, null, m, null, 0L, null, null, 0);
            return;
        }
        if (!r67Var4.b() || (document = this.e.h) == null) {
            imageReceiver.g0(null);
            return;
        }
        ArrayList<TLRPC.PhotoSize> arrayList = document.thumbs;
        int a1 = bm.a1(false);
        if (arrayList == null) {
            photoSize = null;
        } else {
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            photoSize = null;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.PhotoSize photoSize3 = arrayList.get(i3);
                if (!(photoSize3 instanceof TLRPC.TL_photoStrippedSize) && !(photoSize3 instanceof TLRPC.TL_photoPathSize) && (abs = Math.abs(Math.max(photoSize3.w, photoSize3.h) - a1)) < i2) {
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
        imageReceiver.o0(0, 0, false);
        imageReceiver.Y(qt5.b(this.e.h), "g", qt5.c(photoSize, this.e.h), m, qt5.c(photoSize2, this.e.h), m, null, 0L, null, this.e.h, 0);
    }

    public final boolean b() {
        ImageReceiver imageReceiver;
        Bitmap n;
        if (c() && (n = (imageReceiver = this.a).n()) != null && !n.isRecycled()) {
            ImageReceiver imageReceiver2 = this.b;
            if ((imageReceiver2.n() == null || imageReceiver.m() == null) && (n != this.c || imageReceiver2.n() == null)) {
                this.c = n;
                imageReceiver2.f0(Utilities.D(n, false));
                ColorMatrixColorFilter colorMatrixColorFilter = f;
                if (colorMatrixColorFilter == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    bm.o2(colorMatrix, 0.9f);
                    bm.i(colorMatrix, 0.6f);
                    ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                    f = colorMatrixColorFilter2;
                    colorMatrixColorFilter = colorMatrixColorFilter2;
                }
                imageReceiver2.p1 = colorMatrixColorFilter;
            }
            if (imageReceiver2.n() != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        r67 r67Var = this.e;
        if (r67Var != null) {
            return r67Var.e != null || r67Var.b();
        }
        return false;
    }

    public final boolean d() {
        r67 r67Var = this.e;
        if (r67Var == null || r67Var.b || r67Var.b()) {
            return false;
        }
        int i = this.e.l;
        return i == 90 || i == 270;
    }
}
