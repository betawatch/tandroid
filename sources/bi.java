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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bi(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, nvb nvbVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = nvbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0632  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        TLRPC.Chat M0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.User X1;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                wj wjVar = (wj) this.c;
                qvb qvbVar = (qvb) this.d;
                rvb rvbVar = (rvb) this.e;
                wd wdVar = (wd) this.f;
                if (eVar.getParentActivity() != null) {
                    if (wjVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        ul.B3(wjVar);
                        break;
                    } else {
                        if (eVar instanceof jyb) {
                            svb.o();
                            eVar.finishFragment();
                        }
                        if (qvbVar != null) {
                            rvbVar.u(qvbVar.a);
                            svb.t1(false, false);
                            Utilities.g.b(new ff(wjVar, wdVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            xj.b0(wjVar, wdVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                he0 he0Var = (he0) this.d;
                fp5 fp5Var = (fp5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (he0Var.b >= 0) {
                    if (fp5Var.getFragmentStack() != null && he0Var.b < fp5Var.getFragmentStack().size()) {
                        e eVar3 = (e) fp5Var.getFragmentStack().get(he0Var.b);
                        if (eVar3 instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar3;
                            l2 = Long.valueOf(gw1Var.a());
                            l = Long.valueOf(gw1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != he0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = fp5Var.getFragmentStack().size() - 2; size > he0Var.b; size--) {
                                ((ActionBarLayout) fp5Var).a0(size);
                            }
                        } else if (fp5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(fp5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = he0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < fp5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) fp5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (fp5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = he0Var.a;
                if (cls == gw1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = he0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = he0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", he0Var.g);
                    bundle.putInt("dialog_filter_id", he0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = he0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(vr4.h(eVar2, he0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new gw1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", he0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (he0Var.a == l7c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", he0Var.c.id);
                    eVar2.presentFragment(new l7c(bundle3), true);
                }
                if (he0Var.a == xl3.class) {
                    eVar2.presentFragment(new xl3(null), true);
                    break;
                }
                break;
            case 2:
                l81 l81Var = (l81) this.b;
                t81 t81Var = (t81) this.c;
                m81 m81Var = (m81) this.d;
                ce9 ce9Var = (ce9) this.e;
                l81Var.f.c(t81Var, (v81) m81Var, ce9Var);
                o8 o8Var = l81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new ha1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (nvb) this.e, (qy0) this.f).show();
                break;
            case 4:
                gw1 gw1Var2 = (gw1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                hr0 hr0Var = (hr0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(gw1Var2.getParentActivity(), null);
                Drawable mutate = gw1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                qwb.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, svb.G8, gw1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(gw1Var2.getParentActivity(), true, true);
                c8Var.k(fg6.M0(2131743553, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new bi(gw1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new sp1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(hr0Var, (hr0Var.getWidth() / 2) - ul.M(90.0f), ul.M(-16.0f), 83);
                break;
            case 5:
                gw1 gw1Var3 = (gw1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                jbc.M0(gw1Var3.getParentActivity(), gw1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                g61 g61Var = (g61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                mkc mkcVar = (mkc) this.d;
                String[] strArr = (String[]) this.e;
                qy0 qy0Var = (qy0) this.f;
                if (g61Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        mkcVar.a(strArr[0]);
                    }
                    qy0Var.dismiss();
                    break;
                }
                break;
            case 7:
                py2 py2Var = (py2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                iwb iwbVar = (iwb) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                ty2 ty2Var = py2Var.a;
                if (ty2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ty2Var.T;
                        if (tL_messages_stickerSet == null) {
                            iwbVar.requestLayout();
                            linearLayout.requestLayout();
                            iwbVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            ry2 ry2Var = ty2Var.l;
                            if (ry2Var != null) {
                                ry2Var.s(tL_messages_stickerSet.set, TextUtils.join("", ty2Var.o));
                            }
                            ty2Var.d();
                            break;
                        }
                    } else {
                        if (ty2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                ty2Var.l.S(TextUtils.join("", ty2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean x = ty2Var.l.x();
                                ry2 ry2Var2 = ty2Var.l;
                                ArrayList arrayList3 = ty2Var.o;
                                if (x) {
                                    ry2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    ry2Var2.v(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        ty2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                ni2 ni2Var = (ni2) this.b;
                ni2 ni2Var2 = (ni2) this.c;
                ni2 ni2Var3 = (ni2) this.d;
                tp0 tp0Var = (tp0) this.e;
                qy0 qy0Var2 = (qy0) this.f;
                tp0Var.a(Boolean.valueOf(ni2Var.b()), Boolean.valueOf(ni2Var2.b()), Boolean.valueOf(ni2Var3.b()));
                qy0Var2.dismiss();
                break;
            case 9:
                rl6 rl6Var = (rl6) this.b;
                sv8 sv8Var = (sv8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                g61 g61Var2 = rl6Var.b;
                if (!g61Var2.R) {
                    g61Var2.setLoading(true);
                    cm3 cm3Var = new cm3(rl6Var, (byte) 24);
                    if4.b("LoginBilling, querying done purchases...");
                    gj0.h().p("inapp", new lh(rl6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new oa5(rl6Var, sv8Var, cm3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                qy0 qy0Var3 = (qy0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                fx7 fx7Var = (fx7) this.f;
                sy5 I = sy5.I(qy0Var3.c, qy0Var3.H0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (uic.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new ej7(fx7Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-ul.M(8.0f), -ul.M(8.0f));
                I.c0();
                break;
            case 11:
                dd8 dd8Var = (dd8) this.b;
                b83 b83Var = (b83) this.c;
                dkb dkbVar = (dkb) this.d;
                Context context = (Context) this.e;
                bd8 bd8Var = (bd8) this.f;
                cd8 cd8Var = dd8Var.o1;
                ((ujb) dd8Var.q1).g(true);
                dd8Var.S0 = null;
                boolean[] zArr2 = {false};
                if (dd8Var.c1) {
                    vdb O1 = qh7.s1(dd8Var.c2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    qh7.s1(dd8Var.c2).O1().T();
                    ht3 ht3Var = qh7.s1(dd8Var.c2).O1().w;
                    if (!ht3Var.c && !ht3Var.d) {
                        ht3Var.d = true;
                        dt3 dt3Var = new dt3(ht3Var, b);
                        gk7 a0 = gk7.a0(ht3Var.a);
                        a0.a.b(new we7((Object) a0, z3, (Object) dt3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!dd8Var.c1) {
                    vdb O12 = qh7.s1(dd8Var.c2).O1();
                    TL_stories.StoryItem storyItem = cd8Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == uic.h(i3).e() || ((storyItem.dialogId <= j || (X1 = qh7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = qh7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        yc8 yc8Var = new yc8(dd8Var, dd8Var.getContext(), b83Var, b83Var, dkbVar, cd8Var.e, !dd8Var.c1 || ((dd8Var.d1 || dd8Var.u0()) && z), z, context, bd8Var, zArr2);
                        dd8Var.T0 = yc8Var;
                        ImageView imageView = dd8Var.T;
                        int M = ul.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        yc8Var.a = true;
                        ((o8) yc8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                yc8 yc8Var2 = new yc8(dd8Var, dd8Var.getContext(), b83Var, b83Var, dkbVar, cd8Var.e, !dd8Var.c1 || ((dd8Var.d1 || dd8Var.u0()) && z), z, context, bd8Var, zArr2);
                dd8Var.T0 = yc8Var2;
                ImageView imageView2 = dd8Var.T;
                int M2 = ul.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                yc8Var2.a = true;
                ((o8) yc8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                yc8 yc8Var3 = (yc8) this.b;
                b83 b83Var2 = (b83) this.c;
                Context context2 = (Context) this.d;
                dkb dkbVar2 = (dkb) this.e;
                bd8 bd8Var2 = (bd8) this.f;
                dd8 dd8Var2 = yc8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -dd8Var2.R0;
                    dd8Var2.R0 = i4;
                    ul.C3(i4, view, null);
                    pvb.x(null, 2131744269, new h41(dd8Var2.C0, b83Var2), null);
                    break;
                } else {
                    Activity X = ul.X(context2);
                    if (X != null) {
                        yc8Var3.c = true;
                        yc8 yc8Var4 = dd8Var2.T0;
                        if (yc8Var4 != null) {
                            yc8Var4.a();
                        }
                        c37 c37Var = new c37(yc8Var3, X, dkbVar2, bd8Var2, (byte) 18);
                        dkb dkbVar3 = ((ujb) dd8Var2.q1).d;
                        ckb ckbVar = dkbVar3.A0;
                        if (ckbVar != null) {
                            z3 = ckbVar.release(c37Var);
                            dkbVar3.A0 = null;
                        }
                        if (!z3) {
                            c37Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                yc8 yc8Var5 = (yc8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                dkb dkbVar4 = (dkb) this.e;
                bd8 bd8Var3 = (bd8) this.f;
                dd8 dd8Var3 = yc8Var5.x;
                File f = dd8Var3.o1.f();
                if (f == null || !f.exists()) {
                    dd8Var3.P0();
                    break;
                } else {
                    Activity X2 = ul.X(context3);
                    if (X2 != null) {
                        yc8Var5.c = true;
                        yc8 yc8Var6 = dd8Var3.T0;
                        if (yc8Var6 != null) {
                            yc8Var6.a();
                        }
                        rv7 rv7Var = new rv7(yc8Var5, X2, storyItem2, dkbVar4, bd8Var3, (byte) 6);
                        dkb dkbVar5 = ((ujb) dd8Var3.q1).d;
                        ckb ckbVar2 = dkbVar5.A0;
                        if (ckbVar2 != null) {
                            z4 = ckbVar2.release(rv7Var);
                            dkbVar5.A0 = null;
                        }
                        if (!z4) {
                            rv7Var.run();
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
                nvb nvbVar = (nvb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    ncb.a(tL_messages_stickerSet2, eVar4, nvbVar);
                    break;
                } else {
                    ((gw1) eVar4).na();
                    ty2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                gt1 gt1Var = (gt1) this.b;
                String str6 = (String) this.c;
                tcc tccVar = (tcc) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    cg6 cg6Var = fg6.D0().B;
                    HashSet c0 = gl9.c0();
                    c0.add(lowerCase);
                    if (c0.size() == 1 && c0.contains(cg6Var.f)) {
                        gl9.f0(null, Boolean.FALSE);
                    } else {
                        gl9.f0(c0, Boolean.FALSE);
                    }
                    tcc.Q = null;
                }
                tccVar.g();
                tccVar.K(gt1Var.b, true, false);
                h41.b0(gt1Var.c).K(R.raw.msg_translate, jbc.z0(ul.U2(gt1Var.r[0] ? fg6.a0(null, null, 2131754349, str7) : fg6.a0(null, null, 2131754348, str7))), fg6.M0(2131745168, null), new wub(gt1Var, (byte) 14)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ bi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ bi(AtomicReference atomicReference, he0 he0Var, fp5 fp5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = he0Var;
        this.e = fp5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
