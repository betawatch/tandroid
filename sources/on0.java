// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on0 implements dv7, w89, nd {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ on0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, qic qicVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = qicVar;
    }

    @Override // dv7
    public final void e(fv7 fv7Var, int i) {
        si siVar = (si) this.c;
        un0 un0Var = (un0) this.d;
        vn0 vn0Var = (vn0) this.e;
        fv7 fv7Var2 = (fv7) this.f;
        try {
            siVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (fv7Var.getTag() != null && fv7Var.getTag().equals("DAY")) {
            if (fv7Var.getValue() == fv7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        fv7Var.setMinValue(fv7Var.getMinValue() + 1);
                        un0Var.setMinValue(0);
                    } else {
                        un0Var.setMinValue(i2 + 1);
                    }
                    vn0Var.setMinValue(0);
                } else {
                    un0Var.setMinValue(i2);
                    vn0Var.setMinValue(i3);
                }
            } else if (fv7Var.getValue() == fv7Var.getMaxValue()) {
                un0Var.setMaxValue(this.a);
                vn0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                un0Var.setMinValue(0);
                vn0Var.setMinValue(0);
                un0Var.setMaxValue(23);
                vn0Var.setMaxValue(11);
            }
        }
        if (fv7Var.getTag() != null && fv7Var.getTag().equals("HOUR") && fv7Var2.getValue() == fv7Var2.getMinValue()) {
            if (fv7Var.getValue() != fv7Var.getMinValue()) {
                vn0Var.setMinValue(0);
                vn0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                vn0Var.setMinValue(0);
            } else {
                vn0Var.setMinValue(i4);
            }
        }
    }

    @Override // w89
    public final void f(y89 y89Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        goc gocVar = (goc) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (gocVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        qic qicVar = (qic) this.f;
        int i2 = this.a;
        if (!ygc.h(i2).p()) {
            new dq8((e) new xha(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new th(zArr2, qicVar, i2, updateemojistatus, (byte) 8));
    }

    public /* synthetic */ on0(si siVar, un0 un0Var, vn0 vn0Var, int i, int i2, fv7 fv7Var) {
        this.c = siVar;
        this.d = un0Var;
        this.e = vn0Var;
        this.a = i;
        this.b = i2;
        this.f = fv7Var;
    }

    public /* synthetic */ on0(SparseIntArray sparseIntArray, int i, int i2, goc gocVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = gocVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
