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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ea5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ db5 b;

    public ea5(db5 db5Var, LaunchActivity launchActivity) {
        this.b = db5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int w0;
        db5 db5Var = this.b;
        a8 a8Var = db5Var.i3;
        if (i == -1) {
            db5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            db5Var.T2.b.join_muted = false;
            db5Var.D1();
            return;
        }
        if (i == 2) {
            db5Var.T2.b.join_muted = true;
            db5Var.D1();
            return;
        }
        if (i == 3) {
            db5Var.b1(false);
            return;
        }
        if (i == 12) {
            db5Var.w1(true);
            return;
        }
        if (i == 13) {
            db5Var.w1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(db5Var.getContext());
            boolean W = de2.W(db5Var.S2);
            ie ieVar = alertDialog$Builder.a;
            if (W) {
                ieVar.S = nd6.M0(2131743102, null);
                ieVar.U = nd6.M0(2131743103, null);
            } else {
                ieVar.S = nd6.M0(2131743001, null);
                ieVar.U = nd6.M0(2131743002, null);
            }
            ieVar.J = brb.gh;
            alertDialog$Builder.j(nd6.M0(2131743003, null), new x95(this));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            ieVar.j(brb.w0(null, brb.lh, false));
            ieVar.show();
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.mh, null);
            }
            ieVar.o(brb.w0(null, brb.Yg, false));
            return;
        }
        if (i == 9) {
            db5Var.d3.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            be2 be2Var = db5Var.T2;
            if (!be2Var.w) {
                z95 z95Var = new z95(this, db5Var.getContext(), db5Var.S2, db5Var.y4);
                if (db5Var.j1()) {
                    z95Var.F0(2);
                    return;
                } else {
                    z95Var.show();
                    return;
                }
            }
            boolean z = be2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(db5Var.getContext());
            int i2 = brb.gh;
            ie ieVar2 = alertDialog$Builder2.a;
            ieVar2.J = i2;
            ieVar2.S = nd6.M0(2131742941, null);
            if (de2.W(db5Var.S2)) {
                ieVar2.U = nd6.M0(2131743074, null);
            } else {
                ieVar2.U = nd6.M0(2131742942, null);
            }
            alertDialog$Builder2.j(nd6.M0(2131744466, null), new t51(b3, this, z));
            alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
            ieVar2.j(brb.w0(null, brb.lh, false));
            ieVar2.show();
            ieVar2.o(brb.w0(null, brb.eh, false));
            return;
        }
        if (i == 7) {
            db5Var.e2 = true;
            db5Var.p3.setVisibility(0);
            db5Var.q3.setVisibility(0);
            db5Var.e3.setVisibility(8);
            db5Var.s3.setVisibility(8);
            db5Var.t3.setVisibility(8);
            db5Var.r3.setVisibility(8);
            db5Var.m3.setVisibility(8);
            db5Var.f3.setVisibility(8);
            db5Var.n3.setVisibility(8);
            db5Var.o3.setVisibility(8);
            db5Var.d2.setVisibility(8);
            db5Var.g3.setVisibility(8);
            db5Var.h3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = db5Var.b3;
            m8 m8Var = r7Var.d;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
            Point point = hm.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(um8.f(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            r7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            db5Var.q2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(db5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(brb.T(db5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(db5Var.getContext());
            int i3 = brb.gh;
            ie ieVar3 = alertDialog$Builder3.a;
            ieVar3.J = i3;
            if (de2.W(db5Var.S2)) {
                ieVar3.S = nd6.M0(2131743073, null);
            } else {
                ieVar3.S = nd6.M0(2131742940, null);
            }
            ieVar3.z0 = false;
            alertDialog$Builder3.g(nd6.M0(2131752538, null), new gf4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(db5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = brb.eh;
            asb.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = db5Var.S2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            asb.D(editTextBoldCursor, brb.fh, null);
            asb.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(hm.L(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, hm.L(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, dve.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new hf4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new kf4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(db5Var.T2.b.title)) {
                editTextBoldCursor.setText(db5Var.T2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(nd6.M0(2131745642, null), new kv2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            ieVar3.j(brb.w0(null, brb.Wg, false));
            ieVar3.setOnShowListener(new y95(this, ieVar3, editTextBoldCursor, b2));
            ieVar3.setOnDismissListener(new jf4(editTextBoldCursor, b));
            ieVar3.show();
            ieVar3.o(brb.w0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            xx5.F0(db5Var.getContext(), -db5Var.a1(), db5Var.n1, null, 2, db5Var.u2, new x95(this));
            return;
        }
        if (i == 14) {
            ye7.f1().edit().putBoolean("asr_live_captions", !sa6.a()).apply();
            boolean a = sa6.a();
            db5Var.j3.a(a, true);
            a8Var.setSubtext(nd6.M0(a ? 2131744932 : 2131744933, null));
            db5Var.H1();
            return;
        }
        if (i == 11) {
            rha.E0 = !rha.E0;
            SharedPreferences.Editor edit = ye7.f1().edit();
            edit.putBoolean("noiseSupression", rha.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(rha.E0);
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
        b10.s(null, 2131743119, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(nd6.M0(sharedInstance.isHeadsetPlugged() ? 2131743121 : 2131743120, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = nd6.M0(2131743123, null);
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
        my0 my0Var = new my0(1, (wqb) null, (Context) this.a, false);
        my0Var.J();
        my0Var.P = nd6.M0(2131742863, null);
        my0Var.Q = true;
        oi oiVar = new oi((Object) this, arrayList3, b4);
        my0Var.M = charSequenceArr;
        my0Var.N = iArr;
        my0Var.L = oiVar;
        int i6 = brb.bh;
        my0Var.t0(brb.w0(null, i6, false));
        my0Var.K(brb.w0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        my0Var.show();
        int w02 = brb.w0(null, brb.eh, false);
        ey0 ey0Var = my0Var.m0;
        if (ey0Var != null) {
            ey0Var.setTextColor(w02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = my0Var.x0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            gy0 gy0Var = (gy0) arrayList4.get(i8);
            if (i8 == i7) {
                w0 = brb.w0(null, brb.gh, false);
                gy0Var.f = true;
            } else {
                w0 = brb.w0(null, brb.eh, false);
            }
            gy0Var.setTextColor(w0);
            gy0Var.setIconColor(w0);
            int i9 = brb.Yg;
            hg0 f0 = brb.f0(co2.p(brb.w0(null, i9, false), 12), 2, -1);
            wrb g = asb.g(i9, 12);
            gy0Var.setBackground(f0);
            asb.j(gy0Var, f0, null, g, null);
            i8++;
        }
    }
}
