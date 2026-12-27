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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ug4 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new ug4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        mz5 mz5Var;
        int i;
        yg4 yg4Var = (yg4) view;
        yg4Var.Q = z;
        Bitmap bitmap = null;
        yg4Var.setHost(qceVar instanceof wg4 ? (wg4) qceVar : null);
        yg4Var.setScrimHidden(false);
        yg4Var.setAlpha(1.0f);
        yg4Var.setCollapse(0.0f);
        l08 l08Var = (l08) zaeVar.H;
        xg4 xg4Var = (xg4) zaeVar.I;
        ImageReceiver imageReceiver = yg4Var.b;
        boolean z4 = yg4Var.M == l08Var;
        yg4Var.M = l08Var;
        yg4Var.N = xg4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = l08Var.b;
            je0 je0Var = new je0((bqd) null);
            je0Var.j(l08Var.a, l08Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize y = photo2 != null ? gk4.y(photo2.sizes, an.M(48.0f), true, null, true) : null;
            if (y != null) {
                TLRPC.PhotoSize y2 = gk4.y(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Y(mz5.i(y, tL_sponsoredMessage.photo), "48_48", (y2 == null || y2 == y) ? null : mz5.i(y2, tL_sponsoredMessage.photo), "48_48_b", je0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.f0(je0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = yg4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize y3 = arrayList != null ? gk4.y(arrayList, an.b1(false), false, null, false) : null;
            if (y3 == null || (y3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.f0(null);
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
                yg4Var.O = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = lz5.i(arrayList);
                TLRPC.PhotoSize y4 = gk4.y(arrayList, 40, false, null, false);
                mz5 i7 = photo != null ? mz5.i(y3, photo) : mz5.c(y3, document);
                if (y4 == null || y4 == y3) {
                    mz5Var = null;
                } else {
                    mz5Var = photo != null ? mz5.i(y4, photo) : mz5.c(y4, document);
                }
                imageReceiver2.Y(i7, null, mz5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            yg4Var.P = z3;
            yg4Var.U = bitmap;
        }
        yg4Var.e.setTypeface(xg4Var.d ? an.o() : Typeface.DEFAULT);
        l08Var.getClass();
        yg4Var.d0 = new CharSequence[0];
        yg4Var.setContentDescription(xg4Var.c + ", " + l08Var.c + ", " + l08Var.d);
        yg4Var.p();
        yg4Var.requestLayout();
        yg4Var.invalidate();
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.H == zaeVar2.H && Objects.equals(zaeVar.I, zaeVar2.I) && zaeVar.j == zaeVar2.j;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new yg4(context, bqdVar);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }
}
