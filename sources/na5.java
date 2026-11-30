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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class na5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ lb5 b;

    public na5(lb5 lb5Var, LaunchActivity launchActivity) {
        this.b = lb5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int w0;
        lb5 lb5Var = this.b;
        a8 a8Var = lb5Var.i3;
        if (i == -1) {
            lb5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            lb5Var.T2.b.join_muted = false;
            lb5Var.D1();
            return;
        }
        if (i == 2) {
            lb5Var.T2.b.join_muted = true;
            lb5Var.D1();
            return;
        }
        if (i == 3) {
            lb5Var.b1(false);
            return;
        }
        if (i == 12) {
            lb5Var.w1(true);
            return;
        }
        if (i == 13) {
            lb5Var.w1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lb5Var.getContext());
            boolean W = gd2.W(lb5Var.S2);
            id idVar = alertDialog$Builder.a;
            if (W) {
                idVar.S = xd6.M0(2131743126, null);
                idVar.U = xd6.M0(2131743127, null);
            } else {
                idVar.S = xd6.M0(2131743025, null);
                idVar.U = xd6.M0(2131743026, null);
            }
            idVar.J = xrb.gh;
            alertDialog$Builder.j(xd6.M0(2131743027, null), new ga5(this));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            idVar.j(xrb.w0(null, xrb.lh, false));
            idVar.show();
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.mh, null);
            }
            idVar.o(xrb.w0(null, xrb.Yg, false));
            return;
        }
        if (i == 9) {
            lb5Var.d3.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            ed2 ed2Var = lb5Var.T2;
            if (!ed2Var.w) {
                ia5 ia5Var = new ia5(this, lb5Var.getContext(), lb5Var.S2, lb5Var.y4);
                if (lb5Var.j1()) {
                    ia5Var.F0(2);
                    return;
                } else {
                    ia5Var.show();
                    return;
                }
            }
            boolean z = ed2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lb5Var.getContext());
            int i2 = xrb.gh;
            id idVar2 = alertDialog$Builder2.a;
            idVar2.J = i2;
            idVar2.S = xd6.M0(2131742965, null);
            if (gd2.W(lb5Var.S2)) {
                idVar2.U = xd6.M0(2131743098, null);
            } else {
                idVar2.U = xd6.M0(2131742966, null);
            }
            alertDialog$Builder2.j(xd6.M0(2131744490, null), new u41(b3, this, z));
            alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
            idVar2.j(xrb.w0(null, xrb.lh, false));
            idVar2.show();
            idVar2.o(xrb.w0(null, xrb.eh, false));
            return;
        }
        if (i == 7) {
            lb5Var.e2 = true;
            lb5Var.p3.setVisibility(0);
            lb5Var.q3.setVisibility(0);
            lb5Var.e3.setVisibility(8);
            lb5Var.s3.setVisibility(8);
            lb5Var.t3.setVisibility(8);
            lb5Var.r3.setVisibility(8);
            lb5Var.m3.setVisibility(8);
            lb5Var.f3.setVisibility(8);
            lb5Var.n3.setVisibility(8);
            lb5Var.o3.setVisibility(8);
            lb5Var.d2.setVisibility(8);
            lb5Var.g3.setVisibility(8);
            lb5Var.h3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = lb5Var.b3;
            m8 m8Var = r7Var.d;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
            Point point = hl.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(tn8.f(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            r7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            lb5Var.q2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(lb5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(xrb.T(lb5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(lb5Var.getContext());
            int i3 = xrb.gh;
            id idVar3 = alertDialog$Builder3.a;
            idVar3.J = i3;
            if (gd2.W(lb5Var.S2)) {
                idVar3.S = xd6.M0(2131743097, null);
            } else {
                idVar3.S = xd6.M0(2131742964, null);
            }
            idVar3.z0 = false;
            alertDialog$Builder3.g(xd6.M0(2131752562, null), new ff4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(lb5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = xrb.eh;
            vsb.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = lb5Var.S2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            vsb.D(editTextBoldCursor, xrb.fh, null);
            vsb.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(hl.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, hl.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, rwe.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new gf4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new jf4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(lb5Var.T2.b.title)) {
                editTextBoldCursor.setText(lb5Var.T2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(xd6.M0(2131745666, null), new pu2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            idVar3.j(xrb.w0(null, xrb.Wg, false));
            idVar3.setOnShowListener(new ha5(this, idVar3, editTextBoldCursor, b2));
            idVar3.setOnDismissListener(new if4(editTextBoldCursor, b));
            idVar3.show();
            idVar3.o(xrb.w0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            fy5.F0(lb5Var.getContext(), -lb5Var.a1(), lb5Var.n1, null, 2, lb5Var.u2, new ga5(this));
            return;
        }
        if (i == 14) {
            ef7.e1().edit().putBoolean("asr_live_captions", !ab6.a()).apply();
            boolean a = ab6.a();
            lb5Var.j3.a(a, true);
            a8Var.setSubtext(xd6.M0(a ? 2131744956 : 2131744957, null));
            lb5Var.H1();
            return;
        }
        if (i == 11) {
            qia.E0 = !qia.E0;
            SharedPreferences.Editor edit = ef7.e1().edit();
            edit.putBoolean("noiseSupression", qia.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(qia.E0);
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
        b00.s(null, 2131743143, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(xd6.M0(sharedInstance.isHeadsetPlugged() ? 2131743145 : 2131743144, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = xd6.M0(2131743147, null);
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
        nx0 nx0Var = new nx0(1, (trb) null, (Context) this.a, false);
        nx0Var.J();
        nx0Var.P = xd6.M0(2131742887, null);
        nx0Var.Q = true;
        oh ohVar = new oh((Object) this, arrayList3, b4);
        nx0Var.M = charSequenceArr;
        nx0Var.N = iArr;
        nx0Var.L = ohVar;
        int i6 = xrb.bh;
        nx0Var.t0(xrb.w0(null, i6, false));
        nx0Var.K(xrb.w0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        nx0Var.show();
        int w02 = xrb.w0(null, xrb.eh, false);
        fx0 fx0Var = nx0Var.m0;
        if (fx0Var != null) {
            fx0Var.setTextColor(w02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = nx0Var.x0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            hx0 hx0Var = (hx0) arrayList4.get(i8);
            if (i8 == i7) {
                w0 = xrb.w0(null, xrb.gh, false);
                hx0Var.f = true;
            } else {
                w0 = xrb.w0(null, xrb.eh, false);
            }
            hx0Var.setTextColor(w0);
            hx0Var.setIconColor(w0);
            int i9 = xrb.Yg;
            hf0 f0 = xrb.f0(fn2.o(xrb.w0(null, i9, false), 12), 2, -1);
            rsb g = vsb.g(i9, 12);
            hx0Var.setBackground(f0);
            vsb.j(hx0Var, f0, null, g, null);
            i8++;
        }
    }
}
