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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cd4 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new cd4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        yt5 yt5Var;
        int i;
        gd4 gd4Var = (gd4) view;
        gd4Var.Q = z;
        Bitmap bitmap = null;
        gd4Var.setHost(t4fVar instanceof ed4 ? (ed4) t4fVar : null);
        gd4Var.setScrimHidden(false);
        gd4Var.setAlpha(1.0f);
        gd4Var.setCollapse(0.0f);
        tt7 tt7Var = (tt7) d3fVar.H;
        fd4 fd4Var = (fd4) d3fVar.I;
        ImageReceiver imageReceiver = gd4Var.b;
        boolean z4 = gd4Var.M == tt7Var;
        gd4Var.M = tt7Var;
        gd4Var.N = fd4Var;
        if (!z4) {
            bpc bpcVar = tt7Var.b;
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.j(tt7Var.a, tt7Var.c, null, null);
            TLRPC.Photo photo2 = bpcVar.photo;
            TLRPC.PhotoSize y = photo2 != null ? og4.y(photo2.sizes, nm.M(48.0f), true, null, true) : null;
            if (y != null) {
                TLRPC.PhotoSize y2 = og4.y(bpcVar.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.X(yt5.i(y, bpcVar.photo), "48_48", (y2 == null || y2 == y) ? null : yt5.i(y2, bpcVar.photo), "48_48_b", sd0Var, 0L, null, bpcVar, 0);
            } else {
                z2 = true;
                imageReceiver.e0(sd0Var);
            }
            TLRPC.MessageMedia messageMedia = bpcVar.media;
            ImageReceiver imageReceiver2 = gd4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize y3 = arrayList != null ? og4.y(arrayList, nm.b1(false), false, null, false) : null;
            if (y3 == null || (y3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.e0(null);
                z3 = false;
            } else {
                int i2 = y3.w;
                int i3 = y3.h;
                if (document != null) {
                    ArrayList<TLRPC.DocumentAttribute> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TLRPC.DocumentAttribute documentAttribute = arrayList2.get(i4);
                        i4++;
                        TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                        if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                            int i5 = documentAttribute2.w;
                            if (i5 > 0 && (i = documentAttribute2.h) > 0) {
                                i3 = i;
                                i2 = i5;
                            }
                        }
                    }
                }
                gd4Var.O = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = xt5.i(arrayList);
                TLRPC.PhotoSize y4 = og4.y(arrayList, 40, false, null, false);
                yt5 i7 = photo != null ? yt5.i(y3, photo) : yt5.c(y3, document);
                if (y4 == null || y4 == y3) {
                    yt5Var = null;
                } else {
                    yt5Var = photo != null ? yt5.i(y4, photo) : yt5.c(y4, document);
                }
                imageReceiver2.X(i7, null, yt5Var, "b", i6, 0L, null, bpcVar, 0);
                z3 = z2;
                bitmap = null;
            }
            gd4Var.P = z3;
            gd4Var.U = bitmap;
        }
        gd4Var.e.setTypeface(fd4Var.d ? nm.o() : Typeface.DEFAULT);
        tt7Var.getClass();
        gd4Var.d0 = new CharSequence[0];
        gd4Var.setContentDescription(fd4Var.c + ", " + tt7Var.c + ", " + tt7Var.d);
        gd4Var.p();
        gd4Var.requestLayout();
        gd4Var.invalidate();
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.H == d3fVar2.H && Objects.equals(d3fVar.I, d3fVar2.I) && d3fVar.j == d3fVar2.j;
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new gd4(context, wieVar);
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d;
    }
}
