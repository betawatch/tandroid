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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class eob extends to9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ iob r;

    public eob(iob iobVar, Context context) {
        this.r = iobVar;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // zo9
    public final int b() {
        return this.h;
    }

    @Override // zo9
    public final int d(int i) {
        iob iobVar = this.r;
        if (iobVar.P1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = iobVar.L1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // zo9
    public final void f() {
        int i;
        int i2;
        int i3;
        iob iobVar = this.r;
        if (iobVar.P1 != null) {
            int measuredWidth = iobVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cn.q.x;
            }
            int M = measuredWidth / cn.M(72.0f);
            this.d = M;
            iobVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < iobVar.P1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) iobVar.P1.get(i4);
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
            ArrayList arrayList = iobVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = iobVar.L1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = iobVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = iobVar.L1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // zo9
    public final void s(int i) {
        ArrayList arrayList = this.r.R1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        View view = vp9Var.a;
        iob iobVar = this.r;
        ArrayList arrayList = iobVar.P1;
        if (arrayList == null) {
            if (iobVar.Q1 != null) {
                ((mmb) view).setSticker((xpa) iobVar.R1.get(i));
                return;
            }
            if (vp9Var.f != 3) {
                mmb mmbVar = (mmb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = iobVar.L1;
                if (tL_messages_stickerSet != null) {
                    mmbVar.d(tL_messages_stickerSet.documents.get(i), null, iobVar.L1, null, iobVar.a2, iobVar.K1);
                    mmbVar.N.setOnClickListener(new s69(this, mmbVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = vp9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((mmb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((u94) view).setHeight(cn.M(82.0f));
        } else if (i2 == 2) {
            ((wg4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        iob iobVar = this.r;
        Context context = this.c;
        if (i == 0) {
            dob dobVar = new dob(this, context, iobVar.K0);
            dobVar.getImageView().l0(7);
            frameLayout = dobVar;
        } else if (i == 1) {
            frameLayout = new u94(context);
        } else if (i == 2) {
            frameLayout = new wg4(8, iobVar.K0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            h8c h8cVar = iobVar.K0;
            cob cobVar = new cob(context);
            cobVar.a = h8cVar;
            View view = new View(context);
            cobVar.c = view;
            int M = cn.M(28.0f);
            int i2 = l8c.yf;
            ShapeDrawable Z = l8c.Z(M, l8c.q1(0.12f, l8c.u0(i2, h8cVar)));
            cobVar.b = Z;
            Drawable e = y50.e(context, R.drawable.filled_add_sticker);
            n9c.x(cobVar, e, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
            sr2 sr2Var = new sr2(Z, e);
            int M2 = cn.M(56.0f);
            int M3 = cn.M(56.0f);
            sr2Var.h = M2;
            sr2Var.n = M3;
            int M4 = cn.M(24.0f);
            int M5 = cn.M(24.0f);
            sr2Var.e = M4;
            sr2Var.f = M5;
            view.setBackground(sr2Var);
            anf.a(view);
            cobVar.addView(view, mgf.e(56, 56, 17));
            frameLayout = cobVar;
        }
        return new eo9(frameLayout);
    }
}
