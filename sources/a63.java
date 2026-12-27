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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a63 extends e11 {
    public final FrameLayout R1;
    public final y71 S1;
    public final y71 T1;
    public final ArrayList U1;
    public final HashSet V1;
    public boolean W1;
    public kce X1;

    public a63(Activity activity, HashSet hashSet) {
        super((Context) activity, (e) null, false, false, (bqd) new ta3());
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.V1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        G(fqd.b5);
        final byte b = 0;
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.R1 = frameLayout;
        final byte b2 = 1;
        LinearLayout m = jl4.m(activity, 1);
        frameLayout.addView(m, hyg.e(-1, -1, q28.D1));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.ic_close_white);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, hyg.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        y4h.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: z53
            public final /* synthetic */ a63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                a63 a63Var = this.b;
                switch (b3) {
                    case 0:
                        a63Var.dismiss();
                        break;
                    case 1:
                        a63Var.U0(false);
                        break;
                    default:
                        a63Var.U0(true);
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = an.M(80.0f);
        int i = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.u0(i, this.K0));
        drd M2 = hrd.M(i);
        bqd bqdVar = this.K0;
        frameLayout2.setBackground(I);
        hrd.j(frameLayout2, I, M2, null, bqdVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.filled_calls_users);
        frameLayout2.addView(imageView2, hyg.e(56, 56, 17));
        m.addView(frameLayout2, hyg.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = fqd.A6;
        nj6 a = q7h.a(activity, 20.0f, i2, true, this.K0);
        a.setText(oo6.M0(2131749125, null));
        a.setGravity(17);
        m.addView(a, hyg.t(-1, -2, 1, 2, 0, 2, 4));
        nj6 a2 = q7h.a(activity, 14.0f, i2, false, this.K0);
        a2.setText(an.X2(oo6.M0(2131749126, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ls5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, hyg.t(-1, -2, 1, 2, 0, 2, 23));
        kce kceVar = this.X1;
        if (kceVar != null) {
            kceVar.O(false);
        }
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        this.m1.setOnItemClickListener(new nq2(this, (byte) 7));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = jl4.m(activity, 0);
        m2.setPadding(an.M(14.0f) + this.v0, an.M(14.0f), an.M(14.0f) + this.v0, an.M(14.0f));
        frameLayout3.addView(m2, hyg.e(-1, -2, 87));
        y71 y71Var = new y71(this.K0, activity, true);
        this.S1 = y71Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new gr2(R.drawable.profile_phone, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) oo6.M0(2131749123, null));
        y71Var.i(spannableStringBuilder, false, true);
        m2.addView(y71Var, hyg.q(-1, 48, 1.0f, q28.D1, 0, 0, 6, 0));
        y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: z53
            public final /* synthetic */ a63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                a63 a63Var = this.b;
                switch (b3) {
                    case 0:
                        a63Var.dismiss();
                        break;
                    case 1:
                        a63Var.U0(false);
                        break;
                    default:
                        a63Var.U0(true);
                        break;
                }
            }
        });
        y71 y71Var2 = new y71(this.K0, activity, true);
        this.T1 = y71Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new gr2(R.drawable.profile_video, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) oo6.M0(2131749124, null));
        y71Var2.i(spannableStringBuilder2, false, true);
        m2.addView(y71Var2, hyg.q(-1, 48, 1.0f, q28.D1, 6, 0, 0, 0));
        final byte b3 = 2;
        y71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: z53
            public final /* synthetic */ a63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                a63 a63Var = this.b;
                switch (b32) {
                    case 0:
                        a63Var.dismiss();
                        break;
                    case 1:
                        a63Var.U0(false);
                        break;
                    default:
                        a63Var.U0(true);
                        break;
                }
            }
        });
        this.b.addView(frameLayout3, hyg.e(-1, -2, 87));
        pn9 pn9Var = this.m1;
        int i3 = this.v0;
        pn9Var.setPadding(i3, 0, i3, an.M(76.0f));
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new gc2(this, (byte) 14), this.K0);
        this.X1 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131749125, null);
    }

    public final void U0(boolean z) {
        if (this.W1) {
            return;
        }
        this.W1 = true;
        y71 y71Var = z ? this.T1 : this.S1;
        y71Var.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.V1);
        fed fedVar = new fed();
        fedVar.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(fedVar, new sl1((Object) this, (Object) y71Var, z, (Object) hashSet, (byte) 3));
    }
}
