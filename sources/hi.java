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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hi(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, yxb yxbVar) {
        this.a = (byte) 15;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = yxbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x066a  */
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
                ayb aybVar = (ayb) this.d;
                byb bybVar = (byb) this.e;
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
                        if (eVar instanceof w0c) {
                            cyb.o();
                            eVar.finishFragment();
                        }
                        if (aybVar != null) {
                            bybVar.u(aybVar.a);
                            cyb.r1(false, false);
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
                ne0 ne0Var = (ne0) this.d;
                fr5 fr5Var = (fr5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (ne0Var.b >= 0) {
                    if (fr5Var.getFragmentStack() != null && ne0Var.b < fr5Var.getFragmentStack().size()) {
                        e eVar3 = (e) fr5Var.getFragmentStack().get(ne0Var.b);
                        if (eVar3 instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar3;
                            l2 = Long.valueOf(gw1Var.a());
                            l = Long.valueOf(gw1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != ne0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = fr5Var.getFragmentStack().size() - 2; size > ne0Var.b; size--) {
                                ((ActionBarLayout) fr5Var).Z(size);
                            }
                        } else if (fr5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(fr5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = ne0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < fr5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) fr5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (fr5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = ne0Var.a;
                if (cls == gw1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = ne0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = ne0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", ne0Var.g);
                    bundle.putInt("dialog_filter_id", ne0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = ne0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(os4.g(eVar2, ne0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new gw1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", ne0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (ne0Var.a == z9c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", ne0Var.c.id);
                    eVar2.presentFragment(new z9c(bundle3), true);
                }
                if (ne0Var.a == om3.class) {
                    eVar2.presentFragment(new om3(null), true);
                    break;
                }
                break;
            case 2:
                t81 t81Var = (t81) this.b;
                c91 c91Var = (c91) this.c;
                u81 u81Var = (u81) this.d;
                dg9 dg9Var = (dg9) this.e;
                t81Var.f.c(c91Var, (e91) u81Var, dg9Var);
                o8 o8Var = t81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new pa1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (yxb) this.e, (vy0) this.f).show();
                break;
            case 4:
                gw1 gw1Var2 = (gw1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                nr0 nr0Var = (nr0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(gw1Var2.getParentActivity(), null);
                Drawable mutate = gw1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                ezb.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, cyb.A8, gw1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(gw1Var2.getParentActivity(), true, true);
                c8Var.k(hi6.M0(2131743514, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new hi(gw1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new tp1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(nr0Var, (nr0Var.getWidth() / 2) - bm.M(90.0f), bm.M(-16.0f), 83);
                break;
            case 5:
                gw1 gw1Var3 = (gw1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                xdc.M0(gw1Var3.getParentActivity(), gw1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                o61 o61Var = (o61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xmc xmcVar = (xmc) this.d;
                String[] strArr = (String[]) this.e;
                vy0 vy0Var = (vy0) this.f;
                if (o61Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        xmcVar.a(strArr[0]);
                    }
                    vy0Var.dismiss();
                    break;
                }
                break;
            case 7:
                ez2 ez2Var = (ez2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                syb sybVar = (syb) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                iz2 iz2Var = ez2Var.a;
                if (iz2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = iz2Var.T;
                        if (tL_messages_stickerSet == null) {
                            sybVar.requestLayout();
                            linearLayout.requestLayout();
                            sybVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            gz2 gz2Var = iz2Var.l;
                            if (gz2Var != null) {
                                gz2Var.t(tL_messages_stickerSet.set, TextUtils.join("", iz2Var.o));
                            }
                            iz2Var.d();
                            break;
                        }
                    } else {
                        if (iz2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                iz2Var.l.R(TextUtils.join("", iz2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean y = iz2Var.l.y();
                                gz2 gz2Var2 = iz2Var.l;
                                ArrayList arrayList3 = iz2Var.o;
                                if (y) {
                                    gz2Var2.m(TextUtils.join("", arrayList3));
                                } else {
                                    gz2Var2.w(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        iz2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                vy0 vy0Var2 = (vy0) this.b;
                ImageView imageView = (ImageView) this.c;
                yxb yxbVar = (yxb) this.d;
                Activity activity = (Activity) this.e;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.f;
                s06 I = s06.I(vy0Var2.c, yxbVar, imageView);
                I.b(R.drawable.msg_openin, hi6.M0(2131750463, null), new ri4(activity, tL_collectibleInfo, (byte) 11), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                vy0Var2.w0(imageView, I, true);
                break;
            case 9:
                dj2 dj2Var = (dj2) this.b;
                dj2 dj2Var2 = (dj2) this.c;
                dj2 dj2Var3 = (dj2) this.d;
                zp0 zp0Var = (zp0) this.e;
                vy0 vy0Var3 = (vy0) this.f;
                zp0Var.a(Boolean.valueOf(dj2Var.b()), Boolean.valueOf(dj2Var2.b()), Boolean.valueOf(dj2Var3.b()));
                vy0Var3.dismiss();
                break;
            case 10:
                un6 un6Var = (un6) this.b;
                rx8 rx8Var = (rx8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                o61 o61Var2 = un6Var.b;
                if (!o61Var2.R) {
                    o61Var2.setLoading(true);
                    bi3 bi3Var = new bi3(un6Var, (byte) 26);
                    bg4.b("LoginBilling, querying done purchases...");
                    mj0.h().p("inapp", new rh(un6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new gb5(un6Var, rx8Var, bi3Var, tL_inputStorePaymentAuthCode, (byte) 21)));
                    break;
                }
                break;
            case 11:
                vy0 vy0Var4 = (vy0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                xy7 xy7Var = (xy7) this.f;
                s06 I2 = s06.I(vy0Var4.c, vy0Var4.H0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (dlc.h(intValue2).f() != null) {
                        I2.d(intValue2, iArr[0] == intValue2, new ji7(xy7Var, intValue2, (byte) 7));
                    }
                }
                I2.t = false;
                I2.q0 = true;
                I2.s = (short) 0;
                I2.i = (byte) 3;
                I2.d0(-bm.M(8.0f), -bm.M(8.0f));
                I2.c0();
                break;
            case 12:
                ef8 ef8Var = (ef8) this.b;
                s83 s83Var = (s83) this.c;
                nmb nmbVar = (nmb) this.d;
                Context context = (Context) this.e;
                cf8 cf8Var = (cf8) this.f;
                df8 df8Var = ef8Var.p1;
                ((emb) ef8Var.r1).g(true);
                ef8Var.T0 = null;
                boolean[] zArr2 = {false};
                if (ef8Var.d1) {
                    bgb O1 = lj7.s1(ef8Var.d2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    lj7.s1(ef8Var.d2).O1().T();
                    zt3 zt3Var = lj7.s1(ef8Var.d2).O1().w;
                    if (!zt3Var.c && !zt3Var.d) {
                        zt3Var.d = true;
                        vt3 vt3Var = new vt3(zt3Var, b);
                        zl7 a0 = zl7.a0(zt3Var.a);
                        a0.a.b(new pg7((Object) a0, z3, (Object) vt3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!ef8Var.d1) {
                    bgb O12 = lj7.s1(ef8Var.d2).O1();
                    TL_stories.StoryItem storyItem = df8Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == dlc.h(i3).e() || ((storyItem.dialogId <= j || (X1 = lj7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = lj7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        ze8 ze8Var = new ze8(ef8Var, ef8Var.getContext(), s83Var, s83Var, nmbVar, df8Var.e, !ef8Var.d1 || ((ef8Var.e1 || ef8Var.u0()) && z), z, context, cf8Var, zArr2);
                        ef8Var.U0 = ze8Var;
                        ImageView imageView2 = ef8Var.U;
                        int M = bm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        ze8Var.a = true;
                        ((o8) ze8Var.b).showAsDropDown(imageView2, 0, M);
                        break;
                    }
                }
                z = true;
                ze8 ze8Var2 = new ze8(ef8Var, ef8Var.getContext(), s83Var, s83Var, nmbVar, df8Var.e, !ef8Var.d1 || ((ef8Var.e1 || ef8Var.u0()) && z), z, context, cf8Var, zArr2);
                ef8Var.U0 = ze8Var2;
                ImageView imageView22 = ef8Var.U;
                int M2 = bm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                ze8Var2.a = true;
                ((o8) ze8Var2.b).showAsDropDown(imageView22, 0, M2);
                break;
            case 13:
                ze8 ze8Var3 = (ze8) this.b;
                s83 s83Var2 = (s83) this.c;
                Context context2 = (Context) this.d;
                nmb nmbVar2 = (nmb) this.e;
                cf8 cf8Var2 = (cf8) this.f;
                ef8 ef8Var2 = ze8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -ef8Var2.S0;
                    ef8Var2.S0 = i4;
                    bm.D3(i4, view, null);
                    j4c.x(null, 2131744230, new m41(ef8Var2.D0, s83Var2), null);
                    break;
                } else {
                    Activity X = bm.X(context2);
                    if (X != null) {
                        ze8Var3.c = true;
                        ze8 ze8Var4 = ef8Var2.U0;
                        if (ze8Var4 != null) {
                            ze8Var4.a();
                        }
                        x37 x37Var = new x37(ze8Var3, X, nmbVar2, cf8Var2, (byte) 19);
                        nmb nmbVar3 = ((emb) ef8Var2.r1).d;
                        mmb mmbVar = nmbVar3.A0;
                        if (mmbVar != null) {
                            z3 = mmbVar.release(x37Var);
                            nmbVar3.A0 = null;
                        }
                        if (!z3) {
                            x37Var.run();
                            break;
                        }
                    }
                }
                break;
            case 14:
                ze8 ze8Var5 = (ze8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                nmb nmbVar4 = (nmb) this.e;
                cf8 cf8Var3 = (cf8) this.f;
                ef8 ef8Var3 = ze8Var5.x;
                File f = ef8Var3.p1.f();
                if (f == null || !f.exists()) {
                    ef8Var3.P0();
                    break;
                } else {
                    Activity X2 = bm.X(context3);
                    if (X2 != null) {
                        ze8Var5.c = true;
                        ze8 ze8Var6 = ef8Var3.U0;
                        if (ze8Var6 != null) {
                            ze8Var6.a();
                        }
                        b98 b98Var = new b98((Object) ze8Var5, (Object) X2, (Object) storyItem2, (Object) nmbVar4, (Object) cf8Var3, (byte) 5);
                        nmb nmbVar5 = ((emb) ef8Var3.r1).d;
                        mmb mmbVar2 = nmbVar5.A0;
                        if (mmbVar2 != null) {
                            z4 = mmbVar2.release(b98Var);
                            nmbVar5.A0 = null;
                        }
                        if (!z4) {
                            b98Var.run();
                            break;
                        }
                    }
                }
                break;
            case 15:
                o8 o8Var3 = (o8) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.e;
                e eVar4 = (e) this.b;
                yxb yxbVar2 = (yxb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    veb.a(tL_messages_stickerSet2, eVar4, yxbVar2);
                    break;
                } else {
                    ((gw1) eVar4).ka();
                    iz2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                it1 it1Var = (it1) this.b;
                String str6 = (String) this.c;
                hfc hfcVar = (hfc) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    ei6 ei6Var = hi6.D0().B;
                    HashSet d0 = ym9.d0();
                    d0.add(lowerCase);
                    if (d0.size() == 1 && d0.contains(ei6Var.f)) {
                        ym9.g0(null, Boolean.FALSE);
                    } else {
                        ym9.g0(d0, Boolean.FALSE);
                    }
                    hfc.Q = null;
                }
                hfcVar.g();
                hfcVar.K(it1Var.b, true, false);
                m41.b0(it1Var.c).K(R.raw.msg_translate, xdc.z0(bm.V2(it1Var.r[0] ? hi6.a0(null, null, 2131754349, str7) : hi6.a0(null, null, 2131754348, str7))), hi6.M0(2131745129, null), new cub(it1Var, (byte) 21)).j();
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

    public /* synthetic */ hi(AtomicReference atomicReference, ne0 ne0Var, fr5 fr5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = ne0Var;
        this.e = fr5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
