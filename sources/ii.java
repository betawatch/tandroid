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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ii(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, f6c f6cVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = f6cVar;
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
                dk dkVar = (dk) this.c;
                h6c h6cVar = (h6c) this.d;
                i6c i6cVar = (i6c) this.e;
                ee eeVar = (ee) this.f;
                if (eVar.getParentActivity() != null) {
                    if (dkVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        cm.C3(dkVar);
                        break;
                    } else {
                        if (eVar instanceof f9c) {
                            j6c.o();
                            eVar.finishFragment();
                        }
                        if (h6cVar != null) {
                            i6cVar.u(h6cVar.a);
                            j6c.r1(false, false);
                            Utilities.g.b(new nf(dkVar, eeVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            ek.b0(dkVar, eeVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                ye0 ye0Var = (ye0) this.d;
                aw5 aw5Var = (aw5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (ye0Var.b >= 0) {
                    if (aw5Var.getFragmentStack() != null && ye0Var.b < aw5Var.getFragmentStack().size()) {
                        e eVar3 = (e) aw5Var.getFragmentStack().get(ye0Var.b);
                        if (eVar3 instanceof zw1) {
                            zw1 zw1Var = (zw1) eVar3;
                            l2 = Long.valueOf(zw1Var.a());
                            l = Long.valueOf(zw1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.j1);
                        }
                        if ((l2 == null && l2.longValue() != ye0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = aw5Var.getFragmentStack().size() - 2; size > ye0Var.b; size--) {
                                ((ActionBarLayout) aw5Var).Z(size);
                            }
                        } else if (aw5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(aw5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = ye0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < aw5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) aw5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (aw5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = ye0Var.a;
                if (cls == zw1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = ye0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = ye0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", ye0Var.g);
                    bundle.putInt("dialog_filter_id", ye0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = ye0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(lw4.g(eVar2, ye0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new zw1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", ye0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (ye0Var.a == lic.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", ye0Var.c.id);
                    eVar2.presentFragment(new lic(bundle3), true);
                }
                if (ye0Var.a == bp3.class) {
                    eVar2.presentFragment(new bp3(null), true);
                    break;
                }
                break;
            case 2:
                k91 k91Var = (k91) this.b;
                t91 t91Var = (t91) this.c;
                l91 l91Var = (l91) this.d;
                bn9 bn9Var = (bn9) this.e;
                k91Var.f.c(t91Var, (v91) l91Var, bn9Var);
                o8 o8Var = k91Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new gb1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (f6c) this.e, (jz0) this.f).show();
                break;
            case 4:
                zw1 zw1Var2 = (zw1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                ds0 ds0Var = (ds0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(zw1Var2.getParentActivity(), null);
                Drawable mutate = zw1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                m7c.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, j6c.A8, zw1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(zw1Var2.getParentActivity(), true, true);
                c8Var.k(on6.M0(2131743478, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new ii(zw1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new oq1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(ds0Var, (ds0Var.getWidth() / 2) - cm.M(90.0f), cm.M(-16.0f), 83);
                break;
            case 5:
                zw1 zw1Var3 = (zw1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                rmc.M0(zw1Var3.getParentActivity(), zw1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                f71 f71Var = (f71) this.b;
                boolean[] zArr = (boolean[]) this.c;
                yvc yvcVar = (yvc) this.d;
                String[] strArr = (String[]) this.e;
                jz0 jz0Var = (jz0) this.f;
                if (f71Var.h0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        yvcVar.a(strArr[0]);
                    }
                    jz0Var.dismiss();
                    break;
                }
                break;
            case 7:
                j03 j03Var = (j03) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                a7c a7cVar = (a7c) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                n03 n03Var = j03Var.a;
                if (n03Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = n03Var.T;
                        if (tL_messages_stickerSet == null) {
                            a7cVar.requestLayout();
                            linearLayout.requestLayout();
                            a7cVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            l03 l03Var = n03Var.l;
                            if (l03Var != null) {
                                l03Var.x(tL_messages_stickerSet.set, TextUtils.join("", n03Var.o));
                            }
                            n03Var.d();
                            break;
                        }
                    } else {
                        if (n03Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                n03Var.l.V(TextUtils.join("", n03Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean D = n03Var.l.D();
                                l03 l03Var2 = n03Var.l;
                                ArrayList arrayList3 = n03Var.o;
                                if (D) {
                                    l03Var2.q(TextUtils.join("", arrayList3));
                                } else {
                                    l03Var2.A(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        n03Var.d();
                        break;
                    }
                }
                break;
            case 8:
                gk2 gk2Var = (gk2) this.b;
                gk2 gk2Var2 = (gk2) this.c;
                gk2 gk2Var3 = (gk2) this.d;
                pq0 pq0Var = (pq0) this.e;
                jz0 jz0Var2 = (jz0) this.f;
                pq0Var.a(Boolean.valueOf(gk2Var.b()), Boolean.valueOf(gk2Var2.b()), Boolean.valueOf(gk2Var3.b()));
                jz0Var2.dismiss();
                break;
            case 9:
                dt6 dt6Var = (dt6) this.b;
                n49 n49Var = (n49) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                f71 f71Var2 = dt6Var.b;
                if (!f71Var2.U) {
                    f71Var2.setLoading(true);
                    gp3 gp3Var = new gp3(dt6Var, (byte) 25);
                    pj4.b("LoginBilling, querying done purchases...");
                    yj0.h().p("inapp", new sh(dt6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new yf5(dt6Var, n49Var, gp3Var, tL_inputStorePaymentAuthCode, (byte) 21)));
                    break;
                }
                break;
            case 10:
                jz0 jz0Var3 = (jz0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                b58 b58Var = (b58) this.f;
                y56 I = y56.I(jz0Var3.c, jz0Var3.K0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (ztc.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new do7(b58Var, intValue2, (byte) 7));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-cm.M(8.0f), -cm.M(8.0f));
                I.c0();
                break;
            case 11:
                xl8 xl8Var = (xl8) this.b;
                y93 y93Var = (y93) this.c;
                kub kubVar = (kub) this.d;
                Context context = (Context) this.e;
                vl8 vl8Var = (vl8) this.f;
                wl8 wl8Var = xl8Var.s1;
                ((bub) xl8Var.u1).g(true);
                xl8Var.W0 = null;
                boolean[] zArr2 = {false};
                if (xl8Var.g1) {
                    vnb O1 = ep7.s1(xl8Var.g2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    ep7.s1(xl8Var.g2).O1().T();
                    qw3 qw3Var = ep7.s1(xl8Var.g2).O1().w;
                    if (!qw3Var.c && !qw3Var.d) {
                        qw3Var.d = true;
                        mw3 mw3Var = new mw3(qw3Var, b);
                        sr7 a0 = sr7.a0(qw3Var.a);
                        a0.a.b(new hm7((Object) a0, z3, (Object) mw3Var, (byte) 18));
                    }
                } else {
                    j = 0;
                }
                if (!xl8Var.g1) {
                    vnb O12 = ep7.s1(xl8Var.g2).O1();
                    TL_stories.StoryItem storyItem = wl8Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == ztc.h(i3).e() || ((storyItem.dialogId <= j || (X1 = ep7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = ep7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        sl8 sl8Var = new sl8(xl8Var, xl8Var.getContext(), y93Var, y93Var, kubVar, wl8Var.e, !xl8Var.g1 || ((xl8Var.h1 || xl8Var.u0()) && z), z, context, vl8Var, zArr2);
                        xl8Var.X0 = sl8Var;
                        ImageView imageView = xl8Var.a0;
                        int M = cm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        sl8Var.a = true;
                        ((o8) sl8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                sl8 sl8Var2 = new sl8(xl8Var, xl8Var.getContext(), y93Var, y93Var, kubVar, wl8Var.e, !xl8Var.g1 || ((xl8Var.h1 || xl8Var.u0()) && z), z, context, vl8Var, zArr2);
                xl8Var.X0 = sl8Var2;
                ImageView imageView2 = xl8Var.a0;
                int M2 = cm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                sl8Var2.a = true;
                ((o8) sl8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                sl8 sl8Var3 = (sl8) this.b;
                y93 y93Var2 = (y93) this.c;
                Context context2 = (Context) this.d;
                kub kubVar2 = (kub) this.e;
                vl8 vl8Var2 = (vl8) this.f;
                xl8 xl8Var2 = sl8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -xl8Var2.V0;
                    xl8Var2.V0 = i4;
                    cm.D3(i4, view, null);
                    cyb.v(null, 2131744194, new d51(xl8Var2.G0, y93Var2), null);
                    break;
                } else {
                    Activity X = cm.X(context2);
                    if (X != null) {
                        sl8Var3.c = true;
                        sl8 sl8Var4 = xl8Var2.X0;
                        if (sl8Var4 != null) {
                            sl8Var4.a();
                        }
                        j37 j37Var = new j37((Object) sl8Var3, (Object) X, (Object) kubVar2, (Object) vl8Var2, (byte) 20);
                        kub kubVar3 = ((bub) xl8Var2.u1).d;
                        jub jubVar = kubVar3.D0;
                        if (jubVar != null) {
                            z3 = jubVar.release(j37Var);
                            kubVar3.D0 = null;
                        }
                        if (!z3) {
                            j37Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                sl8 sl8Var5 = (sl8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                kub kubVar4 = (kub) this.e;
                vl8 vl8Var3 = (vl8) this.f;
                xl8 xl8Var3 = sl8Var5.x;
                File f = xl8Var3.s1.f();
                if (f == null || !f.exists()) {
                    xl8Var3.P0();
                    break;
                } else {
                    Activity X2 = cm.X(context3);
                    if (X2 != null) {
                        sl8Var5.c = true;
                        sl8 sl8Var6 = xl8Var3.X0;
                        if (sl8Var6 != null) {
                            sl8Var6.a();
                        }
                        uf8 uf8Var = new uf8((Object) sl8Var5, (Object) X2, (Object) storyItem2, (Object) kubVar4, (Object) vl8Var3, (byte) 5);
                        kub kubVar5 = ((bub) xl8Var3.u1).d;
                        jub jubVar2 = kubVar5.D0;
                        if (jubVar2 != null) {
                            z4 = jubVar2.release(uf8Var);
                            kubVar5.D0 = null;
                        }
                        if (!z4) {
                            uf8Var.run();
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
                f6c f6cVar = (f6c) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    qmb.a(tL_messages_stickerSet2, eVar4, f6cVar);
                    break;
                } else {
                    ((zw1) eVar4).ra();
                    n03.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                au1 au1Var = (au1) this.b;
                String str6 = (String) this.c;
                boc bocVar = (boc) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    ln6 ln6Var = on6.D0().B;
                    HashSet j0 = au9.j0();
                    j0.add(lowerCase);
                    if (j0.size() == 1 && j0.contains(ln6Var.f)) {
                        au9.m0(null, Boolean.FALSE);
                    } else {
                        au9.m0(j0, Boolean.FALSE);
                    }
                    boc.T = null;
                }
                bocVar.g();
                bocVar.K(au1Var.b, true, false);
                d51.b0(au1Var.c).K(R.raw.msg_translate, rmc.y0(cm.V2(au1Var.r[0] ? on6.a0(null, null, 2131754349, str7) : on6.a0(null, null, 2131754348, str7))), on6.M0(2131745093, null), new stb(au1Var, (byte) 28)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ ii(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ii(AtomicReference atomicReference, ye0 ye0Var, aw5 aw5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = ye0Var;
        this.e = aw5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
