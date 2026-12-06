// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uc5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ td5 b;

    public uc5(td5 td5Var, LaunchActivity launchActivity) {
        this.b = td5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int x0;
        td5 td5Var = this.b;
        c8 c8Var = td5Var.e3;
        if (i == -1) {
            td5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            td5Var.P2.b.join_muted = false;
            td5Var.x1();
            return;
        }
        if (i == 2) {
            td5Var.P2.b.join_muted = true;
            td5Var.x1();
            return;
        }
        if (i == 3) {
            td5Var.V0(false);
            return;
        }
        if (i == 12) {
            td5Var.q1(true);
            return;
        }
        if (i == 13) {
            td5Var.q1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(td5Var.getContext());
            boolean W = se2.W(td5Var.O2);
            wd wdVar = alertDialog$Builder.a;
            if (W) {
                wdVar.S = fg6.M0(2131743076, null);
                wdVar.U = fg6.M0(2131743077, null);
            } else {
                wdVar.S = fg6.M0(2131742975, null);
                wdVar.U = fg6.M0(2131742976, null);
            }
            wdVar.J = svb.eh;
            alertDialog$Builder.j(fg6.M0(2131742977, null), new nc5(this));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.m(svb.x0(null, svb.jh, false));
            wdVar.show();
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.kh, null);
            }
            wdVar.r(svb.x0(null, svb.Wg, false));
            return;
        }
        if (i == 9) {
            td5Var.Z2.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            qe2 qe2Var = td5Var.P2;
            if (!qe2Var.w) {
                pc5 pc5Var = new pc5(this, td5Var.getContext(), td5Var.O2, td5Var.u4);
                if (td5Var.d1()) {
                    pc5Var.z0(2);
                    return;
                } else {
                    pc5Var.show();
                    return;
                }
            }
            boolean z = qe2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(td5Var.getContext());
            int i2 = svb.eh;
            wd wdVar2 = alertDialog$Builder2.a;
            wdVar2.J = i2;
            wdVar2.S = fg6.M0(2131742915, null);
            if (se2.W(td5Var.O2)) {
                wdVar2.U = fg6.M0(2131743048, null);
            } else {
                wdVar2.U = fg6.M0(2131742916, null);
            }
            alertDialog$Builder2.j(fg6.M0(2131744440, null), new x51(b3, this, z));
            alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
            wdVar2.m(svb.x0(null, svb.jh, false));
            wdVar2.show();
            wdVar2.r(svb.x0(null, svb.ch, false));
            return;
        }
        if (i == 7) {
            td5Var.a2 = true;
            td5Var.l3.setVisibility(0);
            td5Var.m3.setVisibility(0);
            td5Var.a3.setVisibility(8);
            td5Var.o3.setVisibility(8);
            td5Var.p3.setVisibility(8);
            td5Var.n3.setVisibility(8);
            td5Var.i3.setVisibility(8);
            td5Var.b3.setVisibility(8);
            td5Var.j3.setVisibility(8);
            td5Var.k3.setVisibility(8);
            td5Var.Z1.setVisibility(8);
            td5Var.c3.setVisibility(8);
            td5Var.d3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = td5Var.X2;
            o8 o8Var = t7Var.d;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
            Point point = ul.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(er8.f(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            t7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            td5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(td5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(svb.T(td5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(td5Var.getContext());
            int i3 = svb.eh;
            wd wdVar3 = alertDialog$Builder3.a;
            wdVar3.J = i3;
            if (se2.W(td5Var.O2)) {
                wdVar3.S = fg6.M0(2131743047, null);
            } else {
                wdVar3.S = fg6.M0(2131742914, null);
            }
            wdVar3.z0 = false;
            alertDialog$Builder3.g(fg6.M0(2131752563, null), new kh4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(td5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = svb.ch;
            qwb.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = td5Var.O2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            qwb.D(editTextBoldCursor, svb.dh, null);
            qwb.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(ul.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, ul.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, n0f.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new lh4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new oh4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(td5Var.P2.b.title)) {
                editTextBoldCursor.setText(td5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(fg6.M0(2131745619, null), new gw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            wdVar3.m(svb.x0(null, svb.Ug, false));
            wdVar3.setOnShowListener(new oc5(this, wdVar3, editTextBoldCursor, b2));
            wdVar3.setOnDismissListener(new nh4(editTextBoldCursor, b));
            wdVar3.show();
            wdVar3.r(svb.x0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            n06.z0(td5Var.getContext(), -td5Var.U0(), td5Var.j1, null, 2, td5Var.q2, new nc5(this));
            return;
        }
        if (i == 14) {
            qh7.e1().edit().putBoolean("asr_live_captions", !id6.a()).apply();
            boolean a = id6.a();
            td5Var.f3.a(a, true);
            c8Var.setSubtext(fg6.M0(a ? 2131744909 : 2131744910, null));
            td5Var.B1();
            return;
        }
        if (i == 11) {
            fma.D0 = !fma.D0;
            SharedPreferences.Editor edit = qh7.e1().edit();
            edit.putBoolean("noiseSupression", fma.D0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(fma.D0);
                return;
            }
            return;
        }
        if (i != 10 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        f10.s(null, 2131743093, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(fg6.M0(sharedInstance.isHeadsetPlugged() ? 2131743095 : 2131743094, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = fg6.M0(2131743097, null);
            }
            arrayList.add(str);
            arrayList2.add(Integer.valueOf(R.drawable.msg_voice_bluetooth));
            arrayList3.add(2);
        }
        int size = arrayList.size();
        CharSequence[] charSequenceArr = new CharSequence[size];
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            charSequenceArr[i5] = (CharSequence) arrayList.get(i5);
            iArr[i5] = ((Integer) arrayList2.get(i5)).intValue();
        }
        qy0 qy0Var = new qy0(1, (nvb) null, (Context) this.a, false);
        qy0Var.F();
        qy0Var.O = fg6.M0(2131742837, null);
        qy0Var.P = true;
        ci ciVar = new ci((Object) this, arrayList3, b4);
        qy0Var.L = charSequenceArr;
        qy0Var.M = iArr;
        qy0Var.K = ciVar;
        int i6 = svb.Zg;
        qy0Var.o0(svb.x0(null, i6, false));
        qy0Var.G(svb.x0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        qy0Var.show();
        int x02 = svb.x0(null, svb.ch, false);
        iy0 iy0Var = qy0Var.k0;
        if (iy0Var != null) {
            iy0Var.setTextColor(x02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = qy0Var.v0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            ky0 ky0Var = (ky0) arrayList4.get(i8);
            if (i8 == i7) {
                x0 = svb.x0(null, svb.eh, false);
                ky0Var.f = true;
            } else {
                x0 = svb.x0(null, svb.ch, false);
            }
            ky0Var.setTextColor(x0);
            ky0Var.setIconColor(x0);
            int i9 = svb.Wg;
            kg0 f0 = svb.f0(qo2.o(svb.x0(null, i9, false), 12), 2, -1);
            mwb g = qwb.g(i9, 12);
            ky0Var.setBackground(f0);
            qwb.j(ky0Var, f0, null, g, null);
            i8++;
        }
    }
}
