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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kb extends FrameLayout implements evb {
    public final bf0 a;
    public final gta b;
    public final gta c;
    public final pc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final di2 r;
    public int s;

    public kb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = nic.t0;
        this.d = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z2 = ag6.a0;
        addView(bf0Var, j0f.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            di2 di2Var = new di2(21, null, context);
            this.r = di2Var;
            di2Var.b(-1, lvb.d6, lvb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ag6.a0;
            addView(di2Var, j0f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        gta gtaVar = new gta(context);
        this.b = gtaVar;
        jwb.W(gtaVar, lvb.G6, null);
        gtaVar.setTextSize(17);
        gtaVar.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z4 = ag6.a0;
        addView(gtaVar, j0f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        gta gtaVar2 = new gta(context);
        this.c = gtaVar2;
        gtaVar2.setTextSize(14);
        int i2 = lvb.y6;
        jwb.W(gtaVar2, i2, null);
        gtaVar2.setLinkTextColor(lvb.w0(null, lvb.J6, false));
        gtaVar2.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z5 = ag6.a0;
        addView(gtaVar2, j0f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.w0(null, i3, false), 1, -1);
        fwb M = jwb.M(i3);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M, null);
        jwb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = ag6.a0;
        addView(imageView, j0f.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = a10.k(new StringBuilder(), kh7.s1(this.n).P2, "/");
        this.f = chat;
        pc0 pc0Var = this.d;
        pc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + ne2.K(chat, false));
        spannableStringBuilder.setSpan(new vfc("", (cub) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, pc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public gta getNameTextView() {
        return this.b;
    }

    public gta getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // evb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = lvb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + lvb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                ef4.g(e, true);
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
        gta gtaVar = this.c;
        if (gtaVar != null) {
            gtaVar.setLinkTextColor(lvb.w0(null, lvb.J6, false));
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
