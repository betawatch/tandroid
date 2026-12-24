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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ic4 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new ic4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        gu5 gu5Var;
        int i;
        mc4 mc4Var = (mc4) view;
        mc4Var.N = z;
        Bitmap bitmap = null;
        mc4Var.setHost(pmcVar instanceof kc4 ? (kc4) pmcVar : null);
        mc4Var.setScrimHidden(false);
        mc4Var.setAlpha(1.0f);
        mc4Var.setCollapse(0.0f);
        tu7 tu7Var = (tu7) ykcVar.H;
        lc4 lc4Var = (lc4) ykcVar.I;
        ImageReceiver imageReceiver = mc4Var.b;
        boolean z4 = mc4Var.J == tu7Var;
        mc4Var.J = tu7Var;
        mc4Var.K = lc4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = tu7Var.b;
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.j(tu7Var.a, tu7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize y = photo2 != null ? uf4.y(photo2.sizes, bm.M(48.0f), true, null, true) : null;
            if (y != null) {
                TLRPC.PhotoSize y2 = uf4.y(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.X(gu5.i(y, tL_sponsoredMessage.photo), "48_48", (y2 == null || y2 == y) ? null : gu5.i(y2, tL_sponsoredMessage.photo), "48_48_b", ad0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.e0(ad0Var);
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
            TLRPC.PhotoSize y3 = arrayList != null ? uf4.y(arrayList, bm.b1(false), false, null, false) : null;
            if (y3 == null || (y3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.e0(null);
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
                mc4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = fu5.i(arrayList);
                TLRPC.PhotoSize y4 = uf4.y(arrayList, 40, false, null, false);
                gu5 i7 = photo != null ? gu5.i(y3, photo) : gu5.c(y3, document);
                if (y4 == null || y4 == y3) {
                    gu5Var = null;
                } else {
                    gu5Var = photo != null ? gu5.i(y4, photo) : gu5.c(y4, document);
                }
                imageReceiver2.X(i7, null, gu5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            mc4Var.M = z3;
            mc4Var.R = bitmap;
        }
        mc4Var.e.setTypeface(lc4Var.d ? bm.o() : Typeface.DEFAULT);
        tu7Var.getClass();
        mc4Var.a0 = new CharSequence[0];
        mc4Var.setContentDescription(lc4Var.c + ", " + tu7Var.c + ", " + tu7Var.d);
        mc4Var.p();
        mc4Var.requestLayout();
        mc4Var.invalidate();
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.H == ykcVar2.H && Objects.equals(ykcVar.I, ykcVar2.I) && ykcVar.j == ykcVar2.j;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new mc4(context, k0cVar);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }
}
