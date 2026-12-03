// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn0 implements cv7, v89, md {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, pic picVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = picVar;
    }

    @Override // cv7
    public final void e(ev7 ev7Var, int i) {
        ri riVar = (ri) this.c;
        tn0 tn0Var = (tn0) this.d;
        un0 un0Var = (un0) this.e;
        ev7 ev7Var2 = (ev7) this.f;
        try {
            riVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (ev7Var.getTag() != null && ev7Var.getTag().equals("DAY")) {
            if (ev7Var.getValue() == ev7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        ev7Var.setMinValue(ev7Var.getMinValue() + 1);
                        tn0Var.setMinValue(0);
                    } else {
                        tn0Var.setMinValue(i2 + 1);
                    }
                    un0Var.setMinValue(0);
                } else {
                    tn0Var.setMinValue(i2);
                    un0Var.setMinValue(i3);
                }
            } else if (ev7Var.getValue() == ev7Var.getMaxValue()) {
                tn0Var.setMaxValue(this.a);
                un0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                tn0Var.setMinValue(0);
                un0Var.setMinValue(0);
                tn0Var.setMaxValue(23);
                un0Var.setMaxValue(11);
            }
        }
        if (ev7Var.getTag() != null && ev7Var.getTag().equals("HOUR") && ev7Var2.getValue() == ev7Var2.getMinValue()) {
            if (ev7Var.getValue() != ev7Var.getMinValue()) {
                un0Var.setMinValue(0);
                un0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                un0Var.setMinValue(0);
            } else {
                un0Var.setMinValue(i4);
            }
        }
    }

    @Override // v89
    public final void f(x89 x89Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        foc focVar = (foc) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (focVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        pic picVar = (pic) this.f;
        int i2 = this.a;
        if (!xgc.h(i2).p()) {
            new cq8((e) new wha(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        TL_account.updateEmojiStatus updateemojistatus = new TL_account.updateEmojiStatus();
        TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
        tL_emojiStatus.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            tL_emojiStatus.flags |= 1;
            tL_emojiStatus.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        updateemojistatus.emoji_status = tL_emojiStatus;
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new sh(zArr2, picVar, i2, updateemojistatus, (byte) 8));
    }

    public /* synthetic */ nn0(ri riVar, tn0 tn0Var, un0 un0Var, int i, int i2, ev7 ev7Var) {
        this.c = riVar;
        this.d = tn0Var;
        this.e = un0Var;
        this.a = i;
        this.b = i2;
        this.f = ev7Var;
    }

    public /* synthetic */ nn0(SparseIntArray sparseIntArray, int i, int i2, foc focVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = focVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
