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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g53 extends k01 {
    public final FrameLayout R1;
    public final f71 S1;
    public final f71 T1;
    public final ArrayList U1;
    public final HashSet V1;
    public boolean W1;
    public ksc X1;

    public g53(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new y93());
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.V1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        G(j6c.b5);
        final byte b = 0;
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.R1 = frameLayout;
        final byte b2 = 1;
        LinearLayout m = nk4.m(activity, 1);
        frameLayout.addView(m, zdf.e(-1, -1, v18.D1));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.ic_close_white);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, zdf.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        nkf.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: f53
            public final /* synthetic */ g53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                g53 g53Var = this.b;
                switch (b3) {
                    case 0:
                        g53Var.dismiss();
                        break;
                    case 1:
                        g53Var.T0(false);
                        break;
                    default:
                        g53Var.T0(true);
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = cm.M(80.0f);
        int i = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i, this.K0));
        i7c M2 = m7c.M(i);
        f6c f6cVar = this.K0;
        frameLayout2.setBackground(H);
        m7c.j(frameLayout2, H, M2, null, f6cVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.filled_calls_users);
        frameLayout2.addView(imageView2, zdf.e(56, 56, 17));
        m.addView(frameLayout2, zdf.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = j6c.A6;
        mi6 a = ymf.a(activity, 20.0f, i2, true, this.K0);
        a.setText(on6.M0(2131749168, null));
        a.setGravity(17);
        m.addView(a, zdf.t(-1, -2, 1, 2, 0, 2, 4));
        mi6 a2 = ymf.a(activity, 14.0f, i2, false, this.K0);
        a2.setText(cm.V2(on6.M0(2131749169, null)));
        a2.setGravity(17);
        a2.setMaxWidth(pr5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, zdf.t(-1, -2, 1, 2, 0, 2, 23));
        ksc kscVar = this.X1;
        if (kscVar != null) {
            kscVar.O(false);
        }
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        this.m1.setOnItemClickListener(new lz2(this, (byte) 4));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = nk4.m(activity, 0);
        m2.setPadding(cm.M(14.0f) + this.v0, cm.M(14.0f), cm.M(14.0f) + this.v0, cm.M(14.0f));
        frameLayout3.addView(m2, zdf.e(-1, -2, 87));
        f71 f71Var = new f71(this.K0, activity, true);
        this.S1 = f71Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new mq2(R.drawable.profile_phone, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) on6.M0(2131749166, null));
        f71Var.i(spannableStringBuilder, false, true);
        m2.addView(f71Var, zdf.q(-1, 48, 1.0f, v18.D1, 0, 0, 6, 0));
        f71Var.setOnClickListener(new View.OnClickListener(this) { // from class: f53
            public final /* synthetic */ g53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                g53 g53Var = this.b;
                switch (b3) {
                    case 0:
                        g53Var.dismiss();
                        break;
                    case 1:
                        g53Var.T0(false);
                        break;
                    default:
                        g53Var.T0(true);
                        break;
                }
            }
        });
        f71 f71Var2 = new f71(this.K0, activity, true);
        this.T1 = f71Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new mq2(R.drawable.profile_video, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) on6.M0(2131749167, null));
        f71Var2.i(spannableStringBuilder2, false, true);
        m2.addView(f71Var2, zdf.q(-1, 48, 1.0f, v18.D1, 6, 0, 0, 0));
        final byte b3 = 2;
        f71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: f53
            public final /* synthetic */ g53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                g53 g53Var = this.b;
                switch (b32) {
                    case 0:
                        g53Var.dismiss();
                        break;
                    case 1:
                        g53Var.T0(false);
                        break;
                    default:
                        g53Var.T0(true);
                        break;
                }
            }
        });
        this.b.addView(frameLayout3, zdf.e(-1, -2, 87));
        bn9 bn9Var = this.m1;
        int i3 = this.v0;
        bn9Var.setPadding(i3, 0, i3, cm.M(76.0f));
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new ob2(this, (byte) 14), this.K0);
        this.X1 = kscVar;
        return kscVar;
    }

    @Override // k01
    public final CharSequence E0() {
        return on6.M0(2131749168, null);
    }

    public final void T0(boolean z) {
        if (this.W1) {
            return;
        }
        this.W1 = true;
        f71 f71Var = z ? this.T1 : this.S1;
        f71Var.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.V1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new al1((Object) this, (Object) f71Var, z, (Object) hashSet, (byte) 3));
    }
}
