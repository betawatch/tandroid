// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class caa extends FrameLayout implements xue, fq7 {
    public final vf0 a;
    public final fy0 b;
    public final af1 c;
    public int d;
    public int e;
    public final /* synthetic */ SessionsActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public caa(SessionsActivity sessionsActivity, Context context) {
        super(context);
        int i;
        this.f = sessionsActivity;
        af1 af1Var = new af1();
        this.c = af1Var;
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        addView(vf0Var, f2i.d(jq7.E1, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        byte b = 0;
        af1Var.j = false;
        af1Var.n = 1.2f;
        vf0Var.setOnClickListener(new i6(this, (byte) 17));
        int i2 = eve.A6;
        eve.v0(null, i2, false);
        int i3 = eve.X5;
        eve.v0(null, i3, false);
        int i4 = eve.xi;
        eve.v0(null, i4, false);
        eve.v0(null, i3, false);
        x76 x76Var = new x76(context, null);
        addView(x76Var, f2i.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        x76Var.setGravity(1);
        fwe.X(x76Var, i2, null);
        x76Var.setTextSize(1, 15.0f);
        fwe.G(x76Var, eve.D6, null);
        fwe.C(x76Var, eve.E6, null);
        String M0 = md6.M0(2131753843, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i5 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i5);
        if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
            i = 1;
        } else {
            i = 1;
            x76Var.setMovementMethod(new lm((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new dff(md6.M0(2131753847, null), (ute) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i6 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i6);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            x76Var.setMovementMethod(new lm((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i6, (CharSequence) "");
            spannableStringBuilder.setSpan(new dff(md6.M0(2131753837, null), (ute) null), indexOf3, indexOf4 - 1, 33);
        }
        x76Var.setText(spannableStringBuilder);
        fy0 fy0Var = new fy0((byte) 6, context, this);
        this.b = fy0Var;
        fy0Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        fy0Var.setGravity(17);
        fy0Var.setTextSize(i, 14.0f);
        fy0Var.setTypeface(pm.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) md6.M0(2131748553, null));
        spannableStringBuilder3.setSpan(new jm2(0, getContext().getDrawable(R.drawable.msg_mini_qr)), 0, 1, 0);
        fy0Var.setText(spannableStringBuilder3);
        fwe.X(fy0Var, eve.Bi, null);
        int M = pm.M(24.0f);
        int v0 = eve.v0(null, i4, false);
        int v02 = eve.v0(null, eve.zi, false);
        fy0Var.setBackground(eve.h0(M, M, M, M, v0, v02, v02));
        fy0Var.setOnClickListener(new baa(this, b));
        addView(fy0Var, f2i.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
        a();
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        SessionsActivity sessionsActivity = this.f;
        i = ((e) sessionsActivity).currentAccount;
        jpd r0 = ut6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            r0 = ut6.e0(i3).p0("tg_placeholders_android");
        }
        jpd jpdVar = r0;
        dsb dsbVar = (jpdVar == null || jpdVar.documents.size() <= 6) ? null : jpdVar.documents.get(6);
        aeb f = dsbVar != null ? iuh.f(dsbVar.thumbs, eve.W6, 0.2f, false) : null;
        if (f != null) {
            f.d = 512;
            f.e = 512;
        }
        if (dsbVar == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            ut6.e0(i2).f1("tg_placeholders_android", false, jpdVar == null);
        } else {
            vo5 b = vo5.b(dsbVar);
            vf0 vf0Var = this.a;
            vf0Var.n(b, "130_130", "tgs", f, jpdVar);
            vf0Var.getImageReceiver().L(2);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        jq7.f(i).b(this, jq7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        jq7.f(i).n(this, jq7.A0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(276.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        try {
            int v0 = eve.v0(null, eve.xi, false);
            int v02 = eve.v0(null, eve.zi, false);
            fy0 fy0Var = this.b;
            if (fy0Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = pm.M(24.0f);
                fy0Var.setBackground(eve.h0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
