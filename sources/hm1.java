// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ hm1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pr1 pr1Var;
        View sendButton;
        View sendButton2;
        byte b = this.a;
        byte b2 = 1;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                if (ku1Var.getUserConfig().p()) {
                    ku1Var.Wc = null;
                    ku1Var.Ud(true);
                    d41.b0(ku1Var).c(md6.M0(2131754481, null)).j();
                    ku1Var.getMessagesController().o0(true);
                    break;
                } else {
                    ku1Var.showDialog(new gn8((e) ku1Var, 3, true));
                    break;
                }
            case 1:
                ku1Var.e0.v1();
                break;
            case 2:
                ArrayList arrayList = ku1Var.R6;
                for (int i = 0; i < arrayList.size(); i++) {
                    a9c a9cVar = ((n57) arrayList.get(i)).k;
                    if (a9cVar.mentioned && !a9cVar.media_unread) {
                        a9cVar.media_unread = false;
                    }
                }
                ku1Var.I6 = 0;
                ku1Var.getMessagesController().z3(ku1Var.q6, ku1Var.b());
                ku1Var.J6 = true;
                ku1Var.Dc(false);
                o8 o8Var = ku1Var.p9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    break;
                }
                break;
            case 3:
                ArrayList arrayList2 = ku1Var.R6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((n57) arrayList2.get(i2)).x5();
                }
                ku1Var.E1 = 0;
                ku1Var.Ed(true);
                ku1Var.getMessagesController().E3(ku1Var.q6, ku1Var.b());
                o8 o8Var2 = ku1Var.p9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    break;
                }
                break;
            case 4:
                ArrayList arrayList3 = ku1Var.R6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    a9c a9cVar2 = ((n57) arrayList3.get(i3)).k;
                    if (a9cVar2 != null) {
                        fec fecVar = a9cVar2.media;
                        if (fecVar instanceof bfc) {
                            ((bfc) fecVar).results.has_unread_votes = false;
                        }
                    }
                }
                ku1Var.F1 = 0;
                ku1Var.Dd(true);
                ku1Var.getMessagesController().D3(ku1Var.q6, ku1Var.b());
                o8 o8Var3 = ku1Var.p9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    break;
                }
                break;
            case 5:
                ku1Var.l5();
                break;
            case 6:
                ku1Var.W4(false, false, false);
                break;
            case 7:
                ku1Var.W4(false, true, false);
                break;
            case 8:
                ku1Var.W4(true, false, false);
                break;
            case 9:
                ku1Var.resumeDelayedFragmentAnimation();
                qp1 qp1Var = ku1Var.Fa;
                pm.r(qp1Var);
                qp1Var.run();
                ku1Var.getNotificationCenter().o();
                break;
            case 10:
                int childCount = ku1Var.E0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = ku1Var.E0.getChildAt(i4);
                    if (childAt instanceof nb2) {
                        nb2 nb2Var = (nb2) childAt;
                        if (nb2Var.getMessageObject().D == 4) {
                            nb2Var.P1();
                        }
                    }
                }
                break;
            case 11:
                qq1 qq1Var = ku1Var.Q8;
                if (qq1Var != null && qq1Var.getParent() != null) {
                    ku1Var.E0.n1();
                    ku1Var.S8.setDrawingReady(false);
                    ku1Var.Q8.setTag(null);
                    ku1Var.q1.removeView(ku1Var.Q8);
                    break;
                }
                break;
            case 12:
                x8d x8dVar = ku1Var.z8;
                ku1Var.Tb(x8dVar != null ? x8dVar.theme : null);
                break;
            case 13:
                if (ku1Var.getParentActivity() != null && ku1Var.fragmentView != null && (pr1Var = ku1Var.e0) != null && (sendButton = pr1Var.getSendButton()) != null && ku1Var.e0.getEditField() != null && ku1Var.e0.getEditField().getText().length() >= 5) {
                    boolean z = yda.a;
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    yda.J = System.currentTimeMillis();
                    int i5 = yda.I + 1;
                    yda.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", yda.J);
                    edit.apply();
                    if (ku1Var.z2 == null) {
                        yh5 D4 = ku1Var.D4(280.0f, 3, -1, true);
                        ku1Var.z2 = D4;
                        D4.y0 = 0.0f;
                        D4.z0 = pm.M(56.0f) / 2.0f;
                        ku1Var.z2.v(md6.M0(2131745376, null));
                    }
                    ku1Var.z2.A(sendButton, true);
                    ku1Var.A2 = true;
                    break;
                }
                break;
            case 14:
                ku1Var.V4 = null;
                ku1Var.W7();
                ku1Var.Y7();
                break;
            case 15:
                ku1Var.U9 = false;
                ku1Var.M7(true);
                break;
            case 16:
                ku1Var.N7 = null;
                s sVar = ku1Var.u3;
                if (sVar != null) {
                    rs5 cameraContainer = sVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<rs5, Float>) View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<rs5, Float>) View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, (Property<rs5, Float>) property, 0.0f), ObjectAnimator.ofFloat(ku1Var.u3.getButtonsLayout(), (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(ku1Var.u3.getPaint(), hp.b, 0), ObjectAnimator.ofFloat(ku1Var.u3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                    animatorSet.addListener(new pp1(ku1Var, b2));
                    animatorSet.start();
                    break;
                }
                break;
            case 17:
                if (ku1Var.getParentActivity() != null && ku1Var.fragmentView != null && ku1Var.e0 != null && ku1Var.ob == null && ku1Var.getMessagesController().Q1(ku1Var.a()) <= 0 && (sendButton2 = ku1Var.e0.getSendButton()) != null && ku1Var.e0.getEditField() != null && ku1Var.e0.getEditField().getText().length() != 0) {
                    boolean z2 = yda.a;
                    SharedPreferences.Editor edit2 = rd7.g1().edit();
                    yda.L = System.currentTimeMillis();
                    int i6 = yda.K + 1;
                    yda.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", yda.L);
                    edit2.apply();
                    if (ku1Var.B2 == null) {
                        yh5 D42 = ku1Var.D4(280.0f, 3, -1, true);
                        ku1Var.B2 = D42;
                        D42.y0 = 0.0f;
                        D42.v(md6.M0(2131745378, null));
                    }
                    ku1Var.B2.A(sendButton2, true);
                    ku1Var.C2 = true;
                    break;
                }
                break;
            case 18:
                if (ku1Var.Fb) {
                    ku1Var.Fb = false;
                    if (ku1Var.I0 != null && !ku1Var.isFinishing()) {
                        ku1Var.hd(true);
                        break;
                    }
                }
                break;
            case 19:
                ArrayList arrayList4 = ku1Var.R6;
                ku1Var.Rc = System.currentTimeMillis();
                if (ku1Var.E0 != null && ku1Var.H0 != null) {
                    int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i8 = TLObject.FLAG_31;
                    for (int i9 = 0; i9 < ku1Var.E0.getChildCount(); i9++) {
                        View childAt2 = ku1Var.E0.getChildAt(i9);
                        if (childAt2 instanceof nb2) {
                            nb2 nb2Var2 = (nb2) childAt2;
                            if (nb2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < nb2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int j1 = ((n57) nb2Var2.getCurrentMessagesGroup().d.get(i10)).j1();
                                    i7 = Math.min(i7, j1);
                                    i8 = Math.max(i8, j1);
                                }
                            } else if (nb2Var2.getMessageObject() != null) {
                                int j12 = nb2Var2.getMessageObject().j1();
                                i7 = Math.min(i7, j12);
                                i8 = Math.max(i8, j12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            n57 n57Var = (n57) arrayList4.get(i11);
                            i57 i57Var = (i57) ku1Var.U6.f(n57Var.h1());
                            if (i57Var != null) {
                                ArrayList arrayList6 = i57Var.d;
                                if (!arrayList5.contains(Long.valueOf(i57Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        n57 n57Var2 = (n57) arrayList6.get(i12);
                                        if (n57Var2 != null) {
                                            int j13 = n57Var2.j1();
                                            ku1Var.getMessagesController().o4.j(n57Var2, j13 >= i7 + (-7) && j13 <= i8 + 7, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(i57Var.a));
                                }
                            } else {
                                int j14 = n57Var.j1();
                                ku1Var.getMessagesController().o4.j(n57Var, j14 >= i7 + (-7) && j14 <= i8 + 7, false);
                            }
                        }
                    }
                }
                if (ku1Var.e5 > 0 && ku1Var.c5 != null) {
                    ku1Var.getMessagesController().o4.j((n57) ku1Var.c5.get(Integer.valueOf(ku1Var.e5)), true, false);
                }
                ku1Var.Zd();
                break;
            case 20:
                pm.F2(ku1Var.c1);
                break;
            case 21:
                ku1Var.K7();
                ku1Var.Bd(0, true);
                break;
            case 22:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 23:
                pr1 pr1Var2 = ku1Var.e0;
                if (pr1Var2 != null) {
                    pr1Var2.V0(true);
                    break;
                }
                break;
            case 24:
                ku1Var.sa();
                break;
            case 25:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 26:
                ku1Var.H9();
                break;
            case 27:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 28:
                ku1Var.finishFragment();
                break;
            default:
                pm.F2(ku1Var.e1);
                break;
        }
    }
}
