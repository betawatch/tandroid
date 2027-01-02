// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho0 implements et7, u49, te {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ho0(int i, boolean[] zArr, dsb dsbVar, int i2, boolean[] zArr2, xjf xjfVar) {
        this.a = i;
        this.c = zArr;
        this.d = dsbVar;
        this.b = i2;
        this.e = zArr2;
        this.f = xjfVar;
    }

    @Override // u49
    public final void e(w49 w49Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        drf drfVar = (drf) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (drfVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // et7
    public final void f(gt7 gt7Var, int i) {
        wj wjVar = (wj) this.c;
        mo0 mo0Var = (mo0) this.d;
        no0 no0Var = (no0) this.e;
        gt7 gt7Var2 = (gt7) this.f;
        try {
            wjVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (gt7Var.getTag() != null && gt7Var.getTag().equals("DAY")) {
            if (gt7Var.getValue() == gt7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        gt7Var.setMinValue(gt7Var.getMinValue() + 1);
                        mo0Var.setMinValue(0);
                    } else {
                        mo0Var.setMinValue(i2 + 1);
                    }
                    no0Var.setMinValue(0);
                } else {
                    mo0Var.setMinValue(i2);
                    no0Var.setMinValue(i3);
                }
            } else if (gt7Var.getValue() == gt7Var.getMaxValue()) {
                mo0Var.setMaxValue(this.a);
                no0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                mo0Var.setMinValue(0);
                no0Var.setMinValue(0);
                mo0Var.setMaxValue(23);
                no0Var.setMaxValue(11);
            }
        }
        if (gt7Var.getTag() != null && gt7Var.getTag().equals("HOUR") && gt7Var2.getValue() == gt7Var2.getMinValue()) {
            if (gt7Var.getValue() != gt7Var.getMinValue()) {
                no0Var.setMinValue(0);
                no0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                no0Var.setMinValue(0);
            } else {
                no0Var.setMinValue(i4);
            }
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        dsb dsbVar = (dsb) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        xjf xjfVar = (xjf) this.f;
        int i2 = this.a;
        if (!yhf.h(i2).p()) {
            new gn8((e) new oba(null, (byte) 0), 12, false).show();
            return;
        }
        zArr[0] = true;
        izd izdVar = new izd();
        ytb ytbVar = new ytb();
        ytbVar.document_id = dsbVar.id;
        int i3 = this.b;
        if (i3 > 0) {
            ytbVar.flags |= 1;
            ytbVar.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        izdVar.emoji_status = ytbVar;
        ConnectionsManager.getInstance(i2).sendRequest(izdVar, new wi(zArr2, xjfVar, i2, izdVar, (byte) 8));
    }

    public /* synthetic */ ho0(wj wjVar, mo0 mo0Var, no0 no0Var, int i, int i2, gt7 gt7Var) {
        this.c = wjVar;
        this.d = mo0Var;
        this.e = no0Var;
        this.a = i;
        this.b = i2;
        this.f = gt7Var;
    }

    public /* synthetic */ ho0(SparseIntArray sparseIntArray, int i, int i2, drf drfVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = drfVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
