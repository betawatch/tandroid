// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k94 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new k94());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        boolean z2;
        dsb dsbVar;
        TLRPC.Photo photo;
        boolean z3;
        vo5 vo5Var;
        int i;
        o94 o94Var = (o94) view;
        o94Var.Q = z;
        Bitmap bitmap = null;
        o94Var.setHost(ogfVar instanceof m94 ? (m94) ogfVar : null);
        o94Var.setScrimHidden(false);
        o94Var.setAlpha(1.0f);
        o94Var.setCollapse(0.0f);
        fo7 fo7Var = (fo7) zefVar.H;
        n94 n94Var = (n94) zefVar.I;
        ImageReceiver imageReceiver = o94Var.b;
        boolean z4 = o94Var.M == fo7Var;
        o94Var.M = fo7Var;
        o94Var.N = n94Var;
        if (!z4) {
            zvc zvcVar = fo7Var.b;
            md0 md0Var = new md0((ave) null);
            md0Var.j(fo7Var.a, fo7Var.c, null, null);
            TLRPC.Photo photo2 = zvcVar.photo;
            qnc y = photo2 != null ? sc4.y(photo2.sizes, pm.M(48.0f), true, null, true) : null;
            if (y != null) {
                qnc y2 = sc4.y(zvcVar.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.X(vo5.h(y, zvcVar.photo), "48_48", (y2 == null || y2 == y) ? null : vo5.h(y2, zvcVar.photo), "48_48_b", md0Var, 0L, null, zvcVar, 0);
            } else {
                z2 = true;
                imageReceiver.e0(md0Var);
            }
            fec fecVar = zvcVar.media;
            ImageReceiver imageReceiver2 = o94Var.c;
            if (fecVar != null) {
                photo = fecVar.photo;
                dsbVar = fecVar.document;
            } else {
                dsbVar = null;
                photo = null;
            }
            ArrayList<qnc> arrayList = photo != null ? photo.sizes : dsbVar != null ? dsbVar.thumbs : null;
            qnc y3 = arrayList != null ? sc4.y(arrayList, pm.b1(false), false, null, false) : null;
            if (y3 == null || (y3 instanceof znc)) {
                imageReceiver2.e0(null);
                z3 = false;
            } else {
                int i2 = y3.w;
                int i3 = y3.h;
                if (dsbVar != null) {
                    ArrayList<esb> arrayList2 = dsbVar.attributes;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        esb esbVar = arrayList2.get(i4);
                        i4++;
                        esb esbVar2 = esbVar;
                        if ((esbVar2 instanceof psb) || (esbVar2 instanceof lsb)) {
                            int i5 = esbVar2.w;
                            if (i5 > 0 && (i = esbVar2.h) > 0) {
                                i3 = i;
                                i2 = i5;
                            }
                        }
                    }
                }
                o94Var.O = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = uo5.i(arrayList);
                qnc y4 = sc4.y(arrayList, 40, false, null, false);
                vo5 h = photo != null ? vo5.h(y3, photo) : vo5.c(y3, dsbVar);
                if (y4 == null || y4 == y3) {
                    vo5Var = null;
                } else {
                    vo5Var = photo != null ? vo5.h(y4, photo) : vo5.c(y4, dsbVar);
                }
                imageReceiver2.X(h, null, vo5Var, "b", i6, 0L, null, zvcVar, 0);
                z3 = z2;
                bitmap = null;
            }
            o94Var.P = z3;
            o94Var.U = bitmap;
        }
        o94Var.e.setTypeface(n94Var.d ? pm.o() : Typeface.DEFAULT);
        fo7Var.getClass();
        o94Var.d0 = new CharSequence[0];
        o94Var.setContentDescription(n94Var.c + ", " + fo7Var.c + ", " + fo7Var.d);
        o94Var.p();
        o94Var.requestLayout();
        o94Var.invalidate();
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.H == zefVar2.H && Objects.equals(zefVar.I, zefVar2.I) && zefVar.j == zefVar2.j;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new o94(context, aveVar);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }
}
