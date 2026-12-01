// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn0 implements nu7, e89, ed {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, vhc vhcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = vhcVar;
    }

    @Override // nu7
    public final void e(pu7 pu7Var, int i) {
        ji jiVar = (ji) this.c;
        hn0 hn0Var = (hn0) this.d;
        in0 in0Var = (in0) this.e;
        pu7 pu7Var2 = (pu7) this.f;
        try {
            jiVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (pu7Var.getTag() != null && pu7Var.getTag().equals("DAY")) {
            if (pu7Var.getValue() == pu7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        pu7Var.setMinValue(pu7Var.getMinValue() + 1);
                        hn0Var.setMinValue(0);
                    } else {
                        hn0Var.setMinValue(i2 + 1);
                    }
                    in0Var.setMinValue(0);
                } else {
                    hn0Var.setMinValue(i2);
                    in0Var.setMinValue(i3);
                }
            } else if (pu7Var.getValue() == pu7Var.getMaxValue()) {
                hn0Var.setMaxValue(this.a);
                in0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                hn0Var.setMinValue(0);
                in0Var.setMinValue(0);
                hn0Var.setMaxValue(23);
                in0Var.setMaxValue(11);
            }
        }
        if (pu7Var.getTag() != null && pu7Var.getTag().equals("HOUR") && pu7Var2.getValue() == pu7Var2.getMinValue()) {
            if (pu7Var.getValue() != pu7Var.getMinValue()) {
                in0Var.setMinValue(0);
                in0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                in0Var.setMinValue(0);
            } else {
                in0Var.setMinValue(i4);
            }
        }
    }

    @Override // e89
    public final void f(g89 g89Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        lnc lncVar = (lnc) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (lncVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        vhc vhcVar = (vhc) this.f;
        int i2 = this.a;
        if (!dgc.h(i2).p()) {
            new op8((e) new iha(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new kh(zArr2, vhcVar, i2, updateemojistatus, (byte) 8));
    }

    public /* synthetic */ bn0(ji jiVar, hn0 hn0Var, in0 in0Var, int i, int i2, pu7 pu7Var) {
        this.c = jiVar;
        this.d = hn0Var;
        this.e = in0Var;
        this.a = i;
        this.b = i2;
        this.f = pu7Var;
    }

    public /* synthetic */ bn0(SparseIntArray sparseIntArray, int i, int i2, lnc lncVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = lncVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
