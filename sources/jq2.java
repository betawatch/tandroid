// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jq2 extends mq2 {
    public final bf0 h;
    public final pc0 n;
    public final /* synthetic */ oq2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq2(oq2 oq2Var, Context context) {
        super(oq2Var, context);
        this.r = oq2Var;
        byte b = 4;
        fhc fhcVar = new fhc(context, oq2Var.a, 0, false, new cq2(oq2Var, b), new dq2(oq2Var, (byte) 3), new dq2(oq2Var, b), oq2Var.H0);
        this.d = fhcVar;
        fhcVar.x1();
        fhc fhcVar2 = this.d;
        fhcVar2.g3.r = false;
        fhcVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, pl.M(60.0f) + pl.n);
        pl.D2(this.b);
        this.c.addView(oq2Var.v1, j0f.g());
        this.c.addView(this.d, j0f.g());
        this.c.addView(oq2Var.x1, j0f.g());
        a aVar = new a(context, oq2Var.H0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        jwb.l(this.a, 5, lvb.G6, oq2Var.H0);
        jwb.l(this.a, 3, lvb.z8, oq2Var.H0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        jwb.l(this.a, 1, lvb.y8, oq2Var.H0);
        this.a.setTitle(uh3.l(oq2Var.l1));
        this.a.getTitleTextView().setTranslationX(-pl.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new fp2(this, b));
        pc0 pc0Var = new pc0(oq2Var.l1);
        this.n = pc0Var;
        bf0 bf0Var = new bf0(getContext());
        this.h = bf0Var;
        bf0Var.setRoundRadius(pl.M(9.0f));
        bf0Var.g(oq2Var.l1, pc0Var);
        this.a.addView(bf0Var, j0f.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, j0f.e(-1, 56, 48));
        this.c.addView(oq2Var.t1, j0f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        r6 w = this.a.w();
        w.setGlassMode(true);
        w.setTranslationX(-pl.M(7.0f));
        w.a(3, R.drawable.outline_header_search);
        if (ne2.N(oq2Var.l1)) {
            w.a(2, R.drawable.msg_download_settings);
        }
        b61 b61Var = new b61(oq2Var.H0, getContext(), true);
        b61Var.f();
        if (ne2.w(27, oq2Var.l1)) {
            no2 no2Var = new no2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) ag6.M0(2131751946, null));
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            b61Var.setText(spannableStringBuilder);
        } else {
            b61Var.setText(ag6.M0(2131747505, null));
        }
        oq2Var.n1 = b61Var;
        b61Var.setOnClickListener(new s91(this, (byte) 20));
        this.c.addView(b61Var, j0f.f(48.0f, -1, 80, pl.M(12.0f), 0, pl.M(12.0f), pl.M(12.0f) + pl.n));
        a();
    }

    @Override // mq2
    public final float b() {
        return kte.a(this.r.h1.e) * super.b();
    }

    @Override // mq2
    public final void c() {
        super.c();
        this.r.t1.setTranslationY(Math.max(pl.M(8.0f) + pl.m, b() + pl.M(4.0f)));
    }
}
