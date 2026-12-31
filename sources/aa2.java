// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aa2 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ ss7 c;

    public /* synthetic */ aa2(ss7 ss7Var, Object obj, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean[], wue, xve] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34, types: [boolean[], java.lang.String, te, wue] */
    /* JADX WARN: Type inference failed for: r5v35 */
    @Override // e6
    public final void b(int i) {
        VoIPService sharedInstance;
        ?? r11;
        int v0;
        String str;
        ?? r5;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        rsb rsbVar;
        j6f j6fVar;
        fyb fybVar;
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.b;
        ss7 ss7Var = this.c;
        byte b3 = 0;
        int i10 = 0;
        int i11 = 0;
        byte b4 = 1;
        switch (b) {
            case 0:
                ga2 ga2Var = (ga2) ss7Var;
                if (i == -1) {
                    ga2Var.finishFragment();
                    break;
                } else if (i == 1) {
                    soa soaVar = ga2Var.r;
                    if (soaVar == null || !soaVar.y.f) {
                        String K = gd2.K(false, ga2Var.b0);
                        if (!ga2Var.Z || TextUtils.isEmpty(K)) {
                            ga2Var.m0();
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ga2Var.getResourceProvider(), (Context) obj);
                            String M0 = rf6.M0(ga2Var.e0 ? 2131748308 : 2131748306, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = pm.X2(rf6.a0(null, null, ga2Var.e0 ? 2131748309 : 2131748307, zo6.q(ga2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                            alertDialog$Builder.j(rf6.M0(2131751694, null), new xc1((Object) this, (byte) 24));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            ga2Var.showDialog(bfVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                rd5 rd5Var = (rd5) ss7Var;
                c8 c8Var = rd5Var.h3;
                if (i == -1) {
                    rd5Var.onBackPressed();
                    break;
                } else if (i == 1) {
                    rd5Var.S2.b.join_muted = false;
                    rd5Var.y1();
                    break;
                } else if (i == 2) {
                    rd5Var.S2.b.join_muted = true;
                    rd5Var.y1();
                    break;
                } else if (i == 3) {
                    rd5Var.W0(false);
                    break;
                } else if (i == 12) {
                    rd5Var.r1(true);
                    break;
                } else if (i == 13) {
                    rd5Var.r1(false);
                    break;
                } else if (i == 4) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rd5Var.getContext());
                    boolean W = gd2.W(rd5Var.R2);
                    bf bfVar2 = alertDialog$Builder2.a;
                    if (W) {
                        r5 = 0;
                        bfVar2.V = rf6.M0(2131742890, null);
                        bfVar2.X = rf6.M0(2131742891, null);
                    } else {
                        r5 = 0;
                        bfVar2.V = rf6.M0(2131742789, null);
                        bfVar2.X = rf6.M0(2131742790, null);
                    }
                    bfVar2.M = ave.Yg;
                    alertDialog$Builder2.j(rf6.M0(2131742791, r5), new sc5(this));
                    alertDialog$Builder2.g(rf6.M0(2131752532, r5), r5);
                    bfVar2.k(ave.v0(r5, ave.dh, false));
                    bfVar2.show();
                    TextView textView = (TextView) bfVar2.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.eh, r5);
                    }
                    bfVar2.p(ave.v0(r5, ave.Qg, false));
                    break;
                } else if (i == 9) {
                    rd5Var.c3.callOnClick();
                    break;
                } else {
                    byte b5 = 7;
                    if (i == 5) {
                        ed2 ed2Var = rd5Var.S2;
                        if (ed2Var.w) {
                            boolean z = ed2Var.b.record_video_active;
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rd5Var.getContext());
                            int i12 = ave.Yg;
                            bf bfVar3 = alertDialog$Builder3.a;
                            bfVar3.M = i12;
                            bfVar3.V = rf6.M0(2131742729, null);
                            if (gd2.W(rd5Var.R2)) {
                                bfVar3.X = rf6.M0(2131742862, null);
                            } else {
                                bfVar3.X = rf6.M0(2131742730, null);
                            }
                            alertDialog$Builder3.j(rf6.M0(2131744259, null), new y51(this, z, b5));
                            alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                            bfVar3.k(ave.v0(null, ave.dh, false));
                            bfVar3.show();
                            bfVar3.p(ave.v0(null, ave.Wg, false));
                            break;
                        } else {
                            uc5 uc5Var = new uc5(this, rd5Var.getContext(), rd5Var.R2, rd5Var.x4);
                            if (rd5Var.e1()) {
                                uc5Var.y0(2);
                                break;
                            } else {
                                uc5Var.show();
                                break;
                            }
                        }
                    } else if (i != 7) {
                        byte b6 = 6;
                        if (i == 6) {
                            rd5Var.p2 = false;
                            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(rd5Var.getContext());
                            editTextBoldCursor.setBackgroundDrawable(ave.R(rd5Var.getContext()));
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(rd5Var.getContext());
                            int i13 = ave.Yg;
                            bf bfVar4 = alertDialog$Builder4.a;
                            bfVar4.M = i13;
                            if (gd2.W(rd5Var.R2)) {
                                str = null;
                                bfVar4.V = rf6.M0(2131742861, null);
                            } else {
                                str = null;
                                bfVar4.V = rf6.M0(2131742728, null);
                            }
                            bfVar4.B0 = false;
                            alertDialog$Builder4.g(rf6.M0(2131752532, str), new tg4(editTextBoldCursor, b4));
                            LinearLayout linearLayout = new LinearLayout(rd5Var.getContext());
                            linearLayout.setOrientation(1);
                            alertDialog$Builder4.n(linearLayout);
                            editTextBoldCursor.setTextSize(1, 16.0f);
                            int i14 = ave.Wg;
                            bwe.X(editTextBoldCursor, i14, null);
                            editTextBoldCursor.setMaxLines(1);
                            editTextBoldCursor.setLines(1);
                            editTextBoldCursor.setInputType(16385);
                            editTextBoldCursor.setGravity(51);
                            editTextBoldCursor.setSingleLine(true);
                            editTextBoldCursor.setImeOptions(6);
                            iqb iqbVar = rd5Var.R2;
                            editTextBoldCursor.setHint(iqbVar != null ? iqbVar.title : "");
                            bwe.D(editTextBoldCursor, ave.Xg, null);
                            bwe.l(editTextBoldCursor, 30, i14, null);
                            editTextBoldCursor.setCursorSize(pm.M(20.0f));
                            editTextBoldCursor.setCursorWidth(1.5f);
                            editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
                            linearLayout.addView(editTextBoldCursor, g2i.t(-1, 36, 51, 24, 6, 24, 0));
                            editTextBoldCursor.setOnEditorActionListener(new ug4(alertDialog$Builder4, b4));
                            editTextBoldCursor.addTextChangedListener(new xg4(editTextBoldCursor, b4));
                            if (!TextUtils.isEmpty(rd5Var.S2.b.title)) {
                                editTextBoldCursor.setText(rd5Var.S2.b.title);
                                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                            }
                            alertDialog$Builder4.j(rf6.M0(2131745475, null), new qu2(this, editTextBoldCursor, alertDialog$Builder4, false, (byte) 14));
                            bfVar4.k(ave.v0(null, ave.Og, false));
                            bfVar4.setOnShowListener(new tc5(this, bfVar4, editTextBoldCursor, b3));
                            bfVar4.setOnDismissListener(new wg4(editTextBoldCursor, b4));
                            bfVar4.show();
                            bfVar4.p(ave.v0(null, i14, false));
                            editTextBoldCursor.requestFocus();
                            break;
                        } else if (i == 8) {
                            oz5.z0(rd5Var.getContext(), -rd5Var.V0(), rd5Var.m1, null, 2, rd5Var.t2, new sc5(this));
                            break;
                        } else if (i == 14) {
                            gg7.g1().edit().putBoolean("asr_live_captions", !ec6.a()).apply();
                            boolean a = ec6.a();
                            rd5Var.i3.a(a, true);
                            c8Var.setSubtext(rf6.M0(a ? 2131744728 : 2131744729, null));
                            rd5Var.C1();
                            break;
                        } else if (i == 11) {
                            oia.E0 = !oia.E0;
                            SharedPreferences.Editor edit = gg7.g1().edit();
                            edit.putBoolean("noiseSupression", oia.E0);
                            edit.apply();
                            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                            if (sharedInstance2 != null) {
                                sharedInstance2.setNoiseSupressionEnabled(oia.E0);
                                break;
                            }
                        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            c50.t(null, 2131742907, arrayList, R.drawable.msg_voice_speaker, arrayList2);
                            arrayList3.add(0);
                            if (sharedInstance.hasEarpiece()) {
                                arrayList.add(rf6.M0(sharedInstance.isHeadsetPlugged() ? 2131742909 : 2131742908, null));
                                arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
                                arrayList3.add(1);
                            }
                            if (sharedInstance.isBluetoothHeadsetConnected()) {
                                String str2 = sharedInstance.currentBluetoothDeviceName;
                                if (str2 == null) {
                                    str2 = rf6.M0(2131742911, null);
                                }
                                arrayList.add(str2);
                                arrayList2.add(Integer.valueOf(R.drawable.msg_voice_bluetooth));
                                arrayList3.add(2);
                            }
                            int size = arrayList.size();
                            CharSequence[] charSequenceArr = new CharSequence[size];
                            int[] iArr = new int[size];
                            for (int i15 = 0; i15 < size; i15++) {
                                charSequenceArr[i15] = (CharSequence) arrayList.get(i15);
                                iArr[i15] = ((Integer) arrayList2.get(i15)).intValue();
                            }
                            sy0 sy0Var = new sy0(1, (wue) null, (Context) obj, false);
                            sy0Var.D();
                            sy0Var.R = rf6.M0(2131742651, null);
                            sy0Var.S = true;
                            cj cjVar = new cj((Object) this, arrayList3, b6);
                            sy0Var.O = charSequenceArr;
                            sy0Var.P = iArr;
                            sy0Var.N = cjVar;
                            int i16 = ave.Tg;
                            sy0Var.o0(ave.v0(null, i16, false));
                            sy0Var.E(ave.v0(null, i16, false));
                            int i17 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
                            sy0Var.show();
                            int v02 = ave.v0(null, ave.Wg, false);
                            ky0 ky0Var = sy0Var.n0;
                            if (ky0Var != null) {
                                ky0Var.setTextColor(v02);
                            }
                            int i18 = 0;
                            while (true) {
                                ArrayList arrayList4 = sy0Var.y0;
                                if (i18 >= arrayList4.size()) {
                                    break;
                                } else {
                                    my0 my0Var = (my0) arrayList4.get(i18);
                                    if (i18 == i17) {
                                        r11 = 0;
                                        v0 = ave.v0(null, ave.Yg, false);
                                        my0Var.f = true;
                                    } else {
                                        r11 = 0;
                                        v0 = ave.v0(null, ave.Wg, false);
                                    }
                                    my0Var.setTextColor(v0);
                                    my0Var.setIconColor(v0);
                                    int i19 = ave.Qg;
                                    rq9 d0 = ave.d0(en2.p(ave.v0(r11, i19, false), 12), 2, -1);
                                    xve g = bwe.g(i19, 12);
                                    my0Var.setBackground(d0);
                                    bwe.j(my0Var, d0, r11, g, r11);
                                    i18++;
                                }
                            }
                        }
                    } else {
                        rd5Var.d2 = true;
                        rd5Var.o3.setVisibility(0);
                        rd5Var.p3.setVisibility(0);
                        rd5Var.d3.setVisibility(8);
                        rd5Var.r3.setVisibility(8);
                        rd5Var.s3.setVisibility(8);
                        rd5Var.q3.setVisibility(8);
                        rd5Var.l3.setVisibility(8);
                        rd5Var.e3.setVisibility(8);
                        rd5Var.m3.setVisibility(8);
                        rd5Var.n3.setVisibility(8);
                        rd5Var.c2.setVisibility(8);
                        rd5Var.f3.setVisibility(8);
                        rd5Var.g3.setVisibility(8);
                        c8Var.setVisibility(8);
                        t7 t7Var = rd5Var.a3;
                        o8 o8Var = t7Var.d;
                        if (o8Var != null && o8Var.isShowing()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                            Point point = pm.q;
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(qp8.g(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                            t7Var.X(true, true);
                            break;
                        }
                    }
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) ss7Var;
                if (i == -1) {
                    passcodeActivity.finishFragment();
                    break;
                } else if (i == 1) {
                    passcodeActivity.H = !passcodeActivity.H;
                    pm.i3(new dr7(this, (c8) obj, (byte) 22), 150L);
                    passcodeActivity.h.setText("");
                    vk2[] vk2VarArr = passcodeActivity.n.f;
                    int length = vk2VarArr.length;
                    while (b3 < length) {
                        vk2VarArr[b3].setText("");
                        b3++;
                    }
                    passcodeActivity.F0();
                    break;
                }
                break;
            case 3:
                String str3 = (String) obj;
                d09 d09Var = (d09) ss7Var;
                long j = d09Var.h;
                long j2 = d09Var.f;
                if (i == -1) {
                    if (!d09Var.n && d09Var.r) {
                        i8 = ((e) d09Var).currentAccount;
                        gg7.w1(i8).c4.edit().putInt("notify2_" + str3, 0).apply();
                    }
                } else if (i == 1) {
                    i2 = ((e) d09Var).currentAccount;
                    SharedPreferences sharedPreferences = gg7.w1(i2).c4;
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putBoolean("custom_" + str3, true);
                    i3 = ((e) d09Var).currentAccount;
                    qub qubVar = (qub) gg7.w1(i3).W.f(j2);
                    if (d09Var.r) {
                        edit2.putInt("notify2_" + str3, 0);
                        if (j == 0) {
                            i7 = ((e) d09Var).currentAccount;
                            wi7.c0(i7).L1(j2, 0L);
                            if (qubVar != null) {
                                qubVar.notify_settings = new lnc();
                            }
                        }
                    } else {
                        edit2.putInt("notify2_" + str3, 2);
                        if (j == 0) {
                            i4 = ((e) d09Var).currentAccount;
                            vu7.o(i4).Q(j2);
                            i5 = ((e) d09Var).currentAccount;
                            wi7.c0(i5).L1(j2, 1L);
                            if (qubVar != null) {
                                lnc lncVar = new lnc();
                                qubVar.notify_settings = lncVar;
                                lncVar.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                        }
                    }
                    edit2.apply();
                    i6 = ((e) d09Var).currentAccount;
                    vu7.o(i6).g0(d09Var.f, d09Var.h, true);
                    if (d09Var.s != null) {
                        iv7 iv7Var = new iv7();
                        iv7Var.d = j2;
                        iv7Var.b = true;
                        int i20 = zo6.i("notify2_", str3, sharedPreferences, 0);
                        iv7Var.c = i20;
                        if (i20 != 0) {
                            iv7Var.a = zo6.i("notifyuntil_", str3, sharedPreferences, 0);
                        }
                        d09Var.s.d(iv7Var);
                    }
                }
                d09Var.finishFragment();
                break;
            case 4:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ss7Var;
                ArrayList arrayList5 = proxyListActivity.I;
                if (i != -1) {
                    if (i != 0) {
                        if (i == 1) {
                            StringBuilder sb = new StringBuilder();
                            int size2 = arrayList5.size();
                            while (i11 < size2) {
                                Object obj2 = arrayList5.get(i11);
                                i11++;
                                nia niaVar = (nia) obj2;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(niaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            Intent createChooser = Intent.createChooser(intent, rf6.M0(arrayList5.size() > 1 ? 2131744980 : 2131744981, null));
                            createChooser.setFlags(TLObject.FLAG_28);
                            ((Context) obj).startActivity(createChooser);
                            st stVar = proxyListActivity.a;
                            if (stVar != null) {
                                stVar.F();
                                break;
                            }
                        }
                    } else {
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                        String M02 = rf6.M0(arrayList5.size() > 1 ? 2131751433 : 2131751434, null);
                        bf bfVar5 = alertDialog$Builder5.a;
                        bfVar5.X = M02;
                        alertDialog$Builder5.g(rf6.M0(2131752532, null), null);
                        bfVar5.V = rf6.M0(2131751432, null);
                        alertDialog$Builder5.j(rf6.M0(2131751521, null), new s09(this, b2));
                        proxyListActivity.showDialog(bfVar5);
                        TextView textView2 = (TextView) bfVar5.d(-1);
                        if (textView2 != null) {
                            bwe.X(textView2, ave.k7, null);
                            break;
                        }
                    }
                } else if (arrayList5.isEmpty()) {
                    proxyListActivity.finishFragment();
                    break;
                } else {
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                l6f l6fVar = (l6f) ss7Var;
                r5f r5fVar = l6fVar.s;
                ArrayList arrayList6 = l6fVar.b;
                HashSet hashSet = l6fVar.e0;
                long j3 = l6fVar.a;
                if (i == -1) {
                    if (hashSet.size() > 0) {
                        l6fVar.L0();
                        break;
                    } else {
                        l6fVar.finishFragment();
                        break;
                    }
                } else {
                    switch (i) {
                        case 1:
                            r5f r5fVar2 = l6fVar.getMessagesController().m4;
                            r5fVar2.getClass();
                            x3e x3eVar = new x3e();
                            x3eVar.channel = r5fVar2.getMessagesController().j1(j3);
                            x3eVar.enabled = true;
                            r5fVar2.getConnectionsManager().sendRequest(x3eVar, new oka(r5fVar2, (byte) 13));
                            l6fVar.M = true;
                            wu1 wu1Var = new wu1(dd8.i(j3, "chat_id"));
                            wu1Var.Sa = true;
                            l6fVar.presentFragment(wu1Var);
                            break;
                        case 2:
                            lqb P0 = l6fVar.getMessagesController().P0(j3);
                            lqb lqbVar = l6fVar.N;
                            if (lqbVar != null && (rsbVar = lqbVar.participants) != null) {
                                P0.participants = rsbVar;
                            }
                            if (P0 != null) {
                                bm6 bm6Var = new bm6();
                                if (P0.participants != null) {
                                    for (int i21 = 0; i21 < P0.participants.participants.size(); i21++) {
                                        bm6Var.k(P0.participants.participants.get(i21).user_id, null);
                                    }
                                }
                                long j4 = P0.id;
                                i9 = ((e) l6fVar).currentAccount;
                                a6f a6fVar = new a6f(this, (Context) obj, i9, bm6Var, P0.id, l6fVar, j4);
                                a6fVar.e2 = new g02((Object) this, j4, (byte) 15);
                                a6fVar.show();
                                break;
                            }
                            break;
                        case 3:
                            y4f m0 = y4f.m0(j3, 0L);
                            l6fVar.presentFragment(m0);
                            pm.i3(new s4f(m0, b4), 200L);
                            break;
                        case 4:
                        case 5:
                            l6f l6fVar2 = l6fVar;
                            if (hashSet.size() > 0) {
                                l6fVar.G0 = true;
                                l6fVar.R0 = true;
                                l6fVar.s.u(l6fVar.a, ((Integer) hashSet.iterator().next()).intValue(), i == 4, l6fVar);
                                l6fVar2 = l6fVar;
                            }
                            l6fVar2.L0();
                            break;
                        case 6:
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                l6fVar.getNotificationsController().J(-j3, ((Integer) it.next()).intValue(), l6fVar.F0);
                            }
                            l6fVar.L0();
                            break;
                        case 7:
                            l6fVar.M0(hashSet, new ocb(this, (byte) 28));
                            break;
                        case 8:
                            ArrayList arrayList7 = new ArrayList(hashSet);
                            for (int i22 = 0; i22 < arrayList7.size(); i22++) {
                                fyb g2 = r5fVar.g(j3, ((Integer) arrayList7.get(i22)).intValue());
                                if (g2 != null) {
                                    l6fVar.getMessagesController().z3(-j3, g2.id);
                                    gg7 messagesController = l6fVar.getMessagesController();
                                    long j5 = -j3;
                                    int i23 = g2.top_message;
                                    fac facVar = g2.topMessage;
                                    messagesController.u3(j5, i23, 0, facVar != null ? facVar.date : 0, false, g2.id, 0, true, 0);
                                    l6fVar.getMessagesStorage().l2(g2.top_message, 0, l6fVar.a, g2.id);
                                }
                            }
                            l6fVar.L0();
                            break;
                        case 9:
                        case 10:
                            l6fVar.R0 = true;
                            ArrayList arrayList8 = new ArrayList(hashSet);
                            for (int i24 = 0; i24 < arrayList8.size(); i24++) {
                                r5fVar.A(((Integer) arrayList8.get(i24)).intValue(), j3, i == 9);
                            }
                            l6fVar.L0();
                            break;
                        case 11:
                            iqb O0 = l6fVar.getMessagesController().O0(Long.valueOf(j3));
                            sk.r(l6fVar, false, O0, null, false, true, false, false, new zs9((Object) this, (Object) O0, (byte) 19));
                            break;
                        case 12:
                        case 13:
                            int i25 = 0;
                            while (true) {
                                if (i25 < l6fVar.R.getChildCount()) {
                                    View childAt = l6fVar.R.getChildAt(i25);
                                    if (!(childAt instanceof j6f) || (fybVar = (j6fVar = (j6f) childAt).Q) == null || fybVar.id != 1) {
                                        i25++;
                                    }
                                } else {
                                    j6fVar = null;
                                    fybVar = null;
                                }
                            }
                            if (fybVar == null) {
                                while (true) {
                                    if (i10 < arrayList6.size()) {
                                        if (arrayList6.get(i10) == null || ((g6f) arrayList6.get(i10)).c == null || ((g6f) arrayList6.get(i10)).c.id != 1) {
                                            i10++;
                                        } else {
                                            fybVar = ((g6f) arrayList6.get(i10)).c;
                                        }
                                    }
                                }
                            }
                            if (fybVar != null) {
                                if (l6fVar.y <= 0) {
                                    l6fVar.I = true;
                                    l6fVar.H = (byte) 2;
                                }
                                l6fVar.getMessagesController().m4.B(1, j3, fybVar.hidden);
                                if (j6fVar != null) {
                                    l6fVar.g1 = j6fVar;
                                }
                                c6f c6fVar = l6fVar.R;
                                boolean z2 = !fybVar.hidden;
                                int i26 = c6f.s3;
                                c6fVar.K1(z2, j6fVar);
                                l6fVar.h1(true, true);
                                if (j6fVar != null) {
                                    j6fVar.setTopicIcon(j6fVar.g5);
                                }
                            }
                            l6fVar.L0();
                            break;
                        case 14:
                            if (gd2.N(l6fVar.getMessagesController().O0(Long.valueOf(j3)))) {
                                zp0 zp0Var = new zp0(-j3);
                                osd osdVar = l6fVar.b0;
                                zp0Var.X = osdVar;
                                if (osdVar != null) {
                                    zp0Var.getMessagesController().I0().G(zp0Var.V, zp0Var.X, new tp0(zp0Var, b3));
                                }
                                l6fVar.presentFragment(zp0Var);
                                break;
                            } else {
                                l6fVar.getNotificationCenter().k(ws7.t3, Long.valueOf(-j3));
                                break;
                            }
                        case 15:
                            bg9.A0(-j3, l6fVar);
                            break;
                    }
                }
        }
    }
}
