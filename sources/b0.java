// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f12 f12Var;
        boolean R0;
        j67 j67Var;
        dsb dsbVar;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 4;
        CharSequence charSequence = null;
        r7 = false;
        boolean z = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e0 e0Var = (e0) obj3;
                afb afbVar = (afb) obj2;
                ave aveVar = (ave) obj;
                e61 e61Var = e0Var.Z1;
                if (e61Var.h0 && !e61Var.U) {
                    if (e0Var.U0()) {
                        e0Var.dismiss();
                        break;
                    } else {
                        e61Var.setLoading(true);
                        i0e i0eVar = new i0e();
                        i0eVar.tone = hci.b(afbVar);
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(i0eVar, new mc(false ? (byte) 1 : (byte) 0), new p((Object) e0Var, (Object) aveVar, (Object) afbVar, (byte) (1 == true ? 1 : 0)));
                        break;
                    }
                }
                break;
            case 1:
                new o00((Context) obj2, null, null, (tw4) obj).show();
                ((m9) obj3).dismiss();
                break;
            case 2:
                yda.j0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = rd7.g1().edit();
                edit.putInt("mapPreviewType", yda.j0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                break;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((qk) obj2).y(-1, 0, true);
                ((ny0) ((t25) obj).a).z0.run();
                break;
            case 4:
                ee eeVar = (ee) obj2;
                ok okVar = (ok) obj;
                bf bfVar = ((bf[]) obj3)[0];
                if (bfVar != null) {
                    bfVar.setOnDismissListener(null);
                }
                eeVar.run();
                okVar.a(((m5) view).getAccountNumber());
                break;
            case 5:
                zy8 zy8Var = (zy8) obj3;
                ay0 ay0Var = (ay0) obj;
                SharedPreferences.Editor edit2 = rd7.g1().edit();
                edit2.putBoolean("proxy_enabled", true);
                zy8Var.i(edit2);
                edit2.commit();
                yda.x1 = yda.a(new xda(zy8Var));
                ConnectionsManager.setProxySettings(true, zy8Var);
                jq7.e().k(jq7.J4, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).O().getLastFragment();
                if (lastFragment instanceof ku1) {
                    ku1 ku1Var = (ku1) lastFragment;
                    ku1Var.o6();
                    UndoView undoView = ku1Var.R3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        ay0Var.run();
                        break;
                    }
                }
                jq7.e().k(jq7.Y4, 6, md6.M0(2131746141, null));
                ay0Var.run();
            case 6:
                l lVar = (l) obj3;
                String str = (String) obj2;
                k kVar = (k) obj;
                lVar.l0.k(false);
                pm.x1(lVar.l0.f0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                pm.g(str);
                new d41(kVar.f, null).k(false).k(true);
                break;
            case 7:
                o00 o00Var = (o00) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ave aveVar2 = (ave) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    xw4.c(o00Var.a).e(o00Var.R1, new ec7(o00Var, zArr, aveVar2, b3));
                    break;
                }
                break;
            case 8:
                z00 z00Var = (z00) obj3;
                int i = z00Var.a;
                tw4 tw4Var = z00Var.g2;
                new mpa((Context) obj2, (ave) obj, i, tw4Var.d.title, tw4Var.h, false).show();
                z00Var.dismiss();
                break;
            case 9:
                z00 z00Var2 = (z00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                ave aveVar3 = (ave) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    xw4.c(z00Var2.a).e(z00Var2.S1, new ec7(z00Var2, zArr2, aveVar3, (byte) 5));
                    break;
                }
                break;
            case 10:
                ((d40) ((c40) obj3).r).N0((e40) obj2, (n57) obj);
                break;
            case 11:
                x41 x41Var = (x41) obj3;
                uv5 I = uv5.I(((ku1) obj2).getLayoutContainer(), (ave) obj, x41Var.n);
                I.b(R.drawable.msg_cancel, md6.M0(2131753656, null), new w41(x41Var, 1 == true ? 1 : 0), true);
                I.H();
                if (x41Var.y != null) {
                    I.b(R.drawable.msg_settings, md6.M0(2131753657, null), new w41(x41Var, b2), false);
                }
                I.d0(pm.M(10.0f), pm.M(7.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 12:
                j81 j81Var = (j81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                e81 e81Var = ((r81) obj2).d;
                long j = e81Var.b;
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                bundle.putInt("message_id", e81Var.g);
                eVar.presentFragment(new ku1(bundle));
                j81Var.f.J.dismiss();
                o8 o8Var = j81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 13:
                v8b v8bVar = (v8b) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                e53 e53Var = (e53) obj;
                uv5 uv5Var = v8bVar.Y0;
                if (uv5Var == null || !uv5Var.G()) {
                    qc1 qc1Var = new qc1(v8bVar, false ? (byte) 1 : (byte) 0);
                    boolean p = yhf.h(v8bVar.b0).p();
                    qc1 qc1Var2 = p ? null : new qc1(v8bVar, 1 == true ? 1 : 0);
                    uv5 I2 = uv5.I(frameLayout, e53Var, v8bVar.W0);
                    v8bVar.Y0 = I2;
                    byte b4 = 13;
                    I2.p(13, pm.M(200.0f), md6.N0("StoryPeriodHint"));
                    v8bVar.Y0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = uc1.T1;
                        if (i2 >= 4) {
                            uv5 uv5Var2 = v8bVar.Y0;
                            uv5Var2.s = (short) 0;
                            uv5Var2.c0();
                            break;
                        } else {
                            int i3 = iArr[i2];
                            uv5 uv5Var3 = v8bVar.Y0;
                            String N0 = i3 == Integer.MAX_VALUE ? md6.N0("StoryPeriodKeep") : md6.G(i3 / 3600, "Hours", new Object[0]);
                            int i4 = eve.y8;
                            uv5Var3.a(0, null, N0, null, i4, i4, new ze((Object) qc1Var, i3, (byte) 12));
                            uv5Var3.P((p || i3 == 86400 || i3 == Integer.MAX_VALUE) ? null : new ze(qc1Var2, i3, b4));
                            if (v8bVar.a1 == i2) {
                                v8bVar.Y0.O();
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 14:
                ku1 ku1Var2 = (ku1) obj3;
                v7c v7cVar = (v7c) obj2;
                n57 n57Var = (n57) obj;
                if (ku1Var2.getParentActivity() != null) {
                    if (ku1Var2.h1.getVisibility() != 0 || ovd.d(v7cVar, hxb.class) || ovd.d(v7cVar, dxb.class) || ovd.d(v7cVar, gxb.class) || ovd.d(v7cVar, ixb.class) || ovd.d(v7cVar, cxb.class) || ovd.d(v7cVar, jxb.class) || ovd.d(v7cVar, kxb.class)) {
                        ku1Var2.e0.w0(v7cVar, n57Var, n57Var, null);
                        break;
                    }
                }
                break;
            case 15:
                ((ku1) obj3).Xa((ah0) obj2, (aqc) obj, 0.0f, 0.0f);
                break;
            case 16:
                ((ku1) obj3).V8((boolean[]) obj2, (Context) obj);
                break;
            case 17:
                w49 w49Var = (w49) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (w49Var == null || w49Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    break;
                }
                break;
            case 18:
                ((ku1) obj3).X8((rr1) obj2, (boolean[]) obj);
                break;
            case 19:
                wt1 wt1Var = (wt1) obj3;
                jlb jlbVar = (jlb) obj2;
                nb2 nb2Var = (nb2) obj;
                e eVar2 = wt1Var.a;
                eVar2.finishPreviewFragment();
                jlbVar.left = false;
                if (nb2Var.s != null) {
                    eVar2.getNotificationCenter().k(jq7.l3, Long.valueOf(nb2Var.s.e));
                }
                eVar2.getMessagesController().k(jlbVar.id, eVar2.getUserConfig().f(), null, eVar2, false, new qt1(wt1Var, jlbVar, false ? (byte) 1 : (byte) 0), null);
                break;
            case 20:
                f12 f12Var2 = (f12) obj3;
                e eVar3 = (e) obj2;
                ave aveVar4 = (ave) obj;
                e eVar4 = f12Var2.n1;
                int i5 = f12Var2.Q2;
                j02 j02Var = f12Var2.U1;
                fx1 fx1Var = f12Var2.p1;
                long i6 = fx1Var != null ? fx1Var.i() : 0L;
                f12Var2.Z1 = i6;
                j02Var.setEffect(i6);
                if (f12Var2.O0 - f12Var2.P0 < 0) {
                    pm.E3(f12Var2.D0);
                    pm.E3(f12Var2.E0);
                    try {
                        j02Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!rd7.w1(i5).R3() && rd7.w1(i5).r4.z1.f() > f12Var2.P0) {
                        f12Var2.b1(eVar3);
                    }
                    fx1 fx1Var2 = f12Var2.p1;
                    if (fx1Var2 != null) {
                        fx1Var2.f(false);
                        f12Var2.p1 = null;
                        break;
                    }
                } else {
                    if (f12Var2.O2 == null && (eVar4 instanceof ku1)) {
                        ku1 ku1Var3 = (ku1) eVar4;
                        if (ku1Var3.f8()) {
                            t25 I3 = sk.I(f12Var2.getContext(), ku1Var3.a(), new tz1(f12Var2, i6, false ? (byte) 1 : (byte) 0), aveVar4);
                            f12Var2.q1 = I3 != null ? (ny0) I3.a : null;
                            f12Var = f12Var2;
                            f12Var.T0(false, false);
                            break;
                        }
                    }
                    t02 t02Var = f12Var2.K1;
                    if (t02Var == f12Var2.s1 || t02Var == f12Var2.z1) {
                        f12Var = f12Var2;
                        R0 = f12Var.R0(true, 0, 0, i6, f12Var2.w0());
                    } else {
                        if (!t02Var.W(true, 0, 0, i6, f12Var2.w0())) {
                            f12Var2.I4 = true;
                            f12Var2.dismiss();
                        }
                        f12Var = f12Var2;
                        R0 = false;
                    }
                    fx1 fx1Var3 = f12Var.p1;
                    if (fx1Var3 != null) {
                        fx1Var3.f(!R0);
                        f12Var.p1 = null;
                    }
                    f12Var.T0(false, false);
                }
                break;
            case 21:
                f12 f12Var3 = (f12) obj3;
                n57 n57Var2 = (n57) obj2;
                f12Var3.T0(!f12Var3.k1, true);
                a9c a9cVar = n57Var2.k;
                boolean z2 = f12Var3.k1;
                a9cVar.invert_media = z2;
                ((j67) obj).a(!z2, true);
                f12Var3.p1.d(n57Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var3.s1;
                if (chatAttachAlertPhotoLayout != null && (j67Var = chatAttachAlertPhotoLayout.B1) != null) {
                    j67Var.a(!f12Var3.k1, true);
                }
                f12Var3.p1.n(!f12Var3.k1);
                break;
            case 22:
                b92 b92Var = (b92) obj3;
                s39[] s39VarArr = (s39[]) obj2;
                t25 t25Var = (t25) obj;
                Integer num = (Integer) view.getTag();
                s39VarArr[0].a(num.intValue() == 0);
                s39VarArr[1].a(num.intValue() == 1);
                b92Var.O0 = num.intValue() == 1;
                ((ny0) t25Var.a).z0.run();
                b92Var.C0(true, true);
                break;
            case 23:
                rf2 rf2Var = (rf2) obj3;
                npb npbVar = (npb) obj2;
                ff7 ff7Var = (ff7) obj;
                e61 e61Var2 = rf2Var.W1;
                if (!e61Var2.U) {
                    e61Var2.setLoading(true);
                    hzd hzdVar = new hzd();
                    hzdVar.deleted = true;
                    hzdVar.bot = rd7.w1(rf2Var.a).s1(npbVar.bot_id);
                    hzdVar.recipients = new cyb();
                    ConnectionsManager.getInstance(rf2Var.a).sendRequest(hzdVar, new ym(rf2Var, ff7Var, (byte) 24));
                    break;
                }
                break;
            case 24:
                n57 n57Var3 = (n57) obj2;
                PhotoViewer photoViewer = ((sc8) ((qg2) obj3).d).a;
                Drawable[] drawableArr = PhotoViewer.m9;
                ArrayList arrayList = ((xnf) obj).d;
                if (arrayList.isEmpty()) {
                    dsbVar = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            znf znfVar = (znf) obj4;
                            if (znfVar.b()) {
                                dsbVar = znfVar.g;
                            }
                        } else {
                            long j2 = Long.MAX_VALUE;
                            znf znfVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                znf znfVar3 = (znf) arrayList.get(i8);
                                if (znfVar3.k < j2 && aof.D0(znfVar3.m)) {
                                    j2 = znfVar3.k;
                                    znfVar2 = znfVar3;
                                }
                            }
                            dsbVar = znfVar2 != null ? znfVar2.g : ((znf) arrayList.get(0)).g;
                        }
                    }
                }
                if (dsbVar != null) {
                    sc4.I(photoViewer.X);
                    File M = sc4.M(dsbVar, null, false, true);
                    if (M == null || !M.exists()) {
                        sc4.I(photoViewer.X);
                        M = sc4.M(dsbVar, null, true, true);
                    }
                    if (M == null || !M.exists()) {
                        ArrayList arrayList2 = new ArrayList();
                        n57Var3.o3 = dsbVar;
                        arrayList2.add(n57Var3);
                        MediaController.d0(photoViewer.H, l5.a(photoViewer.X), arrayList2, new vf1(photoViewer, b3));
                    } else {
                        MediaController.b0(M.toString(), photoViewer.H, 1, null, null, new rc8(photoViewer, 1 == true ? 1 : 0));
                    }
                    photoViewer.s0.V(null, null);
                    break;
                }
                break;
            case 25:
                wm2 wm2Var = (wm2) obj3;
                xjf xjfVar = (xjf) obj2;
                jlb jlbVar2 = (jlb) obj;
                boolean z3 = wm2Var.S1;
                if (jlbVar2 != null && !lc2.w(27, jlbVar2)) {
                    z = true;
                }
                wm2Var.U0(xjfVar, z3, z);
                break;
            case 26:
                pt2 pt2Var = (pt2) obj3;
                w8d w8dVar = (w8d) obj;
                sk.L((Context) obj2, md6.M0(2131745614, null), md6.a0(null, null, 2131745615, w8dVar.first_name), md6.M0(2131745646, null), new gt2(pt2Var, w8dVar, 1 == true ? 1 : 0), pt2Var.r).o();
                break;
            case 27:
                ou3 ou3Var = (ou3) obj3;
                yc ycVar = (yc) obj2;
                fb7 fb7Var = (fb7) obj;
                try {
                    charSequence = ((ClipboardManager) ou3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ou3Var.getContext());
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                if (charSequence != null) {
                    ycVar.setText(charSequence);
                    ycVar.setSelection(0, ycVar.getText().length());
                }
                fb7Var.run();
                break;
            case 28:
                zu3 zu3Var = (zu3) obj3;
                gla glaVar = (gla) obj2;
                ave aveVar5 = (ave) obj;
                uu3 uu3Var = zu3Var.a;
                d51 d51Var = zu3Var.b;
                if (d51Var.isEnabled() && d51Var.getAlpha() >= 0.5f) {
                    if (zu3Var.n) {
                        uu3Var.m();
                        uv5 uv5Var4 = new uv5(glaVar, aveVar5, d51Var, false, false, true);
                        uv5Var4.p0 = pm.M(280.0f);
                        uu3Var.o(null, new a47(uv5Var4, uu3Var));
                        uv5Var4.l0 = true;
                        uv5Var4.c0();
                        break;
                    } else if (zu3Var.e) {
                        if (zu3Var.y) {
                            zu3Var.m(true);
                            zu3Var.y = false;
                            zu3Var.r();
                        }
                        zu3Var.z();
                        break;
                    } else {
                        zu3Var.B(1);
                        boolean isFocused = uu3Var.isFocused();
                        zu3Var.d.A(uu3Var.length() > 0, false);
                        uu3Var.requestFocus();
                        if (!isFocused) {
                            uu3Var.setSelection(uu3Var.length());
                            break;
                        }
                    }
                }
                break;
            default:
                vp6 vp6Var = (vp6) obj2;
                pu4 pu4Var = (pu4) obj;
                tu4 tu4Var = ((nu4) obj3).c;
                ArrayList arrayList3 = tu4Var.n0;
                if (arrayList3.contains(vp6Var)) {
                    arrayList3.remove(vp6Var);
                } else if (arrayList3.size() + 1 > tu4Var.V) {
                    int i9 = -tu4Var.R;
                    tu4Var.R = i9;
                    pm.F3(i9, pu4Var, null);
                    yx0.H.a();
                    break;
                } else {
                    arrayList3.add(vp6Var);
                }
                pm.a4(tu4Var.d);
                tu4Var.k();
                break;
        }
    }
}
