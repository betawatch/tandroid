// default package

import android.app.Activity;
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
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c43 extends wz0 {
    public final FrameLayout O1;
    public final o61 P1;
    public final o61 Q1;
    public final ArrayList R1;
    public final HashSet S1;
    public boolean T1;
    public vjc U1;

    public c43(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new s83());
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.S1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        I(gyb.b5);
        final byte b = 0;
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.O1 = frameLayout;
        final byte b2 = 1;
        LinearLayout k = zu2.k(activity, 1);
        frameLayout.addView(k, l3f.e(-1, -1, uv7.D1));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.ic_close_white);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, l3f.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        v9f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: b43
            public final /* synthetic */ c43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                c43 c43Var = this.b;
                switch (b3) {
                    case 0:
                        c43Var.dismiss();
                        break;
                    case 1:
                        c43Var.T0(false);
                        break;
                    default:
                        c43Var.T0(true);
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i = gyb.xi;
        ShapeDrawable H = gyb.H(M, gyb.u0(i, this.H0));
        ezb M2 = izb.M(i);
        cyb cybVar = this.H0;
        frameLayout2.setBackground(H);
        izb.j(frameLayout2, H, M2, null, cybVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.filled_calls_users);
        frameLayout2.addView(imageView2, l3f.e(56, 56, 17));
        k.addView(frameLayout2, l3f.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = gyb.A6;
        id6 a = obf.a(activity, 20.0f, i2, true, this.H0);
        a.setText(ki6.M0(2131749204, null));
        a.setGravity(17);
        k.addView(a, l3f.t(-1, -2, 1, 2, 0, 2, 4));
        id6 a2 = obf.a(activity, 14.0f, i2, false, this.H0);
        a2.setText(bm.V2(ki6.M0(2131749205, null)));
        a2.setGravity(17);
        a2.setMaxWidth(xm5.a(a2.getText(), a2.getPaint()));
        k.addView(a2, l3f.t(-1, -2, 1, 2, 0, 2, 23));
        vjc vjcVar = this.U1;
        if (vjcVar != null) {
            vjcVar.O(false);
        }
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        this.j1.setOnItemClickListener(new ow2(this, (byte) 5));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout k2 = zu2.k(activity, 0);
        k2.setPadding(bm.M(14.0f) + this.s0, bm.M(14.0f), bm.M(14.0f) + this.s0, bm.M(14.0f));
        frameLayout3.addView(k2, l3f.e(-1, -2, 87));
        o61 o61Var = new o61(this.H0, activity, true);
        this.P1 = o61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new ip2(R.drawable.profile_phone, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131749202, null));
        o61Var.i(spannableStringBuilder, false, true);
        k2.addView(o61Var, l3f.q(-1, 48, 1.0f, uv7.D1, 0, 0, 6, 0));
        o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: b43
            public final /* synthetic */ c43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                c43 c43Var = this.b;
                switch (b3) {
                    case 0:
                        c43Var.dismiss();
                        break;
                    case 1:
                        c43Var.T0(false);
                        break;
                    default:
                        c43Var.T0(true);
                        break;
                }
            }
        });
        o61 o61Var2 = new o61(this.H0, activity, true);
        this.Q1 = o61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new ip2(R.drawable.profile_video, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131749203, null));
        o61Var2.i(spannableStringBuilder2, false, true);
        k2.addView(o61Var2, l3f.q(-1, 48, 1.0f, uv7.D1, 6, 0, 0, 0));
        final byte b3 = 2;
        o61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: b43
            public final /* synthetic */ c43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                c43 c43Var = this.b;
                switch (b32) {
                    case 0:
                        c43Var.dismiss();
                        break;
                    case 1:
                        c43Var.T0(false);
                        break;
                    default:
                        c43Var.T0(true);
                        break;
                }
            }
        });
        this.b.addView(frameLayout3, l3f.e(-1, -2, 87));
        gg9 gg9Var = this.j1;
        int i3 = this.s0;
        gg9Var.setPadding(i3, 0, i3, bm.M(76.0f));
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 14), this.H0);
        this.U1 = vjcVar;
        return vjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ki6.M0(2131749204, null);
    }

    public final void T0(boolean z) {
        if (this.T1) {
            return;
        }
        this.T1 = true;
        o61 o61Var = z ? this.Q1 : this.P1;
        o61Var.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.S1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new ek1((Object) this, (Object) o61Var, z, (Object) hashSet, (byte) 3));
    }
}
