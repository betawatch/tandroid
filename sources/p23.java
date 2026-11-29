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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p23 extends nz0 {
    public final FrameLayout S1;
    public final c61 T1;
    public final c61 U1;
    public final ArrayList V1;
    public final HashSet W1;
    public boolean X1;
    public ncc Y1;

    public p23(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new f73());
        ArrayList arrayList = new ArrayList();
        this.V1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.W1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        L(brb.h5);
        final byte b = 0;
        this.s = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        final byte b2 = 1;
        LinearLayout m = ht2.m(activity, 1);
        frameLayout.addView(m, dve.e(-1, -1, op7.D1));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.ic_close_white);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, dve.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        s1f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: o23
            public final /* synthetic */ p23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                p23 p23Var = this.b;
                switch (b3) {
                    case 0:
                        p23Var.dismiss();
                        break;
                    case 1:
                        p23Var.Z0(false);
                        break;
                    default:
                        p23Var.Z0(true);
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int L = hm.L(80.0f);
        int i = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i, this.J0));
        wrb M = asb.M(i);
        wqb wqbVar = this.J0;
        frameLayout2.setBackground(K);
        asb.j(frameLayout2, K, M, null, wqbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.filled_calls_users);
        frameLayout2.addView(imageView2, dve.e(56, 56, 17));
        m.addView(frameLayout2, dve.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = brb.G6;
        n86 a = k3f.a(activity, 20.0f, i2, true, this.J0);
        a.setText(nd6.M0(2131749205, null));
        a.setGravity(17);
        m.addView(a, dve.t(-1, -2, 1, 2, 0, 2, 4));
        n86 a2 = k3f.a(activity, 14.0f, i2, false, this.J0);
        a2.setText(hm.S2(nd6.M0(2131749206, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ei5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, dve.t(-1, -2, 1, 2, 0, 2, 23));
        ncc nccVar = this.Y1;
        if (nccVar != null) {
            nccVar.O(false);
        }
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        this.n1.setOnItemClickListener(new uh2(this, (byte) 8));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = ht2.m(activity, 0);
        m2.setPadding(hm.L(14.0f) + this.u0, hm.L(14.0f), hm.L(14.0f) + this.u0, hm.L(14.0f));
        frameLayout3.addView(m2, dve.e(-1, -2, 87));
        c61 c61Var = new c61(this.J0, activity, true);
        this.T1 = c61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new do2(R.drawable.profile_phone, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) nd6.M0(2131749203, null));
        c61Var.i(spannableStringBuilder, false, true);
        m2.addView(c61Var, dve.q(-1, 48, 1.0f, op7.D1, 0, 0, 6, 0));
        c61Var.setOnClickListener(new View.OnClickListener(this) { // from class: o23
            public final /* synthetic */ p23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                p23 p23Var = this.b;
                switch (b3) {
                    case 0:
                        p23Var.dismiss();
                        break;
                    case 1:
                        p23Var.Z0(false);
                        break;
                    default:
                        p23Var.Z0(true);
                        break;
                }
            }
        });
        c61 c61Var2 = new c61(this.J0, activity, true);
        this.U1 = c61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new do2(R.drawable.profile_video, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131749204, null));
        c61Var2.i(spannableStringBuilder2, false, true);
        m2.addView(c61Var2, dve.q(-1, 48, 1.0f, op7.D1, 6, 0, 0, 0));
        final byte b3 = 2;
        c61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: o23
            public final /* synthetic */ p23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                p23 p23Var = this.b;
                switch (b32) {
                    case 0:
                        p23Var.dismiss();
                        break;
                    case 1:
                        p23Var.Z0(false);
                        break;
                    default:
                        p23Var.Z0(true);
                        break;
                }
            }
        });
        this.b.addView(frameLayout3, dve.e(-1, -2, 87));
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, hm.L(76.0f));
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new q92(this, (byte) 14), this.J0);
        this.Y1 = nccVar;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return nd6.M0(2131749205, null);
    }

    public final void Z0(boolean z) {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        c61 c61Var = z ? this.U1 : this.T1;
        c61Var.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.W1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new sj1((Object) this, (Object) c61Var, z, (Object) hashSet, (byte) 3));
    }
}
