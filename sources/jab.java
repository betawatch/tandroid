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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jab extends lc9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ nab r;

    public jab(nab nabVar, Context context) {
        this.r = nabVar;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        return this.h;
    }

    @Override // sc9
    public final int d(int i) {
        nab nabVar = this.r;
        if (nabVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // sc9
    public final void f() {
        int i;
        int i2;
        int i3;
        nab nabVar = this.r;
        if (nabVar.M1 != null) {
            int measuredWidth = nabVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pl.q.x;
            }
            int M = measuredWidth / pl.M(72.0f);
            this.d = M;
            nabVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < nabVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) nabVar.M1.get(i4);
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
            ArrayList arrayList = nabVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = nabVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = nabVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // sc9
    public final void s(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        View view = pd9Var.a;
        nab nabVar = this.r;
        ArrayList arrayList = nabVar.M1;
        if (arrayList == null) {
            if (nabVar.N1 != null) {
                ((r8b) view).setSticker((wca) nabVar.O1.get(i));
                return;
            }
            if (pd9Var.f != 3) {
                r8b r8bVar = (r8b) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
                if (tL_messages_stickerSet != null) {
                    r8bVar.d(tL_messages_stickerSet.documents.get(i), null, nabVar.I1, null, nabVar.X1, nabVar.H1);
                    r8bVar.K.setOnClickListener(new w29(this, r8bVar, (byte) 26));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = pd9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((r8b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((x44) view).setHeight(pl.M(82.0f));
        } else if (i2 == 2) {
            ((ib4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        nab nabVar = this.r;
        Context context = this.c;
        if (i == 0) {
            iab iabVar = new iab(this, context, nabVar.H0);
            iabVar.getImageView().m0(7);
            frameLayout = iabVar;
        } else if (i == 1) {
            frameLayout = new x44(context);
        } else if (i == 2) {
            frameLayout = new ib4(8, nabVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            stb stbVar = nabVar.H0;
            hab habVar = new hab(context);
            habVar.a = stbVar;
            View view = new View(context);
            habVar.c = view;
            int M = pl.M(28.0f);
            int i2 = wtb.Ef;
            ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.12f, wtb.v0(i2, stbVar)));
            habVar.b = b0;
            Drawable e = a10.e(context, R.drawable.filled_add_sticker);
            uub.x(habVar, e, i2, stbVar, PorterDuff.Mode.MULTIPLY);
            qo2 qo2Var = new qo2(b0, e);
            int M2 = pl.M(56.0f);
            int M3 = pl.M(56.0f);
            qo2Var.h = M2;
            qo2Var.n = M3;
            int M4 = pl.M(24.0f);
            int M5 = pl.M(24.0f);
            qo2Var.e = M4;
            qo2Var.f = M5;
            view.setBackground(qo2Var);
            d5f.a(view);
            habVar.addView(view, sye.e(56, 56, 17));
            frameLayout = habVar;
        }
        return new wb9(frameLayout);
    }
}
