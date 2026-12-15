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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kc4 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new kc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        st5 st5Var;
        int i;
        oc4 oc4Var = (oc4) view;
        oc4Var.N = z;
        Bitmap bitmap = null;
        oc4Var.setHost(wjcVar instanceof mc4 ? (mc4) wjcVar : null);
        oc4Var.setScrimHidden(false);
        oc4Var.setAlpha(1.0f);
        oc4Var.setCollapse(0.0f);
        nt7 nt7Var = (nt7) gicVar.H;
        nc4 nc4Var = (nc4) gicVar.I;
        ImageReceiver imageReceiver = oc4Var.b;
        boolean z4 = oc4Var.J == nt7Var;
        oc4Var.J = nt7Var;
        oc4Var.K = nc4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = nt7Var.b;
            ad0 ad0Var = new ad0((yxb) null);
            ad0Var.j(nt7Var.a, nt7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? wf4.x(photo2.sizes, bm.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = wf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(st5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : st5.i(x2, tL_sponsoredMessage.photo), "48_48_b", ad0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(ad0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = oc4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? wf4.x(arrayList, bm.a1(false), false, null, false) : null;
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
                oc4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = rt5.i(arrayList);
                TLRPC.PhotoSize x4 = wf4.x(arrayList, 40, false, null, false);
                st5 i7 = photo != null ? st5.i(x3, photo) : st5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    st5Var = null;
                } else {
                    st5Var = photo != null ? st5.i(x4, photo) : st5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, st5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            oc4Var.M = z3;
            oc4Var.R = bitmap;
        }
        oc4Var.e.setTypeface(nc4Var.d ? bm.o() : Typeface.DEFAULT);
        nt7Var.getClass();
        oc4Var.a0 = new CharSequence[0];
        oc4Var.setContentDescription(nc4Var.c + ", " + nt7Var.c + ", " + nt7Var.d);
        oc4Var.p();
        oc4Var.requestLayout();
        oc4Var.invalidate();
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.H == gicVar2.H && Objects.equals(gicVar.I, gicVar2.I) && gicVar.j == gicVar2.j;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new oc4(context, yxbVar);
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }
}
