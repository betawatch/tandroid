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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ua4 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new ua4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        jq5 jq5Var;
        int i;
        ya4 ya4Var = (ya4) view;
        ya4Var.N = z;
        Bitmap bitmap = null;
        ya4Var.setHost(tecVar instanceof wa4 ? (wa4) tecVar : null);
        ya4Var.setScrimHidden(false);
        ya4Var.setAlpha(1.0f);
        ya4Var.setCollapse(0.0f);
        hq7 hq7Var = (hq7) fdcVar.H;
        xa4 xa4Var = (xa4) fdcVar.I;
        ImageReceiver imageReceiver = ya4Var.b;
        boolean z4 = ya4Var.J == hq7Var;
        ya4Var.J = hq7Var;
        ya4Var.K = xa4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = hq7Var.b;
            bc0 bc0Var = new bc0((ysb) null);
            bc0Var.j(hq7Var.a, hq7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? vd4.x(photo2.sizes, gl.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = vd4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(jq5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : jq5.i(x2, tL_sponsoredMessage.photo), "48_48_b", bc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(bc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = ya4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? vd4.x(arrayList, gl.Z0(false), false, null, false) : null;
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
                ya4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = iq5.i(arrayList);
                TLRPC.PhotoSize x4 = vd4.x(arrayList, 40, false, null, false);
                jq5 i7 = photo != null ? jq5.i(x3, photo) : jq5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    jq5Var = null;
                } else {
                    jq5Var = photo != null ? jq5.i(x4, photo) : jq5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, jq5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            ya4Var.M = z3;
            ya4Var.R = bitmap;
        }
        ya4Var.e.setTypeface(xa4Var.d ? gl.o() : Typeface.DEFAULT);
        hq7Var.getClass();
        ya4Var.a0 = new CharSequence[0];
        ya4Var.setContentDescription(xa4Var.c + ", " + hq7Var.c + ", " + hq7Var.d);
        ya4Var.p();
        ya4Var.requestLayout();
        ya4Var.invalidate();
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.H == fdcVar2.H && Objects.equals(fdcVar.I, fdcVar2.I) && fdcVar.j == fdcVar2.j;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ya4(context, ysbVar);
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d;
    }
}
