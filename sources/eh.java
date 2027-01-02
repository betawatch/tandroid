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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ eh(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                ls7 ls7Var = (ls7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = rd7.w1(yhf.w0).c4.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                ls7Var.run();
                break;
            case 1:
                ((pg1) obj3).a1(i, (ArrayList) obj2, (Integer) obj);
                break;
            case 2:
                c cVar = (c) obj3;
                final pwf pwfVar = (pwf) obj2;
                ArrayList arrayList = pwfVar.b;
                og8 og8Var = (og8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final int i2 = 0;
                while (i2 < arrayList.size()) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    boolean z = i2 == pwfVar.c;
                    q33 q33Var = on3.M0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    arrayList3.add(new Runnable() { // from class: qx1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = objArr2;
                            int i3 = i2;
                            pwf pwfVar2 = pwfVar;
                            switch (b3) {
                                case 0:
                                    pwfVar2.d.a(Integer.valueOf(i3));
                                    break;
                                default:
                                    pwfVar2.d.a(Integer.valueOf(i3));
                                    break;
                            }
                        }
                    });
                    i2++;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = og8Var.s;
                Activity activity = og8Var.a;
                ave aveVar = og8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, aveVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, md6.M0(2131753710, null), false, og8Var.r).setOnClickListener(new gl6(og8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, aveVar), f2i.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    Runnable runnable = (Runnable) arrayList3.get(i3);
                    view2.setBackground(eve.d0(eve.q1(0.12f, eve.u0(eve.y8, aveVar)), 2, -1));
                    view2.setMinimumWidth(pm.M(220.0f));
                    view2.setOnClickListener(new ng8(og8Var, runnable, (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, f2i.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                break;
            case 3:
                c cVar2 = (c) obj3;
                final pwf pwfVar2 = (pwf) obj2;
                ArrayList arrayList4 = pwfVar2.b;
                iy4 iy4Var = (iy4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                final int i4 = 0;
                while (i4 < arrayList4.size()) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    boolean z2 = i4 == pwfVar2.c;
                    q33 q33Var2 = on3.M0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() { // from class: qx1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i32 = i4;
                            pwf pwfVar22 = pwfVar2;
                            switch (b3) {
                                case 0:
                                    pwfVar22.d.a(Integer.valueOf(i32));
                                    break;
                                default:
                                    pwfVar22.d.a(Integer.valueOf(i32));
                                    break;
                            }
                        }
                    });
                    i4++;
                }
                iy4Var.h(arrayList5, arrayList6);
                break;
            case 4:
                vb5 vb5Var = (vb5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                pwb pwbVar = (pwb) obj;
                if (i < arrayList7.size()) {
                    pwb pwbVar2 = (pwb) vb5Var.S2.d.f(n57.G1(pwbVar.peer));
                    if (pwbVar2 != null) {
                        pwbVar = pwbVar2;
                    }
                    vb5Var.n1(pwbVar, n57.G1(pwbVar.peer), ((Integer) arrayList7.get(i)).intValue());
                    cb5 cb5Var = vb5Var.T4;
                    if (cb5Var != null) {
                        cb5Var.dismiss();
                        break;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        vb5Var.P0(true);
                        break;
                    }
                }
                break;
            case 5:
                e61 e61Var = (e61) obj3;
                Context context3 = (Context) obj2;
                ny0 ny0Var = (ny0) obj;
                if (!e61Var.U) {
                    e61Var.setLoading(true);
                    int i5 = this.b;
                    up.c(context3, i5, new e((Object) e61Var, (Object) context3, (Object) ny0Var, i5, (byte) 8));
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
                        d41.b0(profileActivity).i(md6.M0(2131752704, null)).j();
                    } else {
                        d41.b0(profileActivity).i(md6.M0(2131752636, null)).j();
                    }
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                n6f n6fVar = (n6f) obj3;
                xvb xvbVar = (xvb) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                rd7 messagesController = n6fVar.getMessagesController();
                long j = -n6fVar.a;
                if (messagesController.t2(j, xvbVar.id, null)) {
                    n6fVar.getNotificationsController().L(j, xvbVar.id, false);
                    n6fVar.finishPreviewFragment();
                    if (d41.a(n6fVar)) {
                        d41.z(n6fVar, 4, 0, n6fVar.getResourceProvider()).j();
                        break;
                    }
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ eh(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ eh(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
