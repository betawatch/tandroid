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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ic4 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ic4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        qt5 qt5Var;
        int i;
        mc4 mc4Var = (mc4) view;
        mc4Var.N = z;
        Bitmap bitmap = null;
        mc4Var.setHost(pjcVar instanceof kc4 ? (kc4) pjcVar : null);
        mc4Var.setScrimHidden(false);
        mc4Var.setAlpha(1.0f);
        mc4Var.setCollapse(0.0f);
        kt7 kt7Var = (kt7) zhcVar.H;
        lc4 lc4Var = (lc4) zhcVar.I;
        ImageReceiver imageReceiver = mc4Var.b;
        boolean z4 = mc4Var.J == kt7Var;
        mc4Var.J = kt7Var;
        mc4Var.K = lc4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = kt7Var.b;
            ad0 ad0Var = new ad0((rxb) null);
            ad0Var.j(kt7Var.a, kt7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? uf4.x(photo2.sizes, bm.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = uf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(qt5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : qt5.i(x2, tL_sponsoredMessage.photo), "48_48_b", ad0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(ad0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = mc4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? uf4.x(arrayList, bm.a1(false), false, null, false) : null;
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
                mc4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = pt5.i(arrayList);
                TLRPC.PhotoSize x4 = uf4.x(arrayList, 40, false, null, false);
                qt5 i7 = photo != null ? qt5.i(x3, photo) : qt5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    qt5Var = null;
                } else {
                    qt5Var = photo != null ? qt5.i(x4, photo) : qt5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, qt5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            mc4Var.M = z3;
            mc4Var.R = bitmap;
        }
        mc4Var.e.setTypeface(lc4Var.d ? bm.o() : Typeface.DEFAULT);
        kt7Var.getClass();
        mc4Var.a0 = new CharSequence[0];
        mc4Var.setContentDescription(lc4Var.c + ", " + kt7Var.c + ", " + kt7Var.d);
        mc4Var.p();
        mc4Var.requestLayout();
        mc4Var.invalidate();
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.H == zhcVar2.H && Objects.equals(zhcVar.I, zhcVar2.I) && zhcVar.j == zhcVar2.j;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new mc4(context, rxbVar);
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }
}
