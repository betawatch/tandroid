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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ sn1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ys1 ys1Var;
        View sendButton;
        View sendButton2;
        byte b = this.a;
        Object[] objArr = 0;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.a0.n1();
                break;
            case 1:
                ArrayList arrayList = kw1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((pa7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                kw1Var.D6 = 0;
                kw1Var.getMessagesController().w3(kw1Var.l6, kw1Var.c());
                kw1Var.E6 = true;
                kw1Var.nc(false);
                o8 o8Var = kw1Var.i9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList2 = kw1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((pa7) arrayList2.get(i2)).i5();
                }
                kw1Var.A1 = 0;
                kw1Var.ld(true);
                kw1Var.getMessagesController().B3(kw1Var.l6, kw1Var.c());
                o8 o8Var2 = kw1Var.i9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    break;
                }
                break;
            case 3:
                ArrayList arrayList3 = kw1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((pa7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                kw1Var.B1 = 0;
                kw1Var.kd(true);
                kw1Var.getMessagesController().A3(kw1Var.l6, kw1Var.c());
                o8 o8Var3 = kw1Var.i9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    break;
                }
                break;
            case 4:
                kw1Var.e5();
                break;
            case 5:
                bt1 bt1Var = kw1Var.K8;
                if (bt1Var != null && bt1Var.getParent() != null) {
                    kw1Var.A0.m1();
                    kw1Var.M8.setDrawingReady(false);
                    kw1Var.K8.setTag(null);
                    kw1Var.m1.removeView(kw1Var.K8);
                    break;
                }
                break;
            case 6:
                kw1Var.P4(false, false, false);
                break;
            case 7:
                kw1Var.P4(false, true, false);
                break;
            case 8:
                kw1Var.P4(true, false, false);
                break;
            case 9:
                kw1Var.resumeDelayedFragmentAnimation();
                gt1 gt1Var = kw1Var.va;
                bm.r(gt1Var);
                gt1Var.run();
                kw1Var.getNotificationCenter().o();
                break;
            case 10:
                int childCount = kw1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = kw1Var.A0.getChildAt(i4);
                    if (childAt instanceof vd2) {
                        vd2 vd2Var = (vd2) childAt;
                        if (vd2Var.getMessageObject().D == 4) {
                            vd2Var.I1();
                        }
                    }
                }
                break;
            case 11:
                TLRPC.UserFull userFull = kw1Var.t8;
                kw1Var.Ib(userFull != null ? userFull.theme : null);
                break;
            case 12:
                if (kw1Var.getParentActivity() != null && kw1Var.fragmentView != null && (ys1Var = kw1Var.a0) != null && (sendButton = ys1Var.getSendButton()) != null && kw1Var.a0.getEditField() != null && kw1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z = bna.a;
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    bna.K = System.currentTimeMillis();
                    int i5 = bna.J + 1;
                    bna.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", bna.K);
                    edit.apply();
                    if (kw1Var.v2 == null) {
                        yl5 x4 = kw1Var.x4(280.0f, 3, -1, true);
                        kw1Var.v2 = x4;
                        x4.v0 = 0.0f;
                        x4.w0 = bm.M(56.0f) / 2.0f;
                        kw1Var.v2.u(kh6.M0(2131745511, null));
                    }
                    kw1Var.v2.y(sendButton, true);
                    kw1Var.w2 = true;
                    break;
                }
                break;
            case 13:
                kw1Var.Q4 = null;
                kw1Var.N7();
                kw1Var.P7();
                break;
            case 14:
                kw1Var.N9 = false;
                kw1Var.D7(true);
                break;
            case 15:
                if (kw1Var.getParentActivity() != null && kw1Var.fragmentView != null && kw1Var.a0 != null && kw1Var.eb == null && kw1Var.getMessagesController().M1(kw1Var.a()) <= 0 && (sendButton2 = kw1Var.a0.getSendButton()) != null && kw1Var.a0.getEditField() != null && kw1Var.a0.getEditField().getText().length() != 0) {
                    boolean z2 = bna.a;
                    SharedPreferences.Editor edit2 = xi7.e1().edit();
                    bna.M = System.currentTimeMillis();
                    int i6 = bna.L + 1;
                    bna.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", bna.M);
                    edit2.apply();
                    if (kw1Var.x2 == null) {
                        yl5 x42 = kw1Var.x4(280.0f, 3, -1, true);
                        kw1Var.x2 = x42;
                        x42.v0 = 0.0f;
                        x42.u(kh6.M0(2131745513, null));
                    }
                    kw1Var.x2.y(sendButton2, true);
                    kw1Var.y2 = true;
                    break;
                }
                break;
            case 16:
                kw1Var.I7 = null;
                r rVar = kw1Var.q3;
                if (rVar != null) {
                    mw5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<mw5, Float>) View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<mw5, Float>) View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, (Property<mw5, Float>) property, 0.0f), ObjectAnimator.ofFloat(kw1Var.q3.getButtonsLayout(), (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(kw1Var.q3.getPaint(), so.b, 0), ObjectAnimator.ofFloat(kw1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                    animatorSet.addListener(new lr1(kw1Var, objArr == true ? 1 : 0));
                    animatorSet.start();
                    break;
                }
                break;
            case 17:
                if (kw1Var.vb) {
                    kw1Var.vb = false;
                    if (kw1Var.E0 != null && !kw1Var.isFinishing()) {
                        kw1Var.Qc(true);
                        break;
                    }
                }
                break;
            case 18:
                ArrayList arrayList4 = kw1Var.M6;
                kw1Var.Fc = System.currentTimeMillis();
                if (kw1Var.A0 != null && kw1Var.D0 != null) {
                    int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i8 = TLObject.FLAG_31;
                    for (int i9 = 0; i9 < kw1Var.A0.getChildCount(); i9++) {
                        View childAt2 = kw1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof vd2) {
                            vd2 vd2Var2 = (vd2) childAt2;
                            if (vd2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < vd2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int f1 = ((pa7) vd2Var2.getCurrentMessagesGroup().d.get(i10)).f1();
                                    i7 = Math.min(i7, f1);
                                    i8 = Math.max(i8, f1);
                                }
                            } else if (vd2Var2.getMessageObject() != null) {
                                int f12 = vd2Var2.getMessageObject().f1();
                                i7 = Math.min(i7, f12);
                                i8 = Math.max(i8, f12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            pa7 pa7Var = (pa7) arrayList4.get(i11);
                            ka7 ka7Var = (ka7) kw1Var.P6.f(pa7Var.d1());
                            if (ka7Var != null) {
                                ArrayList arrayList6 = ka7Var.d;
                                if (!arrayList5.contains(Long.valueOf(ka7Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        pa7 pa7Var2 = (pa7) arrayList6.get(i12);
                                        if (pa7Var2 != null) {
                                            int f13 = pa7Var2.f1();
                                            kw1Var.getMessagesController().l4.h(pa7Var2, f13 >= i7 + (-7) && f13 <= i8 + 7, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(ka7Var.a));
                                }
                            } else {
                                int f14 = pa7Var.f1();
                                kw1Var.getMessagesController().l4.h(pa7Var, f14 >= i7 + (-7) && f14 <= i8 + 7, false);
                            }
                        }
                    }
                }
                if (kw1Var.Z4 > 0 && kw1Var.X4 != null) {
                    kw1Var.getMessagesController().l4.h((pa7) kw1Var.X4.get(Integer.valueOf(kw1Var.Z4)), true, false);
                }
                kw1Var.Gd();
                break;
            case 19:
                bm.E2(kw1Var.Y0);
                break;
            case 20:
                kw1Var.B7();
                kw1Var.id(0, true);
                break;
            case 21:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 22:
                kw1Var.ha();
                break;
            case 23:
                ys1 ys1Var2 = kw1Var.a0;
                if (ys1Var2 != null) {
                    ys1Var2.Q0(true);
                    break;
                }
                break;
            case 24:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 25:
                kw1Var.w9();
                break;
            case 26:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 27:
                kw1Var.finishFragment();
                break;
            case 28:
                bm.E2(kw1Var.a1);
                break;
            default:
                kw1Var.Pa = null;
                kw1Var.Oa = -1;
                View view = kw1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
        }
    }
}
