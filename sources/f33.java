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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f33 extends d01 {
    public final FrameLayout R1;
    public final w61 S1;
    public final w61 T1;
    public final ArrayList U1;
    public final HashSet V1;
    public boolean W1;
    public f8f X1;

    public f33(Activity activity, HashSet hashSet) {
        super((Context) activity, (e) null, false, false, (ule) new y73());
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.V1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        F(yle.b5);
        final byte b = 0;
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.R1 = frameLayout;
        final byte b2 = 1;
        LinearLayout m = sh4.m(activity, 1);
        frameLayout.addView(m, euh.e(-1, -1, ex7.D1));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.ic_close_white);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, euh.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        u0i.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: e33
            public final /* synthetic */ f33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                f33 f33Var = this.b;
                switch (b3) {
                    case 0:
                        f33Var.dismiss();
                        break;
                    case 1:
                        f33Var.U0(false);
                        break;
                    default:
                        f33Var.U0(true);
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = nm.M(80.0f);
        int i = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i, this.K0));
        wme M2 = ane.M(i);
        ule uleVar = this.K0;
        frameLayout2.setBackground(I);
        ane.j(frameLayout2, I, M2, null, uleVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.filled_calls_users);
        frameLayout2.addView(imageView2, euh.e(56, 56, 17));
        m.addView(frameLayout2, euh.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = yle.A6;
        od6 a = s3i.a(activity, 20.0f, i2, true, this.K0);
        a.setText(fj6.M0(2131749125, null));
        a.setGravity(17);
        m.addView(a, euh.t(-1, -2, 1, 2, 0, 2, 4));
        od6 a2 = s3i.a(activity, 14.0f, i2, false, this.K0);
        a2.setText(nm.X2(fj6.M0(2131749126, null)));
        a2.setGravity(17);
        a2.setMaxWidth(an5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, euh.t(-1, -2, 1, 2, 0, 2, 23));
        f8f f8fVar = this.X1;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        this.m1.setOnItemClickListener(new ao2(this, (byte) 7));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = sh4.m(activity, 0);
        m2.setPadding(nm.M(14.0f) + this.v0, nm.M(14.0f), nm.M(14.0f) + this.v0, nm.M(14.0f));
        frameLayout3.addView(m2, euh.e(-1, -2, 87));
        w61 w61Var = new w61(this.K0, activity, true);
        this.S1 = w61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new to2(R.drawable.profile_phone, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fj6.M0(2131749123, null));
        w61Var.i(spannableStringBuilder, false, true);
        m2.addView(w61Var, euh.q(-1, 48, 1.0f, ex7.D1, 0, 0, 6, 0));
        w61Var.setOnClickListener(new View.OnClickListener(this) { // from class: e33
            public final /* synthetic */ f33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                f33 f33Var = this.b;
                switch (b3) {
                    case 0:
                        f33Var.dismiss();
                        break;
                    case 1:
                        f33Var.U0(false);
                        break;
                    default:
                        f33Var.U0(true);
                        break;
                }
            }
        });
        w61 w61Var2 = new w61(this.K0, activity, true);
        this.T1 = w61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new to2(R.drawable.profile_video, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) fj6.M0(2131749124, null));
        w61Var2.i(spannableStringBuilder2, false, true);
        m2.addView(w61Var2, euh.q(-1, 48, 1.0f, ex7.D1, 6, 0, 0, 0));
        final byte b3 = 2;
        w61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: e33
            public final /* synthetic */ f33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                f33 f33Var = this.b;
                switch (b32) {
                    case 0:
                        f33Var.dismiss();
                        break;
                    case 1:
                        f33Var.U0(false);
                        break;
                    default:
                        f33Var.U0(true);
                        break;
                }
            }
        });
        this.b.addView(frameLayout3, euh.e(-1, -2, 87));
        ch9 ch9Var = this.m1;
        int i3 = this.v0;
        ch9Var.setPadding(i3, 0, i3, nm.M(76.0f));
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 14), this.K0);
        this.X1 = f8fVar;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(2131749125, null);
    }

    public final void U0(boolean z) {
        if (this.W1) {
            return;
        }
        this.W1 = true;
        w61 w61Var = z ? this.T1 : this.S1;
        w61Var.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.V1);
        kae kaeVar = new kae();
        kaeVar.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(kaeVar, new jk1((Object) this, (Object) w61Var, z, (Object) hashSet, (byte) 3));
    }
}
