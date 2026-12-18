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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements c6c {
    public final xf0 a;
    public final t3b b;
    public final t3b c;
    public final ld0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final ck2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = ztc.w0;
        this.d = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(24.0f));
        boolean z2 = on6.a0;
        addView(xf0Var, zdf.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            ck2 ck2Var = new ck2(21, null, context);
            this.r = ck2Var;
            ck2Var.b(-1, j6c.X5, j6c.e7);
            ck2Var.setDrawUnchecked(false);
            ck2Var.setDrawBackgroundAsArc(3);
            boolean z3 = on6.a0;
            addView(ck2Var, zdf.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        m7c.W(t3bVar, j6c.A6, null);
        t3bVar.setTextSize(17);
        t3bVar.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z4 = on6.a0;
        addView(t3bVar, zdf.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        t3b t3bVar2 = new t3b(context);
        this.c = t3bVar2;
        t3bVar2.setTextSize(14);
        int i2 = j6c.s6;
        m7c.W(t3bVar2, i2, null);
        t3bVar2.setLinkTextColor(j6c.v0(null, j6c.D6, false));
        t3bVar2.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z5 = on6.a0;
        addView(t3bVar2, zdf.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = j6c.c6;
        w2a c0 = j6c.c0(j6c.v0(null, i3, false), 1, -1);
        i7c M = m7c.M(i3);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, null);
        m7c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = on6.a0;
        addView(imageView, zdf.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = y40.k(new StringBuilder(), ep7.s1(this.n).S2, "/");
        this.f = chat;
        ld0 ld0Var = this.d;
        ld0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + dg2.K(chat, false));
        spannableStringBuilder.setSpan(new drc("", (a5c) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, ld0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public t3b getNameTextView() {
        return this.b;
    }

    public t3b getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = j6c.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + j6c.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                pj4.g(e, true);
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
        t3b t3bVar = this.c;
        if (t3bVar != null) {
            t3bVar.setLinkTextColor(j6c.v0(null, j6c.D6, false));
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
