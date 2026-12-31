// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko0 implements tv7, i89, te {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ko0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, yjf yjfVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = yjfVar;
    }

    @Override // tv7
    public final void f(vv7 vv7Var, int i) {
        wj wjVar = (wj) this.c;
        po0 po0Var = (po0) this.d;
        qo0 qo0Var = (qo0) this.e;
        vv7 vv7Var2 = (vv7) this.f;
        try {
            wjVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (vv7Var.getTag() != null && vv7Var.getTag().equals("DAY")) {
            if (vv7Var.getValue() == vv7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        vv7Var.setMinValue(vv7Var.getMinValue() + 1);
                        po0Var.setMinValue(0);
                    } else {
                        po0Var.setMinValue(i2 + 1);
                    }
                    qo0Var.setMinValue(0);
                } else {
                    po0Var.setMinValue(i2);
                    qo0Var.setMinValue(i3);
                }
            } else if (vv7Var.getValue() == vv7Var.getMaxValue()) {
                po0Var.setMaxValue(this.a);
                qo0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                po0Var.setMinValue(0);
                qo0Var.setMinValue(0);
                po0Var.setMaxValue(23);
                qo0Var.setMaxValue(11);
            }
        }
        if (vv7Var.getTag() != null && vv7Var.getTag().equals("HOUR") && vv7Var2.getValue() == vv7Var2.getMinValue()) {
            if (vv7Var.getValue() != vv7Var.getMinValue()) {
                qo0Var.setMinValue(0);
                qo0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                qo0Var.setMinValue(0);
            } else {
                qo0Var.setMinValue(i4);
            }
        }
    }

    @Override // i89
    public final void i(k89 k89Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        erf erfVar = (erf) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (erfVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        yjf yjfVar = (yjf) this.f;
        int i2 = this.a;
        if (!zhf.h(i2).p()) {
            new gq8((e) new aga(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        dzd dzdVar = new dzd();
        swb swbVar = new swb();
        swbVar.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            swbVar.flags |= 1;
            swbVar.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        dzdVar.emoji_status = swbVar;
        ConnectionsManager.getInstance(i2).sendRequest(dzdVar, new xi((Object) zArr2, (Object) yjfVar, i2, (Object) dzdVar, (byte) 8));
    }

    public /* synthetic */ ko0(wj wjVar, po0 po0Var, qo0 qo0Var, int i, int i2, vv7 vv7Var) {
        this.c = wjVar;
        this.d = po0Var;
        this.e = qo0Var;
        this.a = i;
        this.b = i2;
        this.f = vv7Var;
    }

    public /* synthetic */ ko0(SparseIntArray sparseIntArray, int i, int i2, erf erfVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = erfVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
