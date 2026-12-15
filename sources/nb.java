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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements zxb {
    public final mf0 a;
    public final yva b;
    public final yva c;
    public final ad0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final yi2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = ilc.t0;
        this.d = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z2 = ki6.a0;
        addView(mf0Var, l3f.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            yi2 yi2Var = new yi2(21, null, context);
            this.r = yi2Var;
            yi2Var.b(-1, gyb.X5, gyb.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ki6.a0;
            addView(yi2Var, l3f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        yva yvaVar = new yva(context);
        this.b = yvaVar;
        izb.W(yvaVar, gyb.A6, null);
        yvaVar.setTextSize(17);
        yvaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z4 = ki6.a0;
        addView(yvaVar, l3f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        yva yvaVar2 = new yva(context);
        this.c = yvaVar2;
        yvaVar2.setTextSize(14);
        int i2 = gyb.s6;
        izb.W(yvaVar2, i2, null);
        yvaVar2.setLinkTextColor(gyb.v0(null, gyb.D6, false));
        yvaVar2.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z5 = ki6.a0;
        addView(yvaVar2, l3f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.v0(null, i3, false), 1, -1);
        ezb M = izb.M(i3);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, null);
        izb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = ki6.a0;
        addView(imageView, l3f.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String l = o40.l(new StringBuilder(), oj7.s1(this.n).P2, "/");
        this.f = chat;
        ad0 ad0Var = this.d;
        ad0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l + bf2.K(chat, false));
        spannableStringBuilder.setSpan(new oic("", (zwb) null), l.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, ad0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public yva getNameTextView() {
        return this.b;
    }

    public yva getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // zxb
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = gyb.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + gyb.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                cg4.g(e, true);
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
        yva yvaVar = this.c;
        if (yvaVar != null) {
            yvaVar.setLinkTextColor(gyb.v0(null, gyb.D6, false));
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
