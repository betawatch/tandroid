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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dg(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                yy7 yy7Var = (yy7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = pk7.u1(znc.t0).Z3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.J0.run();
                yy7Var.run();
                break;
            case 1:
                ((fh1) obj3).T0(i, (ArrayList) obj2, (Integer) obj);
                break;
            case 2:
                c cVar = (c) obj3;
                final m1d m1dVar = (m1d) obj2;
                ArrayList arrayList = m1dVar.b;
                mo8 mo8Var = (mo8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final int i2 = 0;
                while (i2 < arrayList.size()) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    boolean z = i2 == m1dVar.c;
                    a73 a73Var = cq3.J0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    arrayList3.add(new Runnable() { // from class: cz1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = objArr2;
                            int i3 = i2;
                            m1d m1dVar2 = m1dVar;
                            switch (b3) {
                                case 0:
                                    m1dVar2.d.a(Integer.valueOf(i3));
                                    break;
                                default:
                                    m1dVar2.d.a(Integer.valueOf(i3));
                                    break;
                            }
                        }
                    });
                    i2++;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = mo8Var.s;
                Activity activity = mo8Var.a;
                k0c k0cVar = mo8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, k0cVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, wi6.M0(2131753742, null), false, mo8Var.r).setOnClickListener(new v17(mo8Var, (byte) 23));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, k0cVar), n6f.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    Runnable runnable = (Runnable) arrayList3.get(i3);
                    view2.setBackground(p0c.d0(p0c.p1(0.12f, p0c.u0(p0c.y8, k0cVar)), 2, -1));
                    view2.setMinimumWidth(bm.M(220.0f));
                    view2.setOnClickListener(new lo8(mo8Var, runnable, (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, n6f.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                break;
            case 3:
                c cVar2 = (c) obj3;
                final m1d m1dVar2 = (m1d) obj2;
                ArrayList arrayList4 = m1dVar2.b;
                y15 y15Var = (y15) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                final int i4 = 0;
                while (i4 < arrayList4.size()) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    boolean z2 = i4 == m1dVar2.c;
                    a73 a73Var2 = cq3.J0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() { // from class: cz1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i32 = i4;
                            m1d m1dVar22 = m1dVar2;
                            switch (b3) {
                                case 0:
                                    m1dVar22.d.a(Integer.valueOf(i32));
                                    break;
                                default:
                                    m1dVar22.d.a(Integer.valueOf(i32));
                                    break;
                            }
                        }
                    });
                    i4++;
                }
                y15Var.h(arrayList5, arrayList6);
                break;
            case 4:
                jg5 jg5Var = (jg5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) jg5Var.P2.d.f(fc7.F1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    jg5Var.n1(groupCallParticipant, fc7.F1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    mf5 mf5Var = jg5Var.Q4;
                    if (mf5Var != null) {
                        mf5Var.dismiss();
                        break;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        jg5Var.P0(true);
                        break;
                    }
                }
                break;
            case 5:
                l61 l61Var = (l61) obj3;
                Context context3 = (Context) obj2;
                ry0 ry0Var = (ry0) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    int i5 = this.b;
                    x98.a(context3, i5, new f((Object) l61Var, (Object) context3, (Object) ry0Var, i5, (byte) 8));
                    break;
                }
                break;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.g7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    bm.g(str);
                    if (i == profileActivity.P3) {
                        j41.b0(profileActivity).i(wi6.M0(2131752736, null)).j();
                    } else {
                        j41.b0(profileActivity).i(wi6.M0(2131752668, null)).j();
                    }
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                scc sccVar = (scc) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                pk7 messagesController = sccVar.getMessagesController();
                long j = -sccVar.a;
                if (messagesController.r2(j, tL_forumTopic.id, null)) {
                    sccVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    sccVar.finishPreviewFragment();
                    if (j41.a(sccVar)) {
                        j41.z(sccVar, 4, 0, sccVar.getResourceProvider()).j();
                        break;
                    }
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dg(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ dg(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
