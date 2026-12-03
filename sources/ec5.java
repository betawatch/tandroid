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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ec5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ dd5 b;

    public ec5(dd5 dd5Var, LaunchActivity launchActivity) {
        this.b = dd5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int w0;
        dd5 dd5Var = this.b;
        a8 a8Var = dd5Var.e3;
        if (i == -1) {
            dd5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            dd5Var.P2.b.join_muted = false;
            dd5Var.x1();
            return;
        }
        if (i == 2) {
            dd5Var.P2.b.join_muted = true;
            dd5Var.x1();
            return;
        }
        if (i == 3) {
            dd5Var.V0(false);
            return;
        }
        if (i == 12) {
            dd5Var.q1(true);
            return;
        }
        if (i == 13) {
            dd5Var.q1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dd5Var.getContext());
            boolean W = ne2.W(dd5Var.O2);
            pd pdVar = alertDialog$Builder.a;
            if (W) {
                pdVar.S = of6.M0(2131743120, null);
                pdVar.U = of6.M0(2131743121, null);
            } else {
                pdVar.S = of6.M0(2131743019, null);
                pdVar.U = of6.M0(2131743020, null);
            }
            pdVar.J = wtb.gh;
            alertDialog$Builder.j(of6.M0(2131743021, null), new xb5(this));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            pdVar.j(wtb.w0(null, wtb.lh, false));
            pdVar.show();
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.mh, null);
            }
            pdVar.o(wtb.w0(null, wtb.Yg, false));
            return;
        }
        if (i == 9) {
            dd5Var.Z2.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            le2 le2Var = dd5Var.P2;
            if (!le2Var.w) {
                zb5 zb5Var = new zb5(this, dd5Var.getContext(), dd5Var.O2, dd5Var.u4);
                if (dd5Var.d1()) {
                    zb5Var.z0(2);
                    return;
                } else {
                    zb5Var.show();
                    return;
                }
            }
            boolean z = le2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dd5Var.getContext());
            int i2 = wtb.gh;
            pd pdVar2 = alertDialog$Builder2.a;
            pdVar2.J = i2;
            pdVar2.S = of6.M0(2131742959, null);
            if (ne2.W(dd5Var.O2)) {
                pdVar2.U = of6.M0(2131743092, null);
            } else {
                pdVar2.U = of6.M0(2131742960, null);
            }
            alertDialog$Builder2.j(of6.M0(2131744484, null), new r51(b3, this, z));
            alertDialog$Builder2.g(of6.M0(2131752562, null), null);
            pdVar2.j(wtb.w0(null, wtb.lh, false));
            pdVar2.show();
            pdVar2.o(wtb.w0(null, wtb.eh, false));
            return;
        }
        if (i == 7) {
            dd5Var.a2 = true;
            dd5Var.l3.setVisibility(0);
            dd5Var.m3.setVisibility(0);
            dd5Var.a3.setVisibility(8);
            dd5Var.o3.setVisibility(8);
            dd5Var.p3.setVisibility(8);
            dd5Var.n3.setVisibility(8);
            dd5Var.i3.setVisibility(8);
            dd5Var.b3.setVisibility(8);
            dd5Var.j3.setVisibility(8);
            dd5Var.k3.setVisibility(8);
            dd5Var.Z1.setVisibility(8);
            dd5Var.c3.setVisibility(8);
            dd5Var.d3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = dd5Var.X2;
            m8 m8Var = r7Var.d;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
            Point point = ol.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(np8.f(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            r7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            dd5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(dd5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(wtb.T(dd5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(dd5Var.getContext());
            int i3 = wtb.gh;
            pd pdVar3 = alertDialog$Builder3.a;
            pdVar3.J = i3;
            if (ne2.W(dd5Var.O2)) {
                pdVar3.S = of6.M0(2131743091, null);
            } else {
                pdVar3.S = of6.M0(2131742958, null);
            }
            pdVar3.z0 = false;
            alertDialog$Builder3.g(of6.M0(2131752562, null), new vg4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(dd5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = wtb.eh;
            uub.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = dd5Var.O2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            uub.D(editTextBoldCursor, wtb.fh, null);
            uub.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(ol.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new wg4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new zg4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(dd5Var.P2.b.title)) {
                editTextBoldCursor.setText(dd5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(of6.M0(2131745661, null), new bw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            pdVar3.j(wtb.w0(null, wtb.Wg, false));
            pdVar3.setOnShowListener(new yb5(this, pdVar3, editTextBoldCursor, b2));
            pdVar3.setOnDismissListener(new yg4(editTextBoldCursor, b));
            pdVar3.show();
            pdVar3.o(wtb.w0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            xz5.z0(dd5Var.getContext(), -dd5Var.U0(), dd5Var.j1, null, 2, dd5Var.q2, new xb5(this));
            return;
        }
        if (i == 14) {
            yg7.e1().edit().putBoolean("asr_live_captions", !sc6.a()).apply();
            boolean a = sc6.a();
            dd5Var.f3.a(a, true);
            a8Var.setSubtext(of6.M0(a ? 2131744951 : 2131744952, null));
            dd5Var.B1();
            return;
        }
        if (i == 11) {
            lka.D0 = !lka.D0;
            SharedPreferences.Editor edit = yg7.e1().edit();
            edit.putBoolean("noiseSupression", lka.D0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(lka.D0);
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
        z00.s(null, 2131743137, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(of6.M0(sharedInstance.isHeadsetPlugged() ? 2131743139 : 2131743138, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = of6.M0(2131743141, null);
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
        ky0 ky0Var = new ky0(1, (rtb) null, (Context) this.a, false);
        ky0Var.F();
        ky0Var.O = of6.M0(2131742881, null);
        ky0Var.P = true;
        vh vhVar = new vh((Object) this, arrayList3, b4);
        ky0Var.L = charSequenceArr;
        ky0Var.M = iArr;
        ky0Var.K = vhVar;
        int i6 = wtb.bh;
        ky0Var.o0(wtb.w0(null, i6, false));
        ky0Var.H(wtb.w0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        ky0Var.show();
        int w02 = wtb.w0(null, wtb.eh, false);
        cy0 cy0Var = ky0Var.k0;
        if (cy0Var != null) {
            cy0Var.setTextColor(w02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = ky0Var.v0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            ey0 ey0Var = (ey0) arrayList4.get(i8);
            if (i8 == i7) {
                w0 = wtb.w0(null, wtb.gh, false);
                ey0Var.f = true;
            } else {
                w0 = wtb.w0(null, wtb.eh, false);
            }
            ey0Var.setTextColor(w0);
            ey0Var.setIconColor(w0);
            int i9 = wtb.Yg;
            eg0 f0 = wtb.f0(lo2.o(wtb.w0(null, i9, false), 12), 2, -1);
            qub g = uub.g(i9, 12);
            ey0Var.setBackground(f0);
            uub.j(ey0Var, f0, null, g, null);
            i8++;
        }
    }
}
