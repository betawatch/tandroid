// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dxa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fxa b;

    public /* synthetic */ dxa(fxa fxaVar, byte b) {
        this.a = b;
        this.b = fxaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fxa fxaVar = this.b;
        switch (b) {
            case 0:
                DictationAsr.n0(!DictationAsr.A());
                fxaVar.i0();
                break;
            default:
                Activity parentActivity = fxaVar.getParentActivity();
                iwb resourceProvider = fxaVar.getResourceProvider();
                int i = nwb.N6;
                u1 u1Var = new u1((byte) 10, parentActivity, false);
                u1Var.setOrientation(1);
                u1Var.addView(new axa(i, resourceProvider, parentActivity), k1f.t(-1, dv7.E1, 1, 0, 16, 0, 10));
                TextView textView = new TextView(parentActivity);
                textView.setTextSize(1, 20.0f);
                int i2 = nwb.j5;
                textView.setTextColor(nwb.w0(i2, resourceProvider));
                textView.setTypeface(bm.o());
                textView.setGravity(1);
                textView.setText(kh6.M0(2131744876, null));
                u1Var.addView(textView, k1f.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(nwb.w0(nwb.z6, resourceProvider));
                textView2.setGravity(1);
                textView2.setText(kh6.M0(2131744877, null));
                u1Var.addView(textView2, k1f.t(-1, -2, 1, 32, 0, 32, 25));
                int w0 = nwb.w0(i2, resourceProvider);
                u1Var.addView(r8f.a(parentActivity, resourceProvider, R.drawable.speech_privacy_lock, w0, kh6.M0(2131744887, null), kh6.M0(2131744886, null)), k1f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(r8f.a(parentActivity, resourceProvider, R.drawable.speech_privacy_cube, w0, kh6.M0(2131744883, null), kh6.M0(2131744882, null)), k1f.t(-1, -2, 7, 32, 0, 32, 16));
                u1Var.addView(r8f.a(parentActivity, resourceProvider, R.drawable.speech_privacy_download, w0, kh6.M0(2131744885, null), kh6.M0(2131744884, null)), k1f.t(-1, -2, 7, 32, 0, 32, 16));
                l61 l61Var = new l61(resourceProvider, parentActivity, true);
                l61Var.setRoundRadius(24);
                l61Var.i(h3b.f2(kh6.M0(2131743476, null)), false, true);
                l61Var.setOnClickListener(new g5(r1, (byte) 3));
                u1Var.addView(l61Var, k1f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.addView(u1Var, k1f.e(-1, -2, 1));
                vy0 i3 = js8.i(parentActivity, false, 1, resourceProvider);
                i3.N = frameLayout;
                i3.S0 = (byte) 49;
                i3.show();
                vy0[] vy0VarArr = {i3};
                i3.I(nwb.h5);
                break;
        }
    }
}
