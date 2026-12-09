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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hi(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, iwb iwbVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = iwbVar;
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
                ck ckVar = (ck) this.c;
                lwb lwbVar = (lwb) this.d;
                mwb mwbVar = (mwb) this.e;
                de deVar = (de) this.f;
                if (eVar.getParentActivity() != null) {
                    if (ckVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        bm.C3(ckVar);
                        break;
                    } else {
                        if (eVar instanceof dzb) {
                            nwb.o();
                            eVar.finishFragment();
                        }
                        if (lwbVar != null) {
                            mwbVar.u(lwbVar.a);
                            nwb.t1(false, false);
                            Utilities.g.b(new mf(ckVar, deVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            dk.b0(ckVar, deVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                me0 me0Var = (me0) this.d;
                jq5 jq5Var = (jq5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (me0Var.b >= 0) {
                    if (jq5Var.getFragmentStack() != null && me0Var.b < jq5Var.getFragmentStack().size()) {
                        e eVar3 = (e) jq5Var.getFragmentStack().get(me0Var.b);
                        if (eVar3 instanceof kw1) {
                            kw1 kw1Var = (kw1) eVar3;
                            l2 = Long.valueOf(kw1Var.a());
                            l = Long.valueOf(kw1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != me0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = jq5Var.getFragmentStack().size() - 2; size > me0Var.b; size--) {
                                ((ActionBarLayout) jq5Var).a0(size);
                            }
                        } else if (jq5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(jq5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = me0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < jq5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) jq5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (jq5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = me0Var.a;
                if (cls == kw1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = me0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = me0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", me0Var.g);
                    bundle.putInt("dialog_filter_id", me0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = me0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(bs4.h(eVar2, me0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new kw1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", me0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (me0Var.a == f8c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", me0Var.c.id);
                    eVar2.presentFragment(new f8c(bundle3), true);
                }
                if (me0Var.a == bm3.class) {
                    eVar2.presentFragment(new bm3(null), true);
                    break;
                }
                break;
            case 2:
                q81 q81Var = (q81) this.b;
                z81 z81Var = (z81) this.c;
                r81 r81Var = (r81) this.d;
                hf9 hf9Var = (hf9) this.e;
                q81Var.f.c(z81Var, (b91) r81Var, hf9Var);
                o8 o8Var = q81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new ma1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (iwb) this.e, (vy0) this.f).show();
                break;
            case 4:
                kw1 kw1Var2 = (kw1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                mr0 mr0Var = (mr0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(kw1Var2.getParentActivity(), null);
                Drawable mutate = kw1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                lxb.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, nwb.G8, kw1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(kw1Var2.getParentActivity(), true, true);
                c8Var.k(kh6.M0(2131743544, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new hi(kw1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new wp1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(mr0Var, (mr0Var.getWidth() / 2) - bm.M(90.0f), bm.M(-16.0f), 83);
                break;
            case 5:
                kw1 kw1Var3 = (kw1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                dcc.M0(kw1Var3.getParentActivity(), kw1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                l61 l61Var = (l61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                glc glcVar = (glc) this.d;
                String[] strArr = (String[]) this.e;
                vy0 vy0Var = (vy0) this.f;
                if (l61Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        glcVar.a(strArr[0]);
                    }
                    vy0Var.dismiss();
                    break;
                }
                break;
            case 7:
                uy2 uy2Var = (uy2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                dxb dxbVar = (dxb) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                yy2 yy2Var = uy2Var.a;
                if (yy2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = yy2Var.T;
                        if (tL_messages_stickerSet == null) {
                            dxbVar.requestLayout();
                            linearLayout.requestLayout();
                            dxbVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            wy2 wy2Var = yy2Var.l;
                            if (wy2Var != null) {
                                wy2Var.s(tL_messages_stickerSet.set, TextUtils.join("", yy2Var.o));
                            }
                            yy2Var.d();
                            break;
                        }
                    } else {
                        if (yy2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                yy2Var.l.S(TextUtils.join("", yy2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean y = yy2Var.l.y();
                                wy2 wy2Var2 = yy2Var.l;
                                ArrayList arrayList3 = yy2Var.o;
                                if (y) {
                                    wy2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    wy2Var2.v(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        yy2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                ri2 ri2Var = (ri2) this.b;
                ri2 ri2Var2 = (ri2) this.c;
                ri2 ri2Var3 = (ri2) this.d;
                yp0 yp0Var = (yp0) this.e;
                vy0 vy0Var2 = (vy0) this.f;
                yp0Var.a(Boolean.valueOf(ri2Var.b()), Boolean.valueOf(ri2Var2.b()), Boolean.valueOf(ri2Var3.b()));
                vy0Var2.dismiss();
                break;
            case 9:
                wm6 wm6Var = (wm6) this.b;
                xw8 xw8Var = (xw8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                l61 l61Var2 = wm6Var.b;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    gm3 gm3Var = new gm3(wm6Var, (byte) 24);
                    mf4.b("LoginBilling, querying done purchases...");
                    lj0.h().p("inapp", new rh(wm6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new tb5(wm6Var, xw8Var, gm3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                vy0 vy0Var3 = (vy0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                ky7 ky7Var = (ky7) this.f;
                wz5 I = wz5.I(vy0Var3.c, vy0Var3.H0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (njc.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new xh7(ky7Var, intValue2, (byte) 7));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-bm.M(8.0f), -bm.M(8.0f));
                I.c0();
                break;
            case 11:
                ie8 ie8Var = (ie8) this.b;
                g83 g83Var = (g83) this.c;
                zkb zkbVar = (zkb) this.d;
                Context context = (Context) this.e;
                ge8 ge8Var = (ge8) this.f;
                he8 he8Var = ie8Var.o1;
                ((qkb) ie8Var.q1).g(true);
                ie8Var.S0 = null;
                boolean[] zArr2 = {false};
                if (ie8Var.c1) {
                    reb O1 = xi7.s1(ie8Var.c2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    xi7.s1(ie8Var.c2).O1().T();
                    lt3 lt3Var = xi7.s1(ie8Var.c2).O1().w;
                    if (!lt3Var.c && !lt3Var.d) {
                        lt3Var.d = true;
                        ht3 ht3Var = new ht3(lt3Var, b);
                        ml7 a0 = ml7.a0(lt3Var.a);
                        a0.a.b(new bg7((Object) a0, z3, (Object) ht3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!ie8Var.c1) {
                    reb O12 = xi7.s1(ie8Var.c2).O1();
                    TL_stories.StoryItem storyItem = he8Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == njc.h(i3).e() || ((storyItem.dialogId <= j || (X1 = xi7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = xi7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        de8 de8Var = new de8(ie8Var, ie8Var.getContext(), g83Var, g83Var, zkbVar, he8Var.e, !ie8Var.c1 || ((ie8Var.d1 || ie8Var.u0()) && z), z, context, ge8Var, zArr2);
                        ie8Var.T0 = de8Var;
                        ImageView imageView = ie8Var.T;
                        int M = bm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        de8Var.a = true;
                        ((o8) de8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                de8 de8Var2 = new de8(ie8Var, ie8Var.getContext(), g83Var, g83Var, zkbVar, he8Var.e, !ie8Var.c1 || ((ie8Var.d1 || ie8Var.u0()) && z), z, context, ge8Var, zArr2);
                ie8Var.T0 = de8Var2;
                ImageView imageView2 = ie8Var.T;
                int M2 = bm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                de8Var2.a = true;
                ((o8) de8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                de8 de8Var3 = (de8) this.b;
                g83 g83Var2 = (g83) this.c;
                Context context2 = (Context) this.d;
                zkb zkbVar2 = (zkb) this.e;
                ge8 ge8Var2 = (ge8) this.f;
                ie8 ie8Var2 = de8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -ie8Var2.R0;
                    ie8Var2.R0 = i4;
                    bm.D3(i4, view, null);
                    kwb.x(null, 2131744260, new m41(ie8Var2.C0, g83Var2), null);
                    break;
                } else {
                    Activity X = bm.X(context2);
                    if (X != null) {
                        de8Var3.c = true;
                        de8 de8Var4 = ie8Var2.T0;
                        if (de8Var4 != null) {
                            de8Var4.a();
                        }
                        g47 g47Var = new g47(de8Var3, X, zkbVar2, ge8Var2, (byte) 18);
                        zkb zkbVar3 = ((qkb) ie8Var2.q1).d;
                        ykb ykbVar = zkbVar3.A0;
                        if (ykbVar != null) {
                            z3 = ykbVar.release(g47Var);
                            zkbVar3.A0 = null;
                        }
                        if (!z3) {
                            g47Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                de8 de8Var5 = (de8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                zkb zkbVar4 = (zkb) this.e;
                ge8 ge8Var3 = (ge8) this.f;
                ie8 ie8Var3 = de8Var5.x;
                File f = ie8Var3.o1.f();
                if (f == null || !f.exists()) {
                    ie8Var3.P0();
                    break;
                } else {
                    Activity X2 = bm.X(context3);
                    if (X2 != null) {
                        de8Var5.c = true;
                        de8 de8Var6 = ie8Var3.T0;
                        if (de8Var6 != null) {
                            de8Var6.a();
                        }
                        ww7 ww7Var = new ww7(de8Var5, X2, storyItem2, zkbVar4, ge8Var3, (byte) 6);
                        zkb zkbVar5 = ((qkb) ie8Var3.q1).d;
                        ykb ykbVar2 = zkbVar5.A0;
                        if (ykbVar2 != null) {
                            z4 = ykbVar2.release(ww7Var);
                            zkbVar5.A0 = null;
                        }
                        if (!z4) {
                            ww7Var.run();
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
                iwb iwbVar = (iwb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    kdb.a(tL_messages_stickerSet2, eVar4, iwbVar);
                    break;
                } else {
                    ((kw1) eVar4).na();
                    yy2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                lt1 lt1Var = (lt1) this.b;
                String str6 = (String) this.c;
                ndc ndcVar = (ndc) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    hh6 hh6Var = kh6.D0().B;
                    HashSet c0 = am9.c0();
                    c0.add(lowerCase);
                    if (c0.size() == 1 && c0.contains(hh6Var.f)) {
                        am9.f0(null, Boolean.FALSE);
                    } else {
                        am9.f0(c0, Boolean.FALSE);
                    }
                    ndc.Q = null;
                }
                ndcVar.g();
                ndcVar.K(lt1Var.b, true, false);
                m41.b0(lt1Var.c).K(R.raw.msg_translate, dcc.z0(bm.V2(lt1Var.r[0] ? kh6.a0(null, null, 2131754349, str7) : kh6.a0(null, null, 2131754348, str7))), kh6.M0(2131745159, null), new psb(lt1Var, (byte) 20)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ hi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ hi(AtomicReference atomicReference, me0 me0Var, jq5 jq5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = me0Var;
        this.e = jq5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
