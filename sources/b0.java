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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        w22 w22Var;
        boolean R0;
        bd7 bd7Var;
        TLRPC.Document document;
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
                srb srbVar = (srb) obj2;
                ule uleVar = (ule) obj;
                w61 w61Var = e0Var.Z1;
                if (w61Var.h0 && !w61Var.U) {
                    if (e0Var.U0()) {
                        e0Var.dismiss();
                        break;
                    } else {
                        w61Var.setLoading(true);
                        brd brdVar = new brd();
                        brdVar.tone = e3i.b(srbVar);
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(brdVar, new lc(false ? (byte) 1 : (byte) 0), new p((Object) e0Var, (Object) uleVar, (Object) srbVar, (byte) (1 == true ? 1 : 0)));
                        break;
                    }
                }
                break;
            case 1:
                new t00((Context) obj2, null, null, (d15) obj).show();
                ((k9) obj3).dismiss();
                break;
            case 2:
                apa.j0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = mk7.g1().edit();
                edit.putInt("mapPreviewType", apa.j0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                break;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((ok) obj2).C(-1, 0, true);
                ((dz0) ((j75) obj).b).z0.run();
                break;
            case 4:
                ce ceVar = (ce) obj2;
                mk mkVar = (mk) obj;
                ze zeVar = ((ze[]) obj3)[0];
                if (zeVar != null) {
                    zeVar.setOnDismissListener(null);
                }
                ceVar.run();
                mkVar.a(((k5) view).getAccountNumber());
                break;
            case 5:
                r79 r79Var = (r79) obj3;
                qy0 qy0Var = (qy0) obj;
                SharedPreferences.Editor edit2 = mk7.g1().edit();
                edit2.putBoolean("proxy_enabled", true);
                r79Var.i(edit2);
                edit2.commit();
                apa.x1 = apa.a(new zoa(r79Var));
                ConnectionsManager.setProxySettings(true, r79Var);
                ex7.e().k(ex7.J4, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).O().getLastFragment();
                if (lastFragment instanceof yv1) {
                    yv1 yv1Var = (yv1) lastFragment;
                    yv1Var.o6();
                    UndoView undoView = yv1Var.R3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        qy0Var.run();
                        break;
                    }
                }
                ex7.e().k(ex7.Y4, 6, fj6.M0(2131746141, null));
                qy0Var.run();
            case 6:
                l lVar = (l) obj3;
                String str = (String) obj2;
                k kVar = (k) obj;
                lVar.l0.k(false);
                nm.x1(lVar.l0.f0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                nm.g(str);
                new v41(kVar.f, null).k(false).k(true);
                break;
            case 7:
                t00 t00Var = (t00) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ule uleVar2 = (ule) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    h15.c(t00Var.a).e(t00Var.R1, new xi7(t00Var, zArr, uleVar2, b3));
                    break;
                }
                break;
            case 8:
                e10 e10Var = (e10) obj3;
                int i = e10Var.a;
                d15 d15Var = e10Var.g2;
                new a1b((Context) obj2, (ule) obj, i, d15Var.d.title, d15Var.h, false).show();
                e10Var.dismiss();
                break;
            case 9:
                e10 e10Var2 = (e10) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                ule uleVar3 = (ule) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    h15.c(e10Var2.a).e(e10Var2.S1, new xi7(e10Var2, zArr2, uleVar3, (byte) 5));
                    break;
                }
                break;
            case 10:
                ((i40) obj3).n.N0((k40) obj2, (dc7) obj);
                break;
            case 11:
                p51 p51Var = (p51) obj3;
                h16 I = h16.I(((yv1) obj2).getLayoutContainer(), (ule) obj, p51Var.n);
                I.b(R.drawable.msg_cancel, fj6.M0(2131753656, null), new o51(p51Var, 1 == true ? 1 : 0), true);
                I.H();
                if (p51Var.y != null) {
                    I.b(R.drawable.msg_settings, fj6.M0(2131753657, null), new o51(p51Var, b2), false);
                }
                I.d0(nm.M(10.0f), nm.M(7.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 12:
                b91 b91Var = (b91) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                w81 w81Var = ((j91) obj2).d;
                long j = w81Var.b;
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                bundle.putInt("message_id", w81Var.g);
                eVar.presentFragment(new yv1(bundle));
                b91Var.f.J.dismiss();
                m8 m8Var = b91Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 13:
                ilb ilbVar = (ilb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                y73 y73Var = (y73) obj;
                h16 h16Var = ilbVar.Y0;
                if (h16Var == null || !h16Var.G()) {
                    ld1 ld1Var = new ld1(ilbVar, false ? (byte) 1 : (byte) 0);
                    boolean p = t9f.h(ilbVar.b0).p();
                    ld1 ld1Var2 = p ? null : new ld1(ilbVar, 1 == true ? 1 : 0);
                    h16 I2 = h16.I(frameLayout, y73Var, ilbVar.W0);
                    ilbVar.Y0 = I2;
                    byte b4 = 13;
                    I2.p(13, nm.M(200.0f), fj6.N0("StoryPeriodHint"));
                    ilbVar.Y0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = pd1.T1;
                        if (i2 >= 4) {
                            h16 h16Var2 = ilbVar.Y0;
                            h16Var2.s = (short) 0;
                            h16Var2.c0();
                            break;
                        } else {
                            int i3 = iArr[i2];
                            h16 h16Var3 = ilbVar.Y0;
                            String N0 = i3 == Integer.MAX_VALUE ? fj6.N0("StoryPeriodKeep") : fj6.G(i3 / 3600, "Hours", new Object[0]);
                            int i4 = yle.y8;
                            h16Var3.a(0, null, N0, null, i4, i4, new xe((Object) ld1Var, i3, (byte) 12));
                            h16Var3.P((p || i3 == 86400 || i3 == Integer.MAX_VALUE) ? null : new xe(ld1Var2, i3, b4));
                            if (ilbVar.a1 == i2) {
                                ilbVar.Y0.O();
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 14:
                yv1 yv1Var2 = (yv1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                dc7 dc7Var = (dc7) obj;
                if (yv1Var2.getParentActivity() != null) {
                    if (yv1Var2.h1.getVisibility() != 0 || hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        yv1Var2.e0.w0(keyboardInlineButton, dc7Var, dc7Var, null);
                        break;
                    }
                }
                break;
            case 15:
                ((yv1) obj3).Xa((hh0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                break;
            case 16:
                ((yv1) obj3).V8((boolean[]) obj2, (Context) obj);
                break;
            case 17:
                vd9 vd9Var = (vd9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (vd9Var == null || vd9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    break;
                }
                break;
            case 18:
                ((yv1) obj3).X8((vs1) obj2, (boolean[]) obj);
                break;
            case 19:
                kv1 kv1Var = (kv1) obj3;
                bxb bxbVar = (bxb) obj2;
                pd2 pd2Var = (pd2) obj;
                e eVar2 = kv1Var.a;
                eVar2.finishPreviewFragment();
                bxbVar.left = false;
                if (pd2Var.s != null) {
                    eVar2.getNotificationCenter().k(ex7.l3, Long.valueOf(pd2Var.s.e));
                }
                eVar2.getMessagesController().k(bxbVar.id, eVar2.getUserConfig().f(), null, eVar2, false, new zu1(kv1Var, bxbVar, false ? (byte) 1 : (byte) 0), null);
                break;
            case 20:
                w22 w22Var2 = (w22) obj3;
                e eVar3 = (e) obj2;
                ule uleVar4 = (ule) obj;
                e eVar4 = w22Var2.n1;
                int i5 = w22Var2.Q2;
                a22 a22Var = w22Var2.U1;
                sy1 sy1Var = w22Var2.p1;
                long i6 = sy1Var != null ? sy1Var.i() : 0L;
                w22Var2.Z1 = i6;
                a22Var.setEffect(i6);
                if (w22Var2.O0 - w22Var2.P0 < 0) {
                    nm.E3(w22Var2.D0);
                    nm.E3(w22Var2.E0);
                    try {
                        a22Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!mk7.w1(i5).R3() && mk7.w1(i5).r4.z1.f() > w22Var2.P0) {
                        w22Var2.b1(eVar3);
                    }
                    sy1 sy1Var2 = w22Var2.p1;
                    if (sy1Var2 != null) {
                        sy1Var2.f(false);
                        w22Var2.p1 = null;
                        break;
                    }
                } else {
                    if (w22Var2.O2 == null && (eVar4 instanceof yv1)) {
                        yv1 yv1Var3 = (yv1) eVar4;
                        if (yv1Var3.f8()) {
                            j75 I3 = qk.I(w22Var2.getContext(), yv1Var3.a(), new k12(w22Var2, i6, false ? (byte) 1 : (byte) 0), uleVar4);
                            w22Var2.q1 = I3 != null ? (dz0) I3.b : null;
                            w22Var = w22Var2;
                            w22Var.T0(false, false);
                            break;
                        }
                    }
                    k22 k22Var = w22Var2.K1;
                    if (k22Var == w22Var2.s1 || k22Var == w22Var2.z1) {
                        w22Var = w22Var2;
                        R0 = w22Var.R0(true, 0, 0, i6, w22Var2.w0());
                    } else {
                        if (!k22Var.X(true, 0, 0, i6, w22Var2.w0())) {
                            w22Var2.I4 = true;
                            w22Var2.dismiss();
                        }
                        w22Var = w22Var2;
                        R0 = false;
                    }
                    sy1 sy1Var3 = w22Var.p1;
                    if (sy1Var3 != null) {
                        sy1Var3.f(!R0);
                        w22Var.p1 = null;
                    }
                    w22Var.T0(false, false);
                }
                break;
            case 21:
                w22 w22Var3 = (w22) obj3;
                dc7 dc7Var2 = (dc7) obj2;
                w22Var3.T0(!w22Var3.k1, true);
                TLRPC.Message message = dc7Var2.k;
                boolean z2 = w22Var3.k1;
                message.invert_media = z2;
                ((bd7) obj).a(!z2, true);
                w22Var3.p1.d(dc7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var3.s1;
                if (chatAttachAlertPhotoLayout != null && (bd7Var = chatAttachAlertPhotoLayout.B1) != null) {
                    bd7Var.a(!w22Var3.k1, true);
                }
                w22Var3.p1.n(!w22Var3.k1);
                break;
            case 22:
                bb2 bb2Var = (bb2) obj3;
                oc9[] oc9VarArr = (oc9[]) obj2;
                j75 j75Var = (j75) obj;
                Integer num = (Integer) view.getTag();
                oc9VarArr[0].a(num.intValue() == 0);
                oc9VarArr[1].a(num.intValue() == 1);
                bb2Var.O0 = num.intValue() == 1;
                ((dz0) j75Var.b).z0.run();
                bb2Var.C0(true, true);
                break;
            case 23:
                zh2 zh2Var = (zh2) obj3;
                xzb xzbVar = (xzb) obj2;
                yl7 yl7Var = (yl7) obj;
                w61 w61Var2 = zh2Var.W1;
                if (!w61Var2.U) {
                    w61Var2.setLoading(true);
                    aqd aqdVar = new aqd();
                    aqdVar.deleted = true;
                    aqdVar.bot = mk7.w1(zh2Var.a).s1(xzbVar.bot_id);
                    aqdVar.recipients = new t4c();
                    ConnectionsManager.getInstance(zh2Var.a).sendRequest(aqdVar, new wm(zh2Var, yl7Var, (byte) 24));
                    break;
                }
                break;
            case 24:
                dc7 dc7Var3 = (dc7) obj2;
                PhotoViewer photoViewer = ((yi2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.m9;
                ArrayList arrayList = ((vff) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            xff xffVar = (xff) obj4;
                            if (xffVar.b()) {
                                document = xffVar.g;
                            }
                        } else {
                            long j2 = Long.MAX_VALUE;
                            xff xffVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                xff xffVar3 = (xff) arrayList.get(i8);
                                if (xffVar3.k < j2 && yff.D0(xffVar3.m)) {
                                    j2 = xffVar3.k;
                                    xffVar2 = xffVar3;
                                }
                            }
                            document = xffVar2 != null ? xffVar2.g : ((xff) arrayList.get(0)).g;
                        }
                    }
                }
                if (document != null) {
                    pg4.I(photoViewer.X);
                    File M = pg4.M(document, null, false, true);
                    if (M == null || !M.exists()) {
                        pg4.I(photoViewer.X);
                        M = pg4.M(document, null, true, true);
                    }
                    if (M == null || !M.exists()) {
                        ArrayList arrayList2 = new ArrayList();
                        dc7Var3.o3 = document;
                        arrayList2.add(dc7Var3);
                        MediaController.d0(photoViewer.H, j5.a(photoViewer.X), arrayList2, new rg1(photoViewer, b3));
                    } else {
                        MediaController.b0(M.toString(), photoViewer.H, 1, null, null, new fk8(photoViewer, 1 == true ? 1 : 0));
                    }
                    photoViewer.s0.V(null, null);
                    break;
                }
                break;
            case 25:
                gp2 gp2Var = (gp2) obj3;
                ubf ubfVar = (ubf) obj2;
                bxb bxbVar2 = (bxb) obj;
                boolean z3 = gp2Var.S1;
                if (bxbVar2 != null && !qe2.w(27, bxbVar2)) {
                    z = true;
                }
                gp2Var.U0(ubfVar, z3, z);
                break;
            case 26:
                cw2 cw2Var = (cw2) obj3;
                k2d k2dVar = (k2d) obj;
                qk.L((Context) obj2, fj6.M0(2131745614, null), fj6.a0(null, null, 2131745615, k2dVar.first_name), fj6.M0(2131745646, null), new sv2(cw2Var, k2dVar, 1 == true ? 1 : 0), cw2Var.r).o();
                break;
            case 27:
                ox3 ox3Var = (ox3) obj3;
                wc wcVar = (wc) obj2;
                li7 li7Var = (li7) obj;
                try {
                    charSequence = ((ClipboardManager) ox3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ox3Var.getContext());
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                if (charSequence != null) {
                    wcVar.setText(charSequence);
                    wcVar.setSelection(0, wcVar.getText().length());
                }
                li7Var.run();
                break;
            case 28:
                ay3 ay3Var = (ay3) obj3;
                uwa uwaVar = (uwa) obj2;
                ule uleVar5 = (ule) obj;
                ux3 ux3Var = ay3Var.a;
                v51 v51Var = ay3Var.b;
                if (v51Var.isEnabled() && v51Var.getAlpha() >= 0.5f) {
                    if (ay3Var.n) {
                        ux3Var.m();
                        h16 h16Var4 = new h16(uwaVar, uleVar5, v51Var, false, false, true);
                        h16Var4.p0 = nm.M(280.0f);
                        ux3Var.o(null, new ka7(h16Var4, ux3Var));
                        h16Var4.l0 = true;
                        h16Var4.c0();
                        break;
                    } else if (ay3Var.e) {
                        if (ay3Var.y) {
                            ay3Var.m(true);
                            ay3Var.y = false;
                            ay3Var.r();
                        }
                        ay3Var.z();
                        break;
                    } else {
                        ay3Var.B(1);
                        boolean isFocused = ux3Var.isFocused();
                        ay3Var.d.A(ux3Var.length() > 0, false);
                        ux3Var.requestFocus();
                        if (!isFocused) {
                            ux3Var.setSelection(ux3Var.length());
                            break;
                        }
                    }
                }
                break;
            default:
                bw6 bw6Var = (bw6) obj2;
                zy4 zy4Var = (zy4) obj;
                dz4 dz4Var = ((xy4) obj3).c;
                ArrayList arrayList3 = dz4Var.n0;
                if (arrayList3.contains(bw6Var)) {
                    arrayList3.remove(bw6Var);
                } else if (arrayList3.size() + 1 > dz4Var.V) {
                    int i9 = -dz4Var.R;
                    dz4Var.R = i9;
                    nm.F3(i9, zy4Var, null);
                    oy0.H.a();
                    break;
                } else {
                    arrayList3.add(bw6Var);
                }
                nm.a4(dz4Var.d);
                dz4Var.k();
                break;
        }
    }
}
