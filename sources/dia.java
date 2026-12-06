// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dia extends FrameLayout implements kvb, ut7 {
    public final gf0 a;
    public final iy0 b;
    public final mf1 c;
    public int d;
    public int e;
    public final /* synthetic */ SessionsActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dia(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        mf1 mf1Var = new mf1();
        this.c = mf1Var;
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        addView(gf0Var, n0f.d(yt7.E1, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        mf1Var.j = false;
        mf1Var.n = 1.2f;
        gf0Var.setOnClickListener(new h6(this, (byte) 14));
        int i = svb.G6;
        svb.x0(null, i, false);
        int i2 = svb.d6;
        svb.x0(null, i2, false);
        int i3 = svb.Di;
        svb.x0(null, i3, false);
        svb.x0(null, i2, false);
        db6 db6Var = new db6(context, null);
        addView(db6Var, n0f.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        db6Var.setGravity(1);
        qwb.X(db6Var, i, null);
        db6Var.setTextSize(1, 15.0f);
        qwb.G(db6Var, svb.J6, null);
        qwb.C(db6Var, svb.K6, null);
        String M0 = fg6.M0(2131753874, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            db6Var.setMovementMethod(new ql((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new cgc(fg6.M0(2131753878, null), (jub) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            db6Var.setMovementMethod(new ql((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new cgc(fg6.M0(2131753868, null), (jub) null), indexOf3, indexOf4 - 1, 33);
        }
        db6Var.setText(spannableStringBuilder);
        iy0 iy0Var = new iy0((byte) 6, context, this);
        this.b = iy0Var;
        iy0Var.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        iy0Var.setGravity(17);
        iy0Var.setTextSize(1, 14.0f);
        iy0Var.setTypeface(ul.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) fg6.M0(2131748661, null));
        spannableStringBuilder3.setSpan(new ro2(0, getContext().getDrawable(R.drawable.msg_mini_qr)), 0, 1, 0);
        iy0Var.setText(spannableStringBuilder3);
        qwb.X(iy0Var, svb.Hi, null);
        int M = ul.M(24.0f);
        int x0 = svb.x0(null, i3, false);
        int x02 = svb.x0(null, svb.Fi, false);
        iy0Var.setBackground(svb.i0(M, M, M, M, x0, x02, x02));
        iy0Var.setOnClickListener(new gu8(this, (byte) 24));
        addView(iy0Var, n0f.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
        a();
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        SessionsActivity sessionsActivity = this.f;
        i = ((e) sessionsActivity).currentAccount;
        TLRPC.TL_messages_stickerSet q0 = yw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = yw6.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() <= 6) ? null : tL_messages_stickerSet.documents.get(6);
        xnb d = document != null ? sr3.d(document.thumbs, svb.c7, 0.2f, false) : null;
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            yw6.d0(i2).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
        } else {
            sr5 b = sr5.b(document);
            gf0 gf0Var = this.a;
            gf0Var.o(b, "130_130", "tgs", d, tL_messages_stickerSet);
            gf0Var.getImageReceiver().M(2);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        yt7.f(i).b(this, yt7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        yt7.f(i).n(this, yt7.A0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(276.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        try {
            int x0 = svb.x0(null, svb.Di, false);
            int x02 = svb.x0(null, svb.Fi, false);
            iy0 iy0Var = this.b;
            if (iy0Var != null && (x0 != this.d || x02 != this.e)) {
                this.d = x0;
                this.e = x02;
                int M = ul.M(24.0f);
                iy0Var.setBackground(svb.i0(M, M, M, M, x0, x02, x02));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
