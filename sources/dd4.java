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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dd4 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new dd4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        au5 au5Var;
        int i;
        hd4 hd4Var = (hd4) view;
        hd4Var.Q = z;
        Bitmap bitmap = null;
        hd4Var.setHost(l8fVar instanceof fd4 ? (fd4) l8fVar : null);
        hd4Var.setScrimHidden(false);
        hd4Var.setAlpha(1.0f);
        hd4Var.setCollapse(0.0f);
        yu7 yu7Var = (yu7) v6fVar.H;
        gd4 gd4Var = (gd4) v6fVar.I;
        ImageReceiver imageReceiver = hd4Var.b;
        boolean z4 = hd4Var.M == yu7Var;
        hd4Var.M = yu7Var;
        hd4Var.N = gd4Var;
        if (!z4) {
            trc trcVar = yu7Var.b;
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.j(yu7Var.a, yu7Var.c, null, null);
            TLRPC.Photo photo2 = trcVar.photo;
            TLRPC.PhotoSize y = photo2 != null ? pg4.y(photo2.sizes, nm.M(48.0f), true, null, true) : null;
            if (y != null) {
                TLRPC.PhotoSize y2 = pg4.y(trcVar.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.X(au5.i(y, trcVar.photo), "48_48", (y2 == null || y2 == y) ? null : au5.i(y2, trcVar.photo), "48_48_b", sd0Var, 0L, null, trcVar, 0);
            } else {
                z2 = true;
                imageReceiver.e0(sd0Var);
            }
            TLRPC.MessageMedia messageMedia = trcVar.media;
            ImageReceiver imageReceiver2 = hd4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize y3 = arrayList != null ? pg4.y(arrayList, nm.b1(false), false, null, false) : null;
            if (y3 == null || (y3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.e0(null);
                z3 = false;
            } else {
                int i2 = y3.w;
                int i3 = y3.h;
                if (document != null) {
                    ArrayList<u0c> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        u0c u0cVar = arrayList2.get(i4);
                        i4++;
                        u0c u0cVar2 = u0cVar;
                        if ((u0cVar2 instanceof b1c) || (u0cVar2 instanceof z0c)) {
                            int i5 = u0cVar2.w;
                            if (i5 > 0 && (i = u0cVar2.h) > 0) {
                                i3 = i;
                                i2 = i5;
                            }
                        }
                    }
                }
                hd4Var.O = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = zt5.i(arrayList);
                TLRPC.PhotoSize y4 = pg4.y(arrayList, 40, false, null, false);
                au5 i7 = photo != null ? au5.i(y3, photo) : au5.c(y3, document);
                if (y4 == null || y4 == y3) {
                    au5Var = null;
                } else {
                    au5Var = photo != null ? au5.i(y4, photo) : au5.c(y4, document);
                }
                imageReceiver2.X(i7, null, au5Var, "b", i6, 0L, null, trcVar, 0);
                z3 = z2;
                bitmap = null;
            }
            hd4Var.P = z3;
            hd4Var.U = bitmap;
        }
        hd4Var.e.setTypeface(gd4Var.d ? nm.o() : Typeface.DEFAULT);
        yu7Var.getClass();
        hd4Var.d0 = new CharSequence[0];
        hd4Var.setContentDescription(gd4Var.c + ", " + yu7Var.c + ", " + yu7Var.d);
        hd4Var.p();
        hd4Var.requestLayout();
        hd4Var.invalidate();
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.H == v6fVar2.H && Objects.equals(v6fVar.I, v6fVar2.I) && v6fVar.j == v6fVar2.j;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new hd4(context, uleVar);
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }
}
