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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mua extends LinearLayout implements e8c {
    public final h8c a;
    public final le0 b;
    public final yg0 c;
    public final p5b d;
    public final TextView e;
    public final ImageView f;
    public final pn h;
    public final pn n;
    public int r;

    public mua(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        setOrientation(0);
        this.b = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(14.0f));
        p5b p5bVar = new p5b(context);
        this.d = p5bVar;
        p5bVar.setTextSize(15);
        p5bVar.setTypeface(cn.o());
        n9c.W(p5bVar, l8c.A6, h8cVar);
        this.h = new pn(cn.M(24.0f), 7, p5bVar, false);
        this.n = new pn(cn.M(24.0f), 7, p5bVar, false);
        p5bVar.addOnAttachStateChangeListener(new ke(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(cn.M(6.66f), 0, cn.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        n9c.X(textView, l8c.Bi, h8cVar);
        int M = cn.M(10.0f);
        int i = l8c.xi;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        textView.setBackground(Z);
        n9c.j(textView, Z, M2, null, h8cVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.g6, h8cVar, PorterDuff.Mode.SRC_IN);
        if (!xo6.a0) {
            p5bVar.setGravity(19);
            addView(yg0Var, mgf.t(28, 28, 19, 18, 0, 18, 0));
            addView(p5bVar, mgf.q(0, -1, 1.0f, j38.D1, 0, 0, 18, 0));
            addView(textView, mgf.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(imageView, mgf.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
            return;
        }
        p5bVar.setGravity(21);
        imageView.setScaleX(-1.0f);
        addView(imageView, mgf.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
        addView(textView, mgf.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(p5bVar, mgf.q(0, -1, 1.0f, j38.D1, 18, 0, 0, 0));
        addView(yg0Var, mgf.t(28, 28, 21, 18, 0, 18, 0));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.ii));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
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
        TLRPC.User f = hwc.h(i).f();
        le0 le0Var = this.b;
        le0Var.q(f);
        yg0 yg0Var = this.c;
        yg0Var.getImageReceiver().d = i;
        yg0Var.g(f, le0Var);
        String r = uwc.r(f);
        p5b p5bVar = this.d;
        p5bVar.l(r, false);
        Integer valueOf = Integer.valueOf(i);
        pn pnVar = this.h;
        pnVar.y = valueOf;
        Integer valueOf2 = Integer.valueOf(i);
        pn pnVar2 = this.n;
        pnVar2.y = valueOf2;
        int i3 = l8c.ii;
        h8c h8cVar = this.a;
        pnVar.k(Integer.valueOf(l8c.u0(i3, h8cVar)));
        if (f != null) {
            long j = f.bot_verification_icon;
            if (j != 0) {
                pnVar.j(j, false);
                i2 = uwc.i(f);
                pnVar2.k(Integer.valueOf(l8c.u0(i3, h8cVar)));
                if (i2 == null) {
                    pnVar2.j(i2.longValue(), false);
                } else if (f == null || !f.premium) {
                    pnVar2.g(null, false);
                } else {
                    pnVar2.g(getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate(), false);
                }
                if (pnVar.d()) {
                    pnVar = null;
                }
                p5bVar.setLeftDrawable(pnVar);
                if (pnVar2.d()) {
                    pnVar2 = null;
                }
                p5bVar.i(pnVar2);
                int i4 = et7.a0(i).O;
                int i5 = i4 <= 0 ? 8 : 0;
                TextView textView = this.e;
                textView.setVisibility(i5);
                textView.setText(xo6.E(i4, ','));
            }
        }
        pnVar.g(null, false);
        i2 = uwc.i(f);
        pnVar2.k(Integer.valueOf(l8c.u0(i3, h8cVar)));
        if (i2 == null) {
        }
        if (pnVar.d()) {
        }
        p5bVar.setLeftDrawable(pnVar);
        if (pnVar2.d()) {
        }
        p5bVar.i(pnVar2);
        int i42 = et7.a0(i).O;
        if (i42 <= 0) {
        }
        TextView textView2 = this.e;
        textView2.setVisibility(i5);
        textView2.setText(xo6.E(i42, ','));
    }

    @Override // e8c
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.a;
        int u0 = l8c.u0(i, h8cVar);
        p5b p5bVar = this.d;
        p5bVar.setTextColor(u0);
        TextView textView = this.e;
        l8c.B1(l8c.u0(l8c.xi, h8cVar), textView.getBackground());
        textView.invalidate();
        int u02 = l8c.u0(l8c.g6, h8cVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = l8c.ii;
        this.n.k(Integer.valueOf(l8c.u0(i3, h8cVar)));
        try {
            pn pnVar = this.h;
            if (pnVar != null) {
                pnVar.k(Integer.valueOf(l8c.u0(i3, h8cVar)));
                p5bVar.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
