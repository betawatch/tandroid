// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp0 implements m58, ck9, ve {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mp0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, ege egeVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = egeVar;
    }

    @Override // m58
    public final void f(o58 o58Var, int i) {
        ek ekVar = (ek) this.c;
        rp0 rp0Var = (rp0) this.d;
        sp0 sp0Var = (sp0) this.e;
        o58 o58Var2 = (o58) this.f;
        try {
            ekVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (o58Var.getTag() != null && o58Var.getTag().equals("DAY")) {
            if (o58Var.getValue() == o58Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        o58Var.setMinValue(o58Var.getMinValue() + 1);
                        rp0Var.setMinValue(0);
                    } else {
                        rp0Var.setMinValue(i2 + 1);
                    }
                    sp0Var.setMinValue(0);
                } else {
                    rp0Var.setMinValue(i2);
                    sp0Var.setMinValue(i3);
                }
            } else if (o58Var.getValue() == o58Var.getMaxValue()) {
                rp0Var.setMaxValue(this.a);
                sp0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                rp0Var.setMinValue(0);
                sp0Var.setMinValue(0);
                rp0Var.setMaxValue(23);
                sp0Var.setMaxValue(11);
            }
        }
        if (o58Var.getTag() != null && o58Var.getTag().equals("HOUR") && o58Var2.getValue() == o58Var2.getMinValue()) {
            if (o58Var.getValue() != o58Var.getMinValue()) {
                sp0Var.setMinValue(0);
                sp0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                sp0Var.setMinValue(0);
            } else {
                sp0Var.setMinValue(i4);
            }
        }
    }

    @Override // ck9
    public final void i(ek9 ek9Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        ane aneVar = (ane) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (aneVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        ege egeVar = (ege) this.f;
        int i2 = this.a;
        if (!aee.h(i2).p()) {
            new w09((e) new aua(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        ttc ttcVar = new ttc();
        TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
        tL_emojiStatus.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            tL_emojiStatus.flags |= 1;
            tL_emojiStatus.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        ttcVar.emoji_status = tL_emojiStatus;
        ConnectionsManager.getInstance(i2).sendRequest(ttcVar, new fj((Object) zArr2, (Object) egeVar, i2, (Object) ttcVar, (byte) 8));
    }

    public /* synthetic */ mp0(ek ekVar, rp0 rp0Var, sp0 sp0Var, int i, int i2, o58 o58Var) {
        this.c = ekVar;
        this.d = rp0Var;
        this.e = sp0Var;
        this.a = i;
        this.b = i2;
        this.f = o58Var;
    }

    public /* synthetic */ mp0(SparseIntArray sparseIntArray, int i, int i2, ane aneVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = aneVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
