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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qf(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                iu7 iu7Var = (iu7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = zg7.s1(ygc.t0).X3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                iu7Var.run();
                break;
            case 1:
                ((xg1) obj3).S0(i, (ArrayList) obj2, (Integer) obj);
                break;
            case 2:
                c cVar = (c) obj3;
                final ttc ttcVar = (ttc) obj2;
                ArrayList arrayList = ttcVar.b;
                ej8 ej8Var = (ej8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final int i2 = 0;
                while (i2 < arrayList.size()) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    boolean z = i2 == ttcVar.c;
                    j63 j63Var = cp3.J0;
                    arrayList2.add(new k7(context, charSequence, null, this.b, z));
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    arrayList3.add(new Runnable() { // from class: ez1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = objArr2;
                            int i3 = i2;
                            ttc ttcVar2 = ttcVar;
                            switch (b3) {
                                case 0:
                                    ttcVar2.d.a(Integer.valueOf(i3));
                                    break;
                                default:
                                    ttcVar2.d.a(Integer.valueOf(i3));
                                    break;
                            }
                        }
                    });
                    i2++;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ej8Var.s;
                Activity activity = ej8Var.a;
                stb stbVar = ej8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, stbVar, activity);
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, pf6.M0(2131753741, null), false, ej8Var.r).setOnClickListener(new ov7(ej8Var, (byte) 18));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(activity, stbVar), tye.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    Runnable runnable = (Runnable) arrayList3.get(i3);
                    view2.setBackground(xtb.f0(xtb.p1(0.12f, xtb.v0(xtb.E8, stbVar)), 2, -1));
                    view2.setMinimumWidth(ol.M(220.0f));
                    view2.setOnClickListener(new dj8(ej8Var, runnable, (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, tye.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                break;
            case 3:
                c cVar2 = (c) obj3;
                final ttc ttcVar2 = (ttc) obj2;
                ArrayList arrayList4 = ttcVar2.b;
                iz4 iz4Var = (iz4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                final int i4 = 0;
                while (i4 < arrayList4.size()) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    boolean z2 = i4 == ttcVar2.c;
                    j63 j63Var2 = cp3.J0;
                    arrayList5.add(new k7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() { // from class: ez1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i32 = i4;
                            ttc ttcVar22 = ttcVar2;
                            switch (b3) {
                                case 0:
                                    ttcVar22.d.a(Integer.valueOf(i32));
                                    break;
                                default:
                                    ttcVar22.d.a(Integer.valueOf(i32));
                                    break;
                            }
                        }
                    });
                    i4++;
                }
                iz4Var.h(arrayList5, arrayList6);
                break;
            case 4:
                ed5 ed5Var = (ed5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) ed5Var.P2.d.f(t87.B1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    ed5Var.m1(groupCallParticipant, t87.B1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    hc5 hc5Var = ed5Var.Q4;
                    if (hc5Var != null) {
                        hc5Var.dismiss();
                        break;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        ed5Var.O0(true);
                        break;
                    }
                }
                break;
            case 5:
                a61 a61Var = (a61) obj3;
                Context context3 = (Context) obj2;
                ky0 ky0Var = (ky0) obj;
                if (!a61Var.R) {
                    a61Var.setLoading(true);
                    int i5 = this.b;
                    p48.a(context3, i5, new f((Object) a61Var, (Object) context3, (Object) ky0Var, i5, (byte) 8));
                    break;
                }
                break;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.Z6;
                ((m8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    ol.g(str);
                    if (i == profileActivity.P3) {
                        b41.b0(profileActivity).i(pf6.M0(2131752734, null)).j();
                    } else {
                        b41.b0(profileActivity).i(pf6.M0(2131752666, null)).j();
                    }
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                r5c r5cVar = (r5c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                zg7 messagesController = r5cVar.getMessagesController();
                long j = -r5cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    r5cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    r5cVar.finishPreviewFragment();
                    if (b41.a(r5cVar)) {
                        b41.z(r5cVar, 4, 0, r5cVar.getResourceProvider()).j();
                        break;
                    }
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qf(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ qf(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
