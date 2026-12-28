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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eja extends FrameLayout implements tie, uv7 {
    public final cg0 a;
    public final vy0 b;
    public final uf1 c;
    public int d;
    public int e;
    public final /* synthetic */ SessionsActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eja(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        uf1 uf1Var = new uf1();
        this.c = uf1Var;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, nqh.d(yv7.E1, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        byte b = 0;
        uf1Var.j = false;
        uf1Var.n = 1.2f;
        cg0Var.setOnClickListener(new g6(this, (byte) 16));
        int i = aje.A6;
        aje.v0(null, i, false);
        int i2 = aje.X5;
        aje.v0(null, i2, false);
        int i3 = aje.xi;
        aje.v0(null, i3, false);
        aje.v0(null, i2, false);
        kd6 kd6Var = new kd6(context, null);
        addView(kd6Var, nqh.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        kd6Var.setGravity(1);
        cke.X(kd6Var, i, null);
        kd6Var.setTextSize(1, 15.0f);
        cke.G(kd6Var, aje.D6, null);
        cke.C(kd6Var, aje.E6, null);
        String M0 = ki6.M0(2131753843, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            kd6Var.setMovementMethod(new jm((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new h3f(ki6.M0(2131753847, null), (she) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            kd6Var.setMovementMethod(new jm((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new h3f(ki6.M0(2131753837, null), (she) null), indexOf3, indexOf4 - 1, 33);
        }
        kd6Var.setText(spannableStringBuilder);
        vy0 vy0Var = new vy0((byte) 6, context, this);
        this.b = vy0Var;
        vy0Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        vy0Var.setGravity(17);
        vy0Var.setTextSize(1, 14.0f);
        vy0Var.setTypeface(nm.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) ki6.M0(2131748556, null));
        spannableStringBuilder3.setSpan(new so2(0, getContext().getDrawable(R.drawable.msg_mini_qr)), 0, 1, 0);
        vy0Var.setText(spannableStringBuilder3);
        cke.X(vy0Var, aje.Bi, null);
        int M = nm.M(24.0f);
        int v0 = aje.v0(null, i3, false);
        int v02 = aje.v0(null, aje.zi, false);
        vy0Var.setBackground(aje.h0(M, M, M, M, v0, v02, v02));
        vy0Var.setOnClickListener(new dja(this, b));
        addView(vy0Var, nqh.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
        a();
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        SessionsActivity sessionsActivity = this.f;
        i = ((e) sessionsActivity).currentAccount;
        TLRPC.TL_messages_stickerSet r0 = sy6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            r0 = sy6.e0(i3).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        TLRPC.Document document = (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() <= 6) ? null : tL_messages_stickerSet.documents.get(6);
        lob d = document != null ? at3.d(document.thumbs, aje.W6, 0.2f, false) : null;
        if (d != null) {
            d.d = 512;
            d.e = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            sy6.e0(i2).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
        } else {
            yt5 b = yt5.b(document);
            cg0 cg0Var = this.a;
            cg0Var.o(b, "130_130", "tgs", d, tL_messages_stickerSet);
            cg0Var.getImageReceiver().L(2);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        yv7.f(i).b(this, yv7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        yv7.f(i).n(this, yv7.A0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(276.0f), TLObject.FLAG_30));
    }

    @Override // tie
    public final void updateColors() {
        try {
            int v0 = aje.v0(null, aje.xi, false);
            int v02 = aje.v0(null, aje.zi, false);
            vy0 vy0Var = this.b;
            if (vy0Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = nm.M(24.0f);
                vy0Var.setBackground(aje.h0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
