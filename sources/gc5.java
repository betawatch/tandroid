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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gc5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ fd5 b;

    public gc5(fd5 fd5Var, LaunchActivity launchActivity) {
        this.b = fd5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int w0;
        fd5 fd5Var = this.b;
        a8 a8Var = fd5Var.e3;
        if (i == -1) {
            fd5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            fd5Var.P2.b.join_muted = false;
            fd5Var.x1();
            return;
        }
        if (i == 2) {
            fd5Var.P2.b.join_muted = true;
            fd5Var.x1();
            return;
        }
        if (i == 3) {
            fd5Var.V0(false);
            return;
        }
        if (i == 12) {
            fd5Var.q1(true);
            return;
        }
        if (i == 13) {
            fd5Var.q1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fd5Var.getContext());
            boolean W = oe2.W(fd5Var.O2);
            qd qdVar = alertDialog$Builder.a;
            if (W) {
                qdVar.S = qf6.M0(2131743118, null);
                qdVar.U = qf6.M0(2131743119, null);
            } else {
                qdVar.S = qf6.M0(2131743017, null);
                qdVar.U = qf6.M0(2131743018, null);
            }
            qdVar.J = wtb.gh;
            alertDialog$Builder.j(qf6.M0(2131743019, null), new zb5(this));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            qdVar.j(wtb.w0(null, wtb.lh, false));
            qdVar.show();
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.mh, null);
            }
            qdVar.o(wtb.w0(null, wtb.Yg, false));
            return;
        }
        if (i == 9) {
            fd5Var.Z2.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            me2 me2Var = fd5Var.P2;
            if (!me2Var.w) {
                bc5 bc5Var = new bc5(this, fd5Var.getContext(), fd5Var.O2, fd5Var.u4);
                if (fd5Var.d1()) {
                    bc5Var.z0(2);
                    return;
                } else {
                    bc5Var.show();
                    return;
                }
            }
            boolean z = me2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fd5Var.getContext());
            int i2 = wtb.gh;
            qd qdVar2 = alertDialog$Builder2.a;
            qdVar2.J = i2;
            qdVar2.S = qf6.M0(2131742957, null);
            if (oe2.W(fd5Var.O2)) {
                qdVar2.U = qf6.M0(2131743090, null);
            } else {
                qdVar2.U = qf6.M0(2131742958, null);
            }
            alertDialog$Builder2.j(qf6.M0(2131744482, null), new s51(b3, this, z));
            alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
            qdVar2.j(wtb.w0(null, wtb.lh, false));
            qdVar2.show();
            qdVar2.o(wtb.w0(null, wtb.eh, false));
            return;
        }
        if (i == 7) {
            fd5Var.a2 = true;
            fd5Var.l3.setVisibility(0);
            fd5Var.m3.setVisibility(0);
            fd5Var.a3.setVisibility(8);
            fd5Var.o3.setVisibility(8);
            fd5Var.p3.setVisibility(8);
            fd5Var.n3.setVisibility(8);
            fd5Var.i3.setVisibility(8);
            fd5Var.b3.setVisibility(8);
            fd5Var.j3.setVisibility(8);
            fd5Var.k3.setVisibility(8);
            fd5Var.Z1.setVisibility(8);
            fd5Var.c3.setVisibility(8);
            fd5Var.d3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = fd5Var.X2;
            m8 m8Var = r7Var.d;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
            Point point = pl.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(op8.f(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            r7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            fd5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(fd5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(wtb.T(fd5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(fd5Var.getContext());
            int i3 = wtb.gh;
            qd qdVar3 = alertDialog$Builder3.a;
            qdVar3.J = i3;
            if (oe2.W(fd5Var.O2)) {
                qdVar3.S = qf6.M0(2131743089, null);
            } else {
                qdVar3.S = qf6.M0(2131742956, null);
            }
            qdVar3.z0 = false;
            alertDialog$Builder3.g(qf6.M0(2131752562, null), new wg4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(fd5Var.getContext());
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
            TLRPC.Chat chat = fd5Var.O2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            uub.D(editTextBoldCursor, wtb.fh, null);
            uub.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(pl.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new xg4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new ah4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(fd5Var.P2.b.title)) {
                editTextBoldCursor.setText(fd5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(qf6.M0(2131745659, null), new cw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            qdVar3.j(wtb.w0(null, wtb.Wg, false));
            qdVar3.setOnShowListener(new ac5(this, qdVar3, editTextBoldCursor, b2));
            qdVar3.setOnDismissListener(new zg4(editTextBoldCursor, b));
            qdVar3.show();
            qdVar3.o(wtb.w0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            zz5.z0(fd5Var.getContext(), -fd5Var.U0(), fd5Var.j1, null, 2, fd5Var.q2, new zb5(this));
            return;
        }
        if (i == 14) {
            ah7.e1().edit().putBoolean("asr_live_captions", !uc6.a()).apply();
            boolean a = uc6.a();
            fd5Var.f3.a(a, true);
            a8Var.setSubtext(qf6.M0(a ? 2131744949 : 2131744950, null));
            fd5Var.B1();
            return;
        }
        if (i == 11) {
            mka.D0 = !mka.D0;
            SharedPreferences.Editor edit = ah7.e1().edit();
            edit.putBoolean("noiseSupression", mka.D0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(mka.D0);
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
        a10.s(null, 2131743135, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(qf6.M0(sharedInstance.isHeadsetPlugged() ? 2131743137 : 2131743136, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = qf6.M0(2131743139, null);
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
        ly0 ly0Var = new ly0(1, (stb) null, (Context) this.a, false);
        ly0Var.F();
        ly0Var.O = qf6.M0(2131742879, null);
        ly0Var.P = true;
        wh whVar = new wh((Object) this, arrayList3, b4);
        ly0Var.L = charSequenceArr;
        ly0Var.M = iArr;
        ly0Var.K = whVar;
        int i6 = wtb.bh;
        ly0Var.o0(wtb.w0(null, i6, false));
        ly0Var.H(wtb.w0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        ly0Var.show();
        int w02 = wtb.w0(null, wtb.eh, false);
        dy0 dy0Var = ly0Var.k0;
        if (dy0Var != null) {
            dy0Var.setTextColor(w02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = ly0Var.v0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            fy0 fy0Var = (fy0) arrayList4.get(i8);
            if (i8 == i7) {
                w0 = wtb.w0(null, wtb.gh, false);
                fy0Var.f = true;
            } else {
                w0 = wtb.w0(null, wtb.eh, false);
            }
            fy0Var.setTextColor(w0);
            fy0Var.setIconColor(w0);
            int i9 = wtb.Yg;
            fg0 f0 = wtb.f0(mo2.o(wtb.w0(null, i9, false), 12), 2, -1);
            qub g = uub.g(i9, 12);
            fy0Var.setBackground(f0);
            uub.j(fy0Var, f0, null, g, null);
            i8++;
        }
    }
}
