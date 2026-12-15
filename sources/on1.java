// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ on1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ws1 ws1Var;
        View sendButton;
        View sendButton2;
        byte b = this.a;
        Object[] objArr = 0;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.a0.n1();
                break;
            case 1:
                ArrayList arrayList = gw1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((bb7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                gw1Var.D6 = 0;
                gw1Var.getMessagesController().w3(gw1Var.l6, gw1Var.c());
                gw1Var.E6 = true;
                gw1Var.lc(false);
                o8 o8Var = gw1Var.i9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList2 = gw1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((bb7) arrayList2.get(i2)).l5();
                }
                gw1Var.A1 = 0;
                gw1Var.kd(true);
                gw1Var.getMessagesController().B3(gw1Var.l6, gw1Var.c());
                o8 o8Var2 = gw1Var.i9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    break;
                }
                break;
            case 3:
                ArrayList arrayList3 = gw1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((bb7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                gw1Var.B1 = 0;
                gw1Var.jd(true);
                gw1Var.getMessagesController().A3(gw1Var.l6, gw1Var.c());
                o8 o8Var3 = gw1Var.i9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    break;
                }
                break;
            case 4:
                gw1Var.d5();
                break;
            case 5:
                zs1 zs1Var = gw1Var.K8;
                if (zs1Var != null && zs1Var.getParent() != null) {
                    gw1Var.A0.m1();
                    gw1Var.M8.setDrawingReady(false);
                    gw1Var.K8.setTag(null);
                    gw1Var.m1.removeView(gw1Var.K8);
                    break;
                }
                break;
            case 6:
                gw1Var.O4(false, false, false);
                break;
            case 7:
                gw1Var.O4(false, true, false);
                break;
            case 8:
                gw1Var.O4(true, false, false);
                break;
            case 9:
                gw1Var.resumeDelayedFragmentAnimation();
                jq1 jq1Var = gw1Var.ya;
                bm.r(jq1Var);
                jq1Var.run();
                gw1Var.getNotificationCenter().o();
                break;
            case 10:
                int childCount = gw1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = gw1Var.A0.getChildAt(i4);
                    if (childAt instanceof yd2) {
                        yd2 yd2Var = (yd2) childAt;
                        if (yd2Var.getMessageObject().D == 4) {
                            yd2Var.I1();
                        }
                    }
                }
                break;
            case 11:
                TLRPC.UserFull userFull = gw1Var.t8;
                gw1Var.Fb(userFull != null ? userFull.theme : null);
                break;
            case 12:
                if (gw1Var.getParentActivity() != null && gw1Var.fragmentView != null && (ws1Var = gw1Var.a0) != null && (sendButton = ws1Var.getSendButton()) != null && gw1Var.a0.getEditField() != null && gw1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z = hoa.a;
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    hoa.K = System.currentTimeMillis();
                    int i5 = hoa.J + 1;
                    hoa.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", hoa.K);
                    edit.apply();
                    if (gw1Var.v2 == null) {
                        vm5 w4 = gw1Var.w4(280.0f, 3, -1, true);
                        gw1Var.v2 = w4;
                        w4.v0 = 0.0f;
                        w4.w0 = bm.M(56.0f) / 2.0f;
                        gw1Var.v2.u(ii6.M0(2131745487, null));
                    }
                    gw1Var.v2.y(sendButton, true);
                    gw1Var.w2 = true;
                    break;
                }
                break;
            case 13:
                gw1Var.Q4 = null;
                gw1Var.K7();
                gw1Var.M7();
                break;
            case 14:
                gw1Var.N9 = false;
                gw1Var.A7(true);
                break;
            case 15:
                if (gw1Var.getParentActivity() != null && gw1Var.fragmentView != null && gw1Var.a0 != null && gw1Var.hb == null && gw1Var.getMessagesController().M1(gw1Var.a()) <= 0 && (sendButton2 = gw1Var.a0.getSendButton()) != null && gw1Var.a0.getEditField() != null && gw1Var.a0.getEditField().getText().length() != 0) {
                    boolean z2 = hoa.a;
                    SharedPreferences.Editor edit2 = mj7.e1().edit();
                    hoa.M = System.currentTimeMillis();
                    int i6 = hoa.L + 1;
                    hoa.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", hoa.M);
                    edit2.apply();
                    if (gw1Var.x2 == null) {
                        vm5 w42 = gw1Var.w4(280.0f, 3, -1, true);
                        gw1Var.x2 = w42;
                        w42.v0 = 0.0f;
                        w42.u(ii6.M0(2131745489, null));
                    }
                    gw1Var.x2.y(sendButton2, true);
                    gw1Var.y2 = true;
                    break;
                }
                break;
            case 16:
                gw1Var.I7 = null;
                r rVar = gw1Var.q3;
                if (rVar != null) {
                    jx5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<jx5, Float>) View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<jx5, Float>) View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, (Property<jx5, Float>) property, 0.0f), ObjectAnimator.ofFloat(gw1Var.q3.getButtonsLayout(), (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(gw1Var.q3.getPaint(), to.b, 0), ObjectAnimator.ofFloat(gw1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                    animatorSet.addListener(new hr1(gw1Var, objArr == true ? 1 : 0));
                    animatorSet.start();
                    break;
                }
                break;
            case 17:
                if (gw1Var.yb) {
                    gw1Var.yb = false;
                    if (gw1Var.E0 != null && !gw1Var.isFinishing()) {
                        gw1Var.Oc(true);
                        break;
                    }
                }
                break;
            case 18:
                ArrayList arrayList4 = gw1Var.M6;
                gw1Var.Ic = System.currentTimeMillis();
                if (gw1Var.A0 != null && gw1Var.D0 != null) {
                    int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i8 = TLObject.FLAG_31;
                    for (int i9 = 0; i9 < gw1Var.A0.getChildCount(); i9++) {
                        View childAt2 = gw1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof yd2) {
                            yd2 yd2Var2 = (yd2) childAt2;
                            if (yd2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < yd2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int f1 = ((bb7) yd2Var2.getCurrentMessagesGroup().d.get(i10)).f1();
                                    i7 = Math.min(i7, f1);
                                    i8 = Math.max(i8, f1);
                                }
                            } else if (yd2Var2.getMessageObject() != null) {
                                int f12 = yd2Var2.getMessageObject().f1();
                                i7 = Math.min(i7, f12);
                                i8 = Math.max(i8, f12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            bb7 bb7Var = (bb7) arrayList4.get(i11);
                            wa7 wa7Var = (wa7) gw1Var.P6.f(bb7Var.d1());
                            if (wa7Var != null) {
                                ArrayList arrayList6 = wa7Var.d;
                                if (!arrayList5.contains(Long.valueOf(wa7Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        bb7 bb7Var2 = (bb7) arrayList6.get(i12);
                                        if (bb7Var2 != null) {
                                            int f13 = bb7Var2.f1();
                                            gw1Var.getMessagesController().l4.h(bb7Var2, f13 >= i7 + (-7) && f13 <= i8 + 7, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(wa7Var.a));
                                }
                            } else {
                                int f14 = bb7Var.f1();
                                gw1Var.getMessagesController().l4.h(bb7Var, f14 >= i7 + (-7) && f14 <= i8 + 7, false);
                            }
                        }
                    }
                }
                if (gw1Var.Z4 > 0 && gw1Var.X4 != null) {
                    gw1Var.getMessagesController().l4.h((bb7) gw1Var.X4.get(Integer.valueOf(gw1Var.Z4)), true, false);
                }
                gw1Var.Fd();
                break;
            case 19:
                bm.E2(gw1Var.Y0);
                break;
            case 20:
                gw1Var.y7();
                gw1Var.hd(0, true);
                break;
            case 21:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 22:
                gw1Var.ea();
                break;
            case 23:
                ws1 ws1Var2 = gw1Var.a0;
                if (ws1Var2 != null) {
                    ws1Var2.Q0(true);
                    break;
                }
                break;
            case 24:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 25:
                gw1Var.t9();
                break;
            case 26:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 27:
                gw1Var.finishFragment();
                break;
            case 28:
                bm.E2(gw1Var.a1);
                break;
            default:
                gw1Var.Sa = null;
                gw1Var.Ra = -1;
                View view = gw1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
        }
    }
}
