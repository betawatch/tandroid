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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ob4 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new ob4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        dr5 dr5Var;
        int i;
        sb4 sb4Var = (sb4) view;
        sb4Var.N = z;
        Bitmap bitmap = null;
        sb4Var.setHost(qfcVar instanceof qb4 ? (qb4) qfcVar : null);
        sb4Var.setScrimHidden(false);
        sb4Var.setAlpha(1.0f);
        sb4Var.setCollapse(0.0f);
        yq7 yq7Var = (yq7) cecVar.H;
        rb4 rb4Var = (rb4) cecVar.I;
        ImageReceiver imageReceiver = sb4Var.b;
        boolean z4 = sb4Var.J == yq7Var;
        sb4Var.J = yq7Var;
        sb4Var.K = rb4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = yq7Var.b;
            oc0 oc0Var = new oc0((stb) null);
            oc0Var.j(yq7Var.a, yq7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? qe4.x(photo2.sizes, ol.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = qe4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(dr5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : dr5.i(x2, tL_sponsoredMessage.photo), "48_48_b", oc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(oc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = sb4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? qe4.x(arrayList, ol.Z0(false), false, null, false) : null;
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
                sb4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = cr5.i(arrayList);
                TLRPC.PhotoSize x4 = qe4.x(arrayList, 40, false, null, false);
                dr5 i7 = photo != null ? dr5.i(x3, photo) : dr5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    dr5Var = null;
                } else {
                    dr5Var = photo != null ? dr5.i(x4, photo) : dr5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, dr5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            sb4Var.M = z3;
            sb4Var.R = bitmap;
        }
        sb4Var.e.setTypeface(rb4Var.d ? ol.o() : Typeface.DEFAULT);
        yq7Var.getClass();
        sb4Var.a0 = new CharSequence[0];
        sb4Var.setContentDescription(rb4Var.c + ", " + yq7Var.c + ", " + yq7Var.d);
        sb4Var.p();
        sb4Var.requestLayout();
        sb4Var.invalidate();
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.H == cecVar2.H && Objects.equals(cecVar.I, cecVar2.I) && cecVar.j == cecVar2.j;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new sb4(context, stbVar);
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }
}
