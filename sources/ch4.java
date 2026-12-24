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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ch4 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new ch4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        xz5 xz5Var;
        int i;
        gh4 gh4Var = (gh4) view;
        gh4Var.Q = z;
        Bitmap bitmap = null;
        gh4Var.setHost(yucVar instanceof eh4 ? (eh4) yucVar : null);
        gh4Var.setScrimHidden(false);
        gh4Var.setAlpha(1.0f);
        gh4Var.setCollapse(0.0f);
        d18 d18Var = (d18) htcVar.H;
        fh4 fh4Var = (fh4) htcVar.I;
        ImageReceiver imageReceiver = gh4Var.b;
        boolean z4 = gh4Var.M == d18Var;
        gh4Var.M = d18Var;
        gh4Var.N = fh4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = d18Var.b;
            le0 le0Var = new le0((h8c) null);
            le0Var.j(d18Var.a, d18Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize y = photo2 != null ? ok4.y(photo2.sizes, cn.M(48.0f), true, null, true) : null;
            if (y != null) {
                TLRPC.PhotoSize y2 = ok4.y(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Y(xz5.i(y, tL_sponsoredMessage.photo), "48_48", (y2 == null || y2 == y) ? null : xz5.i(y2, tL_sponsoredMessage.photo), "48_48_b", le0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.f0(le0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = gh4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize y3 = arrayList != null ? ok4.y(arrayList, cn.b1(false), false, null, false) : null;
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
                gh4Var.O = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = wz5.i(arrayList);
                TLRPC.PhotoSize y4 = ok4.y(arrayList, 40, false, null, false);
                xz5 i7 = photo != null ? xz5.i(y3, photo) : xz5.c(y3, document);
                if (y4 == null || y4 == y3) {
                    xz5Var = null;
                } else {
                    xz5Var = photo != null ? xz5.i(y4, photo) : xz5.c(y4, document);
                }
                imageReceiver2.Y(i7, null, xz5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            gh4Var.P = z3;
            gh4Var.U = bitmap;
        }
        gh4Var.e.setTypeface(fh4Var.d ? cn.o() : Typeface.DEFAULT);
        d18Var.getClass();
        gh4Var.d0 = new CharSequence[0];
        gh4Var.setContentDescription(fh4Var.c + ", " + d18Var.c + ", " + d18Var.d);
        gh4Var.p();
        gh4Var.requestLayout();
        gh4Var.invalidate();
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.H == htcVar2.H && Objects.equals(htcVar.I, htcVar2.I) && htcVar.j == htcVar2.j;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new gh4(context, h8cVar);
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }
}
