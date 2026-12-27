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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class uz9 {
    public static ColorMatrixColorFilter f;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public Bitmap c;
    public final RadialProgress2 d;
    public ed7 e;

    public uz9(rz9 rz9Var, bqd bqdVar) {
        this.a = new ImageReceiver(rz9Var);
        this.b = new ImageReceiver(rz9Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(rz9Var, bqdVar);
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
        ed7 ed7Var = this.e;
        TLRPC.PhotoSize photoSize2 = null;
        ImageReceiver imageReceiver = this.a;
        if (ed7Var == null) {
            imageReceiver.f0(null);
            return;
        }
        int i = an.q.x;
        String o = jl4.o(i, i, "_");
        StringBuilder sb2 = new StringBuilder();
        ed7 ed7Var2 = this.e;
        if (ed7Var2 == null) {
            sb = "null";
        } else {
            String str = ed7Var2.b ? "v" : ed7Var2.c ? "a" : "p";
            if (ed7Var2.e != null) {
                StringBuilder l = w50.l(str, ":local:");
                l.append(this.e.e);
                sb = l.toString();
            } else {
                long j = 0;
                if (ed7Var2.b()) {
                    ed7 ed7Var3 = this.e;
                    TLRPC.Document document2 = ed7Var3.h;
                    if (document2 != null) {
                        j = document2.id;
                    } else {
                        TLRPC.Photo photo2 = ed7Var3.g;
                        if (photo2 != null) {
                            j = photo2.id;
                        }
                    }
                }
                StringBuilder l2 = w50.l(str, ":");
                l2.append((int) this.e.a);
                l2.append(":");
                l2.append(j);
                sb = l2.toString();
            }
        }
        sb2.append(sb);
        sb2.append("@");
        sb2.append(o);
        if (sb2.toString().equals(null)) {
            return;
        }
        this.e.getClass();
        ed7 ed7Var4 = this.e;
        boolean z = ed7Var4.b;
        String str2 = ed7Var4.e;
        if (!z) {
            if (str2 != null) {
                imageReceiver.n0(ed7Var4.l, ed7Var4.m, true);
                imageReceiver.c0(mz5.g(this.e.e), o, null, null, null, 0);
                return;
            } else {
                if (!ed7Var4.b() || (photo = this.e.g) == null) {
                    imageReceiver.f0(null);
                    return;
                }
                TLRPC.PhotoSize y = gk4.y(photo.sizes, an.b1(false), false, null, false);
                TLRPC.PhotoSize y2 = gk4.y(this.e.g.sizes, 100, false, null, false);
                imageReceiver.n0(0, 0, false);
                imageReceiver.Y(mz5.i(y, this.e.g), o, mz5.i(y2, this.e.g), o, null, 0L, null, this.e.g, 0);
                return;
            }
        }
        if (str2 != null) {
            imageReceiver.n0(0, 0, false);
            imageReceiver.X(mz5.o(this.e.e), "g", null, o, null, o, null, 0L, null, null, 0);
            return;
        }
        if (!ed7Var4.b() || (document = this.e.h) == null) {
            imageReceiver.f0(null);
            return;
        }
        ArrayList<TLRPC.PhotoSize> arrayList = document.thumbs;
        int b1 = an.b1(false);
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
        imageReceiver.n0(0, 0, false);
        imageReceiver.X(mz5.b(this.e.h), "g", mz5.c(photoSize, this.e.h), o, mz5.c(photoSize2, this.e.h), o, null, 0L, null, this.e.h, 0);
    }

    public final boolean b() {
        ImageReceiver imageReceiver;
        Bitmap m;
        if (c() && (m = (imageReceiver = this.a).m()) != null && !m.isRecycled()) {
            ImageReceiver imageReceiver2 = this.b;
            if ((imageReceiver2.m() == null || imageReceiver.l() == null) && (m != this.c || imageReceiver2.m() == null)) {
                this.c = m;
                imageReceiver2.e0(Utilities.D(m, false));
                ColorMatrixColorFilter colorMatrixColorFilter = f;
                if (colorMatrixColorFilter == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    an.p2(colorMatrix, 0.9f);
                    an.i(colorMatrix, 0.6f);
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
        ed7 ed7Var = this.e;
        if (ed7Var != null) {
            return ed7Var.e != null || ed7Var.b();
        }
        return false;
    }

    public final boolean d() {
        ed7 ed7Var = this.e;
        if (ed7Var == null || ed7Var.b || ed7Var.b()) {
            return false;
        }
        int i = this.e.l;
        return i == 90 || i == 270;
    }
}
