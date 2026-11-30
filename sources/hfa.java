// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hfa extends LinearLayout implements qrb {
    public final trb a;
    public final rb0 b;
    public final de0 c;
    public final xpa d;
    public final TextView e;
    public final ImageView f;
    public final ul h;
    public final ul n;
    public int r;

    public hfa(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        setOrientation(0);
        this.b = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(14.0f));
        xpa xpaVar = new xpa(context);
        this.d = xpaVar;
        xpaVar.setTextSize(15);
        xpaVar.setTypeface(hl.o());
        vsb.W(xpaVar, xrb.G6, trbVar);
        this.h = new ul(hl.M(24.0f), 7, xpaVar, false);
        this.n = new ul(hl.M(24.0f), 7, xpaVar, false);
        xpaVar.addOnAttachStateChangeListener(new xc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(hl.M(6.66f), 0, hl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        vsb.X(textView, xrb.Ji, trbVar);
        int M = hl.M(10.0f);
        int i = xrb.Fi;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i, trbVar));
        rsb M2 = vsb.M(i);
        textView.setBackground(b0);
        vsb.j(textView, b0, M2, null, trbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView, xrb.m6, trbVar, PorterDuff.Mode.SRC_IN);
        if (!xd6.a0) {
            xpaVar.setGravity(19);
            addView(de0Var, rwe.t(28, 28, 19, 18, 0, 18, 0));
            addView(xpaVar, rwe.q(0, -1, 1.0f, lq7.D1, 0, 0, 18, 0));
            addView(textView, rwe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, rwe.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        xpaVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, rwe.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, rwe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(xpaVar, rwe.q(0, -1, 1.0f, lq7.D1, 18, 0, 0, 0));
        addView(de0Var, rwe.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.qi));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void set(int i) {
        Long i2;
        TLRPC.User f = wec.h(i).f();
        rb0 rb0Var = this.b;
        rb0Var.q(f);
        de0 de0Var = this.c;
        de0Var.getImageReceiver().d = i;
        de0Var.g(f, rb0Var);
        String r = jfc.r(f);
        xpa xpaVar = this.d;
        xpaVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        ul ulVar = this.h;
        ulVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        ul ulVar2 = this.n;
        ulVar2.y = valueOf2;
        int i3 = xrb.qi;
        trb trbVar = this.a;
        ulVar.k(Integer.valueOf(xrb.v0(i3, trbVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                ulVar.j(j, false);
                i2 = jfc.i(f);
                ulVar2.k(Integer.valueOf(xrb.v0(i3, trbVar)));
                if (i2 == null) {
                    ulVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    ulVar2.g(null, false);
                } else {
                    ulVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (ulVar.d()) {
                    ulVar = null;
                }
                xpaVar.setLeftDrawable(ulVar);
                if (ulVar2.d()) {
                    ulVar2 = null;
                }
                xpaVar.i(ulVar2);
                int i4 = uh7.a0(i).L;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(xd6.E(i4, ','));
            }
        }
        ulVar.g(null, false);
        i2 = jfc.i(f);
        ulVar2.k(Integer.valueOf(xrb.v0(i3, trbVar)));
        if (i2 == null) {
        }
        if (ulVar.d()) {
        }
        xpaVar.setLeftDrawable(ulVar);
        if (ulVar2.d()) {
        }
        xpaVar.i(ulVar2);
        int i42 = uh7.a0(i).L;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(xd6.E(i42, ','));
    }

    @Override // qrb
    public final void updateColors() {
        int i = xrb.G6;
        trb trbVar = this.a;
        int v0 = xrb.v0(i, trbVar);
        xpa xpaVar = this.d;
        xpaVar.setTextColor(v0);
        TextView textView = this.e;
        xrb.A1(xrb.v0(xrb.Fi, trbVar), textView.getBackground());
        textView.invalidate();
        int v02 = xrb.v0(xrb.m6, trbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = xrb.qi;
        this.n.k(Integer.valueOf(xrb.v0(i3, trbVar)));
        try {
            ul ulVar = this.h;
            if (ulVar != null) {
                ulVar.k(Integer.valueOf(xrb.v0(i3, trbVar)));
                xpaVar.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
