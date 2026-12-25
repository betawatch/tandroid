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
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ij(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, z6c z6cVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = z6cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x062e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        boolean z;
        TLRPC.Chat O0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.User b2;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                dl dlVar = (dl) this.c;
                b7c b7cVar = (b7c) this.d;
                c7c c7cVar = (c7c) this.e;
                ef efVar = (ef) this.f;
                if (eVar.getParentActivity() != null) {
                    if (dlVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        cn.D3(dlVar);
                        break;
                    } else {
                        if (eVar instanceof y9c) {
                            d7c.o();
                            eVar.finishFragment();
                        }
                        if (b7cVar != null) {
                            c7cVar.u(b7cVar.a);
                            d7c.s1(false, false);
                            Utilities.g.b(new ng(dlVar, efVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            el.b0(dlVar, efVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                yf0 yf0Var = (yf0) this.d;
                dx5 dx5Var = (dx5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (yf0Var.b >= 0) {
                    if (dx5Var.getFragmentStack() != null && yf0Var.b < dx5Var.getFragmentStack().size()) {
                        e eVar3 = (e) dx5Var.getFragmentStack().get(yf0Var.b);
                        if (eVar3 instanceof wx1) {
                            wx1 wx1Var = (wx1) eVar3;
                            l2 = Long.valueOf(wx1Var.a());
                            l = Long.valueOf(wx1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.j1);
                        }
                        if ((l2 == null && l2.longValue() != yf0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = dx5Var.getFragmentStack().size() - 2; size > yf0Var.b; size--) {
                                ((ActionBarLayout) dx5Var).a0(size);
                            }
                        } else if (dx5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(dx5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = yf0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < dx5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) dx5Var).k(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (dx5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = yf0Var.a;
                if (cls == wx1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = yf0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = yf0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", yf0Var.g);
                    bundle.putInt("dialog_filter_id", yf0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = yf0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(nx4.g(eVar2, yf0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new wx1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", yf0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (yf0Var.a == gjc.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", yf0Var.c.id);
                    eVar2.presentFragment(new gjc(bundle3), true);
                }
                if (yf0Var.a == eq3.class) {
                    eVar2.presentFragment(new eq3(null), true);
                    break;
                }
                break;
            case 2:
                ja1 ja1Var = (ja1) this.b;
                ra1 ra1Var = (ra1) this.c;
                ka1 ka1Var = (ka1) this.d;
                un9 un9Var = (un9) this.e;
                ja1Var.f.c(ra1Var, (ta1) ka1Var, un9Var);
                o8 o8Var = ja1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new dc1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (z6c) this.e, (h01) this.f).show();
                break;
            case 4:
                wx1 wx1Var2 = (wx1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                ct0 ct0Var = (ct0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(wx1Var2.getParentActivity(), null);
                Drawable mutate = wx1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                f8c.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, d7c.A8, wx1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(wx1Var2.getParentActivity(), true, true);
                c8Var.k(uo6.M0(2131743405, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new ij(wx1Var2, str, str2, charSequence, r12, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new kr1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(ct0Var, (ct0Var.getWidth() / 2) - cn.M(90.0f), cn.M(-16.0f), 83);
                break;
            case 5:
                wx1 wx1Var3 = (wx1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                onc.N0(wx1Var3.getParentActivity(), wx1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                d81 d81Var = (d81) this.b;
                boolean[] zArr = (boolean[]) this.c;
                cxc cxcVar = (cxc) this.d;
                String[] strArr = (String[]) this.e;
                h01 h01Var = (h01) this.f;
                if (d81Var.h0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        cxcVar.a(strArr[0]);
                    }
                    h01Var.dismiss();
                    break;
                }
                break;
            case 7:
                j13 j13Var = (j13) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                t7c t7cVar = (t7c) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                n13 n13Var = j13Var.a;
                if (n13Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = n13Var.T;
                        if (tL_messages_stickerSet == null) {
                            t7cVar.requestLayout();
                            linearLayout.requestLayout();
                            t7cVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            l13 l13Var = n13Var.l;
                            if (l13Var != null) {
                                l13Var.x(tL_messages_stickerSet.set, TextUtils.join("", n13Var.o));
                            }
                            n13Var.d();
                            break;
                        }
                    } else {
                        if (n13Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                n13Var.l.V(TextUtils.join("", n13Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean D = n13Var.l.D();
                                l13 l13Var2 = n13Var.l;
                                ArrayList arrayList3 = n13Var.o;
                                if (D) {
                                    l13Var2.q(TextUtils.join("", arrayList3));
                                } else {
                                    l13Var2.A(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        n13Var.d();
                        break;
                    }
                }
                break;
            case 8:
                hl2 hl2Var = (hl2) this.b;
                hl2 hl2Var2 = (hl2) this.c;
                hl2 hl2Var3 = (hl2) this.d;
                or0 or0Var = (or0) this.e;
                h01 h01Var2 = (h01) this.f;
                or0Var.a(Boolean.valueOf(hl2Var.b()), Boolean.valueOf(hl2Var2.b()), Boolean.valueOf(hl2Var3.b()));
                h01Var2.dismiss();
                break;
            case 9:
                ku6 ku6Var = (ku6) this.b;
                c59 c59Var = (c59) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) this.f;
                d81 d81Var2 = ku6Var.b;
                if (!d81Var2.U) {
                    d81Var2.setLoading(true);
                    jq3 jq3Var = new jq3(ku6Var, (byte) 26);
                    rk4.b("LoginBilling, querying done purchases...");
                    yk0.h().p("inapp", new si(ku6Var, str5, tL_inputStorePaymentAuthCode, tLMethod_payments_canPurchaseStore, new ti5((Object) ku6Var, (Object) c59Var, (Object) jq3Var, (Object) tL_inputStorePaymentAuthCode, (byte) 19)));
                    break;
                }
                break;
            case 10:
                h01 h01Var3 = (h01) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                c68 c68Var = (c68) this.f;
                d76 I = d76.I(h01Var3.c, h01Var3.K0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (yuc.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new pr7(c68Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-cn.M(8.0f), -cn.M(8.0f));
                I.c0();
                break;
            case 11:
                jm8 jm8Var = (jm8) this.b;
                ab3 ab3Var = (ab3) this.c;
                nvb nvbVar = (nvb) this.d;
                Context context = (Context) this.e;
                hm8 hm8Var = (hm8) this.f;
                im8 im8Var = jm8Var.s1;
                ((evb) jm8Var.u1).g(true);
                jm8Var.W0 = null;
                boolean[] zArr2 = {false};
                if (jm8Var.g1) {
                    uob S1 = cq7.w1(jm8Var.g2).S1();
                    if (S1.Q == 0) {
                        S1.R();
                    }
                    cq7.w1(jm8Var.g2).S1().T();
                    vx3 vx3Var = cq7.w1(jm8Var.g2).S1().w;
                    if (!vx3Var.c && !vx3Var.d) {
                        vx3Var.d = true;
                        rx3 rx3Var = new rx3(vx3Var, b);
                        qs7 a0 = qs7.a0(vx3Var.a);
                        a0.a.b(new jn7((Object) a0, z3, (Object) rx3Var, (byte) 18));
                    }
                }
                if (!jm8Var.g1) {
                    uob S12 = cq7.w1(jm8Var.g2).S1();
                    TL_stories.StoryItem storyItem = im8Var.a;
                    int i3 = S12.a;
                    if (storyItem == null || storyItem.dialogId == yuc.h(i3).e() || ((storyItem.dialogId <= 0 || (b2 = cq7.w1(i3).b2(Long.valueOf(storyItem.dialogId))) == null || !b2.bot || !b2.bot_can_edit) && (storyItem.dialogId >= 0 || (O0 = cq7.w1(i3).O0(Long.valueOf(-storyItem.dialogId))) == null || (!O0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = O0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        em8 em8Var = new em8(jm8Var, jm8Var.getContext(), ab3Var, ab3Var, nvbVar, im8Var.e, !jm8Var.g1 || ((jm8Var.h1 || jm8Var.u0()) && z), z, context, hm8Var, zArr2);
                        jm8Var.X0 = em8Var;
                        ImageView imageView = jm8Var.a0;
                        int M = cn.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        em8Var.a = true;
                        ((o8) em8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                em8 em8Var2 = new em8(jm8Var, jm8Var.getContext(), ab3Var, ab3Var, nvbVar, im8Var.e, !jm8Var.g1 || ((jm8Var.h1 || jm8Var.u0()) && z), z, context, hm8Var, zArr2);
                jm8Var.X0 = em8Var2;
                ImageView imageView2 = jm8Var.a0;
                int M2 = cn.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                em8Var2.a = true;
                ((o8) em8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                em8 em8Var3 = (em8) this.b;
                ab3 ab3Var2 = (ab3) this.c;
                Context context2 = (Context) this.d;
                nvb nvbVar2 = (nvb) this.e;
                hm8 hm8Var2 = (hm8) this.f;
                jm8 jm8Var2 = em8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -jm8Var2.V0;
                    jm8Var2.V0 = i4;
                    cn.E3(i4, view, null);
                    bxb.v(null, 2131744123, new b61(jm8Var2.G0, ab3Var2), null);
                    break;
                } else {
                    Activity X = cn.X(context2);
                    if (X != null) {
                        em8Var3.c = true;
                        em8 em8Var4 = jm8Var2.X0;
                        if (em8Var4 != null) {
                            em8Var4.a();
                        }
                        jb7 jb7Var = new jb7(em8Var3, X, nvbVar2, hm8Var2, (byte) 18);
                        nvb nvbVar3 = ((evb) jm8Var2.u1).d;
                        mvb mvbVar = nvbVar3.D0;
                        if (mvbVar != null) {
                            z3 = mvbVar.release(jb7Var);
                            nvbVar3.D0 = null;
                        }
                        if (!z3) {
                            jb7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                em8 em8Var5 = (em8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                nvb nvbVar4 = (nvb) this.e;
                hm8 hm8Var3 = (hm8) this.f;
                jm8 jm8Var3 = em8Var5.x;
                File f = jm8Var3.s1.f();
                if (f == null || !f.exists()) {
                    jm8Var3.P0();
                    break;
                } else {
                    Activity X2 = cn.X(context3);
                    if (X2 != null) {
                        em8Var5.c = true;
                        em8 em8Var6 = jm8Var3.X0;
                        if (em8Var6 != null) {
                            em8Var6.a();
                        }
                        fz7 fz7Var = new fz7((Object) em8Var5, (Object) X2, (Object) storyItem2, (Object) nvbVar4, (Object) hm8Var3, (byte) 7);
                        nvb nvbVar5 = ((evb) jm8Var3.u1).d;
                        mvb mvbVar2 = nvbVar5.D0;
                        if (mvbVar2 != null) {
                            z4 = mvbVar2.release(fz7Var);
                            nvbVar5.D0 = null;
                        }
                        if (!z4) {
                            fz7Var.run();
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
                z6c z6cVar = (z6c) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    onb.a(tL_messages_stickerSet2, eVar4, z6cVar);
                    break;
                } else {
                    ((wx1) eVar4).va();
                    n13.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                vu1 vu1Var = (vu1) this.b;
                String str6 = (String) this.c;
                yoc yocVar = (yoc) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    ro6 ro6Var = uo6.D0().B;
                    HashSet j0 = ru9.j0();
                    j0.add(lowerCase);
                    if (j0.size() == 1 && j0.contains(ro6Var.f)) {
                        ru9.m0(null, Boolean.FALSE);
                    } else {
                        ru9.m0(j0, Boolean.FALSE);
                    }
                    yoc.T = null;
                }
                yocVar.g();
                yocVar.K(vu1Var.b, true, false);
                b61.b0(vu1Var.c).K(R.raw.msg_translate, onc.A0(cn.W2(vu1Var.r[0] ? uo6.a0(null, null, 2131754349, str7) : uo6.a0(null, null, 2131754348, str7))), uo6.M0(2131745051, null), new ulc(vu1Var, (byte) 3)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ ij(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ij(AtomicReference atomicReference, yf0 yf0Var, dx5 dx5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = yf0Var;
        this.e = dx5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
