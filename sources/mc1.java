// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.w;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mc1(c13 c13Var, Context context, gse gseVar) {
        this.a = (byte) 26;
        this.b = context;
        this.c = gseVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int b;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        View view3;
        byte b2 = this.a;
        byte b3 = 27;
        byte b4 = 11;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        byte b5 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                oc1 oc1Var = (oc1) obj2;
                w wVar = (w) obj;
                uv5 uv5Var = oc1Var.a1;
                if (uv5Var != null && uv5Var.G()) {
                    oc1Var.a1.v();
                    oc1Var.a1 = null;
                    return;
                }
                oc1Var.g1.f(true);
                uv5 I = uv5.I(wVar, new e53(), oc1Var.Y0);
                oc1Var.a1 = I;
                I.s = (short) 0;
                I.p(13, pm.M(200.0f), md6.M0(2131743484, null));
                oc1Var.a1.k();
                int[] iArr = oc1Var.f1;
                int length = iArr.length;
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    oc1Var.a1.b(0, i2 == 0 ? md6.M0(2131743485, null) : i2 == Integer.MAX_VALUE ? md6.M0(2131743483, null) : md6.G(i2, "Seconds", new Object[0]), new ze(oc1Var, i2, b4), false);
                    if (oc1Var.e1 == i2) {
                        oc1Var.a1.O();
                    }
                }
                oc1Var.a1.c0();
                return;
            case 1:
                opb opbVar = (opb) obj;
                ((ny0) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(opbVar.bot_id));
                    return;
                }
                return;
            case 2:
                n10 n10Var = (n10) obj2;
                Runnable runnable = (Runnable) obj;
                bka bkaVar = (bka) n10Var.d;
                if (bkaVar.L) {
                    n10Var.w = runnable;
                    bkaVar.a(true);
                    return;
                }
                return;
            case 3:
                zj1 zj1Var = (zj1) obj2;
                tza tzaVar = (tza) obj;
                e61 e61Var = zj1Var.D0;
                if (!view.isEnabled() || e61Var.U) {
                    return;
                }
                pj1 pj1Var = zj1Var.J0;
                if (pj1Var == null || !pj1Var.U) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    hj1 hj1Var = new hj1(zj1Var, twoStepVerificationActivity, false ? (byte) 1 : (byte) 0);
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = hj1Var;
                    e61Var.setLoading(true);
                    twoStepVerificationActivity.F0(new ij1(zj1Var, tzaVar, twoStepVerificationActivity, false ? (byte) 1 : (byte) 0));
                    return;
                }
                return;
            case 4:
                ((ku1) obj2).V9((String) obj);
                return;
            case 5:
                ((ku1) obj2).W9((uv5) obj);
                return;
            case 6:
                gg2 gg2Var = (gg2) obj2;
                boolean z3 = !gg2Var.b();
                gg2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 7:
                ku1 ku1Var = (ku1) obj2;
                ut6 mediaDataController = ku1Var.getMediaDataController();
                dsb I0 = ((n57) obj).I0();
                if (I0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.D0.c(I0.id) == null) {
                        if (I0.size > rd7.w1(mediaDataController.currentAccount).r4.j1.f()) {
                            jq7.e().k(jq7.Y4, 4, md6.a0("TooLargeError", null, 2131743392, new Object[0]), md6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(rd7.w1(yhf.w0).r4.j1.f() / 1024)));
                        } else {
                            for (int i3 = 0; i3 < I0.attributes.size(); i3++) {
                                esb esbVar = I0.attributes.get(i3);
                                if ((esbVar instanceof gsb) && esbVar.duration > rd7.w1(mediaDataController.currentAccount).r4.k1.f()) {
                                    jq7.e().k(jq7.Y4, 4, md6.a0("TooLongError", null, 2131743391, new Object[0]), md6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(rd7.w1(yhf.w0).r4.k1.f())));
                                }
                            }
                            eyd eydVar = new eyd();
                            izb izbVar = new izb((byte) 0);
                            eydVar.id = izbVar;
                            izbVar.id = I0.id;
                            izbVar.file_reference = I0.file_reference;
                            izbVar.access_hash = I0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(eydVar, new fx3(mediaDataController, I0, b3));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    ku1Var.o6();
                    UndoView undoView = ku1Var.R3;
                    if (undoView != null) {
                        long j = ku1Var.q6;
                        int i4 = UndoView.m0;
                        undoView.j(83, j, new ly(ku1Var, (byte) 1));
                    }
                }
                ku1Var.T5(true);
                return;
            case 8:
                ((ku1) obj2).b9((Context) obj);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ave) obj, chatActivityEnterView.getContext());
                String M0 = md6.M0(2131753989, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131753990, null);
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.j(md6.M0(2131751521, null), new uv1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 10:
                ((k42) obj2).l0((ave) obj);
                return;
            case 11:
                s62 s62Var = (s62) ((st) obj2).e;
                tve tveVar = s62Var.O;
                View I2 = tveVar.I((q62) obj);
                z89 W = I2 != null ? tveVar.W(I2) : null;
                if (W == null || (b = W.b() - s62Var.I0) < 0 || b >= s62Var.c0.length) {
                    return;
                }
                s62Var.t0(b);
                return;
            case 12:
                x72 x72Var = (x72) obj2;
                ave aveVar = (ave) obj;
                ku1 ku1Var2 = x72Var.K;
                if (x72Var.a0) {
                    ku1Var2.showDialog(sk.S(x72Var.getContext(), ku1Var2.h, aveVar).a);
                    return;
                }
                u72 u72Var = x72Var.e;
                if (ku1Var2.getParentActivity() != null) {
                    jlb jlbVar = ku1Var2.e;
                    if (jlbVar != null && !lc2.y(13, jlbVar)) {
                        if (!x72Var.a.f || ku1Var2.getParentActivity() == null || ku1Var2.fragmentView == null || ku1Var2.y8 == null) {
                            return;
                        }
                        if (ku1Var2.H2 == null) {
                            yh5 D4 = ku1Var2.D4(310.0f, 1, -1, false);
                            ku1Var2.H2 = D4;
                            D4.d = 4000L;
                        }
                        int i5 = ku1Var2.y8.ttl_period;
                        ku1Var2.H2.v(md6.a0("AutoDeleteSetInfo", null, 2131753798, i5 > 86400 ? md6.G(i5 / 86400, "Days", new Object[0]) : i5 >= 3600 ? md6.G(i5 / 3600, "Hours", new Object[0]) : i5 >= 60 ? md6.G(i5 / 60, "Minutes", new Object[0]) : md6.G(i5, "Seconds", new Object[0])));
                        ku1Var2.H2.A(ku1Var2.t1.getTimeItem(), true);
                        return;
                    }
                    nlb nlbVar = ku1Var2.y8;
                    x8d x8dVar = ku1Var2.z8;
                    int i6 = x8dVar != null ? x8dVar.ttl_period : nlbVar != null ? nlbVar.ttl_period : 0;
                    w80 w80Var = new w80(x72Var.getContext(), (ol8) null, (v80) new xy6(x72Var, r4, z2, (byte) 17), true, 0, x72Var.h0);
                    w80Var.y(i6);
                    v72 v72Var = new v72(x72Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) w80Var.b);
                    o8[] o8VarArr = {v72Var};
                    v72Var.e = true;
                    v72Var.c = (short) 220;
                    v72Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(R.style.PopupContextAnimation);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) w80Var.b).measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(u72Var, 0, (int) (x72Var.getX() + u72Var.getX()), (int) u72Var.getY());
                    ku1Var2.F6(false, true, 0.2f);
                    return;
                }
                return;
            case 13:
                jlb jlbVar2 = (jlb) obj;
                d82 d82Var = ((e82) obj2).w;
                if (d82Var != null) {
                    op0 op0Var = ((gp0) d82Var).a;
                    op0Var.W1.remove(jlbVar2);
                    op0Var.b1(true, true);
                    return;
                }
                return;
            case 14:
                b92 b92Var = (b92) obj2;
                Context context = (Context) obj;
                t25 t25Var = new t25(context, null);
                ((ny0) t25Var.a).w0 = false;
                LinearLayout j2 = s98.j(context, 1);
                bh5 bh5Var = new bh5(context, eve.h5, 23, 15, false, null);
                bh5Var.setHeight(47);
                bh5Var.setText(md6.M0(2131752157, "ChatHistory"));
                j2.addView(bh5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, f2i.o(-1, -2));
                s39[] s39VarArr = new s39[2];
                int i7 = 0;
                for (int i8 = 2; i7 < i8; i8 = 2) {
                    s39 s39Var = new s39(context, true);
                    s39VarArr[i7] = s39Var;
                    s39Var.setTag(Integer.valueOf(i7));
                    fwe.R(s39VarArr[i7], eve.L0(false), null, fwe.M(eve.c6), null);
                    if (i7 == 0) {
                        s39VarArr[i7].b(md6.M0(2131752152, "ChatHistoryVisible"), md6.M0(2131752151, "ChatHistoryVisibleInfo"), true, !b92Var.O0);
                    } else if (lc2.T(b92Var.B0)) {
                        s39VarArr[i7].b(md6.M0(2131752156, "ChatHistoryHidden"), md6.M0(2131752155, "ChatHistoryHiddenInfo"), false, b92Var.O0);
                    } else {
                        s39VarArr[i7].b(md6.M0(2131752156, "ChatHistoryHidden"), md6.M0(2131752154, "ChatHistoryHiddenInfo2"), false, b92Var.O0);
                    }
                    linearLayout.addView(s39VarArr[i7], f2i.o(-1, -2));
                    s39VarArr[i7].setOnClickListener(new b0(b92Var, s39VarArr, t25Var, (byte) 22));
                    i7++;
                }
                ny0 ny0Var = (ny0) t25Var.a;
                ny0Var.Q = j2;
                b92Var.showDialog(ny0Var);
                return;
            case 15:
                ((b92) obj2).n0((FrameLayout) obj, view);
                return;
            case 16:
                dsb dsbVar = (dsb) obj;
                p92 p92Var = ((q92) obj2).d;
                if (p92Var != null) {
                    p92Var.b(dsbVar);
                    return;
                }
                return;
            case 17:
                dsb dsbVar2 = (dsb) obj;
                p92 p92Var2 = ((b51) obj2).d;
                if (p92Var2 != null) {
                    p92Var2.b(dsbVar2);
                    return;
                }
                return;
            case 18:
                ((hd2) obj2).n0((t25) obj, view);
                return;
            case 19:
                be2 be2Var = (be2) obj2;
                ku1 ku1Var3 = (ku1) obj;
                if (be2Var.o1 == null) {
                    be2Var.dismiss();
                    return;
                }
                be2Var.o1 = null;
                be2Var.dismiss();
                le2.e(be2Var.a).a(ku1Var3.a(), true, false);
                return;
            case 20:
                rf2 rf2Var = (rf2) obj2;
                npb npbVar = (npb) obj;
                t51 t51Var = rf2Var.T1;
                e61 e61Var2 = rf2Var.X1;
                if (e61Var2.U) {
                    return;
                }
                e61Var2.setLoading(true);
                hzd hzdVar = new hzd();
                hzdVar.bot = rd7.w1(rf2Var.a).s1(npbVar.bot_id);
                hzdVar.recipients = t51Var.b();
                ConnectionsManager.getInstance(rf2Var.a).sendRequest(hzdVar, new to0((Object) rf2Var, (Object) npbVar, (Object) t51Var.c(), (byte) 19));
                return;
            case 21:
                gm2 gm2Var = (gm2) obj2;
                Context context2 = (Context) obj;
                xy xyVar = gm2Var.q1;
                switch (xyVar.a) {
                    case 8:
                        z = xyVar.b;
                        break;
                    default:
                        z = xyVar.b;
                        break;
                }
                if (z) {
                    return;
                }
                xy xyVar2 = gm2Var.q1;
                switch (xyVar2.a) {
                    case 8:
                        view2 = (ue8) xyVar2.d;
                        break;
                    default:
                        view2 = (j8b) xyVar2.d;
                        break;
                }
                Bitmap M3 = pm.M3(view2);
                Bitmap createBitmap = Bitmap.createBitmap(M3.getWidth(), M3.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(-16777216);
                xy xyVar3 = gm2Var.q1;
                switch (xyVar3.a) {
                    case 8:
                        zz5 zz5Var = ((ue8) xyVar3.d).A0;
                        Matrix matrix = zz5Var.getMatrix();
                        canvas.save();
                        canvas.translate(zz5Var.getX(), zz5Var.getY());
                        canvas.concat(matrix);
                        float width = zz5Var.getWidth();
                        Bitmap bitmap = (Bitmap) xyVar3.c;
                        canvas.scale(width / bitmap.getWidth(), zz5Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                        canvas.restore();
                        canvas.drawBitmap(M3, 0.0f, 0.0f, (Paint) null);
                        M3.recycle();
                        vl2 vl2Var = new vl2(gm2Var, context2, createBitmap);
                        xy xyVar4 = gm2Var.q1;
                        switch (xyVar4.a) {
                            case 8:
                                frameLayout = ((ue8) xyVar4.d).I0;
                                break;
                            default:
                                frameLayout = ((j8b) xyVar4.d).z0;
                                break;
                        }
                        frameLayout.addView(vl2Var, f2i.c(-1.0f, -1));
                        xy xyVar5 = gm2Var.q1;
                        Objects.requireNonNull(xyVar5);
                        vl2Var.setColorListener(new lx(xyVar5, (byte) 7));
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                        duration.setInterpolator(q33.f);
                        duration.addUpdateListener(new x46(vl2Var, (byte) 24));
                        duration.start();
                        xy xyVar6 = gm2Var.q1;
                        switch (xyVar6.a) {
                            case 8:
                                xyVar6.b = true;
                                break;
                            default:
                                xyVar6.b = true;
                                break;
                        }
                        gm2Var.dismiss();
                        return;
                    default:
                        l08 l08Var = ((j8b) xyVar3.d).s0;
                        Matrix matrix2 = l08Var.getMatrix();
                        canvas.save();
                        canvas.translate(l08Var.getX(), l08Var.getY());
                        canvas.concat(matrix2);
                        l08Var.getWidth();
                        throw null;
                }
            case 22:
                ((Runnable) obj).run();
                ((ln2) obj2).dismiss();
                return;
            case 23:
                pt2 pt2Var = (pt2) obj2;
                pt2Var.showDialog((ny0) sk.l(pt2Var.getParentActivity(), md6.a0(null, null, 2131743027, hif.l((w8d) obj)), md6.M0(2131743028, null), null, new fe2(pt2Var, b3), null, false, false, pt2Var.r).a);
                return;
            case 24:
                ArrayList arrayList = (ArrayList) obj;
                aw2 aw2Var = (aw2) ((o1) obj2).b;
                if (aw2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        yv2 yv2Var = aw2Var.l;
                        Object obj3 = aw2Var.W;
                        if (obj3 == null) {
                            obj3 = aw2Var.Z;
                        }
                        yv2Var.Q0(obj3, aw2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        yv2 yv2Var2 = aw2Var.l;
                        Object obj4 = aw2Var.W;
                        if (obj4 == null) {
                            obj4 = aw2Var.Z;
                        }
                        yv2Var2.Q0(obj4, aw2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        ut6 e0 = ut6.e0(aw2Var.r);
                        dsb dsbVar3 = aw2Var.W;
                        int size = e0.m0.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size) {
                                if (((dsb) e0.m0.get(i9)).id == dsbVar3.id) {
                                    e0.m0.remove(i9);
                                } else {
                                    i9++;
                                }
                            }
                        }
                        pee peeVar = new pee();
                        izb izbVar2 = new izb((byte) 0);
                        peeVar.id = izbVar2;
                        izbVar2.id = dsbVar3.id;
                        izbVar2.access_hash = dsbVar3.access_hash;
                        byte[] bArr = dsbVar3.file_reference;
                        izbVar2.file_reference = bArr;
                        if (bArr == null) {
                            izbVar2.file_reference = new byte[0];
                        }
                        peeVar.unsave = true;
                        e0.getConnectionsManager().sendRequest(peeVar, new fx3(e0, peeVar, (byte) 26));
                        e0.getMessagesStorage().a.b(new wq6(e0, dsbVar3, b5));
                        aw2Var.l.C2();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        ut6.e0(aw2Var.r).c(aw2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        rd7.w1(aw2Var.r).J4(aw2Var.W, "gif");
                        aw2Var.l.C2();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        dsb dsbVar4 = aw2Var.W;
                        ghb ghbVar = aw2Var.Z;
                        Object obj5 = aw2Var.b0;
                        yv2 yv2Var3 = aw2Var.l;
                        sk.I(aw2Var.w, yv2Var3.a(), new zu((Object) yv2Var3, (Object) dsbVar4, (Object) ghbVar, obj5, (byte) 7), aw2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        yv2 yv2Var4 = aw2Var.l;
                        Object obj6 = aw2Var.W;
                        if (obj6 == null) {
                            obj6 = aw2Var.Z;
                        }
                        yv2Var4.Z1(obj6, aw2Var.b0);
                    }
                    aw2Var.d();
                    return;
                }
                return;
            case 25:
                d13 d13Var = (d13) obj2;
                d13Var.T1 = rd7.w1(d13Var.a).n1(n57.G1((ylc) obj));
                d13Var.dismiss();
                return;
            case 26:
                Context context3 = (Context) obj2;
                pm.g(((gse) obj).a.getText().toString());
                if (pm.H3()) {
                    Toast.makeText(context3, md6.M0(2131743545, null), 0).show();
                    return;
                }
                return;
            case 27:
                o43 o43Var = (o43) obj2;
                String str = (String) obj;
                if (o43Var.b == null && (view3 = o43Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        o43Var.b = (EditText) findFocus;
                    }
                }
                if (o43Var.b != null) {
                    try {
                        o43Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = o43Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = o43Var.b.getText();
                    int length2 = o43Var.b.getSelectionEnd() == o43Var.b.length() ? -1 : str.length() + o43Var.b.getSelectionStart();
                    if (o43Var.b.getSelectionStart() == -1 || o43Var.b.getSelectionEnd() == -1) {
                        o43Var.b.setText(str);
                        EditText editText2 = o43Var.b;
                        editText2.setSelection(editText2.length());
                    } else {
                        EditText editText3 = o43Var.b;
                        editText3.setText(text.replace(editText3.getSelectionStart(), o43Var.b.getSelectionEnd(), str));
                        EditText editText4 = o43Var.b;
                        if (length2 == -1) {
                            length2 = editText4.length();
                        }
                        editText4.setSelection(length2);
                    }
                    EditText editText5 = o43Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                df3 df3Var = (df3) obj2;
                cf3 cf3Var = (cf3) obj;
                df3Var.O0();
                cf3Var.f = !cf3Var.f;
                cf3Var.j.R1.O(true);
                df3Var.z0();
                return;
            default:
                ((df3) obj2).v2 = !r0.v2;
                ((jgf) obj).O(true);
                return;
        }
    }

    public /* synthetic */ mc1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
