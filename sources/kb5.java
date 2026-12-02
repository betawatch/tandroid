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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kb5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ jc5 b;

    public kb5(jc5 jc5Var, LaunchActivity launchActivity) {
        this.b = jc5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int w0;
        jc5 jc5Var = this.b;
        a8 a8Var = jc5Var.e3;
        if (i == -1) {
            jc5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            jc5Var.P2.b.join_muted = false;
            jc5Var.x1();
            return;
        }
        if (i == 2) {
            jc5Var.P2.b.join_muted = true;
            jc5Var.x1();
            return;
        }
        if (i == 3) {
            jc5Var.V0(false);
            return;
        }
        if (i == 12) {
            jc5Var.q1(true);
            return;
        }
        if (i == 13) {
            jc5Var.q1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jc5Var.getContext());
            boolean W = ae2.W(jc5Var.O2);
            hd hdVar = alertDialog$Builder.a;
            if (W) {
                hdVar.S = ue6.M0(2131743121, null);
                hdVar.U = ue6.M0(2131743122, null);
            } else {
                hdVar.S = ue6.M0(2131743020, null);
                hdVar.U = ue6.M0(2131743021, null);
            }
            hdVar.J = etb.gh;
            alertDialog$Builder.j(ue6.M0(2131743022, null), new db5(this));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.j(etb.w0(null, etb.lh, false));
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.mh, null);
            }
            hdVar.o(etb.w0(null, etb.Yg, false));
            return;
        }
        if (i == 9) {
            jc5Var.Z2.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            yd2 yd2Var = jc5Var.P2;
            if (!yd2Var.w) {
                fb5 fb5Var = new fb5(this, jc5Var.getContext(), jc5Var.O2, jc5Var.u4);
                if (jc5Var.d1()) {
                    fb5Var.z0(2);
                    return;
                } else {
                    fb5Var.show();
                    return;
                }
            }
            boolean z = yd2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jc5Var.getContext());
            int i2 = etb.gh;
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.J = i2;
            hdVar2.S = ue6.M0(2131742960, null);
            if (ae2.W(jc5Var.O2)) {
                hdVar2.U = ue6.M0(2131743093, null);
            } else {
                hdVar2.U = ue6.M0(2131742961, null);
            }
            alertDialog$Builder2.j(ue6.M0(2131744485, null), new f51(b3, this, z));
            alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
            hdVar2.j(etb.w0(null, etb.lh, false));
            hdVar2.show();
            hdVar2.o(etb.w0(null, etb.eh, false));
            return;
        }
        if (i == 7) {
            jc5Var.a2 = true;
            jc5Var.l3.setVisibility(0);
            jc5Var.m3.setVisibility(0);
            jc5Var.a3.setVisibility(8);
            jc5Var.o3.setVisibility(8);
            jc5Var.p3.setVisibility(8);
            jc5Var.n3.setVisibility(8);
            jc5Var.i3.setVisibility(8);
            jc5Var.b3.setVisibility(8);
            jc5Var.j3.setVisibility(8);
            jc5Var.k3.setVisibility(8);
            jc5Var.Z1.setVisibility(8);
            jc5Var.c3.setVisibility(8);
            jc5Var.d3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = jc5Var.X2;
            m8 m8Var = r7Var.d;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
            Point point = gl.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(zo8.f(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            r7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            jc5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(jc5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(etb.T(jc5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(jc5Var.getContext());
            int i3 = etb.gh;
            hd hdVar3 = alertDialog$Builder3.a;
            hdVar3.J = i3;
            if (ae2.W(jc5Var.O2)) {
                hdVar3.S = ue6.M0(2131743092, null);
            } else {
                hdVar3.S = ue6.M0(2131742959, null);
            }
            hdVar3.z0 = false;
            alertDialog$Builder3.g(ue6.M0(2131752562, null), new ag4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(jc5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = etb.eh;
            cub.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = jc5Var.O2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            cub.D(editTextBoldCursor, etb.fh, null);
            cub.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(gl.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, vxe.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new bg4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new eg4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(jc5Var.P2.b.title)) {
                editTextBoldCursor.setText(jc5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(ue6.M0(2131745661, null), new iv2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            hdVar3.j(etb.w0(null, etb.Wg, false));
            hdVar3.setOnShowListener(new eb5(this, hdVar3, editTextBoldCursor, b2));
            hdVar3.setOnDismissListener(new dg4(editTextBoldCursor, b));
            hdVar3.show();
            hdVar3.o(etb.w0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            dz5.z0(jc5Var.getContext(), -jc5Var.U0(), jc5Var.j1, null, 2, jc5Var.q2, new db5(this));
            return;
        }
        if (i == 14) {
            fg7.e1().edit().putBoolean("asr_live_captions", !yb6.a()).apply();
            boolean a = yb6.a();
            jc5Var.f3.a(a, true);
            a8Var.setSubtext(ue6.M0(a ? 2131744951 : 2131744952, null));
            jc5Var.B1();
            return;
        }
        if (i == 11) {
            wja.E0 = !wja.E0;
            SharedPreferences.Editor edit = fg7.e1().edit();
            edit.putBoolean("noiseSupression", wja.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(wja.E0);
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
        m00.s(null, 2131743138, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(ue6.M0(sharedInstance.isHeadsetPlugged() ? 2131743140 : 2131743139, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = ue6.M0(2131743142, null);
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
        yx0 yx0Var = new yx0(1, (atb) null, (Context) this.a, false);
        yx0Var.G();
        yx0Var.O = ue6.M0(2131742882, null);
        yx0Var.P = true;
        nh nhVar = new nh((Object) this, arrayList3, b4);
        yx0Var.L = charSequenceArr;
        yx0Var.M = iArr;
        yx0Var.K = nhVar;
        int i6 = etb.bh;
        yx0Var.o0(etb.w0(null, i6, false));
        yx0Var.H(etb.w0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        yx0Var.show();
        int w02 = etb.w0(null, etb.eh, false);
        qx0 qx0Var = yx0Var.k0;
        if (qx0Var != null) {
            qx0Var.setTextColor(w02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = yx0Var.v0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            sx0 sx0Var = (sx0) arrayList4.get(i8);
            if (i8 == i7) {
                w0 = etb.w0(null, etb.gh, false);
                sx0Var.f = true;
            } else {
                w0 = etb.w0(null, etb.eh, false);
            }
            sx0Var.setTextColor(w0);
            sx0Var.setIconColor(w0);
            int i9 = etb.Yg;
            rf0 f0 = etb.f0(yn2.o(etb.w0(null, i9, false), 12), 2, -1);
            ytb g = cub.g(i9, 12);
            sx0Var.setBackground(f0);
            cub.j(sx0Var, f0, null, g, null);
            i8++;
        }
    }
}
