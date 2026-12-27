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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rk5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ pl5 b;

    public rk5(pl5 pl5Var, LaunchActivity launchActivity) {
        this.b = pl5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int v0;
        pl5 pl5Var = this.b;
        c8 c8Var = pl5Var.h3;
        if (i == -1) {
            pl5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            pl5Var.S2.b.join_muted = false;
            pl5Var.y1();
            return;
        }
        if (i == 2) {
            pl5Var.S2.b.join_muted = true;
            pl5Var.y1();
            return;
        }
        if (i == 3) {
            pl5Var.W0(false);
            return;
        }
        if (i == 12) {
            pl5Var.r1(true);
            return;
        }
        if (i == 13) {
            pl5Var.r1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pl5Var.getContext());
            boolean W = yg2.W(pl5Var.R2);
            df dfVar = alertDialog$Builder.a;
            if (W) {
                dfVar.V = qo6.M0(2131742927, null);
                dfVar.X = qo6.M0(2131742928, null);
            } else {
                dfVar.V = qo6.M0(2131742826, null);
                dfVar.X = qo6.M0(2131742827, null);
            }
            dfVar.M = ord.Yg;
            alertDialog$Builder.j(qo6.M0(2131742828, null), new jk5(this));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            dfVar.k(ord.v0(null, ord.dh, false));
            dfVar.show();
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.eh, null);
            }
            dfVar.p(ord.v0(null, ord.Qg, false));
            return;
        }
        if (i == 9) {
            pl5Var.c3.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            wg2 wg2Var = pl5Var.S2;
            if (!wg2Var.w) {
                mk5 mk5Var = new mk5(this, pl5Var.getContext(), pl5Var.R2, pl5Var.x4);
                if (pl5Var.e1()) {
                    mk5Var.A0(2);
                    return;
                } else {
                    mk5Var.show();
                    return;
                }
            }
            boolean z = wg2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pl5Var.getContext());
            int i2 = ord.Yg;
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.M = i2;
            dfVar2.V = qo6.M0(2131742766, null);
            if (yg2.W(pl5Var.R2)) {
                dfVar2.X = qo6.M0(2131742899, null);
            } else {
                dfVar2.X = qo6.M0(2131742767, null);
            }
            alertDialog$Builder2.j(qo6.M0(2131744294, null), new n71(b3, this, z));
            alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
            dfVar2.k(ord.v0(null, ord.dh, false));
            dfVar2.show();
            dfVar2.p(ord.v0(null, ord.Wg, false));
            return;
        }
        if (i == 7) {
            pl5Var.d2 = true;
            pl5Var.o3.setVisibility(0);
            pl5Var.p3.setVisibility(0);
            pl5Var.d3.setVisibility(8);
            pl5Var.r3.setVisibility(8);
            pl5Var.s3.setVisibility(8);
            pl5Var.q3.setVisibility(8);
            pl5Var.l3.setVisibility(8);
            pl5Var.e3.setVisibility(8);
            pl5Var.m3.setVisibility(8);
            pl5Var.n3.setVisibility(8);
            pl5Var.c2.setVisibility(8);
            pl5Var.f3.setVisibility(8);
            pl5Var.g3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = pl5Var.a3;
            o8 o8Var = t7Var.d;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
            Point point = an.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(g19.g(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            t7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            pl5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(pl5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(ord.R(pl5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(pl5Var.getContext());
            int i3 = ord.Yg;
            df dfVar3 = alertDialog$Builder3.a;
            dfVar3.M = i3;
            if (yg2.W(pl5Var.R2)) {
                dfVar3.V = qo6.M0(2131742898, null);
            } else {
                dfVar3.V = qo6.M0(2131742765, null);
            }
            dfVar3.B0 = false;
            alertDialog$Builder3.g(qo6.M0(2131752532, null), new pm4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(pl5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = ord.Wg;
            qsd.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = pl5Var.R2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            qsd.D(editTextBoldCursor, ord.Xg, null);
            qsd.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(an.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, tzg.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new qm4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new tm4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(pl5Var.S2.b.title)) {
                editTextBoldCursor.setText(pl5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(qo6.M0(2131745508, null), new wy2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            dfVar3.k(ord.v0(null, ord.Og, false));
            dfVar3.setOnShowListener(new kk5(this, dfVar3, editTextBoldCursor, b2));
            dfVar3.setOnDismissListener(new sm4(editTextBoldCursor, b));
            dfVar3.show();
            dfVar3.p(ord.v0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            v86.A0(pl5Var.getContext(), -pl5Var.V0(), pl5Var.m1, null, 2, pl5Var.t2, new jk5(this));
            return;
        }
        if (i == 14) {
            kq7.g1().edit().putBoolean("asr_live_captions", !ul6.a()).apply();
            boolean a = ul6.a();
            pl5Var.i3.a(a, true);
            c8Var.setSubtext(qo6.M0(a ? 2131744763 : 2131744764, null));
            pl5Var.C1();
            return;
        }
        if (i == 11) {
            pxa.E0 = !pxa.E0;
            SharedPreferences.Editor edit = kq7.g1().edit();
            edit.putBoolean("noiseSupression", pxa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(pxa.E0);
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
        w50.t(null, 2131742944, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(qo6.M0(sharedInstance.isHeadsetPlugged() ? 2131742946 : 2131742945, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = qo6.M0(2131742948, null);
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
        d01 d01Var = new d01(1, (krd) null, (Context) this.a, false);
        d01Var.D();
        d01Var.R = qo6.M0(2131742688, null);
        d01Var.S = true;
        ij ijVar = new ij((Object) this, arrayList3, b4);
        d01Var.O = charSequenceArr;
        d01Var.P = iArr;
        d01Var.N = ijVar;
        int i6 = ord.Tg;
        d01Var.p0(ord.v0(null, i6, false));
        d01Var.E(ord.v0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        d01Var.show();
        int v02 = ord.v0(null, ord.Wg, false);
        vz0 vz0Var = d01Var.n0;
        if (vz0Var != null) {
            vz0Var.setTextColor(v02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = d01Var.y0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            xz0 xz0Var = (xz0) arrayList4.get(i8);
            if (i8 == i7) {
                v0 = ord.v0(null, ord.Yg, false);
                xz0Var.f = true;
            } else {
                v0 = ord.v0(null, ord.Wg, false);
            }
            xz0Var.setTextColor(v0);
            xz0Var.setIconColor(v0);
            int i9 = ord.Qg;
            e4a d0 = ord.d0(gr2.p(ord.v0(null, i9, false), 12), 2, -1);
            msd g = qsd.g(i9, 12);
            xz0Var.setBackground(d0);
            qsd.j(xz0Var, d0, null, g, null);
            i8++;
        }
    }
}
