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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nb4 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new nb4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        cr5 cr5Var;
        int i;
        rb4 rb4Var = (rb4) view;
        rb4Var.N = z;
        Bitmap bitmap = null;
        rb4Var.setHost(pfcVar instanceof pb4 ? (pb4) pfcVar : null);
        rb4Var.setScrimHidden(false);
        rb4Var.setAlpha(1.0f);
        rb4Var.setCollapse(0.0f);
        xq7 xq7Var = (xq7) becVar.H;
        qb4 qb4Var = (qb4) becVar.I;
        ImageReceiver imageReceiver = rb4Var.b;
        boolean z4 = rb4Var.J == xq7Var;
        rb4Var.J = xq7Var;
        rb4Var.K = qb4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = xq7Var.b;
            oc0 oc0Var = new oc0((rtb) null);
            oc0Var.j(xq7Var.a, xq7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? pe4.x(photo2.sizes, ol.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = pe4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(cr5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : cr5.i(x2, tL_sponsoredMessage.photo), "48_48_b", oc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(oc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = rb4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? pe4.x(arrayList, ol.Z0(false), false, null, false) : null;
            if (x3 == null || (x3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.g0(null);
                z3 = false;
            } else {
                int i2 = x3.w;
                int i3 = x3.h;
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
                rb4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = br5.i(arrayList);
                TLRPC.PhotoSize x4 = pe4.x(arrayList, 40, false, null, false);
                cr5 i7 = photo != null ? cr5.i(x3, photo) : cr5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    cr5Var = null;
                } else {
                    cr5Var = photo != null ? cr5.i(x4, photo) : cr5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, cr5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            rb4Var.M = z3;
            rb4Var.R = bitmap;
        }
        rb4Var.e.setTypeface(qb4Var.d ? ol.o() : Typeface.DEFAULT);
        xq7Var.getClass();
        rb4Var.a0 = new CharSequence[0];
        rb4Var.setContentDescription(qb4Var.c + ", " + xq7Var.c + ", " + xq7Var.d);
        rb4Var.p();
        rb4Var.requestLayout();
        rb4Var.invalidate();
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.H == becVar2.H && Objects.equals(becVar.I, becVar2.I) && becVar.j == becVar2.j;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new rb4(context, rtbVar);
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }
}
