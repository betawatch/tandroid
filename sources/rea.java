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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rea extends FrameLayout implements qrb, hq7 {
    public final de0 a;
    public final fx0 b;
    public final he1 c;
    public int d;
    public int e;
    public final /* synthetic */ SessionsActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rea(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        he1 he1Var = new he1();
        this.c = he1Var;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, rwe.d(lq7.E1, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        he1Var.j = false;
        he1Var.n = 1.2f;
        de0Var.setOnClickListener(new g6(this, (byte) 14));
        int i = xrb.G6;
        xrb.w0(null, i, false);
        int i2 = xrb.d6;
        xrb.w0(null, i2, false);
        int i3 = xrb.Fi;
        xrb.w0(null, i3, false);
        xrb.w0(null, i2, false);
        v86 v86Var = new v86(context, null);
        addView(v86Var, rwe.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        v86Var.setGravity(1);
        vsb.X(v86Var, i, null);
        v86Var.setTextSize(1, 15.0f);
        vsb.G(v86Var, xrb.J6, null);
        vsb.C(v86Var, xrb.K6, null);
        String M0 = xd6.M0(2131753874, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            v86Var.setMovementMethod(new dl((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new ecc(xd6.M0(2131753878, null), (pqb) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            v86Var.setMovementMethod(new dl((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new ecc(xd6.M0(2131753868, null), (pqb) null), indexOf3, indexOf4 - 1, 33);
        }
        v86Var.setText(spannableStringBuilder);
        fx0 fx0Var = new fx0((byte) 5, context, this);
        this.b = fx0Var;
        fx0Var.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        fx0Var.setGravity(17);
        fx0Var.setTextSize(1, 14.0f);
        fx0Var.setTypeface(hl.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) xd6.M0(2131748663, null));
        spannableStringBuilder3.setSpan(new gn2(0, getContext().getDrawable(R.drawable.msg_mini_qr)), 0, 1, 0);
        fx0Var.setText(spannableStringBuilder3);
        vsb.X(fx0Var, xrb.Ji, null);
        int M = hl.M(24.0f);
        int w0 = xrb.w0(null, i3, false);
        int w02 = xrb.w0(null, xrb.Hi, false);
        fx0Var.setBackground(xrb.i0(M, M, M, M, w0, w02, w02));
        fx0Var.setOnClickListener(new cr8(this, (byte) 23));
        addView(fx0Var, rwe.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
        a();
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        SessionsActivity sessionsActivity = this.f;
        i = ((e) sessionsActivity).currentAccount;
        TLRPC.TL_messages_stickerSet q0 = qu6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = qu6.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() <= 6) ? null : tL_messages_stickerSet.documents.get(6);
        dkb d = document != null ? yp3.d(document.thumbs, xrb.c7, 0.2f, false) : null;
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            qu6.d0(i2).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
        } else {
            mp5 b = mp5.b(document);
            de0 de0Var = this.a;
            de0Var.o(b, "130_130", "tgs", d, tL_messages_stickerSet);
            de0Var.getImageReceiver().M(2);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        lq7.f(i).b(this, lq7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        lq7.f(i).n(this, lq7.y0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(276.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        try {
            int w0 = xrb.w0(null, xrb.Fi, false);
            int w02 = xrb.w0(null, xrb.Hi, false);
            fx0 fx0Var = this.b;
            if (fx0Var != null && (w0 != this.d || w02 != this.e)) {
                this.d = w0;
                this.e = w02;
                int M = hl.M(24.0f);
                fx0Var.setBackground(xrb.i0(M, M, M, M, w0, w02, w02));
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
