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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lc4 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new lc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        vt5 vt5Var;
        int i;
        pc4 pc4Var = (pc4) view;
        pc4Var.N = z;
        Bitmap bitmap = null;
        pc4Var.setHost(akcVar instanceof nc4 ? (nc4) akcVar : null);
        pc4Var.setScrimHidden(false);
        pc4Var.setAlpha(1.0f);
        pc4Var.setCollapse(0.0f);
        qt7 qt7Var = (qt7) kicVar.H;
        oc4 oc4Var = (oc4) kicVar.I;
        ImageReceiver imageReceiver = pc4Var.b;
        boolean z4 = pc4Var.J == qt7Var;
        pc4Var.J = qt7Var;
        pc4Var.K = oc4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = qt7Var.b;
            ad0 ad0Var = new ad0((cyb) null);
            ad0Var.j(qt7Var.a, qt7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? xf4.x(photo2.sizes, bm.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = xf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(vt5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : vt5.i(x2, tL_sponsoredMessage.photo), "48_48_b", ad0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(ad0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = pc4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? xf4.x(arrayList, bm.a1(false), false, null, false) : null;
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
                pc4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = ut5.i(arrayList);
                TLRPC.PhotoSize x4 = xf4.x(arrayList, 40, false, null, false);
                vt5 i7 = photo != null ? vt5.i(x3, photo) : vt5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    vt5Var = null;
                } else {
                    vt5Var = photo != null ? vt5.i(x4, photo) : vt5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, vt5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            pc4Var.M = z3;
            pc4Var.R = bitmap;
        }
        pc4Var.e.setTypeface(oc4Var.d ? bm.o() : Typeface.DEFAULT);
        qt7Var.getClass();
        pc4Var.a0 = new CharSequence[0];
        pc4Var.setContentDescription(oc4Var.c + ", " + qt7Var.c + ", " + qt7Var.d);
        pc4Var.p();
        pc4Var.requestLayout();
        pc4Var.invalidate();
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.H == kicVar2.H && Objects.equals(kicVar.I, kicVar2.I) && kicVar.j == kicVar2.j;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new pc4(context, cybVar);
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d;
    }
}
