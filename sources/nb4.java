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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nb4 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new nb4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        lr5 lr5Var;
        int i;
        rb4 rb4Var = (rb4) view;
        rb4Var.N = z;
        Bitmap bitmap = null;
        rb4Var.setHost(fhcVar instanceof pb4 ? (pb4) fhcVar : null);
        rb4Var.setScrimHidden(false);
        rb4Var.setAlpha(1.0f);
        rb4Var.setCollapse(0.0f);
        mr7 mr7Var = (mr7) rfcVar.H;
        qb4 qb4Var = (qb4) rfcVar.I;
        ImageReceiver imageReceiver = rb4Var.b;
        boolean z4 = rb4Var.J == mr7Var;
        rb4Var.J = mr7Var;
        rb4Var.K = qb4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = mr7Var.b;
            pc0 pc0Var = new pc0((hvb) null);
            pc0Var.j(mr7Var.a, mr7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? ze4.x(photo2.sizes, pl.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = ze4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(lr5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : lr5.i(x2, tL_sponsoredMessage.photo), "48_48_b", pc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(pc0Var);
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
            TLRPC.PhotoSize x3 = arrayList != null ? ze4.x(arrayList, pl.Z0(false), false, null, false) : null;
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
                BitmapDrawable i6 = kr5.i(arrayList);
                TLRPC.PhotoSize x4 = ze4.x(arrayList, 40, false, null, false);
                lr5 i7 = photo != null ? lr5.i(x3, photo) : lr5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    lr5Var = null;
                } else {
                    lr5Var = photo != null ? lr5.i(x4, photo) : lr5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, lr5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            rb4Var.M = z3;
            rb4Var.R = bitmap;
        }
        rb4Var.e.setTypeface(qb4Var.d ? pl.o() : Typeface.DEFAULT);
        mr7Var.getClass();
        rb4Var.a0 = new CharSequence[0];
        rb4Var.setContentDescription(qb4Var.c + ", " + mr7Var.c + ", " + mr7Var.d);
        rb4Var.p();
        rb4Var.requestLayout();
        rb4Var.invalidate();
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.H == rfcVar2.H && Objects.equals(rfcVar.I, rfcVar2.I) && rfcVar.j == rfcVar2.j;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new rb4(context, hvbVar);
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d;
    }
}
