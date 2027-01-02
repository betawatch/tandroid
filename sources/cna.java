// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cna implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ena b;

    public /* synthetic */ cna(ena enaVar, byte b) {
        this.a = b;
        this.b = enaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ena enaVar = this.b;
        switch (b) {
            case 0:
                rd7.g1().edit().putBoolean("asr_auto", !DictationAsr.L()).apply();
                enaVar.r0();
                break;
            default:
                Activity parentActivity = enaVar.getParentActivity();
                ave resourceProvider = enaVar.getResourceProvider();
                int i = eve.H6;
                t1 t1Var = new t1((byte) 14, parentActivity, false);
                t1Var.setOrientation(1);
                t1Var.addView(new zma(i, resourceProvider, parentActivity), f2i.t(-1, jq7.E1, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = eve.d5;
                textView.setTextColor(eve.u0(i2, resourceProvider));
                textView.setTypeface(pm.o());
                textView.setGravity(1);
                textView.setText(md6.M0(2131744703, null));
                t1Var.addView(textView, f2i.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(eve.u0(eve.t6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(md6.M0(2131744704, null));
                t1Var.addView(textView2, f2i.t(-1, -2, 1, 32, 0, 32, 25));
                int u0 = eve.u0(i2, resourceProvider);
                t1Var.addView(gbi.a(parentActivity, resourceProvider, R.drawable.speech_privacy_lock, u0, md6.M0(2131744714, null), md6.M0(2131744713, null)), f2i.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(gbi.a(parentActivity, resourceProvider, R.drawable.speech_privacy_cube, u0, md6.M0(2131744710, null), md6.M0(2131744709, null)), f2i.t(-1, -2, 7, 32, 0, 32, 16));
                t1Var.addView(gbi.a(parentActivity, resourceProvider, R.drawable.speech_privacy_download, u0, md6.M0(2131744712, null), md6.M0(2131744711, null)), f2i.t(-1, -2, 7, 32, 0, 32, 16));
                e61 e61Var = new e61(resourceProvider, parentActivity, true);
                e61Var.setRoundRadius(24);
                e61Var.i(bta.l2(md6.M0(2131743239, null)), false, true);
                e61Var.setOnClickListener(new i5(r1, (byte) 3));
                t1Var.addView(e61Var, f2i.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(t1Var, f2i.e(-1, -2, 1));
                ny0 j = qm8.j(parentActivity, false, 1, resourceProvider);
                j.Q = frameLayout;
                j.V0 = (byte) 49;
                j.show();
                ny0[] ny0VarArr = {j};
                j.G(eve.b5);
                break;
        }
    }
}
