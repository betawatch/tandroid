// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dt2 extends gt2 {
    public final vg0 h;
    public final je0 n;
    public final /* synthetic */ it2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt2(it2 it2Var, Context context) {
        super(it2Var, context);
        this.r = it2Var;
        byte b = 4;
        cee ceeVar = new cee(context, it2Var.a, 0, false, new xs2(it2Var, b), new ys2(it2Var, (byte) 3), new ys2(it2Var, b), it2Var.K0);
        this.d = ceeVar;
        ceeVar.z1();
        cee ceeVar2 = this.d;
        ceeVar2.j3.r = false;
        ceeVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, an.M(60.0f) + an.n);
        an.F2(this.b);
        this.c.addView(it2Var.y1, tzg.g());
        this.c.addView(this.d, tzg.g());
        this.c.addView(it2Var.A1, tzg.g());
        a aVar = new a(context, it2Var.K0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        qsd.l(this.a, 5, ord.A6, it2Var.K0);
        qsd.l(this.a, 3, ord.t8, it2Var.K0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        qsd.l(this.a, 1, ord.s8, it2Var.K0);
        this.a.setTitle(dm3.l(it2Var.o1));
        this.a.getTitleTextView().setTranslationX(-an.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new sk2(this, (byte) 5));
        je0 je0Var = new je0(it2Var.o1);
        this.n = je0Var;
        vg0 vg0Var = new vg0(getContext());
        this.h = vg0Var;
        vg0Var.setRoundRadius(an.M(9.0f));
        vg0Var.g(it2Var.o1, je0Var);
        this.a.addView(vg0Var, tzg.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, tzg.e(-1, 56, 48));
        this.c.addView(it2Var.w1, tzg.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 y = this.a.y();
        y.setGlassMode(true);
        y.setTranslationX(-an.M(7.0f));
        y.a(3, R.drawable.outline_header_search);
        if (yg2.N(it2Var.o1)) {
            y.a(2, R.drawable.msg_download_settings);
        }
        z71 z71Var = new z71(it2Var.K0, getContext(), true);
        z71Var.f();
        if (yg2.w(27, it2Var.o1)) {
            hr2 hr2Var = new hr2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) qo6.M0(2131751912, null));
            spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
            z71Var.setText(spannableStringBuilder);
        } else {
            z71Var.setText(qo6.M0(2131747396, null));
        }
        it2Var.q1 = z71Var;
        z71Var.setOnClickListener(new t91(this, (byte) 22));
        this.c.addView(z71Var, tzg.f(48.0f, -1, 80, an.M(12.0f), 0, an.M(12.0f), an.M(12.0f) + an.n));
        a();
    }

    @Override // gt2
    public final float b() {
        return ttg.a(this.r.k1.e) * super.b();
    }

    @Override // gt2
    public final void c() {
        super.c();
        this.r.w1.setTranslationY(Math.max(an.M(8.0f) + an.m, b() + an.M(4.0f)));
    }
}
