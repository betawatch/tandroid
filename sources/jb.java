// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jb extends FrameLayout implements xsb {
    public final ne0 a;
    public final era b;
    public final era c;
    public final bc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final qh2 r;
    public int s;

    public jb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = dgc.t0;
        this.d = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(24.0f));
        boolean z2 = ue6.a0;
        addView(ne0Var, vxe.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            qh2 qh2Var = new qh2(21, null, context);
            this.r = qh2Var;
            qh2Var.b(-1, etb.d6, etb.k7);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ue6.a0;
            addView(qh2Var, vxe.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        era eraVar = new era(context);
        this.b = eraVar;
        cub.W(eraVar, etb.G6, null);
        eraVar.setTextSize(17);
        eraVar.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z4 = ue6.a0;
        addView(eraVar, vxe.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        era eraVar2 = new era(context);
        this.c = eraVar2;
        eraVar2.setTextSize(14);
        int i2 = etb.y6;
        cub.W(eraVar2, i2, null);
        eraVar2.setLinkTextColor(etb.w0(null, etb.J6, false));
        eraVar2.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z5 = ue6.a0;
        addView(eraVar2, vxe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = etb.i6;
        rf0 f0 = etb.f0(etb.w0(null, i3, false), 1, -1);
        ytb M = cub.M(i3);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, M, null);
        cub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = ue6.a0;
        addView(imageView, vxe.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = m00.k(new StringBuilder(), fg7.s1(this.n).N2, "/");
        this.f = chat;
        bc0 bc0Var = this.d;
        bc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + ae2.K(chat, false));
        spannableStringBuilder.setSpan(new ldc("", (wrb) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, bc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public era getNameTextView() {
        return this.b;
    }

    public era getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = etb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + etb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            TLRPC.Chat chat = this.f;
            if (chat != null) {
                this.d.p(chat);
                this.a.invalidate();
            }
        }
        era eraVar = this.c;
        if (eraVar != null) {
            eraVar.setLinkTextColor(etb.w0(null, etb.J6, false));
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
