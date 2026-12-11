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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ub4 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new ub4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        vs5 vs5Var;
        int i;
        yb4 yb4Var = (yb4) view;
        yb4Var.N = z;
        Bitmap bitmap = null;
        yb4Var.setHost(whcVar instanceof wb4 ? (wb4) whcVar : null);
        yb4Var.setScrimHidden(false);
        yb4Var.setAlpha(1.0f);
        yb4Var.setCollapse(0.0f);
        ns7 ns7Var = (ns7) ggcVar.H;
        xb4 xb4Var = (xb4) ggcVar.I;
        ImageReceiver imageReceiver = yb4Var.b;
        boolean z4 = yb4Var.J == ns7Var;
        yb4Var.J = ns7Var;
        yb4Var.K = xb4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ns7Var.b;
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.j(ns7Var.a, ns7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? gf4.x(photo2.sizes, am.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = gf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(vs5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : vs5.i(x2, tL_sponsoredMessage.photo), "48_48_b", zc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(zc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = yb4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? gf4.x(arrayList, am.a1(false), false, null, false) : null;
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
                yb4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = us5.i(arrayList);
                TLRPC.PhotoSize x4 = gf4.x(arrayList, 40, false, null, false);
                vs5 i7 = photo != null ? vs5.i(x3, photo) : vs5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    vs5Var = null;
                } else {
                    vs5Var = photo != null ? vs5.i(x4, photo) : vs5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, vs5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            yb4Var.M = z3;
            yb4Var.R = bitmap;
        }
        yb4Var.e.setTypeface(xb4Var.d ? am.o() : Typeface.DEFAULT);
        ns7Var.getClass();
        yb4Var.a0 = new CharSequence[0];
        yb4Var.setContentDescription(xb4Var.c + ", " + ns7Var.c + ", " + ns7Var.d);
        yb4Var.p();
        yb4Var.requestLayout();
        yb4Var.invalidate();
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.H == ggcVar2.H && Objects.equals(ggcVar.I, ggcVar2.I) && ggcVar.j == ggcVar2.j;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new yb4(context, ewbVar);
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }
}
