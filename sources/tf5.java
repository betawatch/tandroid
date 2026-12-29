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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tf5 extends c6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ og5 b;

    public tf5(og5 og5Var, LaunchActivity launchActivity) {
        this.b = og5Var;
        this.a = launchActivity;
    }

    @Override // c6
    public final void b(int i) {
        VoIPService sharedInstance;
        int v0;
        og5 og5Var = this.b;
        a8 a8Var = og5Var.h3;
        if (i == -1) {
            og5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            og5Var.S2.b.join_muted = false;
            og5Var.y1();
            return;
        }
        if (i == 2) {
            og5Var.S2.b.join_muted = true;
            og5Var.y1();
            return;
        }
        if (i == 3) {
            og5Var.W0(false);
            return;
        }
        if (i == 12) {
            og5Var.r1(true);
            return;
        }
        if (i == 13) {
            og5Var.r1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(og5Var.getContext());
            boolean W = qe2.W(og5Var.R2);
            ze zeVar = alertDialog$Builder.a;
            if (W) {
                zeVar.V = fj6.M0(2131742892, null);
                zeVar.X = fj6.M0(2131742893, null);
            } else {
                zeVar.V = fj6.M0(2131742791, null);
                zeVar.X = fj6.M0(2131742792, null);
            }
            zeVar.M = yle.Yg;
            alertDialog$Builder.j(fj6.M0(2131742793, null), new nf5(this));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            zeVar.k(yle.v0(null, yle.dh, false));
            zeVar.show();
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.eh, null);
            }
            zeVar.p(yle.v0(null, yle.Qg, false));
            return;
        }
        if (i == 9) {
            og5Var.c3.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            oe2 oe2Var = og5Var.S2;
            if (!oe2Var.w) {
                pf5 pf5Var = new pf5(this, og5Var.getContext(), og5Var.R2, og5Var.x4);
                if (og5Var.e1()) {
                    pf5Var.z0(2);
                    return;
                } else {
                    pf5Var.show();
                    return;
                }
            }
            boolean z = oe2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(og5Var.getContext());
            int i2 = yle.Yg;
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.M = i2;
            zeVar2.V = fj6.M0(2131742731, null);
            if (qe2.W(og5Var.R2)) {
                zeVar2.X = fj6.M0(2131742864, null);
            } else {
                zeVar2.X = fj6.M0(2131742732, null);
            }
            alertDialog$Builder2.j(fj6.M0(2131744261, null), new k61(this, z, b3));
            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
            zeVar2.k(yle.v0(null, yle.dh, false));
            zeVar2.show();
            zeVar2.p(yle.v0(null, yle.Wg, false));
            return;
        }
        if (i == 7) {
            og5Var.d2 = true;
            og5Var.o3.setVisibility(0);
            og5Var.p3.setVisibility(0);
            og5Var.d3.setVisibility(8);
            og5Var.r3.setVisibility(8);
            og5Var.s3.setVisibility(8);
            og5Var.q3.setVisibility(8);
            og5Var.l3.setVisibility(8);
            og5Var.e3.setVisibility(8);
            og5Var.m3.setVisibility(8);
            og5Var.n3.setVisibility(8);
            og5Var.c2.setVisibility(8);
            og5Var.f3.setVisibility(8);
            og5Var.g3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = og5Var.a3;
            m8 m8Var = r7Var.d;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
            Point point = nm.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(nu8.g(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            r7Var.X(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            og5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(og5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(yle.R(og5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(og5Var.getContext());
            int i3 = yle.Yg;
            ze zeVar3 = alertDialog$Builder3.a;
            zeVar3.M = i3;
            if (qe2.W(og5Var.R2)) {
                zeVar3.V = fj6.M0(2131742863, null);
            } else {
                zeVar3.V = fj6.M0(2131742730, null);
            }
            zeVar3.B0 = false;
            alertDialog$Builder3.g(fj6.M0(2131752532, null), new yi4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(og5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = yle.Wg;
            ane.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            bxb bxbVar = og5Var.R2;
            editTextBoldCursor.setHint(bxbVar != null ? bxbVar.title : "");
            ane.D(editTextBoldCursor, yle.Xg, null);
            ane.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(nm.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, euh.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new zi4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new cj4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(og5Var.S2.b.title)) {
                editTextBoldCursor.setText(og5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(fj6.M0(2131745475, null), new fw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            zeVar3.k(yle.v0(null, yle.Og, false));
            zeVar3.setOnShowListener(new of5(this, zeVar3, editTextBoldCursor, b2));
            zeVar3.setOnDismissListener(new bj4(editTextBoldCursor, b));
            zeVar3.show();
            zeVar3.p(yle.v0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            z26.A0(og5Var.getContext(), -og5Var.V0(), og5Var.m1, null, 2, og5Var.t2, new nf5(this));
            return;
        }
        if (i == 14) {
            mk7.g1().edit().putBoolean("asr_live_captions", !sf6.a()).apply();
            boolean a = sf6.a();
            og5Var.i3.a(a, true);
            a8Var.setSubtext(fj6.M0(a ? 2131744730 : 2131744731, null));
            og5Var.C1();
            return;
        }
        if (i == 11) {
            apa.E0 = !apa.E0;
            SharedPreferences.Editor edit = mk7.g1().edit();
            edit.putBoolean("noiseSupression", apa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(apa.E0);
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
        h50.t(null, 2131742909, arrayList, R.drawable.msg_voice_speaker, arrayList2);
        arrayList3.add(0);
        if (sharedInstance.hasEarpiece()) {
            arrayList.add(fj6.M0(sharedInstance.isHeadsetPlugged() ? 2131742911 : 2131742910, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = fj6.M0(2131742913, null);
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
        dz0 dz0Var = new dz0(1, (ule) null, (Context) this.a, false);
        dz0Var.D();
        dz0Var.R = fj6.M0(2131742653, null);
        dz0Var.S = true;
        zi ziVar = new zi((Object) this, arrayList3, b4);
        dz0Var.O = charSequenceArr;
        dz0Var.P = iArr;
        dz0Var.N = ziVar;
        int i6 = yle.Tg;
        dz0Var.p0(yle.v0(null, i6, false));
        dz0Var.E(yle.v0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        dz0Var.show();
        int v02 = yle.v0(null, yle.Wg, false);
        vy0 vy0Var = dz0Var.n0;
        if (vy0Var != null) {
            vy0Var.setTextColor(v02);
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList4 = dz0Var.y0;
            if (i8 >= arrayList4.size()) {
                return;
            }
            xy0 xy0Var = (xy0) arrayList4.get(i8);
            if (i8 == i7) {
                v0 = yle.v0(null, yle.Yg, false);
                xy0Var.f = true;
            } else {
                v0 = yle.v0(null, yle.Wg, false);
            }
            xy0Var.setTextColor(v0);
            xy0Var.setIconColor(v0);
            int i9 = yle.Qg;
            qw9 d0 = yle.d0(so2.p(yle.v0(null, i9, false), 12), 2, -1);
            wme g = ane.g(i9, 12);
            xy0Var.setBackground(d0);
            ane.j(xy0Var, d0, null, g, null);
            i8++;
        }
    }
}
