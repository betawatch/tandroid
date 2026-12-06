// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn0 implements uw7, na9, td {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, mkc mkcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = mkcVar;
    }

    @Override // na9
    public final void f(pa9 pa9Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        cqc cqcVar = (cqc) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (cqcVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // uw7
    public final void h(ww7 ww7Var, int i) {
        yi yiVar = (yi) this.c;
        zn0 zn0Var = (zn0) this.d;
        ao0 ao0Var = (ao0) this.e;
        ww7 ww7Var2 = (ww7) this.f;
        try {
            yiVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (ww7Var.getTag() != null && ww7Var.getTag().equals("DAY")) {
            if (ww7Var.getValue() == ww7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        ww7Var.setMinValue(ww7Var.getMinValue() + 1);
                        zn0Var.setMinValue(0);
                    } else {
                        zn0Var.setMinValue(i2 + 1);
                    }
                    ao0Var.setMinValue(0);
                } else {
                    zn0Var.setMinValue(i2);
                    ao0Var.setMinValue(i3);
                }
            } else if (ww7Var.getValue() == ww7Var.getMaxValue()) {
                zn0Var.setMaxValue(this.a);
                ao0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                zn0Var.setMinValue(0);
                ao0Var.setMinValue(0);
                zn0Var.setMaxValue(23);
                ao0Var.setMaxValue(11);
            }
        }
        if (ww7Var.getTag() != null && ww7Var.getTag().equals("HOUR") && ww7Var2.getValue() == ww7Var2.getMinValue()) {
            if (ww7Var.getValue() != ww7Var.getMinValue()) {
                ao0Var.setMinValue(0);
                ao0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                ao0Var.setMinValue(0);
            } else {
                ao0Var.setMinValue(i4);
            }
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        mkc mkcVar = (mkc) this.f;
        int i2 = this.a;
        if (!uic.h(i2).p()) {
            new tr8((e) new pja(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new zh(zArr2, mkcVar, i2, updateemojistatus, (byte) 8));
    }

    public /* synthetic */ tn0(yi yiVar, zn0 zn0Var, ao0 ao0Var, int i, int i2, ww7 ww7Var) {
        this.c = yiVar;
        this.d = zn0Var;
        this.e = ao0Var;
        this.a = i;
        this.b = i2;
        this.f = ww7Var;
    }

    public /* synthetic */ tn0(SparseIntArray sparseIntArray, int i, int i2, cqc cqcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = cqcVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
