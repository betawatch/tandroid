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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cb4 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new cb4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        tq5 tq5Var;
        int i;
        gb4 gb4Var = (gb4) view;
        gb4Var.Q = z;
        Bitmap bitmap = null;
        gb4Var.setHost(pgfVar instanceof eb4 ? (eb4) pgfVar : null);
        gb4Var.setScrimHidden(false);
        gb4Var.setAlpha(1.0f);
        gb4Var.setCollapse(0.0f);
        sq7 sq7Var = (sq7) affVar.H;
        fb4 fb4Var = (fb4) affVar.I;
        ImageReceiver imageReceiver = gb4Var.b;
        boolean z4 = gb4Var.M == sq7Var;
        gb4Var.M = sq7Var;
        gb4Var.N = fb4Var;
        if (!z4) {
            cwc cwcVar = sq7Var.b;
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.j(sq7Var.a, sq7Var.c, null, null);
            TLRPC.Photo photo2 = cwcVar.photo;
            TLRPC.PhotoSize y = photo2 != null ? le4.y(photo2.sizes, pm.M(48.0f), true, null, true) : null;
            if (y != null) {
                TLRPC.PhotoSize y2 = le4.y(cwcVar.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.X(tq5.j(y, cwcVar.photo), "48_48", (y2 == null || y2 == y) ? null : tq5.j(y2, cwcVar.photo), "48_48_b", nd0Var, 0L, null, cwcVar, 0);
            } else {
                z2 = true;
                imageReceiver.e0(nd0Var);
            }
            mfc mfcVar = cwcVar.media;
            ImageReceiver imageReceiver2 = gb4Var.c;
            if (mfcVar != null) {
                photo = mfcVar.photo;
                document = mfcVar.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize y3 = arrayList != null ? le4.y(arrayList, pm.b1(false), false, null, false) : null;
            if (y3 == null || (y3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.e0(null);
                z3 = false;
            } else {
                int i2 = y3.w;
                int i3 = y3.h;
                if (document != null) {
                    ArrayList<jvb> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        jvb jvbVar = arrayList2.get(i4);
                        i4++;
                        jvb jvbVar2 = jvbVar;
                        if ((jvbVar2 instanceof qvb) || (jvbVar2 instanceof ovb)) {
                            int i5 = jvbVar2.w;
                            if (i5 > 0 && (i = jvbVar2.h) > 0) {
                                i3 = i;
                                i2 = i5;
                            }
                        }
                    }
                }
                gb4Var.O = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = sq5.i(arrayList);
                TLRPC.PhotoSize y4 = le4.y(arrayList, 40, false, null, false);
                tq5 j = photo != null ? tq5.j(y3, photo) : tq5.d(y3, document);
                if (y4 == null || y4 == y3) {
                    tq5Var = null;
                } else {
                    tq5Var = photo != null ? tq5.j(y4, photo) : tq5.d(y4, document);
                }
                imageReceiver2.X(j, null, tq5Var, "b", i6, 0L, null, cwcVar, 0);
                z3 = z2;
                bitmap = null;
            }
            gb4Var.P = z3;
            gb4Var.U = bitmap;
        }
        gb4Var.e.setTypeface(fb4Var.d ? pm.o() : Typeface.DEFAULT);
        sq7Var.getClass();
        gb4Var.d0 = new CharSequence[0];
        gb4Var.setContentDescription(fb4Var.c + ", " + sq7Var.c + ", " + sq7Var.d);
        gb4Var.p();
        gb4Var.requestLayout();
        gb4Var.invalidate();
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.H == affVar2.H && Objects.equals(affVar.I, affVar2.I) && affVar.j == affVar2.j;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new gb4(context, wueVar);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }
}
