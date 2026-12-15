// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oeb extends fg9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ seb r;

    public oeb(seb sebVar, Context context) {
        this.r = sebVar;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // lg9
    public final int b() {
        return this.h;
    }

    @Override // lg9
    public final int d(int i) {
        seb sebVar = this.r;
        if (sebVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = sebVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // lg9
    public final void f() {
        int i;
        int i2;
        int i3;
        seb sebVar = this.r;
        if (sebVar.M1 != null) {
            int measuredWidth = sebVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            int M = measuredWidth / bm.M(72.0f);
            this.d = M;
            sebVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < sebVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) sebVar.M1.get(i4);
                List list = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || stickerSetCovered.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, stickerSetCovered);
                    int i5 = this.h;
                    this.h = i5 + 1;
                    sparseArray.put(i5, Integer.valueOf(i4));
                    int i6 = this.h / this.d;
                    if (list.isEmpty()) {
                        sparseArray.put(this.h, stickerSetCovered.cover);
                        i = 1;
                    } else {
                        i = (int) Math.ceil(list.size() / this.d);
                        for (int i7 = 0; i7 < list.size(); i7++) {
                            sparseArray.put(this.h + i7, list.get(i7));
                        }
                    }
                    int i8 = 0;
                    while (true) {
                        i2 = this.d * i;
                        i3 = this.h;
                        if (i8 >= i2) {
                            break;
                        }
                        sparseArray2.put(i3 + i8, stickerSetCovered);
                        i8++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = sebVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = sebVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = sebVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = sebVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // lg9
    public final void s(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        View view = hh9Var.a;
        seb sebVar = this.r;
        ArrayList arrayList = sebVar.M1;
        if (arrayList == null) {
            if (sebVar.N1 != null) {
                ((xcb) view).setSticker((mga) sebVar.O1.get(i));
                return;
            }
            if (hh9Var.f != 3) {
                xcb xcbVar = (xcb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = sebVar.I1;
                if (tL_messages_stickerSet != null) {
                    xcbVar.d(tL_messages_stickerSet.documents.get(i), null, sebVar.I1, null, sebVar.X1, sebVar.H1);
                    xcbVar.K.setOnClickListener(new ny8(this, xcbVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = hh9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((xcb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((u54) view).setHeight(bm.M(82.0f));
        } else if (i2 == 2) {
            ((fc4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        seb sebVar = this.r;
        Context context = this.c;
        if (i == 0) {
            neb nebVar = new neb(this, context, sebVar.H0);
            nebVar.getImageView().m0(7);
            frameLayout = nebVar;
        } else if (i == 1) {
            frameLayout = new u54(context);
        } else if (i == 2) {
            frameLayout = new fc4(8, sebVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            cyb cybVar = sebVar.H0;
            meb mebVar = new meb(context);
            mebVar.a = cybVar;
            View view = new View(context);
            mebVar.c = view;
            int M = bm.M(28.0f);
            int i2 = gyb.yf;
            ShapeDrawable Y = gyb.Y(M, gyb.p1(0.12f, gyb.u0(i2, cybVar)));
            mebVar.b = Y;
            Drawable e = o40.e(context, R.drawable.filled_add_sticker);
            izb.x(mebVar, e, i2, cybVar, PorterDuff.Mode.MULTIPLY);
            lp2 lp2Var = new lp2(Y, e);
            int M2 = bm.M(56.0f);
            int M3 = bm.M(56.0f);
            lp2Var.h = M2;
            lp2Var.n = M3;
            int M4 = bm.M(24.0f);
            int M5 = bm.M(24.0f);
            lp2Var.e = M4;
            lp2Var.f = M5;
            view.setBackground(lp2Var);
            v9f.a(view);
            mebVar.addView(view, l3f.e(56, 56, 17));
            frameLayout = mebVar;
        }
        return new qf9(frameLayout);
    }
}
