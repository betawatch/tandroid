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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ieb extends zf9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ meb r;

    public ieb(meb mebVar, Context context) {
        this.r = mebVar;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override // fg9
    public final int b() {
        return this.h;
    }

    @Override // fg9
    public final int d(int i) {
        meb mebVar = this.r;
        if (mebVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // fg9
    public final void f() {
        int i;
        int i2;
        int i3;
        meb mebVar = this.r;
        if (mebVar.M1 != null) {
            int measuredWidth = mebVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            int M = measuredWidth / bm.M(72.0f);
            this.d = M;
            mebVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < mebVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) mebVar.M1.get(i4);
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
            ArrayList arrayList = mebVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mebVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = mebVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // fg9
    public final void s(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        View view = bh9Var.a;
        meb mebVar = this.r;
        ArrayList arrayList = mebVar.M1;
        if (arrayList == null) {
            if (mebVar.N1 != null) {
                ((rcb) view).setSticker((gga) mebVar.O1.get(i));
                return;
            }
            if (bh9Var.f != 3) {
                rcb rcbVar = (rcb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.I1;
                if (tL_messages_stickerSet != null) {
                    rcbVar.d(tL_messages_stickerSet.documents.get(i), null, mebVar.I1, null, mebVar.X1, mebVar.H1);
                    rcbVar.K.setOnClickListener(new gy8(this, rcbVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = bh9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((rcb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((r54) view).setHeight(bm.M(82.0f));
        } else if (i2 == 2) {
            ((cc4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        meb mebVar = this.r;
        Context context = this.c;
        if (i == 0) {
            heb hebVar = new heb(this, context, mebVar.H0);
            hebVar.getImageView().m0(7);
            frameLayout = hebVar;
        } else if (i == 1) {
            frameLayout = new r54(context);
        } else if (i == 2) {
            frameLayout = new cc4(8, mebVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            rxb rxbVar = mebVar.H0;
            geb gebVar = new geb(context);
            gebVar.a = rxbVar;
            View view = new View(context);
            gebVar.c = view;
            int M = bm.M(28.0f);
            int i2 = vxb.yf;
            ShapeDrawable Y = vxb.Y(M, vxb.p1(0.12f, vxb.u0(i2, rxbVar)));
            gebVar.b = Y;
            Drawable e = o40.e(context, R.drawable.filled_add_sticker);
            xyb.x(gebVar, e, i2, rxbVar, PorterDuff.Mode.MULTIPLY);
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
            h9f.a(view);
            gebVar.addView(view, x2f.e(56, 56, 17));
            frameLayout = gebVar;
        }
        return new kf9(frameLayout);
    }
}
