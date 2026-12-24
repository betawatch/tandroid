// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j63 extends k11 {
    public final FrameLayout R1;
    public final f81 S1;
    public final f81 T1;
    public final ArrayList U1;
    public final HashSet V1;
    public boolean W1;
    public suc X1;

    public j63(Activity activity, HashSet hashSet) {
        super((Context) activity, (e) null, false, false, (h8c) new cb3());
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.V1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        H(l8c.b5);
        final byte b = 0;
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.R1 = frameLayout;
        final byte b2 = 1;
        LinearLayout m = rl4.m(activity, 1);
        frameLayout.addView(m, mgf.e(-1, -1, j38.D1));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.ic_close_white);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, mgf.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        anf.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: i63
            public final /* synthetic */ j63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                j63 j63Var = this.b;
                switch (b3) {
                    case 0:
                        j63Var.dismiss();
                        break;
                    case 1:
                        j63Var.U0(false);
                        break;
                    default:
                        j63Var.U0(true);
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = cn.M(80.0f);
        int i = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.u0(i, this.K0));
        j9c M2 = n9c.M(i);
        h8c h8cVar = this.K0;
        frameLayout2.setBackground(I);
        n9c.j(frameLayout2, I, M2, null, h8cVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.filled_calls_users);
        frameLayout2.addView(imageView2, mgf.e(56, 56, 17));
        m.addView(frameLayout2, mgf.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = l8c.A6;
        vj6 a = lpf.a(activity, 20.0f, i2, true, this.K0);
        a.setText(xo6.M0(2131749122, null));
        a.setGravity(17);
        m.addView(a, mgf.t(-1, -2, 1, 2, 0, 2, 4));
        vj6 a2 = lpf.a(activity, 14.0f, i2, false, this.K0);
        a2.setText(cn.W2(xo6.M0(2131749123, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ws5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, mgf.t(-1, -2, 1, 2, 0, 2, 23));
        suc sucVar = this.X1;
        if (sucVar != null) {
            sucVar.O(false);
        }
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        this.m1.setOnItemClickListener(new wq2(this, (byte) 7));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = rl4.m(activity, 0);
        m2.setPadding(cn.M(14.0f) + this.v0, cn.M(14.0f), cn.M(14.0f) + this.v0, cn.M(14.0f));
        frameLayout3.addView(m2, mgf.e(-1, -2, 87));
        f81 f81Var = new f81(this.K0, activity, true);
        this.S1 = f81Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new pr2(R.drawable.profile_phone, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xo6.M0(2131749120, null));
        f81Var.i(spannableStringBuilder, false, true);
        m2.addView(f81Var, mgf.q(-1, 48, 1.0f, j38.D1, 0, 0, 6, 0));
        f81Var.setOnClickListener(new View.OnClickListener(this) { // from class: i63
            public final /* synthetic */ j63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                j63 j63Var = this.b;
                switch (b3) {
                    case 0:
                        j63Var.dismiss();
                        break;
                    case 1:
                        j63Var.U0(false);
                        break;
                    default:
                        j63Var.U0(true);
                        break;
                }
            }
        });
        f81 f81Var2 = new f81(this.K0, activity, true);
        this.T1 = f81Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new pr2(R.drawable.profile_video, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) xo6.M0(2131749121, null));
        f81Var2.i(spannableStringBuilder2, false, true);
        m2.addView(f81Var2, mgf.q(-1, 48, 1.0f, j38.D1, 6, 0, 0, 0));
        final byte b3 = 2;
        f81Var2.setOnClickListener(new View.OnClickListener(this) { // from class: i63
            public final /* synthetic */ j63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                j63 j63Var = this.b;
                switch (b32) {
                    case 0:
                        j63Var.dismiss();
                        break;
                    case 1:
                        j63Var.U0(false);
                        break;
                    default:
                        j63Var.U0(true);
                        break;
                }
            }
        });
        this.b.addView(frameLayout3, mgf.e(-1, -2, 87));
        uo9 uo9Var = this.m1;
        int i3 = this.v0;
        uo9Var.setPadding(i3, 0, i3, cn.M(76.0f));
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, true, new pc2(this, (byte) 14), this.K0);
        this.X1 = sucVar;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        return xo6.M0(2131749122, null);
    }

    public final void U0(boolean z) {
        if (this.W1) {
            return;
        }
        this.W1 = true;
        f81 f81Var = z ? this.T1 : this.S1;
        f81Var.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.V1);
        TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
        tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_createConferenceCall, new zl1((Object) this, (Object) f81Var, z, (Object) hashSet, (byte) 3));
    }
}
