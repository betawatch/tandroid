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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class meb extends dg9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ qeb r;

    public meb(qeb qebVar, Context context) {
        this.r = qebVar;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // jg9
    public final int b() {
        return this.h;
    }

    @Override // jg9
    public final int d(int i) {
        qeb qebVar = this.r;
        if (qebVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qebVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // jg9
    public final void f() {
        int i;
        int i2;
        int i3;
        qeb qebVar = this.r;
        if (qebVar.M1 != null) {
            int measuredWidth = qebVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            int M = measuredWidth / bm.M(72.0f);
            this.d = M;
            qebVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < qebVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) qebVar.M1.get(i4);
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
            ArrayList arrayList = qebVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qebVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = qebVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = qebVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // jg9
    public final void s(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        View view = fh9Var.a;
        qeb qebVar = this.r;
        ArrayList arrayList = qebVar.M1;
        if (arrayList == null) {
            if (qebVar.N1 != null) {
                ((vcb) view).setSticker((kga) qebVar.O1.get(i));
                return;
            }
            if (fh9Var.f != 3) {
                vcb vcbVar = (vcb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qebVar.I1;
                if (tL_messages_stickerSet != null) {
                    vcbVar.d(tL_messages_stickerSet.documents.get(i), null, qebVar.I1, null, qebVar.X1, qebVar.H1);
                    vcbVar.K.setOnClickListener(new ly8(this, vcbVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = fh9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((vcb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((u54) view).setHeight(bm.M(82.0f));
        } else if (i2 == 2) {
            ((fc4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        qeb qebVar = this.r;
        Context context = this.c;
        if (i == 0) {
            leb lebVar = new leb(this, context, qebVar.H0);
            lebVar.getImageView().m0(7);
            frameLayout = lebVar;
        } else if (i == 1) {
            frameLayout = new u54(context);
        } else if (i == 2) {
            frameLayout = new fc4(8, qebVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            ayb aybVar = qebVar.H0;
            keb kebVar = new keb(context);
            kebVar.a = aybVar;
            View view = new View(context);
            kebVar.c = view;
            int M = bm.M(28.0f);
            int i2 = eyb.yf;
            ShapeDrawable Y = eyb.Y(M, eyb.p1(0.12f, eyb.u0(i2, aybVar)));
            kebVar.b = Y;
            Drawable e = o40.e(context, R.drawable.filled_add_sticker);
            gzb.x(kebVar, e, i2, aybVar, PorterDuff.Mode.MULTIPLY);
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
            t9f.a(view);
            kebVar.addView(view, j3f.e(56, 56, 17));
            frameLayout = kebVar;
        }
        return new of9(frameLayout);
    }
}
