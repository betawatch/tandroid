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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oc5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ nd5 b;

    public oc5(nd5 nd5Var, LaunchActivity launchActivity) {
        this.b = nd5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int w0;
        nd5 nd5Var = this.b;
        b8 b8Var = nd5Var.e3;
        if (i == -1) {
            nd5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            nd5Var.P2.b.join_muted = false;
            nd5Var.x1();
            return;
        }
        if (i == 2) {
            nd5Var.P2.b.join_muted = true;
            nd5Var.x1();
            return;
        }
        if (i == 3) {
            nd5Var.V0(false);
            return;
        }
        if (i == 12) {
            nd5Var.q1(true);
            return;
        }
        if (i == 13) {
            nd5Var.q1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nd5Var.getContext());
            boolean W = ne2.W(nd5Var.O2);
            qd qdVar = alertDialog$Builder.a;
            if (W) {
                qdVar.S = ag6.M0(2131743075, null);
                qdVar.U = ag6.M0(2131743076, null);
            } else {
                qdVar.S = ag6.M0(2131742974, null);
                qdVar.U = ag6.M0(2131742975, null);
            }
            qdVar.J = lvb.gh;
            alertDialog$Builder.j(ag6.M0(2131742976, null), new hc5(this));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            qdVar.j(lvb.w0(null, lvb.lh, false));
            qdVar.show();
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.mh, null);
            }
            qdVar.o(lvb.w0(null, lvb.Yg, false));
            return;
        }
        if (i == 9) {
            nd5Var.Z2.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            le2 le2Var = nd5Var.P2;
            if (!le2Var.w) {
                jc5 jc5Var = new jc5(this, nd5Var.getContext(), nd5Var.O2, nd5Var.u4);
                if (nd5Var.d1()) {
                    jc5Var.z0(2);
                    return;
                } else {
                    jc5Var.show();
                    return;
                }
            }
            boolean z = le2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nd5Var.getContext());
            int i2 = lvb.gh;
            qd qdVar2 = alertDialog$Builder2.a;
            qdVar2.J = i2;
            qdVar2.S = ag6.M0(2131742914, null);
            if (ne2.W(nd5Var.O2)) {
                qdVar2.U = ag6.M0(2131743047, null);
            } else {
                qdVar2.U = ag6.M0(2131742915, null);
            }
            alertDialog$Builder2.j(ag6.M0(2131744439, null), new s51(b3, this, z));
            alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
            qdVar2.j(lvb.w0(null, lvb.lh, false));
            qdVar2.show();
            qdVar2.o(lvb.w0(null, lvb.eh, false));
            return;
        }
        if (i == 7) {
            nd5Var.a2 = true;
            nd5Var.l3.setVisibility(0);
            nd5Var.m3.setVisibility(0);
            nd5Var.a3.setVisibility(8);
            nd5Var.o3.setVisibility(8);
            nd5Var.p3.setVisibility(8);
            nd5Var.n3.setVisibility(8);
            nd5Var.i3.setVisibility(8);
            nd5Var.b3.setVisibility(8);
            nd5Var.j3.setVisibility(8);
            nd5Var.k3.setVisibility(8);
            nd5Var.Z1.setVisibility(8);
            nd5Var.c3.setVisibility(8);
            nd5Var.d3.setVisibility(8);
            b8Var.setVisibility(8);
            s7 s7Var = nd5Var.X2;
            n8 n8Var = s7Var.d;
            if (n8Var == null || !n8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s7Var.b;
            Point point = pl.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(xq8.f(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            s7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            nd5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(nd5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(lvb.T(nd5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(nd5Var.getContext());
            int i3 = lvb.gh;
            qd qdVar3 = alertDialog$Builder3.a;
            qdVar3.J = i3;
            if (ne2.W(nd5Var.O2)) {
                qdVar3.S = ag6.M0(2131743046, null);
            } else {
                qdVar3.S = ag6.M0(2131742913, null);
            }
            qdVar3.z0 = false;
            alertDialog$Builder3.g(ag6.M0(2131752562, null), new gh4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(nd5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = lvb.eh;
            jwb.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = nd5Var.O2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            jwb.D(editTextBoldCursor, lvb.fh, null);
            jwb.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(pl.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, j0f.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new hh4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new kh4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(nd5Var.P2.b.title)) {
                editTextBoldCursor.setText(nd5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(ag6.M0(2131745618, null), new bw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            qdVar3.j(lvb.w0(null, lvb.Wg, false));
            qdVar3.setOnShowListener(new ic5(this, qdVar3, editTextBoldCursor, b2));
            qdVar3.setOnDismissListener(new jh4(editTextBoldCursor, b));
            qdVar3.show();
            qdVar3.o(lvb.w0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            i06.z0(nd5Var.getContext(), -nd5Var.U0(), nd5Var.j1, null, 2, nd5Var.q2, new hc5(this));
            return;
        }
        if (i == 14) {
            kh7.e1().edit().putBoolean("asr_live_captions", !dd6.a()).apply();
            boolean a = dd6.a();
            nd5Var.f3.a(a, true);
            b8Var.setSubtext(ag6.M0(a ? 2131744908 : 2131744909, null));
            nd5Var.B1();
            return;
        }
        if (i == 11) {
            tla.D0 = !tla.D0;
            SharedPreferences.Editor edit = kh7.e1().edit();
            edit.putBoolean("noiseSupression", tla.D0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(tla.D0);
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
        a10.s(null, 2131743092, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(ag6.M0(sharedInstance.isHeadsetPlugged() ? 2131743094 : 2131743093, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = ag6.M0(2131743096, null);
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
        ly0 ly0Var = new ly0(1, (hvb) null, (Context) this.a, false);
        ly0Var.F();
        ly0Var.O = ag6.M0(2131742836, null);
        ly0Var.P = true;
        wh whVar = new wh((Object) this, arrayList3, b4);
        ly0Var.L = charSequenceArr;
        ly0Var.M = iArr;
        ly0Var.K = whVar;
        int i6 = lvb.bh;
        ly0Var.o0(lvb.w0(null, i6, false));
        ly0Var.G(lvb.w0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        ly0Var.show();
        int w02 = lvb.w0(null, lvb.eh, false);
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
                w0 = lvb.w0(null, lvb.gh, false);
                fy0Var.f = true;
            } else {
                w0 = lvb.w0(null, lvb.eh, false);
            }
            fy0Var.setTextColor(w0);
            fy0Var.setIconColor(w0);
            int i9 = lvb.Yg;
            fg0 f0 = lvb.f0(mo2.o(lvb.w0(null, i9, false), 12), 2, -1);
            fwb g = jwb.g(i9, 12);
            fy0Var.setBackground(f0);
            jwb.j(fy0Var, f0, null, g, null);
            i8++;
        }
    }
}
