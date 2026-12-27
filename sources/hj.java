// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hj(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, bqd bqdVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = bqdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0631  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        TLRPC.Chat O0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.User b2;
        boolean z3 = false;
        boolean z4 = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                cl clVar = (cl) this.c;
                dqd dqdVar = (dqd) this.d;
                eqd eqdVar = (eqd) this.e;
                df dfVar = (df) this.f;
                if (eVar.getParentActivity() != null) {
                    if (clVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        an.E3(clVar);
                        break;
                    } else {
                        if (eVar instanceof atd) {
                            fqd.o();
                            eVar.finishFragment();
                        }
                        if (dqdVar != null) {
                            eqdVar.u(dqdVar.a);
                            fqd.s1(false, false);
                            Utilities.g.b(new mg(clVar, dfVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            dl.b0(clVar, dfVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                wf0 wf0Var = (wf0) this.d;
                ww5 ww5Var = (ww5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (wf0Var.b >= 0) {
                    if (ww5Var.getFragmentStack() != null && wf0Var.b < ww5Var.getFragmentStack().size()) {
                        e eVar3 = (e) ww5Var.getFragmentStack().get(wf0Var.b);
                        if (eVar3 instanceof qx1) {
                            qx1 qx1Var = (qx1) eVar3;
                            l2 = Long.valueOf(qx1Var.a());
                            l = Long.valueOf(qx1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.j1);
                        }
                        if ((l2 == null && l2.longValue() != wf0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = ww5Var.getFragmentStack().size() - 2; size > wf0Var.b; size--) {
                                ((ActionBarLayout) ww5Var).a0(size);
                            }
                        } else if (ww5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(ww5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = wf0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < ww5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) ww5Var).k(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (ww5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = wf0Var.a;
                if (cls == qx1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = wf0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = wf0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", wf0Var.g);
                    bundle.putInt("dialog_filter_id", wf0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = wf0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(ix4.g(eVar2, wf0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new qx1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", wf0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (wf0Var.a == h2e.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", wf0Var.c.id);
                    eVar2.presentFragment(new h2e(bundle3), true);
                }
                if (wf0Var.a == yp3.class) {
                    eVar2.presentFragment(new yp3(null), true);
                    break;
                }
                break;
            case 2:
                ea1 ea1Var = (ea1) this.b;
                ma1 ma1Var = (ma1) this.c;
                fa1 fa1Var = (fa1) this.d;
                pn9 pn9Var = (pn9) this.e;
                ea1Var.f.c(ma1Var, (oa1) fa1Var, pn9Var);
                o8 o8Var = ea1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new yb1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (bqd) this.e, (d01) this.f).show();
                break;
            case 4:
                qx1 qx1Var2 = (qx1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                ys0 ys0Var = (ys0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(qx1Var2.getParentActivity(), null);
                Drawable mutate = qx1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                hrd.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, fqd.A8, qx1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(qx1Var2.getParentActivity(), true, true);
                c8Var.k(oo6.M0(2131743405, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new hj(qx1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new fr1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(ys0Var, (ys0Var.getWidth() / 2) - an.M(90.0f), an.M(-16.0f), 83);
                break;
            case 5:
                qx1 qx1Var3 = (qx1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                o6e.N0(qx1Var3.getParentActivity(), qx1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                y71 y71Var = (y71) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ege egeVar = (ege) this.d;
                String[] strArr = (String[]) this.e;
                d01 d01Var = (d01) this.f;
                if (y71Var.h0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        egeVar.a(strArr[0]);
                    }
                    d01Var.dismiss();
                    break;
                }
                break;
            case 7:
                c13 c13Var = (c13) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                vqd vqdVar = (vqd) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                g13 g13Var = c13Var.a;
                if (g13Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = g13Var.T;
                        if (tL_messages_stickerSet == null) {
                            vqdVar.requestLayout();
                            linearLayout.requestLayout();
                            vqdVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            e13 e13Var = g13Var.l;
                            if (e13Var != null) {
                                e13Var.y(tL_messages_stickerSet.set, TextUtils.join("", g13Var.o));
                            }
                            g13Var.d();
                            break;
                        }
                    } else {
                        if (g13Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                g13Var.l.W(TextUtils.join("", g13Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean E = g13Var.l.E();
                                e13 e13Var2 = g13Var.l;
                                ArrayList arrayList3 = g13Var.o;
                                if (E) {
                                    e13Var2.p(TextUtils.join("", arrayList3));
                                } else {
                                    e13Var2.B(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        g13Var.d();
                        break;
                    }
                }
                break;
            case 8:
                zk2 zk2Var = (zk2) this.b;
                zk2 zk2Var2 = (zk2) this.c;
                zk2 zk2Var3 = (zk2) this.d;
                kr0 kr0Var = (kr0) this.e;
                d01 d01Var2 = (d01) this.f;
                kr0Var.a(Boolean.valueOf(zk2Var.b()), Boolean.valueOf(zk2Var2.b()), Boolean.valueOf(zk2Var3.b()));
                d01Var2.dismiss();
                break;
            case 9:
                fu6 fu6Var = (fu6) this.b;
                x49 x49Var = (x49) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                jbd jbdVar = (jbd) this.f;
                y71 y71Var2 = fu6Var.b;
                if (!y71Var2.U) {
                    y71Var2.setLoading(true);
                    dq3 dq3Var = new dq3(fu6Var, (byte) 26);
                    lk4.b("LoginBilling, querying done purchases...");
                    vk0.h().p("inapp", new ri(fu6Var, str5, tL_inputStorePaymentAuthCode, jbdVar, new mi5((Object) fu6Var, (Object) x49Var, (Object) dq3Var, (Object) tL_inputStorePaymentAuthCode, (byte) 19)));
                    break;
                }
                break;
            case 10:
                d01 d01Var3 = (d01) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                x58 x58Var = (x58) this.f;
                w66 I = w66.I(d01Var3.c, d01Var3.K0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (aee.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new jr7(x58Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-an.M(8.0f), -an.M(8.0f));
                I.c0();
                break;
            case 11:
                fm8 fm8Var = (fm8) this.b;
                ta3 ta3Var = (ta3) this.c;
                gvb gvbVar = (gvb) this.d;
                Context context = (Context) this.e;
                dm8 dm8Var = (dm8) this.f;
                em8 em8Var = fm8Var.s1;
                ((xub) fm8Var.u1).g(true);
                fm8Var.W0 = null;
                boolean[] zArr2 = {false};
                if (fm8Var.g1) {
                    nob S1 = wp7.w1(fm8Var.g2).S1();
                    j = 0;
                    if (S1.Q == 0) {
                        S1.R();
                    }
                    wp7.w1(fm8Var.g2).S1().T();
                    qx3 qx3Var = wp7.w1(fm8Var.g2).S1().w;
                    if (!qx3Var.c && !qx3Var.d) {
                        qx3Var.d = true;
                        mx3 mx3Var = new mx3(qx3Var, b);
                        ms7 b0 = ms7.b0(qx3Var.a);
                        b0.a.b(new an7((Object) b0, z3, (Object) mx3Var, (byte) 18));
                    }
                } else {
                    j = 0;
                }
                if (!fm8Var.g1) {
                    nob S12 = wp7.w1(fm8Var.g2).S1();
                    TL_stories.StoryItem storyItem = em8Var.a;
                    int i3 = S12.a;
                    if (storyItem == null || storyItem.dialogId == aee.h(i3).e() || ((storyItem.dialogId <= j || (b2 = wp7.w1(i3).b2(Long.valueOf(storyItem.dialogId))) == null || !b2.bot || !b2.bot_can_edit) && (storyItem.dialogId >= j || (O0 = wp7.w1(i3).O0(Long.valueOf(-storyItem.dialogId))) == null || (!O0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = O0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        am8 am8Var = new am8(fm8Var, fm8Var.getContext(), ta3Var, ta3Var, gvbVar, em8Var.e, !fm8Var.g1 || ((fm8Var.h1 || fm8Var.u0()) && z), z, context, dm8Var, zArr2);
                        fm8Var.X0 = am8Var;
                        ImageView imageView = fm8Var.a0;
                        int M = an.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        am8Var.a = true;
                        ((o8) am8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                am8 am8Var2 = new am8(fm8Var, fm8Var.getContext(), ta3Var, ta3Var, gvbVar, em8Var.e, !fm8Var.g1 || ((fm8Var.h1 || fm8Var.u0()) && z), z, context, dm8Var, zArr2);
                fm8Var.X0 = am8Var2;
                ImageView imageView2 = fm8Var.a0;
                int M2 = an.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                am8Var2.a = true;
                ((o8) am8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                am8 am8Var3 = (am8) this.b;
                ta3 ta3Var2 = (ta3) this.c;
                Context context2 = (Context) this.d;
                gvb gvbVar2 = (gvb) this.e;
                dm8 dm8Var2 = (dm8) this.f;
                fm8 fm8Var2 = am8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -fm8Var2.V0;
                    fm8Var2.V0 = i4;
                    an.F3(i4, view, null);
                    uwb.v(null, 2131744123, new w51(fm8Var2.G0, ta3Var2), null);
                    break;
                } else {
                    Activity X = an.X(context2);
                    if (X != null) {
                        am8Var3.c = true;
                        am8 am8Var4 = fm8Var2.X0;
                        if (am8Var4 != null) {
                            am8Var4.a();
                        }
                        cb7 cb7Var = new cb7(am8Var3, X, gvbVar2, dm8Var2, (byte) 18);
                        gvb gvbVar3 = ((xub) fm8Var2.u1).d;
                        fvb fvbVar = gvbVar3.D0;
                        if (fvbVar != null) {
                            z3 = fvbVar.release(cb7Var);
                            gvbVar3.D0 = null;
                        }
                        if (!z3) {
                            cb7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                am8 am8Var5 = (am8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                gvb gvbVar4 = (gvb) this.e;
                dm8 dm8Var3 = (dm8) this.f;
                fm8 fm8Var3 = am8Var5.x;
                File f = fm8Var3.s1.f();
                if (f == null || !f.exists()) {
                    fm8Var3.P0();
                    break;
                } else {
                    Activity X2 = an.X(context3);
                    if (X2 != null) {
                        am8Var5.c = true;
                        am8 am8Var6 = fm8Var3.X0;
                        if (am8Var6 != null) {
                            am8Var6.a();
                        }
                        cs7 cs7Var = new cs7(am8Var5, X2, storyItem2, gvbVar4, dm8Var3, (byte) 8);
                        gvb gvbVar5 = ((xub) fm8Var3.u1).d;
                        fvb fvbVar2 = gvbVar5.D0;
                        if (fvbVar2 != null) {
                            z4 = fvbVar2.release(cs7Var);
                            gvbVar5.D0 = null;
                        }
                        if (!z4) {
                            cs7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 14:
                o8 o8Var3 = (o8) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.e;
                e eVar4 = (e) this.b;
                bqd bqdVar = (bqd) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    hnb.a(tL_messages_stickerSet2, eVar4, bqdVar);
                    break;
                } else {
                    ((qx1) eVar4).ya();
                    g13.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                pu1 pu1Var = (pu1) this.b;
                String str6 = (String) this.c;
                z7e z7eVar = (z7e) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    lo6 lo6Var = oo6.D0().B;
                    HashSet k0 = nu9.k0();
                    k0.add(lowerCase);
                    if (k0.size() == 1 && k0.contains(lo6Var.f)) {
                        nu9.n0(null, Boolean.FALSE);
                    } else {
                        nu9.n0(k0, Boolean.FALSE);
                    }
                    z7e.U = null;
                }
                z7eVar.g();
                z7eVar.L(pu1Var.b, true, false);
                w51.b0(pu1Var.c).K(R.raw.msg_translate, o6e.A0(an.X2(pu1Var.r[0] ? oo6.a0(null, null, 2131754349, str7) : oo6.a0(null, null, 2131754348, str7))), oo6.M0(2131745051, null), new u6e(pu1Var, (byte) 1)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ hj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ hj(AtomicReference atomicReference, wf0 wf0Var, ww5 ww5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = wf0Var;
        this.e = ww5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
