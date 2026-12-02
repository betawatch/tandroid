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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ta4 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new ta4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        iq5 iq5Var;
        int i;
        xa4 xa4Var = (xa4) view;
        xa4Var.N = z;
        Bitmap bitmap = null;
        xa4Var.setHost(vecVar instanceof va4 ? (va4) vecVar : null);
        xa4Var.setScrimHidden(false);
        xa4Var.setAlpha(1.0f);
        xa4Var.setCollapse(0.0f);
        iq7 iq7Var = (iq7) hdcVar.H;
        wa4 wa4Var = (wa4) hdcVar.I;
        ImageReceiver imageReceiver = xa4Var.b;
        boolean z4 = xa4Var.J == iq7Var;
        xa4Var.J = iq7Var;
        xa4Var.K = wa4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = iq7Var.b;
            bc0 bc0Var = new bc0((atb) null);
            bc0Var.j(iq7Var.a, iq7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? ud4.x(photo2.sizes, gl.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = ud4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(iq5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : iq5.i(x2, tL_sponsoredMessage.photo), "48_48_b", bc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(bc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = xa4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? ud4.x(arrayList, gl.Z0(false), false, null, false) : null;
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
                xa4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = hq5.i(arrayList);
                TLRPC.PhotoSize x4 = ud4.x(arrayList, 40, false, null, false);
                iq5 i7 = photo != null ? iq5.i(x3, photo) : iq5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    iq5Var = null;
                } else {
                    iq5Var = photo != null ? iq5.i(x4, photo) : iq5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, iq5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            xa4Var.M = z3;
            xa4Var.R = bitmap;
        }
        xa4Var.e.setTypeface(wa4Var.d ? gl.o() : Typeface.DEFAULT);
        iq7Var.getClass();
        xa4Var.a0 = new CharSequence[0];
        xa4Var.setContentDescription(wa4Var.c + ", " + iq7Var.c + ", " + iq7Var.d);
        xa4Var.p();
        xa4Var.requestLayout();
        xa4Var.invalidate();
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.H == hdcVar2.H && Objects.equals(hdcVar.I, hdcVar2.I) && hdcVar.j == hdcVar2.j;
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new xa4(context, atbVar);
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d;
    }
}
