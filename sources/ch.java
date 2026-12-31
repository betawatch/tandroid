// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ch(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object[] objArr = 0;
        int i = this.b;
        final byte b2 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                int[] iArr = (int[]) obj3;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj2;
                yu7 yu7Var = (yu7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                yu7Var.run();
                break;
            case 1:
                ((vg1) obj3).a1(i, (ArrayList) obj2, (Integer) obj);
                break;
            case 2:
                c cVar = (c) obj3;
                final rwf rwfVar = (rwf) obj2;
                ArrayList arrayList = rwfVar.b;
                ij8 ij8Var = (ij8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final int i2 = 0;
                while (i2 < arrayList.size()) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    boolean z = i2 == rwfVar.c;
                    t43 t43Var = xo3.M0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    arrayList3.add(new Runnable() { // from class: dy1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = objArr2;
                            int i3 = i2;
                            rwf rwfVar2 = rwfVar;
                            switch (b3) {
                                case 0:
                                    rwfVar2.d.a(Integer.valueOf(i3));
                                    break;
                                default:
                                    rwfVar2.d.a(Integer.valueOf(i3));
                                    break;
                            }
                        }
                    });
                    i2++;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ij8Var.s;
                Activity activity = ij8Var.a;
                wue wueVar = ij8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, wueVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, rf6.M0(2131753710, null), false, ij8Var.r).setOnClickListener(new ln6(ij8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, wueVar), g2i.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    Runnable runnable = (Runnable) arrayList3.get(i3);
                    view2.setBackground(ave.d0(ave.q1(0.12f, ave.u0(ave.y8, wueVar)), 2, -1));
                    view2.setMinimumWidth(pm.M(220.0f));
                    view2.setOnClickListener(new hj8(ij8Var, runnable, (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, g2i.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                break;
            case 3:
                c cVar2 = (c) obj3;
                final rwf rwfVar2 = (rwf) obj2;
                ArrayList arrayList4 = rwfVar2.b;
                d05 d05Var = (d05) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                final int i4 = 0;
                while (i4 < arrayList4.size()) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    boolean z2 = i4 == rwfVar2.c;
                    t43 t43Var2 = xo3.M0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() { // from class: dy1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i32 = i4;
                            rwf rwfVar22 = rwfVar2;
                            switch (b3) {
                                case 0:
                                    rwfVar22.d.a(Integer.valueOf(i32));
                                    break;
                                default:
                                    rwfVar22.d.a(Integer.valueOf(i32));
                                    break;
                            }
                        }
                    });
                    i4++;
                }
                d05Var.h(arrayList5, arrayList6);
                break;
            case 4:
                rd5 rd5Var = (rd5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                xyb xybVar = (xyb) obj;
                if (i < arrayList7.size()) {
                    xyb xybVar2 = (xyb) rd5Var.S2.d.f(z77.G1(xybVar.peer));
                    if (xybVar2 != null) {
                        xybVar = xybVar2;
                    }
                    rd5Var.n1(xybVar, z77.G1(xybVar.peer), ((Integer) arrayList7.get(i)).intValue());
                    yc5 yc5Var = rd5Var.T4;
                    if (yc5Var != null) {
                        yc5Var.dismiss();
                        break;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        rd5Var.P0(true);
                        break;
                    }
                }
                break;
            case 5:
                k61 k61Var = (k61) obj3;
                Context context3 = (Context) obj2;
                sy0 sy0Var = (sy0) obj;
                if (!k61Var.U) {
                    k61Var.setLoading(true);
                    int i5 = this.b;
                    up.c(context3, i5, new e((Object) k61Var, (Object) context3, (Object) sy0Var, i5, (byte) 8));
                    break;
                }
                break;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.o7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    pm.g(str);
                    if (i == profileActivity.S3) {
                        j41.b0(profileActivity).i(rf6.M0(2131752704, null)).j();
                    } else {
                        j41.b0(profileActivity).i(rf6.M0(2131752636, null)).j();
                    }
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                l6f l6fVar = (l6f) obj3;
                fyb fybVar = (fyb) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                gg7 messagesController = l6fVar.getMessagesController();
                long j = -l6fVar.a;
                if (messagesController.t2(j, fybVar.id, null)) {
                    l6fVar.getNotificationsController().J(j, fybVar.id, false);
                    l6fVar.finishPreviewFragment();
                    if (j41.a(l6fVar)) {
                        j41.z(l6fVar, 4, 0, l6fVar.getResourceProvider()).j();
                        break;
                    }
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ch(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ch(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
