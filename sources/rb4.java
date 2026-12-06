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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rb4 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new rb4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        sr5 sr5Var;
        int i;
        vb4 vb4Var = (vb4) view;
        vb4Var.N = z;
        Bitmap bitmap = null;
        vb4Var.setHost(mhcVar instanceof tb4 ? (tb4) mhcVar : null);
        vb4Var.setScrimHidden(false);
        vb4Var.setAlpha(1.0f);
        vb4Var.setCollapse(0.0f);
        sr7 sr7Var = (sr7) yfcVar.H;
        ub4 ub4Var = (ub4) yfcVar.I;
        ImageReceiver imageReceiver = vb4Var.b;
        boolean z4 = vb4Var.J == sr7Var;
        vb4Var.J = sr7Var;
        vb4Var.K = ub4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = sr7Var.b;
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.j(sr7Var.a, sr7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? df4.x(photo2.sizes, ul.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = df4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(sr5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : sr5.i(x2, tL_sponsoredMessage.photo), "48_48_b", uc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(uc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = vb4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? df4.x(arrayList, ul.Z0(false), false, null, false) : null;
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
                vb4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = rr5.i(arrayList);
                TLRPC.PhotoSize x4 = df4.x(arrayList, 40, false, null, false);
                sr5 i7 = photo != null ? sr5.i(x3, photo) : sr5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    sr5Var = null;
                } else {
                    sr5Var = photo != null ? sr5.i(x4, photo) : sr5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, sr5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            vb4Var.M = z3;
            vb4Var.R = bitmap;
        }
        vb4Var.e.setTypeface(ub4Var.d ? ul.o() : Typeface.DEFAULT);
        sr7Var.getClass();
        vb4Var.a0 = new CharSequence[0];
        vb4Var.setContentDescription(ub4Var.c + ", " + sr7Var.c + ", " + sr7Var.d);
        vb4Var.p();
        vb4Var.requestLayout();
        vb4Var.invalidate();
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.H == yfcVar2.H && Objects.equals(yfcVar.I, yfcVar2.I) && yfcVar.j == yfcVar2.j;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new vb4(context, nvbVar);
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }
}
