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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pcb extends jf9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ tcb r;

    public pcb(tcb tcbVar, Context context) {
        this.r = tcbVar;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // of9
    public final int b() {
        return this.h;
    }

    @Override // of9
    public final int d(int i) {
        tcb tcbVar = this.r;
        if (tcbVar.P1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = tcbVar.L1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // of9
    public final void f() {
        int i;
        int i2;
        int i3;
        tcb tcbVar = this.r;
        if (tcbVar.P1 != null) {
            int measuredWidth = tcbVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = nm.q.x;
            }
            int M = measuredWidth / nm.M(72.0f);
            this.d = M;
            tcbVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < tcbVar.P1.size(); i4++) {
                rrc rrcVar = (rrc) tcbVar.P1.get(i4);
                List list = rrcVar instanceof trc ? ((trc) rrcVar).documents : rrcVar.covers;
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || rrcVar.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, rrcVar);
                    int i5 = this.h;
                    this.h = i5 + 1;
                    sparseArray.put(i5, Integer.valueOf(i4));
                    int i6 = this.h / this.d;
                    if (list.isEmpty()) {
                        sparseArray.put(this.h, rrcVar.cover);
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
                        sparseArray2.put(i3 + i8, rrcVar);
                        i8++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = tcbVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = tcbVar.L1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tcbVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = tcbVar.L1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // of9
    public final void s(int i) {
        ArrayList arrayList = this.r.R1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        View view = kg9Var.a;
        tcb tcbVar = this.r;
        ArrayList arrayList = tcbVar.P1;
        if (arrayList == null) {
            if (tcbVar.Q1 != null) {
                ((xab) view).setSticker((ofa) tcbVar.R1.get(i));
                return;
            }
            if (kg9Var.f != 3) {
                xab xabVar = (xab) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = tcbVar.L1;
                if (tL_messages_stickerSet != null) {
                    xabVar.d(tL_messages_stickerSet.documents.get(i), null, tcbVar.L1, null, tcbVar.a2, tcbVar.K1);
                    xabVar.N.setOnClickListener(new zx8(this, xabVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = kg9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((xab) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((y54) view).setHeight(nm.M(82.0f));
        } else if (i2 == 2) {
            ((xc4) view).c((rrc) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        tcb tcbVar = this.r;
        Context context = this.c;
        if (i == 0) {
            ocb ocbVar = new ocb(this, context, tcbVar.K0);
            ocbVar.getImageView().k0(7);
            frameLayout = ocbVar;
        } else if (i == 1) {
            frameLayout = new y54(context);
        } else if (i == 2) {
            frameLayout = new xc4(8, tcbVar.K0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            wie wieVar = tcbVar.K0;
            ncb ncbVar = new ncb(context);
            ncbVar.a = wieVar;
            View view = new View(context);
            ncbVar.c = view;
            int M = nm.M(28.0f);
            int i2 = aje.yf;
            ShapeDrawable Z = aje.Z(M, aje.q1(0.12f, aje.u0(i2, wieVar)));
            ncbVar.b = Z;
            Drawable e = h50.e(context, R.drawable.filled_add_sticker);
            cke.x(ncbVar, e, i2, wieVar, PorterDuff.Mode.MULTIPLY);
            vo2 vo2Var = new vo2(Z, e);
            int M2 = nm.M(56.0f);
            int M3 = nm.M(56.0f);
            vo2Var.h = M2;
            vo2Var.n = M3;
            int M4 = nm.M(24.0f);
            int M5 = nm.M(24.0f);
            vo2Var.e = M4;
            vo2Var.f = M5;
            view.setBackground(vo2Var);
            cxh.a(view);
            ncbVar.addView(view, nqh.e(56, 56, 17));
            frameLayout = ncbVar;
        }
        return new ue9(frameLayout);
    }
}
