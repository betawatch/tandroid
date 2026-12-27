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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements ypd {
    public final vg0 a;
    public final j4b b;
    public final j4b c;
    public final je0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final vk2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = aee.w0;
        this.d = new je0((bqd) null);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(24.0f));
        boolean z2 = oo6.a0;
        addView(vg0Var, hyg.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            vk2 vk2Var = new vk2(21, null, context);
            this.r = vk2Var;
            vk2Var.b(-1, fqd.X5, fqd.e7);
            vk2Var.setDrawUnchecked(false);
            vk2Var.setDrawBackgroundAsArc(3);
            boolean z3 = oo6.a0;
            addView(vk2Var, hyg.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        j4b j4bVar = new j4b(context);
        this.b = j4bVar;
        hrd.W(j4bVar, fqd.A6, null);
        j4bVar.setTextSize(17);
        j4bVar.setGravity((oo6.a0 ? 5 : 3) | 48);
        boolean z4 = oo6.a0;
        addView(j4bVar, hyg.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        j4b j4bVar2 = new j4b(context);
        this.c = j4bVar2;
        j4bVar2.setTextSize(14);
        int i2 = fqd.s6;
        hrd.W(j4bVar2, i2, null);
        j4bVar2.setLinkTextColor(fqd.v0(null, fqd.D6, false));
        j4bVar2.setGravity((oo6.a0 ? 5 : 3) | 48);
        boolean z5 = oo6.a0;
        addView(j4bVar2, hyg.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = fqd.c6;
        f3a d0 = fqd.d0(fqd.v0(null, i3, false), 1, -1);
        drd M = hrd.M(i3);
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, M, null);
        hrd.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = oo6.a0;
        addView(imageView, hyg.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = w50.k(new StringBuilder(), wp7.w1(this.n).S2, "/");
        this.f = chat;
        je0 je0Var = this.d;
        je0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + xg2.K(chat, false));
        spannableStringBuilder.setSpan(new dbe("", (xod) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, je0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public j4b getNameTextView() {
        return this.b;
    }

    public j4b getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = fqd.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + fqd.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                lk4.g(e, true);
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
        j4b j4bVar = this.c;
        if (j4bVar != null) {
            j4bVar.setLinkTextColor(fqd.v0(null, fqd.D6, false));
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
