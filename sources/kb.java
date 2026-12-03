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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kb extends FrameLayout implements otb {
    public final af0 a;
    public final tra b;
    public final tra c;
    public final oc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final di2 r;
    public int s;

    public kb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = xgc.t0;
        this.d = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(24.0f));
        boolean z2 = of6.a0;
        addView(af0Var, sye.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            di2 di2Var = new di2(21, null, context);
            this.r = di2Var;
            di2Var.b(-1, wtb.d6, wtb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            boolean z3 = of6.a0;
            addView(di2Var, sye.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        tra traVar = new tra(context);
        this.b = traVar;
        uub.W(traVar, wtb.G6, null);
        traVar.setTextSize(17);
        traVar.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z4 = of6.a0;
        addView(traVar, sye.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        tra traVar2 = new tra(context);
        this.c = traVar2;
        traVar2.setTextSize(14);
        int i2 = wtb.y6;
        uub.W(traVar2, i2, null);
        traVar2.setLinkTextColor(wtb.w0(null, wtb.J6, false));
        traVar2.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z5 = of6.a0;
        addView(traVar2, sye.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
        qub M = uub.M(i3);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, null);
        uub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = of6.a0;
        addView(imageView, sye.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = z00.k(new StringBuilder(), yg7.s1(this.n).N2, "/");
        this.f = chat;
        oc0 oc0Var = this.d;
        oc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + ne2.K(chat, false));
        spannableStringBuilder.setSpan(new fec("", (osb) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, oc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public tra getNameTextView() {
        return this.b;
    }

    public tra getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // otb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = wtb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + wtb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                ue4.g(e, true);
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
        tra traVar = this.c;
        if (traVar != null) {
            traVar.setLinkTextColor(wtb.w0(null, wtb.J6, false));
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
