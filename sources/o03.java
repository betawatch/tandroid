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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o03 extends nz0 {
    public final FrameLayout R1;
    public final e61 S1;
    public final e61 T1;
    public final ArrayList U1;
    public final HashSet V1;
    public boolean W1;
    public jgf X1;

    public o03(Activity activity, HashSet hashSet) {
        super((Context) activity, (e) null, false, false, (ave) new e53());
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.V1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        G(eve.b5);
        final byte b = 0;
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.R1 = frameLayout;
        final byte b2 = 1;
        LinearLayout n = vd4.n(activity, 1);
        frameLayout.addView(n, f2i.e(-1, -1, jq7.D1));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.ic_close_white);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, f2i.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        bai.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: n03
            public final /* synthetic */ o03 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                o03 o03Var = this.b;
                switch (b3) {
                    case 0:
                        o03Var.dismiss();
                        break;
                    case 1:
                        o03Var.U0(false);
                        break;
                    default:
                        o03Var.U0(true);
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = pm.M(80.0f);
        int i = eve.xi;
        ShapeDrawable I = eve.I(M, eve.u0(i, this.K0));
        bwe M2 = fwe.M(i);
        ave aveVar = this.K0;
        frameLayout2.setBackground(I);
        fwe.j(frameLayout2, I, M2, null, aveVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.filled_calls_users);
        frameLayout2.addView(imageView2, f2i.e(56, 56, 17));
        n.addView(frameLayout2, f2i.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = eve.A6;
        x76 a = wdi.a(activity, 20.0f, i2, true, this.K0);
        a.setText(md6.M0(2131749125, null));
        a.setGravity(17);
        n.addView(a, f2i.t(-1, -2, 1, 2, 0, 2, 4));
        x76 a2 = wdi.a(activity, 14.0f, i2, false, this.K0);
        a2.setText(pm.X2(md6.M0(2131749126, null)));
        a2.setGravity(17);
        a2.setMaxWidth(yh5.a(a2.getText(), a2.getPaint()));
        n.addView(a2, f2i.t(-1, -2, 1, 2, 0, 2, 23));
        jgf jgfVar = this.X1;
        if (jgfVar != null) {
            jgfVar.O(false);
        }
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        this.m1.setOnItemClickListener(new ql2(this, (byte) 7));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout n2 = vd4.n(activity, 0);
        n2.setPadding(pm.M(14.0f) + this.v0, pm.M(14.0f), pm.M(14.0f) + this.v0, pm.M(14.0f));
        frameLayout3.addView(n2, f2i.e(-1, -2, 87));
        e61 e61Var = new e61(this.K0, activity, true);
        this.S1 = e61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new jm2(R.drawable.profile_phone, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) md6.M0(2131749123, null));
        e61Var.i(spannableStringBuilder, false, true);
        n2.addView(e61Var, f2i.q(-1, 48, 1.0f, jq7.D1, 0, 0, 6, 0));
        e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: n03
            public final /* synthetic */ o03 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                o03 o03Var = this.b;
                switch (b3) {
                    case 0:
                        o03Var.dismiss();
                        break;
                    case 1:
                        o03Var.U0(false);
                        break;
                    default:
                        o03Var.U0(true);
                        break;
                }
            }
        });
        e61 e61Var2 = new e61(this.K0, activity, true);
        this.T1 = e61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new jm2(R.drawable.profile_video, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) md6.M0(2131749124, null));
        e61Var2.i(spannableStringBuilder2, false, true);
        n2.addView(e61Var2, f2i.q(-1, 48, 1.0f, jq7.D1, 6, 0, 0, 0));
        final byte b3 = 2;
        e61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: n03
            public final /* synthetic */ o03 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                o03 o03Var = this.b;
                switch (b32) {
                    case 0:
                        o03Var.dismiss();
                        break;
                    case 1:
                        o03Var.U0(false);
                        break;
                    default:
                        o03Var.U0(true);
                        break;
                }
            }
        });
        this.b.addView(frameLayout3, f2i.e(-1, -2, 87));
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, 0, i3, pm.M(76.0f));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new i82(this, (byte) 14), this.K0);
        this.X1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131749125, null);
    }

    public final void U0(boolean z) {
        if (this.W1) {
            return;
        }
        this.W1 = true;
        e61 e61Var = z ? this.T1 : this.S1;
        e61Var.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.V1);
        tje tjeVar = new tje();
        tjeVar.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(tjeVar, new mj1((Object) this, (Object) e61Var, z, (Object) hashSet, (byte) 3));
    }
}
