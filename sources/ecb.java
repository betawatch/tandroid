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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ecb extends be9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ icb r;

    public ecb(icb icbVar, Context context) {
        this.r = icbVar;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override // ie9
    public final int b() {
        return this.h;
    }

    @Override // ie9
    public final int d(int i) {
        icb icbVar = this.r;
        if (icbVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = icbVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // ie9
    public final void f() {
        int i;
        int i2;
        int i3;
        icb icbVar = this.r;
        if (icbVar.M1 != null) {
            int measuredWidth = icbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ul.q.x;
            }
            int M = measuredWidth / ul.M(72.0f);
            this.d = M;
            icbVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < icbVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) icbVar.M1.get(i4);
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
            ArrayList arrayList = icbVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = icbVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = icbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = icbVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // ie9
    public final void r(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.r(i);
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        View view = ef9Var.a;
        icb icbVar = this.r;
        ArrayList arrayList = icbVar.M1;
        if (arrayList == null) {
            if (icbVar.N1 != null) {
                ((nab) view).setSticker((oea) icbVar.O1.get(i));
                return;
            }
            if (ef9Var.f != 3) {
                nab nabVar = (nab) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = icbVar.I1;
                if (tL_messages_stickerSet != null) {
                    nabVar.d(tL_messages_stickerSet.documents.get(i), null, icbVar.I1, null, icbVar.X1, icbVar.H1);
                    nabVar.K.setOnClickListener(new x39(this, nabVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = ef9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((nab) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((b54) view).setHeight(ul.M(82.0f));
        } else if (i2 == 2) {
            ((lb4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        icb icbVar = this.r;
        Context context = this.c;
        if (i == 0) {
            dcb dcbVar = new dcb(this, context, icbVar.H0);
            dcbVar.getImageView().m0(7);
            frameLayout = dcbVar;
        } else if (i == 1) {
            frameLayout = new b54(context);
        } else if (i == 2) {
            frameLayout = new lb4(8, icbVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            nvb nvbVar = icbVar.H0;
            ccb ccbVar = new ccb(context);
            ccbVar.a = nvbVar;
            View view = new View(context);
            ccbVar.c = view;
            int M = ul.M(28.0f);
            int i2 = svb.Ef;
            ShapeDrawable b0 = svb.b0(M, svb.r1(0.12f, svb.w0(i2, nvbVar)));
            ccbVar.b = b0;
            Drawable e = f10.e(context, R.drawable.filled_add_sticker);
            qwb.x(ccbVar, e, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
            uo2 uo2Var = new uo2(b0, e);
            int M2 = ul.M(56.0f);
            int M3 = ul.M(56.0f);
            uo2Var.h = M2;
            uo2Var.n = M3;
            int M4 = ul.M(24.0f);
            int M5 = ul.M(24.0f);
            uo2Var.e = M4;
            uo2Var.f = M5;
            view.setBackground(uo2Var);
            b7f.a(view);
            ccbVar.addView(view, n0f.e(56, 56, 17));
            frameLayout = ccbVar;
        }
        return new md9(frameLayout);
    }
}
