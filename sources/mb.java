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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mb extends FrameLayout implements kvb {
    public final gf0 a;
    public final tta b;
    public final tta c;
    public final uc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final ii2 r;
    public int s;

    public mb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = uic.t0;
        this.d = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(24.0f));
        boolean z2 = fg6.a0;
        addView(gf0Var, n0f.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            ii2 ii2Var = new ii2(21, null, context);
            this.r = ii2Var;
            ii2Var.b(-1, svb.d6, svb.k7);
            ii2Var.setDrawUnchecked(false);
            ii2Var.setDrawBackgroundAsArc(3);
            boolean z3 = fg6.a0;
            addView(ii2Var, n0f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        qwb.W(ttaVar, svb.G6, null);
        ttaVar.setTextSize(17);
        ttaVar.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z4 = fg6.a0;
        addView(ttaVar, n0f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        tta ttaVar2 = new tta(context);
        this.c = ttaVar2;
        ttaVar2.setTextSize(14);
        int i2 = svb.y6;
        qwb.W(ttaVar2, i2, null);
        ttaVar2.setLinkTextColor(svb.x0(null, svb.J6, false));
        ttaVar2.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z5 = fg6.a0;
        addView(ttaVar2, n0f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.x0(null, i3, false), 1, -1);
        mwb M = qwb.M(i3);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, null);
        qwb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = fg6.a0;
        addView(imageView, n0f.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = f10.k(new StringBuilder(), qh7.s1(this.n).P2, "/");
        this.f = chat;
        uc0 uc0Var = this.d;
        uc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + se2.K(chat, false));
        spannableStringBuilder.setSpan(new cgc("", (jub) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, uc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public tta getNameTextView() {
        return this.b;
    }

    public tta getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = svb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + svb.x0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                if4.g(e, true);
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
        tta ttaVar = this.c;
        if (ttaVar != null) {
            ttaVar.setLinkTextColor(svb.x0(null, svb.J6, false));
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
