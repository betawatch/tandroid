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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ah4 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new ah4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        tz5 tz5Var;
        int i;
        eh4 eh4Var = (eh4) view;
        eh4Var.Q = z;
        Bitmap bitmap = null;
        eh4Var.setHost(ptcVar instanceof ch4 ? (ch4) ptcVar : null);
        eh4Var.setScrimHidden(false);
        eh4Var.setAlpha(1.0f);
        eh4Var.setCollapse(0.0f);
        p08 p08Var = (p08) yrcVar.H;
        dh4 dh4Var = (dh4) yrcVar.I;
        ImageReceiver imageReceiver = eh4Var.b;
        boolean z4 = eh4Var.M == p08Var;
        eh4Var.M = p08Var;
        eh4Var.N = dh4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = p08Var.b;
            le0 le0Var = new le0((z6c) null);
            le0Var.j(p08Var.a, p08Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize y = photo2 != null ? mk4.y(photo2.sizes, cn.M(48.0f), true, null, true) : null;
            if (y != null) {
                TLRPC.PhotoSize y2 = mk4.y(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Y(tz5.i(y, tL_sponsoredMessage.photo), "48_48", (y2 == null || y2 == y) ? null : tz5.i(y2, tL_sponsoredMessage.photo), "48_48_b", le0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.f0(le0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = eh4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize y3 = arrayList != null ? mk4.y(arrayList, cn.b1(false), false, null, false) : null;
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
                eh4Var.O = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = sz5.i(arrayList);
                TLRPC.PhotoSize y4 = mk4.y(arrayList, 40, false, null, false);
                tz5 i7 = photo != null ? tz5.i(y3, photo) : tz5.c(y3, document);
                if (y4 == null || y4 == y3) {
                    tz5Var = null;
                } else {
                    tz5Var = photo != null ? tz5.i(y4, photo) : tz5.c(y4, document);
                }
                imageReceiver2.Y(i7, null, tz5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            eh4Var.P = z3;
            eh4Var.U = bitmap;
        }
        eh4Var.e.setTypeface(dh4Var.d ? cn.o() : Typeface.DEFAULT);
        p08Var.getClass();
        eh4Var.d0 = new CharSequence[0];
        eh4Var.setContentDescription(dh4Var.c + ", " + p08Var.c + ", " + p08Var.d);
        eh4Var.p();
        eh4Var.requestLayout();
        eh4Var.invalidate();
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.H == yrcVar2.H && Objects.equals(yrcVar.I, yrcVar2.I) && yrcVar.j == yrcVar2.j;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new eh4(context, z6cVar);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }
}
