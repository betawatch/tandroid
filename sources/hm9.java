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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class hm9 {
    public static ColorMatrixColorFilter f;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public Bitmap c;
    public final RadialProgress2 d;
    public n27 e;

    public hm9(em9 em9Var, wqb wqbVar) {
        this.a = new ImageReceiver(em9Var);
        this.b = new ImageReceiver(em9Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(em9Var, wqbVar);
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
        n27 n27Var = this.e;
        TLRPC.PhotoSize photoSize2 = null;
        ImageReceiver imageReceiver = this.a;
        if (n27Var == null) {
            imageReceiver.g0(null);
            return;
        }
        int i = hm.q.x;
        String m = te4.m(i, i, "_");
        StringBuilder sb2 = new StringBuilder();
        n27 n27Var2 = this.e;
        if (n27Var2 == null) {
            sb = "null";
        } else {
            String str = n27Var2.b ? "v" : n27Var2.c ? "a" : "p";
            if (n27Var2.e != null) {
                StringBuilder l = b10.l(str, ":local:");
                l.append(this.e.e);
                sb = l.toString();
            } else {
                long j = 0;
                if (n27Var2.b()) {
                    n27 n27Var3 = this.e;
                    TLRPC.Document document2 = n27Var3.h;
                    if (document2 != null) {
                        j = document2.id;
                    } else {
                        TLRPC.Photo photo2 = n27Var3.g;
                        if (photo2 != null) {
                            j = photo2.id;
                        }
                    }
                }
                StringBuilder l2 = b10.l(str, ":");
                l2.append((int) this.e.a);
                l2.append(":");
                l2.append(j);
                sb = l2.toString();
            }
        }
        sb2.append(sb);
        sb2.append("@");
        sb2.append(m);
        if (sb2.toString().equals(null)) {
            return;
        }
        this.e.getClass();
        n27 n27Var4 = this.e;
        boolean z = n27Var4.b;
        String str2 = n27Var4.e;
        if (!z) {
            if (str2 != null) {
                imageReceiver.o0(n27Var4.l, n27Var4.m, true);
                imageReceiver.d0(ep5.g(this.e.e), m, null, null, null, 0);
                return;
            } else {
                if (!n27Var4.b() || (photo = this.e.g) == null) {
                    imageReceiver.g0(null);
                    return;
                }
                TLRPC.PhotoSize w = ad4.w(photo.sizes, hm.Y0(false), false, null, false);
                TLRPC.PhotoSize w2 = ad4.w(this.e.g.sizes, 100, false, null, false);
                imageReceiver.o0(0, 0, false);
                imageReceiver.Z(ep5.i(w, this.e.g), m, ep5.i(w2, this.e.g), m, null, 0L, null, this.e.g, 0);
                return;
            }
        }
        if (str2 != null) {
            imageReceiver.o0(0, 0, false);
            imageReceiver.Y(ep5.o(this.e.e), "g", null, m, null, m, null, 0L, null, null, 0);
            return;
        }
        if (!n27Var4.b() || (document = this.e.h) == null) {
            imageReceiver.g0(null);
            return;
        }
        ArrayList<TLRPC.PhotoSize> arrayList = document.thumbs;
        int Y0 = hm.Y0(false);
        if (arrayList == null) {
            photoSize = null;
        } else {
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            photoSize = null;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.PhotoSize photoSize3 = arrayList.get(i3);
                if (!(photoSize3 instanceof TLRPC.TL_photoStrippedSize) && !(photoSize3 instanceof TLRPC.TL_photoPathSize) && (abs = Math.abs(Math.max(photoSize3.w, photoSize3.h) - Y0)) < i2) {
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
        imageReceiver.Y(ep5.b(this.e.h), "g", ep5.c(photoSize, this.e.h), m, ep5.c(photoSize2, this.e.h), m, null, 0L, null, this.e.h, 0);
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
                    hm.l2(colorMatrix, 0.9f);
                    hm.i(colorMatrix, 0.6f);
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
        n27 n27Var = this.e;
        if (n27Var != null) {
            return n27Var.e != null || n27Var.b();
        }
        return false;
    }

    public final boolean d() {
        n27 n27Var = this.e;
        if (n27Var == null || n27Var.b || n27Var.b()) {
            return false;
        }
        int i = this.e.l;
        return i == 90 || i == 270;
    }
}
