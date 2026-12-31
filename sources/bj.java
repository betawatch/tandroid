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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bj(o8 o8Var, ArrayList arrayList, dpd dpdVar, e eVar, wue wueVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = dpdVar;
        this.b = eVar;
        this.f = wueVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0633  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        iqb O0;
        boolean z2;
        jqb jqbVar;
        jqb jqbVar2;
        s8d b2;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                rk rkVar = (rk) this.c;
                yue yueVar = (yue) this.d;
                zue zueVar = (zue) this.e;
                bf bfVar = (bf) this.f;
                if (eVar.getParentActivity() != null) {
                    if (rkVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pm.E3(rkVar);
                        break;
                    } else {
                        if (eVar instanceof kxe) {
                            ave.o();
                            eVar.finishFragment();
                        }
                        if (yueVar != null) {
                            zueVar.u(yueVar.a);
                            ave.s1(false, false);
                            Utilities.g.b(new kg(rkVar, bfVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            sk.b0(rkVar, bfVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                ye0 ye0Var = (ye0) this.d;
                fo5 fo5Var = (fo5) this.e;
                fyb fybVar = (fyb) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (ye0Var.b >= 0) {
                    if (fo5Var.getFragmentStack() != null && ye0Var.b < fo5Var.getFragmentStack().size()) {
                        e eVar3 = (e) fo5Var.getFragmentStack().get(ye0Var.b);
                        if (eVar3 instanceof wu1) {
                            wu1 wu1Var = (wu1) eVar3;
                            l2 = Long.valueOf(wu1Var.a());
                            l = Long.valueOf(wu1Var.b());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.j1);
                        }
                        if ((l2 == null && l2.longValue() != ye0Var.f) || !(fybVar == null || l == null || fybVar.id == l.longValue())) {
                            for (int size = fo5Var.getFragmentStack().size() - 2; size > ye0Var.b; size--) {
                                ((ActionBarLayout) fo5Var).a0(size);
                            }
                        } else if (fo5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(fo5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = ye0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < fo5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) fo5Var).k(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (fo5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = ye0Var.a;
                if (cls == wu1.class) {
                    Bundle bundle = new Bundle();
                    iqb iqbVar = ye0Var.c;
                    if (iqbVar != null) {
                        bundle.putLong("chat_id", iqbVar.id);
                    } else {
                        s8d s8dVar = ye0Var.d;
                        if (s8dVar != null) {
                            bundle.putLong("user_id", s8dVar.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", ye0Var.g);
                    bundle.putInt("dialog_filter_id", ye0Var.h);
                    fyb fybVar2 = ye0Var.e;
                    if (fybVar2 != null) {
                        eVar2.presentFragment(xq4.g(eVar2, ye0Var.c.id, fybVar2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new wu1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", ye0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (ye0Var.a == l6f.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", ye0Var.c.id);
                    eVar2.presentFragment(new l6f(bundle3), true);
                }
                if (ye0Var.a == jl3.class) {
                    eVar2.presentFragment(new jl3(null), true);
                    break;
                }
                break;
            case 2:
                p81 p81Var = (p81) this.b;
                x81 x81Var = (x81) this.c;
                q81 q81Var = (q81) this.d;
                rb9 rb9Var = (rb9) this.e;
                p81Var.f.c(x81Var, (z81) q81Var, rb9Var);
                o8 o8Var = p81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new v((Context) this.b, (String) this.c, ((String[]) this.d)[0], (wue) this.e, (sy0) this.f, (byte) 1).show();
                break;
            case 4:
                wu1 wu1Var2 = (wu1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                sr0 sr0Var = (sr0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(wu1Var2.getParentActivity(), null);
                Drawable mutate = wu1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                bwe.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, ave.A8, wu1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(wu1Var2.getParentActivity(), true, true);
                c8Var.k(rf6.M0(2131743369, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new bj(wu1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new ip1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(sr0Var, (sr0Var.getWidth() / 2) - pm.M(90.0f), pm.M(-16.0f), 83);
                break;
            case 5:
                wu1 wu1Var3 = (wu1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                paf.R0(wu1Var3.getParentActivity(), wu1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                k61 k61Var = (k61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                yjf yjfVar = (yjf) this.d;
                String[] strArr = (String[]) this.e;
                sy0 sy0Var = (sy0) this.f;
                if (k61Var.h0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        yjfVar.a(strArr[0]);
                    }
                    sy0Var.dismiss();
                    break;
                }
                break;
            case 7:
                ww2 ww2Var = (ww2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                pve pveVar = (pve) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                zw2 zw2Var = ww2Var.a;
                if (zw2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        dpd dpdVar = zw2Var.T;
                        if (dpdVar == null) {
                            pveVar.requestLayout();
                            linearLayout.requestLayout();
                            pveVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            xw2 xw2Var = zw2Var.l;
                            if (xw2Var != null) {
                                xw2Var.J0(dpdVar.set, TextUtils.join("", zw2Var.o));
                            }
                            zw2Var.d();
                            break;
                        }
                    } else {
                        if (zw2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                zw2Var.l.W1(TextUtils.join("", zw2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean z0 = zw2Var.l.z0();
                                xw2 xw2Var2 = zw2Var.l;
                                ArrayList arrayList3 = zw2Var.o;
                                if (z0) {
                                    xw2Var2.E(TextUtils.join("", arrayList3));
                                } else {
                                    xw2Var2.t0(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        zw2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                bh2 bh2Var = (bh2) this.b;
                bh2 bh2Var2 = (bh2) this.c;
                bh2 bh2Var3 = (bh2) this.d;
                eq0 eq0Var = (eq0) this.e;
                sy0 sy0Var2 = (sy0) this.f;
                eq0Var.a(Boolean.valueOf(bh2Var.b()), Boolean.valueOf(bh2Var2.b()), Boolean.valueOf(bh2Var3.b()));
                sy0Var2.dismiss();
                break;
            case 9:
                dl6 dl6Var = (dl6) this.b;
                zt8 zt8Var = (zt8) this.c;
                i7c i7cVar = (i7c) this.d;
                String str5 = (String) this.e;
                pge pgeVar = (pge) this.f;
                k61 k61Var2 = dl6Var.b;
                if (!k61Var2.U) {
                    k61Var2.setLoading(true);
                    ol3 ol3Var = new ol3(dl6Var, (byte) 26);
                    qe4.b("LoginBilling, querying done purchases...");
                    wj0.h().p("inapp", new si(dl6Var, str5, i7cVar, pgeVar, new tb5((Object) dl6Var, (Object) zt8Var, (Object) ol3Var, (Object) i7cVar, (byte) 20)));
                    break;
                }
                break;
            case 10:
                sy0 sy0Var3 = (sy0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                ew7 ew7Var = (ew7) this.f;
                wx5 I = wx5.I(sy0Var3.c, sy0Var3.K0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (zhf.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new uh7(ew7Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-pm.M(8.0f), -pm.M(8.0f));
                I.c0();
                break;
            case 11:
                xb8 xb8Var = (xb8) this.b;
                j63 j63Var = (j63) this.c;
                efb efbVar = (efb) this.d;
                Context context = (Context) this.e;
                vb8 vb8Var = (vb8) this.f;
                wb8 wb8Var = xb8Var.s1;
                ((web) xb8Var.u1).g(true);
                xb8Var.W0 = null;
                boolean[] zArr2 = {false};
                if (xb8Var.g1) {
                    t8b S1 = gg7.w1(xb8Var.g2).S1();
                    j = 0;
                    if (S1.Q == 0) {
                        S1.R();
                    }
                    gg7.w1(xb8Var.g2).S1().T();
                    at3 at3Var = gg7.w1(xb8Var.g2).S1().w;
                    if (!at3Var.c && !at3Var.d) {
                        at3Var.d = true;
                        ws3 ws3Var = new ws3(at3Var, b);
                        wi7 c0 = wi7.c0(at3Var.a);
                        c0.a.b(new kd7((Object) c0, z3, (Object) ws3Var, (byte) 18));
                    }
                } else {
                    j = 0;
                }
                if (!xb8Var.g1) {
                    t8b S12 = gg7.w1(xb8Var.g2).S1();
                    e0d e0dVar = wb8Var.a;
                    int i3 = S12.a;
                    if (e0dVar == null || e0dVar.dialogId == zhf.h(i3).e() || ((e0dVar.dialogId <= j || (b2 = gg7.w1(i3).b2(Long.valueOf(e0dVar.dialogId))) == null || !b2.bot || !b2.bot_can_edit) && (e0dVar.dialogId >= j || (O0 = gg7.w1(i3).O0(Long.valueOf(-e0dVar.dialogId))) == null || (!O0.creator && ((!(z2 = e0dVar.out) || (jqbVar2 = O0.admin_rights) == null || (!jqbVar2.post_stories && !jqbVar2.edit_stories)) && (z2 || (jqbVar = O0.admin_rights) == null || !jqbVar.edit_stories)))))) {
                        z = false;
                        sb8 sb8Var = new sb8(xb8Var, xb8Var.getContext(), j63Var, j63Var, efbVar, wb8Var.e, !xb8Var.g1 || ((xb8Var.h1 || xb8Var.u0()) && z), z, context, vb8Var, zArr2);
                        xb8Var.X0 = sb8Var;
                        ImageView imageView = xb8Var.a0;
                        int M = pm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        sb8Var.a = true;
                        ((o8) sb8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                sb8 sb8Var2 = new sb8(xb8Var, xb8Var.getContext(), j63Var, j63Var, efbVar, wb8Var.e, !xb8Var.g1 || ((xb8Var.h1 || xb8Var.u0()) && z), z, context, vb8Var, zArr2);
                xb8Var.X0 = sb8Var2;
                ImageView imageView2 = xb8Var.a0;
                int M2 = pm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                sb8Var2.a = true;
                ((o8) sb8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                sb8 sb8Var3 = (sb8) this.b;
                j63 j63Var2 = (j63) this.c;
                Context context2 = (Context) this.d;
                efb efbVar2 = (efb) this.e;
                vb8 vb8Var2 = (vb8) this.f;
                xb8 xb8Var2 = sb8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -xb8Var2.V0;
                    xb8Var2.V0 = i4;
                    pm.F3(i4, view, null);
                    loa.v(null, 2131744087, new j41(xb8Var2.G0, j63Var2), null);
                    break;
                } else {
                    Activity X = pm.X(context2);
                    if (X != null) {
                        sb8Var3.c = true;
                        sb8 sb8Var4 = xb8Var2.X0;
                        if (sb8Var4 != null) {
                            sb8Var4.a();
                        }
                        h17 h17Var = new h17(sb8Var3, X, efbVar2, vb8Var2, (byte) 19);
                        efb efbVar3 = ((web) xb8Var2.u1).d;
                        dfb dfbVar = efbVar3.D0;
                        if (dfbVar != null) {
                            z3 = dfbVar.release(h17Var);
                            efbVar3.D0 = null;
                        }
                        if (!z3) {
                            h17Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                sb8 sb8Var5 = (sb8) this.b;
                Context context3 = (Context) this.c;
                e0d e0dVar2 = (e0d) this.d;
                efb efbVar4 = (efb) this.e;
                vb8 vb8Var3 = (vb8) this.f;
                xb8 xb8Var3 = sb8Var5.x;
                File f = xb8Var3.s1.f();
                if (f == null || !f.exists()) {
                    xb8Var3.P0();
                    break;
                } else {
                    Activity X2 = pm.X(context3);
                    if (X2 != null) {
                        sb8Var5.c = true;
                        sb8 sb8Var6 = xb8Var3.X0;
                        if (sb8Var6 != null) {
                            sb8Var6.a();
                        }
                        li7 li7Var = new li7(sb8Var5, X2, e0dVar2, efbVar4, vb8Var3, (byte) 8);
                        efb efbVar5 = ((web) xb8Var3.u1).d;
                        dfb dfbVar2 = efbVar5.D0;
                        if (dfbVar2 != null) {
                            z4 = dfbVar2.release(li7Var);
                            efbVar5.D0 = null;
                        }
                        if (!z4) {
                            li7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 14:
                o8 o8Var3 = (o8) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                dpd dpdVar2 = (dpd) this.e;
                e eVar4 = (e) this.b;
                wue wueVar = (wue) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    n7b.a(dpdVar2, eVar4, wueVar);
                    break;
                } else {
                    ((wu1) eVar4).ya();
                    zw2.e().T = dpdVar2;
                    break;
                }
            default:
                hs1 hs1Var = (hs1) this.b;
                String str6 = (String) this.c;
                ecf ecfVar = (ecf) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    of6 of6Var = rf6.D0().B;
                    HashSet j0 = mi9.j0();
                    j0.add(lowerCase);
                    if (j0.size() == 1 && j0.contains(of6Var.f)) {
                        mi9.m0(null, Boolean.FALSE);
                    } else {
                        mi9.m0(j0, Boolean.FALSE);
                    }
                    ecf.Y = null;
                }
                ecfVar.i();
                ecfVar.T(hs1Var.b, true, false);
                j41.b0(hs1Var.c).K(R.raw.msg_translate, paf.z0(pm.X2(hs1Var.r[0] ? rf6.a0(null, null, 2131754349, str7) : rf6.a0(null, null, 2131754348, str7))), rf6.M0(2131745018, null), new u8f(hs1Var, (byte) 5)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ bj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ bj(AtomicReference atomicReference, ye0 ye0Var, fo5 fo5Var, fyb fybVar, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = ye0Var;
        this.e = fo5Var;
        this.f = fybVar;
        this.b = eVar;
    }
}
