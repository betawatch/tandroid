// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm0 implements it7, a79, fd {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qm0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, ngc ngcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = ngcVar;
    }

    @Override // it7
    public final void e(kt7 kt7Var, int i) {
        ki kiVar = (ki) this.c;
        wm0 wm0Var = (wm0) this.d;
        xm0 xm0Var = (xm0) this.e;
        kt7 kt7Var2 = (kt7) this.f;
        try {
            kiVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (kt7Var.getTag() != null && kt7Var.getTag().equals("DAY")) {
            if (kt7Var.getValue() == kt7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        kt7Var.setMinValue(kt7Var.getMinValue() + 1);
                        wm0Var.setMinValue(0);
                    } else {
                        wm0Var.setMinValue(i2 + 1);
                    }
                    xm0Var.setMinValue(0);
                } else {
                    wm0Var.setMinValue(i2);
                    xm0Var.setMinValue(i3);
                }
            } else if (kt7Var.getValue() == kt7Var.getMaxValue()) {
                wm0Var.setMaxValue(this.a);
                xm0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                wm0Var.setMinValue(0);
                xm0Var.setMinValue(0);
                wm0Var.setMaxValue(23);
                xm0Var.setMaxValue(11);
            }
        }
        if (kt7Var.getTag() != null && kt7Var.getTag().equals("HOUR") && kt7Var2.getValue() == kt7Var2.getMinValue()) {
            if (kt7Var.getValue() != kt7Var.getMinValue()) {
                xm0Var.setMinValue(0);
                xm0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                xm0Var.setMinValue(0);
            } else {
                xm0Var.setMinValue(i4);
            }
        }
    }

    @Override // a79
    public final void f(c79 c79Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        emc emcVar = (emc) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (emcVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        ngc ngcVar = (ngc) this.f;
        int i2 = this.a;
        if (!wec.h(i2).p()) {
            new io8((e) new dga(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new lh(zArr2, ngcVar, i2, updateemojistatus, (byte) 8));
    }

    public /* synthetic */ qm0(ki kiVar, wm0 wm0Var, xm0 xm0Var, int i, int i2, kt7 kt7Var) {
        this.c = kiVar;
        this.d = wm0Var;
        this.e = xm0Var;
        this.a = i;
        this.b = i2;
        this.f = kt7Var;
    }

    public /* synthetic */ qm0(SparseIntArray sparseIntArray, int i, int i2, emc emcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = emcVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
