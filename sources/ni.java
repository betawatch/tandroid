// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ni(m8 m8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, wqb wqbVar) {
        this.a = (byte) 14;
        this.c = m8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = wqbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x0645  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        TLRPC.Chat N0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.User Y1;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                ik ikVar = (ik) this.c;
                zqb zqbVar = (zqb) this.d;
                arb arbVar = (arb) this.e;
                ie ieVar = (ie) this.f;
                if (eVar.getParentActivity() != null) {
                    if (ikVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        hm.z3(ikVar);
                        break;
                    } else {
                        if (eVar instanceof stb) {
                            brb.o();
                            eVar.finishFragment();
                        }
                        if (zqbVar != null) {
                            arbVar.u(zqbVar.a);
                            brb.r1(false, false);
                            Utilities.g.c(new sf(ikVar, ieVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            jk.b0(ikVar, ieVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                ee0 ee0Var = (ee0) this.d;
                qm5 qm5Var = (qm5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((m8) atomicReference.getAndSet(null)).dismiss();
                }
                if (ee0Var.b >= 0) {
                    if (qm5Var.getFragmentStack() != null && ee0Var.b < qm5Var.getFragmentStack().size()) {
                        e eVar3 = (e) qm5Var.getFragmentStack().get(ee0Var.b);
                        if (eVar3 instanceof zv1) {
                            zv1 zv1Var = (zv1) eVar3;
                            l2 = Long.valueOf(zv1Var.a());
                            l = Long.valueOf(zv1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != ee0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = qm5Var.getFragmentStack().size() - 2; size > ee0Var.b; size--) {
                                ((ActionBarLayout) qm5Var).a0(size);
                            }
                        } else if (qm5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(qm5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = ee0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < qm5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) qm5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (qm5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = ee0Var.a;
                if (cls == zv1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = ee0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = ee0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", ee0Var.g);
                    bundle.putInt("dialog_filter_id", ee0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = ee0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(up4.h(eVar2, ee0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new zv1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", ee0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (ee0Var.a == u2c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", ee0Var.c.id);
                    eVar2.presentFragment(new u2c(bundle3), true);
                }
                if (ee0Var.a == bl3.class) {
                    eVar2.presentFragment(new bl3(null), true);
                    break;
                }
                break;
            case 2:
                h81 h81Var = (h81) this.b;
                q81 q81Var = (q81) this.c;
                i81 i81Var = (i81) this.d;
                u99 u99Var = (u99) this.e;
                h81Var.f.c(q81Var, (s81) i81Var, u99Var);
                m8 m8Var = h81Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 3:
                new da1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (wqb) this.e, (my0) this.f).show();
                break;
            case 4:
                zv1 zv1Var2 = (zv1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                er0 er0Var = (er0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(zv1Var2.getParentActivity(), null);
                Drawable mutate = zv1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                asb.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, brb.G8, zv1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                a8 a8Var = new a8(zv1Var2.getParentActivity(), true, true);
                a8Var.j(nd6.M0(2131743579, null), R.drawable.msg_translate, null);
                a8Var.setOnClickListener(new ni(zv1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                m8 m8Var2 = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new jp1(m8Var2, (byte) 0)};
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                m8Var2.setClippingEnabled(true);
                m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                m8Var2.setFocusable(true);
                m8Var2.showAsDropDown(er0Var, (er0Var.getWidth() / 2) - hm.L(90.0f), hm.L(-16.0f), 83);
                break;
            case 5:
                zv1 zv1Var3 = (zv1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                s6c.R0(zv1Var3.getParentActivity(), zv1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                c61 c61Var = (c61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                rfc rfcVar = (rfc) this.d;
                String[] strArr = (String[]) this.e;
                my0 my0Var = (my0) this.f;
                if (c61Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        rfcVar.a(strArr[0]);
                    }
                    my0Var.dismiss();
                    break;
                }
                break;
            case 7:
                tx2 tx2Var = (tx2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                srb srbVar = (srb) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                xx2 xx2Var = tx2Var.a;
                if (xx2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = xx2Var.T;
                        if (tL_messages_stickerSet == null) {
                            srbVar.requestLayout();
                            linearLayout.requestLayout();
                            srbVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            vx2 vx2Var = xx2Var.l;
                            if (vx2Var != null) {
                                vx2Var.u(tL_messages_stickerSet.set, TextUtils.join("", xx2Var.o));
                            }
                            xx2Var.d();
                            break;
                        }
                    } else {
                        if (xx2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                xx2Var.l.S(TextUtils.join("", xx2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean z5 = xx2Var.l.z();
                                vx2 vx2Var2 = xx2Var.l;
                                ArrayList arrayList3 = xx2Var.o;
                                if (z5) {
                                    vx2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    vx2Var2.x(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        xx2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                ai2 ai2Var = (ai2) this.b;
                ai2 ai2Var2 = (ai2) this.c;
                ai2 ai2Var3 = (ai2) this.d;
                qp0 qp0Var = (qp0) this.e;
                my0 my0Var2 = (my0) this.f;
                qp0Var.a(Boolean.valueOf(ai2Var.b()), Boolean.valueOf(ai2Var2.b()), Boolean.valueOf(ai2Var3.b()));
                my0Var2.dismiss();
                break;
            case 9:
                bj6 bj6Var = (bj6) this.b;
                kr8 kr8Var = (kr8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                c61 c61Var2 = bj6Var.b;
                if (!c61Var2.R) {
                    c61Var2.setLoading(true);
                    gl3 gl3Var = new gl3(bj6Var, (byte) 24);
                    fd4.b("LoginBilling, querying done purchases...");
                    dj0.h().p("inapp", new xh(bj6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new y75(bj6Var, kr8Var, gl3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                my0 my0Var3 = (my0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                ws7 ws7Var = (ws7) this.f;
                bw5 G = bw5.G(my0Var3.c, my0Var3.J0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    byte b2 = 3;
                    if (i2 >= size3) {
                        G.t = false;
                        G.e0 = true;
                        G.s = (short) 0;
                        G.i = (byte) 3;
                        G.b0(-hm.L(8.0f), -hm.L(8.0f));
                        G.a0();
                        break;
                    } else {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        int intValue2 = ((Integer) obj).intValue();
                        if (aec.h(intValue2).f() != null) {
                            G.d(intValue2, iArr[0] == intValue2, new rg7(ws7Var, intValue2, b2));
                        }
                    }
                }
            case 11:
                x88 x88Var = (x88) this.b;
                f73 f73Var = (f73) this.c;
                lfb lfbVar = (lfb) this.d;
                Context context = (Context) this.e;
                v88 v88Var = (v88) this.f;
                w88 w88Var = x88Var.E1;
                ((cfb) x88Var.G1).g(true);
                x88Var.i1 = null;
                boolean[] zArr2 = {false};
                if (x88Var.s1) {
                    z8b P1 = ye7.t1(x88Var.s2).P1();
                    j = 0;
                    if (P1.Q == 0) {
                        P1.R();
                    }
                    ye7.t1(x88Var.s2).P1().T();
                    hs3 hs3Var = ye7.t1(x88Var.s2).P1().w;
                    if (!hs3Var.c && !hs3Var.d) {
                        hs3Var.d = true;
                        ds3 ds3Var = new ds3(hs3Var, b);
                        nh7 a0 = nh7.a0(hs3Var.a);
                        a0.a.c(new ec7((Object) a0, z3, (Object) ds3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!x88Var.s1) {
                    z8b P12 = ye7.t1(x88Var.s2).P1();
                    TL_stories.StoryItem storyItem = w88Var.a;
                    int i3 = P12.a;
                    if (storyItem == null || storyItem.dialogId == aec.h(i3).e() || ((storyItem.dialogId <= j || (Y1 = ye7.t1(i3).Y1(Long.valueOf(storyItem.dialogId))) == null || !Y1.bot || !Y1.bot_can_edit) && (storyItem.dialogId >= j || (N0 = ye7.t1(i3).N0(Long.valueOf(-storyItem.dialogId))) == null || (!N0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = N0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        r88 r88Var = new r88(x88Var, x88Var.getContext(), f73Var, f73Var, lfbVar, w88Var.e, !x88Var.s1 || ((x88Var.t1 || x88Var.A0()) && z), z, context, v88Var, zArr2);
                        x88Var.j1 = r88Var;
                        ImageView imageView = x88Var.m0;
                        int L = hm.L(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        r88Var.a = true;
                        ((m8) r88Var.b).showAsDropDown(imageView, 0, L);
                        break;
                    }
                }
                z = true;
                r88 r88Var2 = new r88(x88Var, x88Var.getContext(), f73Var, f73Var, lfbVar, w88Var.e, !x88Var.s1 || ((x88Var.t1 || x88Var.A0()) && z), z, context, v88Var, zArr2);
                x88Var.j1 = r88Var2;
                ImageView imageView2 = x88Var.m0;
                int L2 = hm.L(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                r88Var2.a = true;
                ((m8) r88Var2.b).showAsDropDown(imageView2, 0, L2);
                break;
            case 12:
                r88 r88Var3 = (r88) this.b;
                f73 f73Var2 = (f73) this.c;
                Context context2 = (Context) this.d;
                lfb lfbVar2 = (lfb) this.e;
                v88 v88Var2 = (v88) this.f;
                x88 x88Var2 = r88Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -x88Var2.h1;
                    x88Var2.h1 = i4;
                    hm.A3(i4, view, null);
                    yqb.x(null, 2131744295, new d41(x88Var2.S0, f73Var2), null);
                    break;
                } else {
                    Activity W = hm.W(context2);
                    if (W != null) {
                        r88Var3.c = true;
                        r88 r88Var4 = x88Var2.j1;
                        if (r88Var4 != null) {
                            r88Var4.a();
                        }
                        l07 l07Var = new l07(r88Var3, W, lfbVar2, v88Var2, (byte) 17);
                        lfb lfbVar3 = ((cfb) x88Var2.G1).d;
                        kfb kfbVar = lfbVar3.A0;
                        if (kfbVar != null) {
                            z3 = kfbVar.release(l07Var);
                            lfbVar3.A0 = null;
                        }
                        if (!z3) {
                            l07Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                r88 r88Var5 = (r88) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                lfb lfbVar4 = (lfb) this.e;
                v88 v88Var3 = (v88) this.f;
                x88 x88Var3 = r88Var5.x;
                File f = x88Var3.E1.f();
                if (f == null || !f.exists()) {
                    x88Var3.V0();
                    break;
                } else {
                    Activity W2 = hm.W(context3);
                    if (W2 != null) {
                        r88Var5.c = true;
                        r88 r88Var6 = x88Var3.j1;
                        if (r88Var6 != null) {
                            r88Var6.a();
                        }
                        hr7 hr7Var = new hr7(r88Var5, W2, storyItem2, lfbVar4, v88Var3, (byte) 6);
                        lfb lfbVar5 = ((cfb) x88Var3.G1).d;
                        kfb kfbVar2 = lfbVar5.A0;
                        if (kfbVar2 != null) {
                            z4 = kfbVar2.release(hr7Var);
                            lfbVar5.A0 = null;
                        }
                        if (!z4) {
                            hr7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 14:
                m8 m8Var3 = (m8) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.e;
                e eVar4 = (e) this.b;
                wqb wqbVar = (wqb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                m8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    u7b.a(tL_messages_stickerSet2, eVar4, wqbVar);
                    break;
                } else {
                    ((zv1) eVar4).oa();
                    xx2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                at1 at1Var = (at1) this.b;
                String str6 = (String) this.c;
                b8c b8cVar = (b8c) this.d;
                String str7 = (String) this.e;
                m8 m8Var4 = (m8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    ld6 ld6Var = nd6.D0().B;
                    HashSet c0 = yg9.c0();
                    c0.add(lowerCase);
                    if (c0.size() == 1 && c0.contains(ld6Var.f)) {
                        yg9.f0(null, Boolean.FALSE);
                    } else {
                        yg9.f0(c0, Boolean.FALSE);
                    }
                    b8c.P = null;
                }
                b8cVar.f();
                b8cVar.J(at1Var.b, true, false);
                SpannableStringBuilder S2 = hm.S2(at1Var.r[0] ? nd6.a0(null, null, 2131754349, str7) : nd6.a0(null, null, 2131754348, str7));
                String[] strArr2 = s6c.R1;
                if (S2.length() <= 0) {
                    S2 = null;
                } else {
                    S2.replace(0, 1, (CharSequence) S2.toString().substring(0, 1).toUpperCase());
                }
                d41.b0(at1Var.c).K(R.raw.msg_translate, S2, nd6.M0(2131745191, null), new l0c(at1Var, (byte) 6)).j();
                m8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ ni(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ni(AtomicReference atomicReference, ee0 ee0Var, qm5 qm5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = ee0Var;
        this.e = qm5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
