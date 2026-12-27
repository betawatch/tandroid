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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pk5 extends d6 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ nl5 b;

    public pk5(nl5 nl5Var, LaunchActivity launchActivity) {
        this.b = nl5Var;
        this.a = launchActivity;
    }

    @Override // d6
    public final void b(int i) {
        VoIPService sharedInstance;
        int v0;
        nl5 nl5Var = this.b;
        c8 c8Var = nl5Var.h3;
        if (i == -1) {
            nl5Var.onBackPressed();
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (i == 1) {
            nl5Var.S2.b.join_muted = false;
            nl5Var.y1();
            return;
        }
        if (i == 2) {
            nl5Var.S2.b.join_muted = true;
            nl5Var.y1();
            return;
        }
        if (i == 3) {
            nl5Var.W0(false);
            return;
        }
        if (i == 12) {
            nl5Var.r1(true);
            return;
        }
        if (i == 13) {
            nl5Var.r1(false);
            return;
        }
        if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nl5Var.getContext());
            boolean W = xg2.W(nl5Var.R2);
            df dfVar = alertDialog$Builder.a;
            if (W) {
                dfVar.V = oo6.M0(2131742927, null);
                dfVar.X = oo6.M0(2131742928, null);
            } else {
                dfVar.V = oo6.M0(2131742826, null);
                dfVar.X = oo6.M0(2131742827, null);
            }
            dfVar.M = fqd.Yg;
            alertDialog$Builder.j(oo6.M0(2131742828, null), new hk5(this));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            dfVar.k(fqd.v0(null, fqd.dh, false));
            dfVar.show();
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.eh, null);
            }
            dfVar.p(fqd.v0(null, fqd.Qg, false));
            return;
        }
        if (i == 9) {
            nl5Var.c3.callOnClick();
            return;
        }
        byte b3 = 7;
        if (i == 5) {
            vg2 vg2Var = nl5Var.S2;
            if (!vg2Var.w) {
                kk5 kk5Var = new kk5(this, nl5Var.getContext(), nl5Var.R2, nl5Var.x4);
                if (nl5Var.e1()) {
                    kk5Var.A0(2);
                    return;
                } else {
                    kk5Var.show();
                    return;
                }
            }
            boolean z = vg2Var.b.record_video_active;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nl5Var.getContext());
            int i2 = fqd.Yg;
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.M = i2;
            dfVar2.V = oo6.M0(2131742766, null);
            if (xg2.W(nl5Var.R2)) {
                dfVar2.X = oo6.M0(2131742899, null);
            } else {
                dfVar2.X = oo6.M0(2131742767, null);
            }
            alertDialog$Builder2.j(oo6.M0(2131744294, null), new m71(b3, this, z));
            alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
            dfVar2.k(fqd.v0(null, fqd.dh, false));
            dfVar2.show();
            dfVar2.p(fqd.v0(null, fqd.Wg, false));
            return;
        }
        if (i == 7) {
            nl5Var.d2 = true;
            nl5Var.o3.setVisibility(0);
            nl5Var.p3.setVisibility(0);
            nl5Var.d3.setVisibility(8);
            nl5Var.r3.setVisibility(8);
            nl5Var.s3.setVisibility(8);
            nl5Var.q3.setVisibility(8);
            nl5Var.l3.setVisibility(8);
            nl5Var.e3.setVisibility(8);
            nl5Var.m3.setVisibility(8);
            nl5Var.n3.setVisibility(8);
            nl5Var.c2.setVisibility(8);
            nl5Var.f3.setVisibility(8);
            nl5Var.g3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = nl5Var.a3;
            o8 o8Var = t7Var.d;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
            Point point = an.q;
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(g09.g(40.0f, point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            t7Var.W(true, true);
            return;
        }
        byte b4 = 6;
        if (i == 6) {
            nl5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(nl5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(fqd.R(nl5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(nl5Var.getContext());
            int i3 = fqd.Yg;
            df dfVar3 = alertDialog$Builder3.a;
            dfVar3.M = i3;
            if (xg2.W(nl5Var.R2)) {
                dfVar3.V = oo6.M0(2131742898, null);
            } else {
                dfVar3.V = oo6.M0(2131742765, null);
            }
            dfVar3.B0 = false;
            alertDialog$Builder3.g(oo6.M0(2131752532, null), new om4(editTextBoldCursor, b));
            LinearLayout linearLayout = new LinearLayout(nl5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i4 = fqd.Wg;
            hrd.X(editTextBoldCursor, i4, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = nl5Var.R2;
            editTextBoldCursor.setHint(chat != null ? chat.title : "");
            hrd.D(editTextBoldCursor, fqd.Xg, null);
            hrd.l(editTextBoldCursor, 30, i4, null);
            editTextBoldCursor.setCursorSize(an.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, hyg.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new pm4(alertDialog$Builder3, b));
            editTextBoldCursor.addTextChangedListener(new sm4(editTextBoldCursor, b));
            if (!TextUtils.isEmpty(nl5Var.S2.b.title)) {
                editTextBoldCursor.setText(nl5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(oo6.M0(2131745508, null), new vy2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            dfVar3.k(fqd.v0(null, fqd.Og, false));
            dfVar3.setOnShowListener(new ik5(this, dfVar3, editTextBoldCursor, b2));
            dfVar3.setOnDismissListener(new rm4(editTextBoldCursor, b));
            dfVar3.show();
            dfVar3.p(fqd.v0(null, i4, false));
            editTextBoldCursor.requestFocus();
            return;
        }
        if (i == 8) {
            t86.A0(nl5Var.getContext(), -nl5Var.V0(), nl5Var.m1, null, 2, nl5Var.t2, new hk5(this));
            return;
        }
        if (i == 14) {
            wp7.g1().edit().putBoolean("asr_live_captions", !sl6.a()).apply();
            boolean a = sl6.a();
            nl5Var.i3.a(a, true);
            c8Var.setSubtext(oo6.M0(a ? 2131744763 : 2131744764, null));
            nl5Var.C1();
            return;
        }
        if (i == 11) {
            pwa.E0 = !pwa.E0;
            SharedPreferences.Editor edit = wp7.g1().edit();
            edit.putBoolean("noiseSupression", pwa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(pwa.E0);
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
            arrayList.add(oo6.M0(sharedInstance.isHeadsetPlugged() ? 2131742946 : 2131742945, null));
            arrayList2.add(Integer.valueOf(sharedInstance.isHeadsetPlugged() ? R.drawable.msg_voice_headphones : R.drawable.msg_voice_phone));
            arrayList3.add(1);
        }
        if (sharedInstance.isBluetoothHeadsetConnected()) {
            String str = sharedInstance.currentBluetoothDeviceName;
            if (str == null) {
                str = oo6.M0(2131742948, null);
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
        d01 d01Var = new d01(1, (bqd) null, (Context) this.a, false);
        d01Var.D();
        d01Var.R = oo6.M0(2131742688, null);
        d01Var.S = true;
        ij ijVar = new ij((Object) this, arrayList3, b4);
        d01Var.O = charSequenceArr;
        d01Var.P = iArr;
        d01Var.N = ijVar;
        int i6 = fqd.Tg;
        d01Var.p0(fqd.v0(null, i6, false));
        d01Var.E(fqd.v0(null, i6, false));
        int i7 = sharedInstance.getCurrentAudioRoute() == 1 ? 0 : sharedInstance.getCurrentAudioRoute() == 0 ? 1 : 2;
        d01Var.show();
        int v02 = fqd.v0(null, fqd.Wg, false);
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
                v0 = fqd.v0(null, fqd.Yg, false);
                xz0Var.f = true;
            } else {
                v0 = fqd.v0(null, fqd.Wg, false);
            }
            xz0Var.setTextColor(v0);
            xz0Var.setIconColor(v0);
            int i9 = fqd.Qg;
            f3a d0 = fqd.d0(fr2.p(fqd.v0(null, i9, false), 12), 2, -1);
            drd g = hrd.g(i9, 12);
            xz0Var.setBackground(d0);
            hrd.j(xz0Var, d0, null, g, null);
            i8++;
        }
    }
}
