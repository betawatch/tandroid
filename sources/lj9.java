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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class lj9 {
    public static ColorMatrixColorFilter f;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public Bitmap c;
    public final RadialProgress2 d;
    public x17 e;

    public lj9(ij9 ij9Var, ave aveVar) {
        this.a = new ImageReceiver(ij9Var);
        this.b = new ImageReceiver(ij9Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(ij9Var, aveVar);
        this.d = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        radialProgress2.setIcon(3, false, false);
    }

    public final void a() {
        String sb;
        TLRPC.Photo photo;
        dsb dsbVar;
        qnc qncVar;
        int abs;
        x17 x17Var = this.e;
        qnc qncVar2 = null;
        ImageReceiver imageReceiver = this.a;
        if (x17Var == null) {
            imageReceiver.e0(null);
            return;
        }
        int i = pm.q.x;
        String p = vd4.p(i, i, "_");
        StringBuilder sb2 = new StringBuilder();
        x17 x17Var2 = this.e;
        if (x17Var2 == null) {
            sb = "null";
        } else {
            String str = x17Var2.b ? "v" : x17Var2.c ? "a" : "p";
            if (x17Var2.e != null) {
                StringBuilder l = b50.l(str, ":local:");
                l.append(this.e.e);
                sb = l.toString();
            } else {
                long j = 0;
                if (x17Var2.b()) {
                    x17 x17Var3 = this.e;
                    dsb dsbVar2 = x17Var3.h;
                    if (dsbVar2 != null) {
                        j = dsbVar2.id;
                    } else {
                        TLRPC.Photo photo2 = x17Var3.g;
                        if (photo2 != null) {
                            j = photo2.id;
                        }
                    }
                }
                StringBuilder l2 = b50.l(str, ":");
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
        x17 x17Var4 = this.e;
        boolean z = x17Var4.b;
        String str2 = x17Var4.e;
        if (!z) {
            if (str2 != null) {
                imageReceiver.m0(x17Var4.l, x17Var4.m, true);
                imageReceiver.b0(vo5.g(this.e.e), p, null, null, null, 0);
                return;
            } else {
                if (!x17Var4.b() || (photo = this.e.g) == null) {
                    imageReceiver.e0(null);
                    return;
                }
                qnc y = sc4.y(photo.sizes, pm.b1(false), false, null, false);
                qnc y2 = sc4.y(this.e.g.sizes, 100, false, null, false);
                imageReceiver.m0(0, 0, false);
                imageReceiver.X(vo5.h(y, this.e.g), p, vo5.h(y2, this.e.g), p, null, 0L, null, this.e.g, 0);
                return;
            }
        }
        if (str2 != null) {
            imageReceiver.m0(0, 0, false);
            imageReceiver.W(vo5.o(this.e.e), "g", null, p, null, p, null, 0L, null, null, 0);
            return;
        }
        if (!x17Var4.b() || (dsbVar = this.e.h) == null) {
            imageReceiver.e0(null);
            return;
        }
        ArrayList<qnc> arrayList = dsbVar.thumbs;
        int b1 = pm.b1(false);
        if (arrayList == null) {
            qncVar = null;
        } else {
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            qncVar = null;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                qnc qncVar3 = arrayList.get(i3);
                if (!(qncVar3 instanceof znc) && !(qncVar3 instanceof tnc) && (abs = Math.abs(Math.max(qncVar3.w, qncVar3.h) - b1)) < i2) {
                    qncVar = qncVar3;
                    i2 = abs;
                }
            }
        }
        ArrayList<qnc> arrayList2 = this.e.h.thumbs;
        if (arrayList2 != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList2.size()) {
                    break;
                }
                if (arrayList2.get(i4) instanceof znc) {
                    qncVar2 = arrayList2.get(i4);
                    break;
                }
                i4++;
            }
        }
        imageReceiver.m0(0, 0, false);
        imageReceiver.W(vo5.b(this.e.h), "g", vo5.c(qncVar, this.e.h), p, vo5.c(qncVar2, this.e.h), p, null, 0L, null, this.e.h, 0);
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
        x17 x17Var = this.e;
        if (x17Var != null) {
            return x17Var.e != null || x17Var.b();
        }
        return false;
    }

    public final boolean d() {
        x17 x17Var = this.e;
        if (x17Var == null || x17Var.b || x17Var.b()) {
            return false;
        }
        int i = this.e.l;
        return i == 90 || i == 270;
    }
}
